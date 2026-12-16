# Gurux DLMS Java client

The example uses Gurux.DLMS.DeviceAccess.Java for connection setup, packet exchange,
meter reads, certificate operations and V.44 compression. It follows the command-line
options of Gurux.DLMS.Client.Example.Net. See [all options](resources/help.txt).

## Build

Use JDK 17 or newer and Maven. The example uses local snapshots of gurux.net,
gurux.dlms and gurux.dlms.deviceaccess. With the Gurux projects checked out
side by side, run these commands from this directory.

~~~sh
mvn -f ../../../GXMedias/gurux.net.java/development/pom.xml install
mvn -f ../development/pom.xml install
mvn -f ../../Gurux.DLMS.DeviceAccess.Java/pom.xml install
mvn clean package
java -jar target/client.jar --help
~~~

## Read a meter

Read ordinary attributes through TCP using WRAPPER framing.

~~~sh
java -jar target/client.jar -h localhost -p 4063 -i WRAPPER -z 0
~~~

Read selected attributes and store the association view in a meter-specific XML file.
Later reads can reuse this file. Remove it to discover the objects again.

~~~sh
java -jar target/client.jar -h localhost -p 4063 -i WRAPPER -g "0.0.1.0.0.255:2;1.0.1.8.0.255:2" -o meter.xml
~~~

Use a serial port with explicit framing or negotiate the optical baud rate with Mode E.

~~~sh
java -jar target/client.jar -S COM1:9600:8None1 -c 16 -s 1
java -jar target/client.jar -S COM1 -i HdlcWithModeE
~~~

Use -u for UDP. CoAP selects UDP automatically. The previous Java-only MQTT option
-q is no longer available. Use -t Verbose to show transmitted and received frames.

## Security

Protected broadcasts (-R) use the broadcast block cipher key (-b). Use 16-byte
keys with Suite0 and Suite1 or 32-byte keys with Suite2. When a private key or
certificate is needed, enter its PEM file path at the prompt.

-E exports meter certificates. -N generates and imports certificates and changes
the meter configuration. Run these operations separately from a writable directory.
