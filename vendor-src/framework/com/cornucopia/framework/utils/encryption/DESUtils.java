/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.utils.encryption;

import java.nio.charset.Charset;
import java.security.Key;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DESUtils {
    private static final Logger log = LoggerFactory.getLogger(DESUtils.class);

    public static String encrypt(String data, Charset charset, String key) {
        byte[] src = data.getBytes(charset);
        byte[] buf = DESUtils.encrypt(src, key);
        return DESUtils.parseByte2HexStr(buf);
    }

    public static String decrypt(String data, Charset charset, String key) throws Exception {
        byte[] src = DESUtils.parseHexStr2Byte(data);
        byte[] buf = DESUtils.decrypt(src, key);
        return new String(buf, charset);
    }

    public static byte[] encrypt(byte[] datasource, String key) {
        return DESUtils.encrypt(datasource, key.getBytes());
    }

    public static byte[] encrypt(byte[] datasource, byte[] bytes) {
        try {
            SecureRandom random = new SecureRandom();
            DESKeySpec desKey = new DESKeySpec(bytes);
            SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
            SecretKey securekey = keyFactory.generateSecret(desKey);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, (Key)securekey, random);
            return cipher.doFinal(datasource);
        }
        catch (Throwable e) {
            log.error("program error", e);
            return null;
        }
    }

    public static byte[] decrypt(byte[] src, String key) throws Exception {
        SecureRandom random = new SecureRandom();
        DESKeySpec desKey = new DESKeySpec(key.getBytes());
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        SecretKey securekey = keyFactory.generateSecret(desKey);
        Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
        cipher.init(2, (Key)securekey, random);
        return cipher.doFinal(src);
    }

    public static byte[] decrypt(byte[] src, byte[] key) throws Exception {
        SecureRandom random = new SecureRandom();
        DESKeySpec desKey = new DESKeySpec(key);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        SecretKey securekey = keyFactory.generateSecret(desKey);
        Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
        cipher.init(2, (Key)securekey, random);
        return cipher.doFinal(src);
    }

    public static String parseByte2HexStr(byte[] buf) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < buf.length; ++i) {
            String hex = Integer.toHexString(buf[i] & 0xFF);
            if (hex.length() == 1) {
                hex = '0' + hex;
            }
            sb.append(hex.toUpperCase());
        }
        return sb.toString();
    }

    public static byte[] parseHexStr2Byte(String hexStr) {
        if (hexStr.length() < 1) {
            return null;
        }
        byte[] result = new byte[hexStr.length() / 2];
        for (int i = 0; i < hexStr.length() / 2; ++i) {
            int high = Integer.parseInt(hexStr.substring(i * 2, i * 2 + 1), 16);
            int low = Integer.parseInt(hexStr.substring(i * 2 + 1, i * 2 + 2), 16);
            result[i] = (byte)(high * 16 + low);
        }
        return result;
    }
}

