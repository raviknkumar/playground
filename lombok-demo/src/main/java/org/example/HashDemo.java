package org.example;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.UUID;

public class HashDemo {

	private static final String CHARS =
		"0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

	public static String base62(String hex) {

		BigInteger num = new BigInteger(hex, 16);

		if (num.equals(BigInteger.ZERO)) {
			return "0";
		}

		StringBuilder sb = new StringBuilder();

		BigInteger base = BigInteger.valueOf(62);

		while (num.compareTo(BigInteger.ZERO) > 0) {

			BigInteger[] divRem = num.divideAndRemainder(base);

			sb.append(CHARS.charAt(divRem[1].intValue()));

			num = divRem[0];
		}

		return sb.reverse().toString();
	}

	public static void shorten(String str, int len)
		throws NoSuchAlgorithmException {

		str += UUID.randomUUID().toString();
		MessageDigest md =
			MessageDigest.getInstance("MD5");

		byte[] hashBytes =
			md.digest(str.getBytes());

		String hexHash =
			bytesToHex(hashBytes);

		String shortCode =
			base62(hexHash);

		System.out.println(shortCode.substring(0, len));
	}

	private static String bytesToHex(byte[] bytes) {

		StringBuilder sb = new StringBuilder();

		for (byte b : bytes) {
			sb.append(String.format("%02x", b));
		}

		return sb.toString();
	}

	public static void secure() {
		SecureRandom random =
			new SecureRandom();

		byte[] bytes =
			new byte[32];

		random.nextBytes(bytes);
		System.out.println(Base64.getEncoder()
			.encodeToString(bytes));
		StringBuilder sb = new StringBuilder();
		for (byte b : bytes) {

			sb.append(
				String.format("%02x", b));

		}
		System.out.println(sb);
	}

	public static void main(String[] args)
		throws NoSuchAlgorithmException {
		secure();
	}
}