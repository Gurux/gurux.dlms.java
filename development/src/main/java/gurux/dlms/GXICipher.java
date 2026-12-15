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
// More information of Gurux products: https://www.gurux.org
//
// This code is licensed under the GNU General Public License v2. 
// Full text may be retrieved at http://www.gnu.org/licenses/gpl-2.0.txt
//---------------------------------------------------------------------------

package gurux.dlms;

import java.security.KeyPair;

import gurux.dlms.asn.GXx509CertificateCollection;
import gurux.dlms.enums.Security;
import gurux.dlms.enums.Signing;
import gurux.dlms.objects.enums.SecurityPolicy;
import gurux.dlms.objects.enums.SecuritySuite;

/**
 * Defines keys, counters and security settings for protected DLMS messages
 */
public interface GXICipher {

    /**
     * Reset encrypt settings.
     */
    void reset();

    /**
     * Checks whether the ciphered flag is set.
     * @return Is ciphering used.
     */
    boolean isCiphered();

    /**
     * Returns the security.
     * @return Used security.
     */
    Security getSecurity();

    /**
     * Sets the security policy.
     * @param value
     *            Used security policy.
     */
    void setSecurityPolicy(java.util.Set<SecurityPolicy> value);

    /**
     * Returns the security policy.
     * @return Used security policy.
     */
    java.util.Set<SecurityPolicy> getSecurityPolicy();

    /**
     * Sets the security.
     * @param value
     *            Used security.
     */
    void setSecurity(Security value);

    /**
     * Returns the security suite.
     * @return Used security suite.
     */
    SecuritySuite getSecuritySuite();

    /**
     * Sets the security suite.
     * @param value
     *            Used security suite.
     */
    void setSecuritySuite(final SecuritySuite value);

    /**
     * Returns the system title.
     * @return System title.
     */
    byte[] getSystemTitle();

    /**
     * Sets the system title.
     * @param value
     *            System title.
     */
    void setSystemTitle(byte[] value);

    /**
     * Returns the recipient system title.
     * @return Recipient system Title.
     */
    byte[] getRecipientSystemTitle();

    /**
     * Sets the block cipher key.
     * @param value
     *            Block cipher key.
     */
    void setBlockCipherKey(byte[] value);

    /**
     * Returns the block cipher key.
     * @return Block cipher key.
     */
    byte[] getBlockCipherKey();

    /**
     * Returns the authentication key.
     * @return Authentication key.
     */
    byte[] getAuthenticationKey();

    /**
     * Sets the authentication key.
     * @param value
     *            Authentication key.
     */
    void setAuthenticationKey(byte[] value);

    /**
     * Sets the broadcast block cipher key.
     * @param value
     *            Broadcast block cipher key.
     */
    void setBroadcastBlockCipherKey(byte[] value);

    /**
     * Returns the broadcast block cipher key.
     * @return Broadcast block cipher key.
     */
    byte[] getBroadcastBlockCipherKey();

    /**
     * Returns the invocation counter.
     * @return Invocation counter.
     */
    long getInvocationCounter();

    /**
     * Sets the invocation counter.
     * @param value
     *            Invocation counter.
     */
    void setInvocationCounter(long value);

    /**
     * Returns the transaction ID.
     * @return Invocation counter.
     */
    byte[] getTransactionId();

    /**
     * Sets the transaction ID.
     * @param value
     *            Invocation counter.
     */
    void setTransactionId(byte[] value);

    /**
     * Returns the ephemeral key pair.
     * @return Ephemeral key pair.
     */
    KeyPair getEphemeralKeyPair();

    /**
     * Sets the ephemeral key pair.
     * @param value
     *            Ephemeral key pair.
     */
    void setEphemeralKeyPair(KeyPair value);

    /**
     * Returns the key agreement key pair.
     * @return Client's key agreement key pair.
     */
    KeyPair getKeyAgreementKeyPair();

    /**
     * Sets the key agreement key pair.
     * @param value
     *            Client's key agreement key pair.
     */
    void setKeyAgreementKeyPair(KeyPair value);

    /**
     * Returns the certificates.
     * @return Available certificates.
     */
    GXx509CertificateCollection getCertificates();

    /**
     * Returns the signing key pair.
     * @return Signing key pair.
     */
    KeyPair getSigningKeyPair();

    /**
     * Sets the signing key pair.
     * @param value
     *            Signing key pair.
     */
    void setSigningKeyPair(KeyPair value);

    /**
     * Returns the tls key pair.
     * @return TLS signing key pair.
     */
    KeyPair getTlsKeyPair();

    /**
     * Sets the tls key pair.
     * @param value
     *            Signing key pair.
     */
    void setTlsKeyPair(KeyPair value);

    /**
     * Returns the dedicated key.
     * @return Dedicated key.
     */
    byte[] getDedicatedKey();

    /**
     * Sets the dedicated key.
     * @param value
     *            Dedicated key.
     */
    void setDedicatedKey(byte[] value);

    /**
     * Returns the signing.
     * @return Used signing.
     */
    Signing getSigning();

    /**
     * Sets the signing.
     * @param value
     *            Used signing.
     */
    void setSigning(Signing value);

}
