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

package gurux.dlms.objects;

import gurux.dlms.enums.Authentication;

/**
 * Authentication mechanism name information.
 */
public class GXAuthenticationMechanismName {
    private int jointIsoCtt;
    private int country;
    private int countryName;
    private int identifiedOrganization;
    private int dlmsUA;
    private int authenticationMechanismName;
    private Authentication mechanismId;

    /**
     * Constructor.
     */
    public GXAuthenticationMechanismName() {
        mechanismId = Authentication.NONE;
        jointIsoCtt = 2;
        country = 16;
        countryName = 756;
        identifiedOrganization = 5;
        dlmsUA = 8;
        authenticationMechanismName = 2;
    }

    /**
     * Returns the joint ISO/ITU-T identifier.
     * @return Joint iso CTT.
     */
    public final int getJointIsoCtt() {
        return jointIsoCtt;
    }

    /**
     * Sets the joint ISO/ITU-T identifier.
     * @param value New joint iso CTT.
     */
    public final void setJointIsoCtt(final int value) {
        jointIsoCtt = value;
    }

    /**
     * Returns the country.
     * @return Country.
     */
    public final int getCountry() {
        return country;
    }

    /**
     * Sets the country.
     * @param value New country.
     */
    public final void setCountry(final int value) {
        country = value;
    }

    /**
     * Returns the country name.
     * @return Country name.
     */
    public final int getCountryName() {
        return countryName;
    }

    /**
     * Sets the country name.
     * @param value New country name.
     */
    public final void setCountryName(final int value) {
        countryName = value;
    }

    /**
     * Returns the identified organization.
     * @return Identified organization.
     */
    public final int getIdentifiedOrganization() {
        return identifiedOrganization;
    }

    /**
     * Sets the identified organization.
     * @param value New identified organization.
     */
    public final void setIdentifiedOrganization(final int value) {
        identifiedOrganization = value;
    }

    /**
     * Returns the DLMS UA.
     * @return DLMS UA.
     */
    public final int getDlmsUA() {
        return dlmsUA;
    }

    /**
     * Sets the DLMS UA.
     * @param value New DLMS UA.
     */
    public final void setDlmsUA(final int value) {
        dlmsUA = value;
    }

    /**
     * Returns the authentication mechanism name.
     * @return Authentication mechanism name.
     */
    public final int getAuthenticationMechanismName() {
        return authenticationMechanismName;
    }

    /**
     * Sets the authentication mechanism name.
     * @param value New authentication mechanism name.
     */
    public final void setAuthenticationMechanismName(final int value) {
        authenticationMechanismName = value;
    }

    /**
     * Returns the mechanism ID.
     * @return Mechanism ID.
     */
    public final Authentication getMechanismId() {
        return mechanismId;
    }

    /**
     * Sets the mechanism ID.
     * @param value New mechanism ID.
     */
    public final void setMechanismId(final Authentication value) {
        mechanismId = value;
    }

    @Override
    public final String toString() {
        return String.valueOf(jointIsoCtt) + " " + String.valueOf(country) + " "
                + String.valueOf(countryName) + " " + String.valueOf(identifiedOrganization) + " "
                + String.valueOf(dlmsUA) + " " + String.valueOf(authenticationMechanismName) + " "
                + String.valueOf(mechanismId);
    }
}