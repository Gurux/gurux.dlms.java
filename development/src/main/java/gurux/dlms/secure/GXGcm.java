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

package gurux.dlms.secure;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/** DLMS GCM uses a 96-bit nonce and a 96-bit authentication tag. */
public final class GXGcm {
    /** AES key copied at construction. */
    private final SecretKeySpec key;
    /** Twelve-byte system title and invocation counter. */
    private final byte[] nonce;
    /** True for sealing, false for authenticated decryption. */
    private final boolean encrypt;
    /** Additional authenticated bytes for this operation. */
    private byte[] aad = new byte[0];

    /**
     * Initialize a DLMS GCM operation with a copy of the nonce.
     * @param value AES key bytes
     * @param iv twelve-byte DLMS nonce
     * @param seal true to encrypt and append a tag
     */
    public GXGcm(byte[] value, byte[] iv, boolean seal) {
        if (iv.length != 12) {
            throw new IllegalArgumentException("Invalid nonce");
        }
        nonce = iv.clone();
        key = new SecretKeySpec(value, "AES");
        encrypt = seal;
    }

    /**
     * Replace the authenticated data with a copy of the supplied bytes.
     * @param value additional bytes authenticated without encryption
     */
    public void updateAAD(byte[] value) {
        aad = value.clone();
    }

    /**
     * Run the DLMS encryption-only counter stream starting at counter two.
     * @param data input bytes for this operation
     * @return the transformed bytes without a tag
     */
    public byte[] counter(byte[] data) {
        byte[] iv = Arrays.copyOf(nonce, 16);
        iv[15] = 2;
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
            return cipher.doFinal(data);
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException(ex);
        }
    }

    /**
     * Complete the GCM operation using the configured authenticated data.
     * @return ciphertext and tag when sealing, or verified plaintext when opening
     * @throws AEADBadTagException if the authentication tag is missing or incorrect
     */
    public byte[] doFinal() throws AEADBadTagException {
        return doFinal(new byte[0]);
    }

    /**
     * Complete the GCM operation using the configured authenticated data.
     * @param data input bytes for this operation
     * @return ciphertext and tag when sealing, or verified plaintext when opening
     * @throws AEADBadTagException if the authentication tag is missing or incorrect
     */
    public byte[] doFinal(byte[] data) throws AEADBadTagException {
        if (!encrypt && data.length < 12) {
            throw new AEADBadTagException("Missing DLMS tag");
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(encrypt ? Cipher.ENCRYPT_MODE : Cipher.DECRYPT_MODE, key, new GCMParameterSpec(96, nonce));
            cipher.updateAAD(aad);
            return cipher.doFinal(data);
        } catch (AEADBadTagException ex) {
            throw ex;
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException(ex);
        }
    }
}
