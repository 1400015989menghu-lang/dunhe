/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bouncycastle.jce.provider.BouncyCastleProvider
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.utils.encryption;

import com.cornucopia.framework.utils.encryption.Base64Utils;
import java.security.Key;
import java.security.Provider;
import java.security.Security;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AESUtils {
    private static final Logger log = LoggerFactory.getLogger(AESUtils.class);
    private static final String CHARSET_NAME = "UTF-8";
    private static final String AES_NAME = "AES";
    public static final String ALGORITHM = "AES/CBC/PKCS7Padding";
    private static final String IV_DATA = "9238513401340235";

    public static String encrypt(String content, String key) {
        byte[] result = null;
        try {
            byte[] ivData = IV_DATA.getBytes(CHARSET_NAME);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(CHARSET_NAME), AES_NAME);
            IvParameterSpec paramSpec = new IvParameterSpec(ivData);
            cipher.init(1, (Key)keySpec, paramSpec);
            result = cipher.doFinal(content.getBytes(CHARSET_NAME));
            result = AESUtils.byteMerger(ivData, result);
        }
        catch (Exception ex) {
            log.error("program error", (Throwable)ex);
        }
        return Base64Utils.encode(result);
    }

    public static String decrypt(String content, String key) {
        try {
            byte[] data = Base64Utils.decode(content);
            byte[] ivDate = AESUtils.subBytes(data, 0, 16);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(CHARSET_NAME), AES_NAME);
            IvParameterSpec paramSpec = new IvParameterSpec(ivDate);
            cipher.init(2, (Key)keySpec, paramSpec);
            byte[] result = AESUtils.subBytes(data, 16, data.length - 16);
            return new String(cipher.doFinal(result), CHARSET_NAME);
        }
        catch (Exception ex) {
            log.error("program error", (Throwable)ex);
            return null;
        }
    }

    public static String decryptWeChat(String content, String key, String iv) {
        try {
            byte[] data = Base64Utils.decode(content);
            byte[] ivDate = Base64Utils.decode(iv);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(CHARSET_NAME), AES_NAME);
            IvParameterSpec paramSpec = new IvParameterSpec(ivDate);
            cipher.init(2, (Key)keySpec, paramSpec);
            byte[] result = AESUtils.subBytes(data, 16, data.length - 16);
            return new String(cipher.doFinal(result), CHARSET_NAME);
        }
        catch (Exception ex) {
            log.error("program error", (Throwable)ex);
            return null;
        }
    }

    public static byte[] byteMerger(byte[] bt1, byte[] bt2) {
        byte[] bt3 = new byte[bt1.length + bt2.length];
        System.arraycopy(bt1, 0, bt3, 0, bt1.length);
        System.arraycopy(bt2, 0, bt3, bt1.length, bt2.length);
        return bt3;
    }

    public static byte[] subBytes(byte[] src, int begin, int count) {
        byte[] bs = new byte[count];
        System.arraycopy(src, begin, bs, 0, count);
        return bs;
    }

    public static void main(String[] args) throws Exception {
        byte[] sb = IV_DATA.getBytes(CHARSET_NAME);
        System.out.println(sb.length);
        String message = AESUtils.encrypt("hello", "12345678123456781234567812345678");
        System.out.println(message);
        System.out.println(AESUtils.decrypt(message, "12345678123456781234567812345678"));
        String data = AESUtils.decrypt("mtdZQIvdFHj907pFzwmXSceuoK2r2iEIgQ/0vycuKnwT4KWMxR9Lx6WKAJ1Mcg5L79VdYkNsQ588r7N89tJG/SyXNvO+CYKINGWc7b2jSUH0NPs2JbvO+6uti8IB3qJN3q19XMFQd6+Co8QN9e5Z//FpU2/H9wG6KZPj97OGa0hjJarGsnRZWylu50Ugt6oCFlaEWP/wH0xzAestUxzjJ5r3Dv4AqLsC0PnCzkHOjco=", "AWhkhJ+7lHn4p0kPXxQPxi4MnUMNI2bF");
        System.out.println(data);
        String encryptData = AESUtils.encrypt("{\"errcode\":0,\"errmsg\":\"ok\"}", "AWhkhJ+7lHn4p0kPXxQPxi4MnUMNI2bF");
        System.out.println(encryptData);
        data = AESUtils.decrypt(encryptData, "AWhkhJ+7lHn4p0kPXxQPxi4MnUMNI2bF");
        System.out.println(data);
    }

    static {
        Security.addProvider((Provider)new BouncyCastleProvider());
    }
}

