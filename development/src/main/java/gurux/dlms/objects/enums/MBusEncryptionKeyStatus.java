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

package gurux.dlms.objects.enums;

/**
 * Online help:<br>
 * https://www.gurux.fi/Gurux.DLMS.Objects.GXDLMSMBusClient
 */
public enum MBusEncryptionKeyStatus {
    /**
     * No encryption key.
     */
    NO_ENCRYPTION_KEY,
    /** Encryption key set. */
    ENCRYPTION_KEY_SET,
    /** Encryption key transferred. */
    ENCRYPTION_KEY_TRANSFERRED,
    /**
     * Encryption key set and transferred.
     */
    ENCRYPTION_KEY_SET_AND_TRANSFERRED,
    /** Encryption key inuse. */
    ENCRYPTION_KEY_INUSE
}