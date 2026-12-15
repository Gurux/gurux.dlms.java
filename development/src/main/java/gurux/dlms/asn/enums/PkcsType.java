//
// --------------------------------------------------------------------------
//  Gurux Ltd
package gurux.dlms.asn.enums;
/** 
	 Public-Key Cryptography Standards (PKCS) type.
*/
public enum PkcsType
{
	/** 
	 Unknown certificate type.
	*/
	NONE,
	/** 
	 PKCS 8 is used with private key.
	*/
	PKCS_8,
	/** 
	 PKCS 10 is used with Certificate Signing Request.
	*/
	PKCS_10,
	/** 
	 x509Certificate is used with public key.
	*/
	x509_CERTIFICATE;

	/**
	 * Returns the numeric code.
	 * @return Encoded value.
	 */
	public int getValue()
	{
		return this.ordinal();
	}

	/**
	 * Looks up the pkcs type constant by its encoded value.
	 * @param value Encoded value to look up.
	 * @return Matching pkcs type constant.
	 */
	public static PkcsType forValue(int value)
	{
		return values()[value];
	}
}
