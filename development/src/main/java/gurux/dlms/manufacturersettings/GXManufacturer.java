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

package gurux.dlms.manufacturersettings;

import java.util.ArrayList;
import java.util.List;

import gurux.dlms.enums.Authentication;
import gurux.dlms.enums.InterfaceType;
import gurux.dlms.enums.Security;

/**
 * Stores manufacturer-specific communication settings and OBIS definitions
 */
public class GXManufacturer {
    private InactivityMode inactivityMode = InactivityMode.KEEPALIVE;
    private boolean useIEC47;
    private boolean forceInactivity;
    private boolean useLogicalNameReferencing;
    private String identification;
    private GXObisCodeCollection obisCodes;
    private String name;
    private java.util.ArrayList<GXAuthentication> settings;
    private java.util.ArrayList<GXServerAddress> serverSettings;
    private int keepAliveInterval;
    private StartProtocolType startProtocol = StartProtocolType.IEC;

    private String webAddress;
    private String info;
    private Security security = Security.NONE;
    private byte[] systemTitle;
    private byte[] serverSystemTitle;
    private byte[] blockCipherKey;
    private byte[] authenticationKey;
    private List<InterfaceType> supporterdInterfaces;

    /**
     * Constructor.
     */
    public GXManufacturer() {
        setInactivityMode(InactivityMode.KEEPALIVE);
        setStartProtocol(StartProtocolType.IEC);
        obisCodes = new GXObisCodeCollection();
        setSettings(new java.util.ArrayList<GXAuthentication>());
        serverSettings = new java.util.ArrayList<GXServerAddress>();
        setKeepAliveInterval(40000);
        supporterdInterfaces = new ArrayList<InterfaceType>();
    }

    /**
     * Manufacturer Identification. Device returns manufacturer ID when
     * connection to the meter is made.
     * 
     * @return Manufacturer Identification.
     */
    public final String getIdentification() {
        return identification;
    }

    /**
     * Sets the identification.
     * @param value
     *            Manufacturer Identification.
     */
    public final void setIdentification(final String value) {
        identification = value;
    }

    /**
     * Returns the name.
     * @return Real name of the manufacturer.
     */
    public final String getName() {
        return name;
    }

    /**
     * Sets the name.
     * @param value
     *            Real name of the manufacturer.
     */
    public final void setName(final String value) {
        name = value;
    }

    /**
     * Returns whether to use logical name referencing.
     * @return Is Logical name referencing used.
     */
    public final boolean getUseLogicalNameReferencing() {
        return useLogicalNameReferencing;
    }

    /**
     * Sets whether to use logical name referencing.
     * @param value
     *            Is Logical name referencing used.
     */
    public final void setUseLogicalNameReferencing(final boolean value) {
        useLogicalNameReferencing = value;
    }

    /**
     * Returns the inactivity mode.
     * @return Is Keep alive message used.
     */
    public final InactivityMode getInactivityMode() {
        return inactivityMode;
    }

    /**
     * Sets the inactivity mode.
     * @param value
     *            Is Keep alive message used.
     */
    public final void setInactivityMode(final InactivityMode value) {
        inactivityMode = value;
    }

    /**
     * Returns the force inactivity.
     * @return Is Keep alive message forced for network connection as well.
     */
    public final boolean getForceInactivity() {
        return forceInactivity;
    }

    /**
     * Sets the force inactivity.
     * @param value
     *            Is Keep alive message forced for network connection as well.
     */
    public final void setForceInactivity(final boolean value) {
        forceInactivity = value;
    }

    /**
     * Returns the OBIS codes.
     * @return Collection of custom OBIS codes.
     */
    public final GXObisCodeCollection getObisCodes() {
        return obisCodes;
    }

    /**
     * Returns whether to use IEC 47.
     * @return Is IEC 62056-47 supported.
     */
    public final boolean getUseIEC47() {
        return useIEC47;
    }

    /**
     * Specifies whether to use IEC 47.
     * @param value
     *            Is IEC 62056-47 supported.
     */
    public final void setUseIEC47(final boolean value) {
        useIEC47 = value;
    }

    /**
     * Returns the start protocol.
     * @return Start protocol.
     */
    public final StartProtocolType getStartProtocol() {
        return startProtocol;
    }

    /**
     * Sets the start protocol.
     * @param value
     *            Start protocol.
     */
    public final void setStartProtocol(final StartProtocolType value) {
        startProtocol = value;
    }

    /**
     * Returns the keep alive interval.
     * @return Keep Alive interval.
     */
    public final int getKeepAliveInterval() {
        return keepAliveInterval;
    }

    /**
     * Sets the keep alive interval.
     * @param value
     *            Keep Alive interval.
     */
    public final void setKeepAliveInterval(final int value) {
        keepAliveInterval = value;
    }

    /**
     * Returns the settings.
     * @return Initialize settings.
     */
    public final java.util.ArrayList<GXAuthentication> getSettings() {
        return settings;
    }

    /**
     * Sets the settings.
     * @param value
     *            Initialize settings.
     */
    public final void setSettings(final java.util.ArrayList<GXAuthentication> value) {
        settings = value;
    }

    /**
     * Returns the server settings.
     * @return Server settings
     */
    public final java.util.ArrayList<GXServerAddress> getServerSettings() {
        return serverSettings;
    }

    /**
     * Returns the server.
     * @param type Type identifier.
     * @return Server.
     */
    public final GXServerAddress getServer(final HDLCAddressType type) {
        for (GXServerAddress it : this.getServerSettings()) {
            if (it.getHDLCAddress() == type) {
                return it;
            }
        }
        return null;
    }

    /**
     * Get authentication settings.
     * 
     * @param authentication
     *            Authentication type.
     * @return Authentication settings.
     */
    public final GXAuthentication getAuthentication(final Authentication authentication) {
        for (GXAuthentication it : getSettings()) {
            if (it.getType() == authentication) {
                return it;
            }
        }
        return null;
    }

    /**
     * Returns the web address.
     * @return Web address where is more information.
     */
    public String getWebAddress() {
        return webAddress;
    }

    /**
     * Sets the web address.
     * @param value
     *            Web address where is more information.
     */
    public void setWebAddress(final String value) {
        this.webAddress = value;
    }

    /**
     * Returns the info.
     * @return Additional info.
     */
    public String getInfo() {
        return info;
    }

    /**
     * Sets the info.
     * @param value
     *            Additional info.
     */
    public void setInfo(final String value) {
        info = value;
    }

    /**
     * Returns the security.
     * @return Used GMAC Security type.
     */
    public Security getSecurity() {
        return security;
    }

    /**
     * Sets the security.
     * @param value
     *            Used GMAC Security type.
     */
    public void setSecurity(final Security value) {
        security = value;
    }

    /**
     * Returns the system title.
     * @return System Title.
     */
    public byte[] getSystemTitle() {
        return systemTitle;
    }

    /**
     * Sets the system title.
     * @param value
     *            System Title.
     */
    public void setSystemTitle(final byte[] value) {
        systemTitle = value;
    }

    /**
     * Returns the server system title.
     * @return Server System Title.
     */
    public byte[] getServerSystemTitle() {
        return serverSystemTitle;
    }

    /**
     * Sets the server system title.
     * @param value
     *            Server System Title.
     */
    public void setServerSystemTitle(final byte[] value) {
        this.serverSystemTitle = value;
    }

    /**
     * Returns the block cipher key.
     * @return GMAC block cipher key.
     */
    public byte[] getBlockCipherKey() {
        return blockCipherKey;
    }

    /**
     * Sets the block cipher key.
     * @param value
     *            GMAC block cipher key.
     */
    public void setBlockCipherKey(final byte[] value) {
        this.blockCipherKey = value;
    }

    /**
     * Returns the authentication key.
     * @return GMAC authentication key.
     */
    public byte[] getAuthenticationKey() {
        return authenticationKey;
    }

    /**
     * Sets the authentication key.
     * @param value
     *            GMAC authentication key.
     */
    public void setAuthenticationKey(final byte[] value) {
        this.authenticationKey = value;
    }

    /**
     * Returns the supporterd interfaces.
     * @return Supported interface types.
     */
    public List<InterfaceType> getSupporterdInterfaces() {
        return supporterdInterfaces;
    }
}