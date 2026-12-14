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

import static gurux.dlms.objects.GXDLMSDataObjectSupport.*;

import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;

/** Key information and security options protecting application data. */
public class GXDLMSDataProtectionParameter {
    /** Initializes default protection and key options. */
    public GXDLMSDataProtectionParameter() {}

    /** Protection algorithm selection. */
    private ProtectionType protectionType = ProtectionType.AUTHENTICATION;

    /**
     * Gets protection algorithm selection.
     *
     * @return Protection algorithm selection.
     */
    public ProtectionType getProtectionType() {
        return protectionType;
    }

    /**
     * Sets protection algorithm selection.
     *
     * @param value Protection algorithm selection.
     */
    public void setProtectionType(final ProtectionType value) {
        protectionType = value;
    }

    /** Transaction identifier octets. */
    private byte[] transactionId;

    /**
     * Gets transaction identifier octets.
     *
     * @return Transaction identifier octets.
     */
    public byte[] getTransactionId() {
        return transactionId;
    }

    /**
     * Sets transaction identifier octets.
     *
     * @param value Transaction identifier octets.
     */
    public void setTransactionId(final byte[] value) {
        transactionId = value;
    }

    /** Originator system title. */
    private byte[] originatorSystemTitle;

    /**
     * Gets originator system title.
     *
     * @return Originator system title.
     */
    public byte[] getOriginatorSystemTitle() {
        return originatorSystemTitle;
    }

    /**
     * Sets originator system title.
     *
     * @param value Originator system title.
     */
    public void setOriginatorSystemTitle(final byte[] value) {
        originatorSystemTitle = value;
    }

    /** Recipient system title. */
    private byte[] recipientSystemTitle;

    /**
     * Gets recipient system title.
     *
     * @return Recipient system title.
     */
    public byte[] getRecipientSystemTitle() {
        return recipientSystemTitle;
    }

    /**
     * Sets recipient system title.
     *
     * @param value Recipient system title.
     */
    public void setRecipientSystemTitle(final byte[] value) {
        recipientSystemTitle = value;
    }

    /** Additional security information. */
    private byte[] otherInformation;

    /**
     * Gets additional security information.
     *
     * @return Additional security information.
     */
    public byte[] getOtherInformation() {
        return otherInformation;
    }

    /**
     * Sets additional security information.
     *
     * @param value Additional security information.
     */
    public void setOtherInformation(final byte[] value) {
        otherInformation = value;
    }

    /** Protection key selection and options. */
    private GXDLMSDataProtectionKey keyInfo = new GXDLMSDataProtectionKey();

    /**
     * Gets protection key selection and options.
     *
     * @return Protection key selection and options.
     */
    public GXDLMSDataProtectionKey getKeyInfo() {
        return keyInfo;
    }

    /**
     * Sets protection key selection and options.
     *
     * @param value Protection key selection and options.
     */
    public void setKeyInfo(final GXDLMSDataProtectionKey value) {
        keyInfo = value;
    }
}
