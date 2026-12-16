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

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import gurux.common.GXCommon;
import gurux.common.IGXAsyncMedia;
import gurux.common.enums.TraceLevel;
import gurux.dlms.GXDLMSClient;
import gurux.dlms.GXDLMSGateway;
import gurux.dlms.deviceaccess.GXDeviceAccessClient;
import gurux.dlms.enums.*;
import gurux.dlms.objects.enums.SecuritySuite;
import gurux.io.BaudRate;
import gurux.io.Parity;
import gurux.io.StopBits;
import gurux.net.GXNet;
import gurux.net.enums.NetworkType;
import gurux.serial.GXSerial;

final class Settings {
    final GXDeviceAccessClient client = new GXDeviceAccessClient(true);
    final List<Map.Entry<String, Integer>> readObjects = new ArrayList<>();
    IGXAsyncMedia media;
    TraceLevel trace = TraceLevel.INFO;
    int waitTime = 5000;
    int startupDelay = 1000;
    String invocationCounter;
    String exportLN;
    String generateLN;
    Path outputFile;

    private static String required(String option, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing value for " + option);
        }
        return value;
    }

    private static int number(String option, String value, int min, int max) {
        return (int) range(option, value, min, max);
    }

    private static long range(String option, String value, long min, long max) {
        try {
            long n = Long.parseLong(value.trim());
            if (n >= min && n <= max) {
                return n;
            }
        } catch (NumberFormatException ignored) {
            // Report the same range for malformed and out-of-range values.
        }
        throw new IllegalArgumentException(option + " must be in range " + min + ".." + max);
    }

    private static <T extends Enum<T>> T choice(String option, String value, Class<T> type) {
        String name = value.trim().replace("_", "");
        for (T item : type.getEnumConstants()) {
            int code = item instanceof Security security ? security.getValue() : item.ordinal();
            if (item.name().replace("_", "").equalsIgnoreCase(name)
                    || type != Conformance.class && Integer.toString(code).equals(value.trim())) {
                return item;
            }
        }
        throw new IllegalArgumentException("Invalid " + option + ". Expected " + EnumSet.allOf(type));
    }

    private static String logicalName(String option, String value) {
        value = value.trim();
        String[] parts = value.split("\\.", -1);
        if (parts.length != 6) {
            throw new IllegalArgumentException(option + " requires a six-part logical name");
        }
        for (String part : parts) {
            if (!part.matches("[0-9]+")) {
                throw new IllegalArgumentException(option + " requires decimal logical name components");
            }
            number(option, part, 0, 255);
        }
        return value;
    }

    private static byte[] hex(String option, String value, int length) {
        String digits = value.replaceAll("\\s", "").replaceFirst("(?i)^0x", "");
        if (!digits.matches("[a-fA-F0-9]+") || digits.length() % 2 != 0
                || length != 0 && digits.length() != 2 * length) {
            throw new IllegalArgumentException("Invalid hex bytes for " + option
                    + (length == 0 ? "" : ", expected " + length + " bytes"));
        }
        return GXCommon.hexToBytes(digits);
    }

    private static byte[] bytes(String option, String value) {
        return value.regionMatches(true, 0, "0x", 0, 2)
                ? hex(option, value, 0) : value.getBytes(StandardCharsets.US_ASCII);
    }

    private static Set<Conformance> flags(String value) {
        if (value.matches("[0-9]+")) {
            int mask = number("-O", value, 0, Integer.MAX_VALUE);
            Set<Conformance> result = Conformance.forValue(mask);
            if (Conformance.toInteger(result) != mask) {
                throw new IllegalArgumentException("Unknown -O flags");
            }
            return result;
        }
        Set<Conformance> result = EnumSet.noneOf(Conformance.class);
        for (String name : value.split(",", -1)) {
            if (!name.trim().equalsIgnoreCase("None")) {
                result.add(choice("-O", name.trim(), Conformance.class));
            }
        }
        return result;
    }

    private void selectObjects(String value) {
        for (String item : value.split("[;,]", -1)) {
            String[] parts = item.split(":", -1);
            if (parts.length != 2) {
                throw new IllegalArgumentException("-g requires LN:INDEX");
            }
            readObjects.add(Map.entry(logicalName("-g", parts[0]), number("-g", parts[1], 1, 127)));
        }
    }

    private void gateway(String value) {
        String[] parts = value.split(":", 2);
        if (parts.length != 2) {
            throw new IllegalArgumentException("-G requires ID:ADDRESS");
        }
        GXDLMSGateway gateway = new GXDLMSGateway();
        gateway.setNetworkId((short) number("-G", parts[0], 0, 255));
        gateway.setPhysicalDeviceAddress(bytes("-G", required("-G", parts[1])));
        client.setGateway(gateway);
    }

    static void framing(GXSerial serial, int speed, int bits, Parity parity, StopBits stop) {
        BaudRate rate = BaudRate.forValue(speed);
        if (rate == null) {
            throw new IllegalArgumentException("Unsupported serial baud rate");
        }
        serial.setBaudRate(rate);
        serial.setDataBits(bits);
        serial.setParity(parity);
        serial.setStopBits(stop);
    }

    private GXSerial serial(String value) {
        String[] parts = value.split(":", -1);
        GXSerial port = new GXSerial();
        port.setPortName(required("-S", parts[0]));
        if (parts.length == 1) {
            boolean optical = client.getInterfaceType() == InterfaceType.HDLC_WITH_MODE_E;
            framing(port, optical ? 300 : 9600, optical ? 7 : 8, optical ? Parity.EVEN : Parity.NONE, StopBits.ONE);
        } else if (parts.length == 3 && parts[2].matches("[5-8][a-zA-Z]+[12]")) {
            String spec = parts[2];
            framing(port, number("-S", parts[1], 1, Integer.MAX_VALUE), spec.charAt(0) - '0',
                    choice("-S", spec.substring(1, spec.length() - 1), Parity.class),
                    spec.endsWith("1") ? StopBits.ONE : StopBits.TWO);
        } else {
            throw new IllegalArgumentException("-S requires PORT[:BAUD:FRAMING]");
        }
        return port;
    }

    private void transport(String host, int port, boolean udp, String serial) {
        if (serial != null) {
            if (host != null || port != 0 || udp) {
                throw new IllegalArgumentException("Cannot combine serial and network options");
            }
            media = serial(serial);
            return;
        }
        GXNet net = new GXNet();
        net.setHostName(required("-h", host));
        net.setPort(number("-p", Integer.toString(port), 1, 65535));
        boolean coap = client.getInterfaceType() == InterfaceType.COAP;
        net.setProtocol(udp || coap ? NetworkType.UDP : NetworkType.TCP);
        if (coap) {
            var options = client.getCoap();
            options.setToken(java.math.BigInteger.valueOf(0x45));
            options.setMessageId(1);
            options.setHost(host);
            options.setPort(port);
            options.getOptions().put(65001, (byte) 1);
            options.getOptions().put(65003, (byte) client.getClientAddress());
            options.getOptions().put(65005, (byte) client.getServerAddress());
        }
        media = net;
    }

    void parse(String... args) {
        String host = null;
        String serial = null;
        int port = 0;
        boolean udp = false;
        int server = client.getServerAddress();
        Integer logical = null;
        List<Map.Entry<String, String>> keys = new ArrayList<>();
        var cipher = client.getCiphering();
        cipher.setInvocationCounter(1);
        for (int i = 0; i < args.length; i++) {
            String opt = args[i];
            if (!opt.matches("[-/][a-zA-Z]")) {
                throw new IllegalArgumentException("Expected a single-letter option");
            }
            opt = "-" + opt.charAt(1);
            String v = null;
            if (!opt.equals("-u") && !opt.equals("-I")) {
                if (++i == args.length || args[i].matches("-[a-zA-Z]")) {
                    throw new IllegalArgumentException("Missing value for " + opt);
                }
                v = required(opt, args[i]);
            }
            switch (opt) {
            case "-h" -> host = v;
            case "-p" -> port = number(opt, v, 1, 65535);
            case "-u" -> udp = true;
            case "-S" -> serial = v;
            case "-r" -> {
                if (!v.equalsIgnoreCase("sn") && !v.equalsIgnoreCase("ln")) {
                    throw new IllegalArgumentException("-r requires sn or ln");
                }
                client.setUseLogicalNameReferencing(v.equalsIgnoreCase("ln"));
            }
            case "-t" -> trace = choice(opt, v, TraceLevel.class);
            case "-i" -> {
                client.setInterfaceType(choice(opt, v, InterfaceType.class));
                client.getPlc().reset();
            }
            case "-I" -> client.setAutoIncreaseInvokeID(true);
            case "-P" -> client.setPassword(bytes(opt, v));
            case "-a" -> client.setAuthentication(choice(opt, v, Authentication.class));
            case "-C" -> cipher.setSecurity(choice(opt, v, Security.class));
            case "-V" -> cipher.setSecuritySuite(choice(opt, v, SecuritySuite.class));
            case "-K" -> {
                cipher.setSigning(choice(opt, v, Signing.class));
                client.getProposedConformance().add(Conformance.GENERAL_PROTECTION);
            }
            case "-T" -> cipher.setSystemTitle(hex(opt, v, 8));
            case "-M" -> client.setServerSystemTitle(hex(opt, v, 8));
            case "-A", "-B", "-b", "-D" -> keys.add(Map.entry(opt, v));
            case "-F" -> cipher.setInvocationCounter(range(opt, v, 0, 0xffffffffL));
            case "-v" -> invocationCounter = logicalName(opt, v);
            case "-E" -> exportLN = logicalName(opt, v);
            case "-N" -> generateLN = logicalName(opt, v);
            case "-o" -> outputFile = Path.of(v);
            case "-d" -> {
                Standard standard = choice(opt, v, Standard.class);
                client.setStandard(standard);
                client.setUseUtc2NormalTime(standard == Standard.INDIA || standard == Standard.ITALY
                        || standard == Standard.SAUDI_ARABIA);
            }
            case "-c" -> client.setClientAddress(number(opt, v, 1, 65535));
            case "-s" -> server = number(opt, v, 0, 0x0fffffff);
            case "-l" -> logical = number(opt, v, 0, 0x3fff);
            case "-n" -> server = GXDLMSClient.getServerAddress(number(opt, v, 0, Integer.MAX_VALUE));
            case "-m" -> client.getPlc().setMacDestinationAddress(number(opt, v, 0, 65535));
            case "-W" -> client.setGbtWindowSize((byte) number(opt, v, 1, 63));
            case "-w" -> {
                int size = number(opt, v, 1, 7);
                client.getHdlcSettings().setWindowSizeRX(size);
                client.getHdlcSettings().setWindowSizeTX(size);
            }
            case "-f" -> {
                int size = number(opt, v, 32, 2030);
                client.getHdlcSettings().setMaxInfoRX(size);
                client.getHdlcSettings().setMaxInfoTX(size);
            }
            case "-L" -> client.setManufacturerId(v);
            case "-x" -> waitTime = number(opt, v, 1, Integer.MAX_VALUE);
            case "-z" -> startupDelay = number(opt, v, 0, Integer.MAX_VALUE);
            case "-R" -> {
                client.setServiceClass(choice(opt, v, ServiceClass.class));
                client.setBroadcast(true);
            }
            case "-O" -> client.setProposedConformance(flags(v));
            case "-g" -> selectObjects(v);
            case "-G" -> gateway(v);
            case "-Z" -> {
                if (!v.equalsIgnoreCase("v44")) {
                    throw new IllegalArgumentException("-Z requires v44");
                }
                client.getCompressionOptions().setAlgorithm(Compression.V44);
            }
            default -> throw new IllegalArgumentException("Unknown option " + opt);
            }
        }
        if (logical != null) {
            server = GXDLMSClient.getServerAddress(logical, number("-s", Integer.toString(server), 0, 0x3fff));
        }
        boolean wrapper = client.getInterfaceType() == InterfaceType.WRAPPER;
        boolean coap = client.getInterfaceType() == InterfaceType.COAP;
        number("-c", Integer.toString(client.getClientAddress()), 1, wrapper ? 65535 : coap ? 255 : 127);
        client.setServerAddress(number("-s", Integer.toString(server), 0, wrapper ? 65535 : coap ? 255 : 0x0fffffff));
        int length = cipher.getSecuritySuite() == SecuritySuite.SUITE_2 ? 32 : 16;
        for (var entry : keys) {
            byte[] key = hex(entry.getKey(), entry.getValue(), length);
            switch (entry.getKey()) {
            case "-A" -> cipher.setAuthenticationKey(key);
            case "-B" -> cipher.setBlockCipherKey(key);
            case "-b" -> cipher.setBroadcastBlockCipherKey(key);
            case "-D" -> cipher.setDedicatedKey(key);
            }
        }
        if (cipher.getSecurity() != Security.NONE || client.getAuthentication() == Authentication.HIGH_GMAC) {
            if (cipher.getAuthenticationKey() == null || cipher.getAuthenticationKey().length != length
                    || cipher.getBlockCipherKey() == null || cipher.getBlockCipherKey().length != length) {
                throw new IllegalArgumentException("-A and -B require " + length + " bytes for this suite");
            }
        }
        if (client.isBroadcast() && cipher.getSecurity() != Security.NONE
                && (cipher.getBroadcastBlockCipherKey() == null || cipher.getBroadcastBlockCipherKey().length != length)) {
            throw new IllegalArgumentException("Protected broadcast requires a " + length + "-byte key (-b)");
        }
        if (exportLN != null && generateLN != null) {
            throw new IllegalArgumentException("Cannot combine -E and -N");
        }
        transport(host, port, udp, serial);
    }
}
