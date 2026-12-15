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

import gurux.dlms.compression.IGXCompressionNotifier;

/**
 * Shared client and server callback registration. Configure handlers before
 * processing messages. An individual handler overrides only its own event.
 * Passing {@code null} to an individual setter restores the corresponding
 * method of the current {@link IGXCryptoNotifier}, if one is registered.
 * <p>For example, count outgoing and incoming PDUs while leaving key lookup
 * and message protection unchanged:</p>
 * <pre>{@code
 * GXDLMSClient client = new GXDLMSClient(true);
 * java.util.concurrent.atomic.AtomicInteger count = new java.util.concurrent.atomic.AtomicInteger();
 * client.setOnPdu((sender, data) -> count.incrementAndGet());
 * }</pre>
 * <p>The PDU callback can receive plaintext. Avoid recording sensitive data.</p>
 */
public abstract class GXDLMSNotifierBase {
    /**
     * Initializes callback support for a client or server.
     */
    public GXDLMSNotifierBase() {
    }

    /**
     * Returns the settings.
     * @return settings for this client or server.
     */
    protected abstract GXDLMSSettings getSettings();

    /**
     * Returns the crypto notifier.
     * @return combined crypto handler, or null.
     */
    public IGXCryptoNotifier getCryptoNotifier() {
        return getSettings().getCryptoNotifier();
    }

    /**
     * Sets the crypto notifier.
     * @param value combined crypto handler, or null to unregister it.
     */
    public void setCryptoNotifier(final IGXCryptoNotifier value) {
        getSettings().setCryptoNotifier(value);
    }

    /**
     * Returns the compression notifier.
     * @return compression handler, or null.
     */
    public IGXCompressionNotifier getCompressionNotifier() {
        return getSettings().getCompressionNotifier();
    }

    /**
     * Sets the compression notifier.
     * @param value compression handler, or null to unregister it.
     */
    public void setCompressionNotifier(final IGXCompressionNotifier value) {
        getSettings().setCompressionNotifier(value);
    }

    /**
     * Returns the custom object notifier.
     * @return custom object creation handler, or null.
     */
    public IGXCustomObjectNotifier getCustomObjectNotifier() {
        return getSettings().getCustomObjectNotifier();
    }

    /**
     * Sets the custom object notifier.
     * @param value custom object creation handler, or null to unregister it.
     */
    public void setCustomObjectNotifier(final IGXCustomObjectNotifier value) {
        getSettings().setCustomObjectNotifier(value);
    }

    /**
     * Returns the callback for unciphered PDUs.
     * @return unciphered PDU handler, falling back to the combined crypto notifier, or null.
     */
    public IGXPduNotifier getOnPdu() {
        return getSettings().getOnPdu();
    }

    /**
     * Sets the callback for unciphered PDUs.
     * @param value unciphered PDU handler, or null to restore the combined crypto notifier.
     */
    public void setOnPdu(final IGXPduNotifier value) {
        getSettings().setOnPdu(value);
    }

    /**
     * Returns the callback for key requests.
     * @return key request handler, falling back to the combined crypto notifier, or null.
     */
    public IGXKeyNotifier getOnKey() {
        return getSettings().getOnKey();
    }

    /**
     * Sets the callback for key requests.
     * @param value key request handler, or null to restore the combined crypto notifier.
     */
    public void setOnKey(final IGXKeyNotifier value) {
        getSettings().setOnKey(value);
    }

    /**
     * Returns the external cryptography callback.
     * @return external cryptography handler, falling back to the combined crypto notifier, or null.
     */
    public IGXCryptoHandler getOnCrypto() {
        return getSettings().getOnCrypto();
    }

    /**
     * Sets the external cryptography callback.
     * @param value external cryptography handler, or null to restore the combined crypto notifier.
     */
    public void setOnCrypto(final IGXCryptoHandler value) {
        getSettings().setOnCrypto(value);
    }
}
