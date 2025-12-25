package service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordService {
    public static final String SALT = "zdf3kl4";

    public String hashPassword(String password) {
        String saltedPassword = SALT + password;
        return String.valueOf(saltedPassword.hashCode());
    }

    public boolean verifyPassword(String inputPassword, String storedHash) {
        String hashedInput = hashPassword(inputPassword);
        return storedHash.equals(hashedInput);
    }
}