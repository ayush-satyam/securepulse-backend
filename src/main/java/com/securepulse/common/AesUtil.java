package com.securepulse.common;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AesUtil {

    private static final String SECRET_KEY = "SecurePulseKey12";

    private static final byte[] KEY_BYTES =
            SECRET_KEY.getBytes();

    public static String encrypt(String value) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(KEY_BYTES, "AES");

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(Cipher.ENCRYPT_MODE, key);

            byte[] encrypted =
                    cipher.doFinal(value.getBytes());

            return Base64.getEncoder()
                    .encodeToString(encrypted);

        } catch (Exception e) {
            throw new RuntimeException("Encryption failed");
        }
    }

    public static String decrypt(String encryptedValue) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(KEY_BYTES, "AES");

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(Cipher.DECRYPT_MODE, key);

            byte[] decoded =
                    Base64.getDecoder()
                            .decode(encryptedValue);

            return new String(cipher.doFinal(decoded));

        } catch (Exception e) {
            throw new RuntimeException("Decryption failed");
        }
    }
}