package com.fashionstore.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class PasswordUtil {

	// Private Constructor
	private PasswordUtil() {

	}

	// Encrypt Password using SHA-256
	public static String encryptPassword(String password) {

		try {

			MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");

			byte[] hash = messageDigest.digest(password.getBytes(StandardCharsets.UTF_8));

			StringBuilder encryptedPassword = new StringBuilder();

			for (byte b : hash) {

				String hex = Integer.toHexString(0xff & b);

				if (hex.length() == 1) {

					encryptedPassword.append('0');

				}

				encryptedPassword.append(hex);

			}

			return encryptedPassword.toString();

		} catch (NoSuchAlgorithmException e) {

			throw new RuntimeException("Error while encrypting password.", e);

		}

	}

	// Verify Password
	public static boolean verifyPassword(String plainPassword, String encryptedPassword) {

		return encryptPassword(plainPassword).equals(encryptedPassword);

	}

}