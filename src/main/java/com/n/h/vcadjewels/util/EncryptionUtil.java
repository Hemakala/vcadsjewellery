package com.n.h.vcadjewels.util;

import java.util.Base64;

public class EncryptionUtil {

	private static final String module = "[vcadjewels] [EncryptionUtil] ";

	public static String decrypteString(String encryptedString) {
		System.out.println(module + "[decrypteString] has invoked");
		Base64.Decoder decoder = Base64.getDecoder();
		byte[] decodedBytes = decoder.decode(encryptedString);
		String decypteedString = new String(decodedBytes);
		return decypteedString;
	}

}
