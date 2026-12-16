//
// --------------------------------------------------------------------------
//  Gurux Ltd
// 
//
//
// Filename:        $HeadURL$
//
// Version:         $Revision$,
//                  $Date$
//                  $Author$
//
// Copyright (c) Gurux Ltd
//
//---------------------------------------------------------------------------
//
//  DESCRIPTION
//
// This file is a part of Gurux Device Framework.
//
// Gurux Device Framework is Open Source software; you can redistribute it
// and/or modify it under the terms of the GNU General Public License 
// as published by the Free Software Foundation; version 2 of the License.
// Gurux Device Framework is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of 
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. 
// See the GNU General Public License for more details.
//
// More information of Gurux products: http://www.gurux.org
//
// This code is licensed under the GNU General Public License v2. 
// Full text may be retrieved at http://www.gnu.org/licenses/gpl-2.0.txt
//---------------------------------------------------------------------------
package gurux.dlms.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import gurux.common.GXCommon;
import gurux.common.ReceiveParameters;
import gurux.common.enums.TraceLevel;
import gurux.dlms.asn.GXPkcs8;
import gurux.dlms.asn.GXx509Certificate;
import gurux.dlms.deviceaccess.GXDLMSConnectOptions;
import gurux.dlms.deviceaccess.GXDLMSReader;
import gurux.dlms.deviceaccess.GXDLMSReaderOptions;
import gurux.dlms.enums.InterfaceType;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.objects.GXDLMSSecuritySetup;
import gurux.dlms.objects.GXXmlWriterSettings;
import gurux.io.Parity;
import gurux.io.StopBits;
import gurux.serial.GXSerial;

public class sampleclient {
    public static void main(String[] args) {
        try {
            if (args.length == 0 || Arrays.stream(args).anyMatch(a -> a.equals("--help")
                    || a.equals("-?") || a.equals("/?"))) {
                try (InputStream help = sampleclient.class.getResourceAsStream("/help.txt")) {
                    help.transferTo(System.out);
                }
                System.exit(args.length == 0 ? 1 : 0);
            }
            Settings settings = new Settings();
            settings.parse(args);
            run(settings);
        } catch (java.util.concurrent.CancellationException ex) {
            System.exit(130);
        } catch (Exception ex) {
            System.err.println(ex.getMessage() == null ? ex.toString() : ex.getMessage());
            System.exit(1);
        }
    }

    static void run(Settings settings) throws Exception {
        GXDLMSReaderOptions options = new GXDLMSReaderOptions();
        options.setWaitTime(settings.waitTime);
        options.setTraceLevel(settings.trace);
        try (GXDLMSReader reader = new GXDLMSReader(settings.client, settings.media, options)) {
            Thread shutdown = new Thread(() -> reader.disposeAsync().join());
            Runtime.getRuntime().addShutdownHook(shutdown);
            try {
                reader.setOnNotification(System.out::println);
                reader.setOnTrace(line -> {
                    if (settings.trace == TraceLevel.VERBOSE || settings.trace == TraceLevel.INFO
                            && !line.startsWith("TX: ") && !line.startsWith("RX: ")) {
                        System.out.println(line);
                    }
                });
                Scanner input = new Scanner(System.in);
                reader.setOnKeyPathRequested(request -> {
                    String title = request.getSystemTitle() == null ? "unknown"
                            : GXCommon.bytesToHex(request.getSystemTitle());
                    System.out.printf("%s PEM path (%s, %s, %s, %s): ",
                            request.getEncrypt() ? "Private key" : "Certificate", request.getSecuritySuite(),
                            request.getCertificateType(), request.getKeyType(), title);
                    String path = input.hasNextLine() ? input.nextLine().trim() : "";
                    if (path.isEmpty()) {
                        throw new java.util.concurrent.CancellationException("Key selection cancelled");
                    }
                    return Path.of(path);
                });
                settings.client.setOnKey((sender, args) -> {
                    Path path = reader.requestKeyPath(args);
                    try {
                        if (args.getEncrypt()) {
                            args.setPrivateKey(GXPkcs8.load(path).getPrivateKey());
                        } else {
                            args.setPublicKey(GXx509Certificate.load(path).getPublicKey());
                        }
                    } catch (IOException ex) {
                        throw new UncheckedIOException(ex);
                    }
                });
                if (settings.client.getInterfaceType() == InterfaceType.HDLC_WITH_MODE_E) {
                    configureOpticalHead(reader, settings);
                }
                try {
                    settings.media.openAsync().get(settings.waitTime, TimeUnit.MILLISECONDS);
                } catch (TimeoutException ex) {
                    throw new TimeoutException("Transport open timed out after " + settings.waitTime + " ms");
                }
                Thread.sleep(settings.startupDelay);
                GXDLMSConnectOptions connection = new GXDLMSConnectOptions();
                connection.setWaitTime(settings.waitTime);
                connection.setInvocationCounter(settings.invocationCounter);
                connection.setReadAssociationView(false);
                reader.connect(connection);
                if (settings.exportLN != null) {
                    reader.exportMeterCertificates(new GXDLMSSecuritySetup(settings.exportLN), Path.of("."));
                } else if (settings.generateLN != null) {
                    reader.generateCertificates(new GXDLMSSecuritySetup(settings.generateLN), Path.of("."));
                } else {
                    read(settings, reader);
                }
            } finally {
                Runtime.getRuntime().removeShutdownHook(shutdown);
            }
        }
    }

    private static void configureOpticalHead(GXDLMSReader reader, Settings settings) {
        if (!(settings.media instanceof GXSerial serial)) {
            throw new IllegalArgumentException("HdlcWithModeE requires -S");
        }
        Settings.framing(serial, 300, 7, Parity.EVEN, StopBits.ONE);
        reader.setOnModeE((media, operation, speed, token) -> {
            switch (operation) {
            case INIT_MODE_E -> Settings.framing(serial, 300, 7, Parity.EVEN, StopBits.ONE);
            case SWITCH_MODE_E -> {
                return media.closeAsync().thenCompose(unused -> {
                    Settings.framing(serial, speed, 8, Parity.NONE, StopBits.ONE);
                    return media.openAsync();
                });
            }
            case RECOVER_MODE_E -> {
                serial.setDtrEnable(false);
                serial.setRtsEnable(false);
                Settings.framing(serial, 9600, 8, Parity.NONE, StopBits.ONE);
                serial.setDtrEnable(true);
                serial.setRtsEnable(true);
            }
            case DISCONNECT_MODE_E -> {
                ReceiveParameters<byte[]> reply = new ReceiveParameters<>(byte[].class);
                reply.setEop((byte) '\n');
                reply.setCount(1);
                reply.setAllData(true);
                reply.setWaitTime(settings.waitTime);
                return media.sendAsync(new byte[] {1, 'B', '0', 3, 13, 10})
                        .thenCompose(unused -> media.receiveAsync(reply)).thenAccept(received -> { });
            }
            }
            return CompletableFuture.completedFuture(null);
        });
    }

    private static void read(Settings settings, GXDLMSReader reader) throws Exception {
        boolean cached = false;
        if (settings.outputFile != null && Files.exists(settings.outputFile)) {
            try {
                cached = !reader.getAssociationView(settings.outputFile);
            } catch (Exception ex) {
                System.err.println("Cannot load association cache " + settings.outputFile + ": " + ex.getMessage());
            }
        }
        if (!cached) {
            reader.getAssociationView();
        }
        if (settings.readObjects.isEmpty()) {
            if (!cached) {
                reader.getScalersAndUnits();
                reader.getProfileGenericColumns();
            }
            reader.getReadOut();
        } else {
            for (var item : settings.readObjects) {
                var target = settings.client.getObjects().findByLN(ObjectType.NONE, item.getKey());
                if (target == null) {
                    throw new IllegalArgumentException("Object not found: " + item.getKey());
                }
                reader.showValue(reader.read(target, item.getValue()), item.getValue());
            }
        }
        if (settings.outputFile != null) {
            GXXmlWriterSettings xml = new GXXmlWriterSettings();
            xml.setUseMeterTime(true);
            xml.setIgnoreDefaultValues(false);
            xml.setValues(!settings.readObjects.isEmpty());
            try {
                settings.client.getObjects().save(settings.outputFile.toString(), xml);
            } catch (Exception ex) {
                System.err.println("Cannot save association cache " + settings.outputFile + ": " + ex.getMessage());
            }
        }
    }
}
