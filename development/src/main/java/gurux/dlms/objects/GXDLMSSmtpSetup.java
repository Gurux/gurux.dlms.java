// --------------------------------------------------------------------------
// Gurux Ltd
//
// Copyright (c) Gurux Ltd.
//
// This file is part of Gurux Device Framework.
//
// Commit: $Format:%H$
// Date:   $Format:%cI$
//
// This software is available under either of the following licenses:
//
// 1. GNU General Public License, version 2 only (GPL-2.0-only).
//    See the LICENSE file included with this distribution.
//
// 2. A commercial license granted by Gurux Ltd under a separate written
//    agreement. Use under this option requires a valid commercial license
//    and is governed by the terms of that agreement.
//
// If you have not obtained a commercial license from Gurux Ltd,
// use of this software is governed by GPL-2.0-only.
//
// Commercial licensing: https://www.gurux.fi/
//
// SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
// --------------------------------------------------------------------------

package gurux.dlms.objects;

import java.util.ArrayList;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;

/**
 * Configures SMTP authentication, service endpoint, and sender address for outgoing mail.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSSmtpSetup extends GXDLMSObject implements IGXDLMSBase {
    /** TCP SMTP service port. */
    private int serverPort = 25;

    /**
     * Gets tCP SMTP service port.
     * @return TCP SMTP service port.
     */
    public final int getServerPort() {
        return serverPort;
    }

    /**
     * Sets tCP SMTP service port.
     * @param value TCP SMTP service port.
     */
    public final void setServerPort(final int value) {
        serverPort = value;
    }

    /** Octets identifying the SMTP user. */
    private byte[] userName = new byte[0];

    /**
     * Gets octets identifying the SMTP user.
     * @return Octets identifying the SMTP user.
     */
    public final byte[] getUserName() {
        return userName;
    }

    /**
     * Sets octets identifying the SMTP user.
     * @param value Octets identifying the SMTP user.
     */
    public final void setUserName(final byte[] value) {
        userName = value;
    }

    /** Authentication password; empty octets disable authentication. */
    private byte[] loginPassword = new byte[0];

    /**
     * Gets authentication password; empty octets disable authentication.
     * @return Authentication password; empty octets disable authentication.
     */
    public final byte[] getLoginPassword() {
        return loginPassword;
    }

    /**
     * Sets authentication password; empty octets disable authentication.
     * @param value Authentication password; empty octets disable authentication.
     */
    public final void setLoginPassword(final byte[] value) {
        loginPassword = value;
    }

    /** DNS name or dotted IP address of the SMTP server. */
    private byte[] serverAddress = new byte[0];

    /**
     * Gets dNS name or dotted IP address of the SMTP server.
     * @return DNS name or dotted IP address of the SMTP server.
     */
    public final byte[] getServerAddress() {
        return serverAddress;
    }

    /**
     * Sets dNS name or dotted IP address of the SMTP server.
     * @param value DNS name or dotted IP address of the SMTP server.
     */
    public final void setServerAddress(final byte[] value) {
        serverAddress = value;
    }

    /** Sender address used in outgoing mail. */
    private byte[] senderAddress = new byte[0];

    /**
     * Gets sender address used in outgoing mail.
     * @return Sender address used in outgoing mail.
     */
    public final byte[] getSenderAddress() {
        return senderAddress;
    }

    /**
     * Sets sender address used in outgoing mail.
     * @param value Sender address used in outgoing mail.
     */
    public final void setSenderAddress(final byte[] value) {
        senderAddress = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSSmtpSetup() {
        this("0.0.25.5.0.255", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSSmtpSetup(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSSmtpSetup(final String ln, final int sn) {
        super(ObjectType.SMTP_SETUP, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), serverPort, userName, loginPassword, serverAddress, senderAddress };
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> attributes = new ArrayList<Integer>();
        for (int index = 1; index <= getAttributeCount(); ++index) {
            if (all || (index == 1 ? getLogicalName() == null || getLogicalName().isEmpty() : canRead(index))) {
                attributes.add(index);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(attributes);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 6;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 0;
    }

    /**
     * {@inheritDoc}
     * @throws IllegalArgumentException If the attribute index is invalid.
     */
    @Override
    public DataType getDataType(final int index) {
        switch (index) {
        case 1:
            return DataType.OCTET_STRING;
        case 2:
            return DataType.UINT16;
        case 3:
            return DataType.OCTET_STRING;
        case 4:
            return DataType.OCTET_STRING;
        case 5:
            return DataType.OCTET_STRING;
        case 6:
            return DataType.OCTET_STRING;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("ServerPort"), CoreObjectsMessages.get("UserName"), CoreObjectsMessages.get("LoginPassword"), CoreObjectsMessages.get("ServerAddress"), CoreObjectsMessages.get("SenderAddress") };
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return new String[] {  };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            return serverPort;
        case 3:
            return userName;
        case 4:
            return loginPassword;
        case 5:
            return serverAddress;
        case 6:
            return senderAddress;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            setLogicalName(GXCommon.toLogicalName(e.getValue()));
            break;
        case 2:
            serverPort = ((Number) e.getValue()).intValue();
            break;
        case 3:
            userName = (byte[]) e.getValue();
            break;
        case 4:
            loginPassword = (byte[]) e.getValue();
            break;
        case 5:
            serverAddress = (byte[]) e.getValue();
            break;
        case 6:
            senderAddress = (byte[]) e.getValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        serverPort = reader.readElementContentAsInt("ServerPort");
        userName = GXCommon.hexToBytes(reader.readElementContentAsString("UserName"));
        loginPassword = GXCommon.hexToBytes(reader.readElementContentAsString("LoginPassword"));
        serverAddress = GXCommon.hexToBytes(reader.readElementContentAsString("ServerAddress"));
        senderAddress = GXCommon.hexToBytes(reader.readElementContentAsString("SenderAddress"));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("ServerPort", serverPort);
        writer.writeElementString("UserName", GXCommon.toHex(userName, false));
        writer.writeElementString("LoginPassword", GXCommon.toHex(loginPassword, false));
        writer.writeElementString("ServerAddress", GXCommon.toHex(serverAddress, false));
        writer.writeElementString("SenderAddress", GXCommon.toHex(senderAddress, false));
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

}
