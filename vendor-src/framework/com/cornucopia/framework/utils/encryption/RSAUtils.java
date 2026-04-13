/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bouncycastle.util.encoders.Base64
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.utils.encryption;

import com.cornucopia.framework.utils.encryption.Base64Utils;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import org.bouncycastle.util.encoders.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RSAUtils {
    private static final Logger logger = LoggerFactory.getLogger(RSAUtils.class);
    public static final String SIGNATURE_ALGORITHM_256 = "SHA256withRSA";
    public static final String SIGNATURE_ALGORITHM_512 = "SHA512withRSA";
    public static final String KEY_ALGORITHM = "RSA";
    public static final String SIGNATURE_ALGORITHM = "MD5withRSA";
    private static final int MAX_ENCRYPT_BLOCK = 117;
    private static final int MAX_DECRYPT_BLOCK = 128;

    public static PrivateKey generatePrivateKey(String key) {
        PrivateKey privateKey = null;
        try {
            PKCS8EncodedKeySpec priPKCS8 = new PKCS8EncodedKeySpec(Base64.decode((byte[])key.getBytes()));
            KeyFactory keyf = KeyFactory.getInstance(KEY_ALGORITHM);
            privateKey = keyf.generatePrivate(priPKCS8);
        }
        catch (Exception e) {
            logger.error("\u5b9e\u4f8b\u5316\uff08\u63a5\u5165\u65b9\uff09\u79c1\u94a5\u53d1\u751f\u5f02\u5e38\uff1a{}", (Throwable)e);
        }
        return privateKey;
    }

    public static PublicKey generatePublicKey(String key) {
        PublicKey publicKey = null;
        try {
            X509EncodedKeySpec PubKeySpec = new X509EncodedKeySpec(Base64.decode((byte[])key.getBytes()));
            KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
            publicKey = keyFactory.generatePublic(PubKeySpec);
        }
        catch (NoSuchAlgorithmException e) {
            logger.error("\u5b9e\u4f8b\u5316\u5bf9\u63a5\u5e73\u53f0\uff08\u4e09\u65b9\uff09\u516c\u94a5\u5f02\u5e38\uff1a{}", (Throwable)e);
        }
        catch (InvalidKeySpecException e) {
            logger.error("\u5b9e\u4f8b\u5316\u5bf9\u63a5\u5e73\u53f0\uff08\u4e09\u65b9\uff09\u516c\u94a5\u5f02\u5e38\uff1a{}", (Throwable)e);
        }
        return publicKey;
    }

    public static String signToBase64(byte[] data, String privateKey, String algorithm) {
        byte[] signed = null;
        Signature signature = null;
        try {
            signature = Signature.getInstance(algorithm);
            signature.initSign(RSAUtils.generatePrivateKey(privateKey));
            signature.update(data);
            signed = signature.sign();
        }
        catch (Exception e) {
            logger.error("SHA512withRSA\u7b7e\u540d\u5f02\u5e38\uff1a{}", (Throwable)e);
        }
        return Base64.toBase64String(signed);
    }

    public static boolean verifySign(byte[] data, byte[] sign, String publicKey, String algorithm) {
        if (data == null || sign == null) {
            return false;
        }
        try {
            Signature signetcheck = Signature.getInstance(algorithm);
            signetcheck.initVerify(RSAUtils.generatePublicKey(publicKey));
            signetcheck.update(data);
            return signetcheck.verify(sign);
        }
        catch (Exception e) {
            logger.error("SHA256withRSA\u9a8c\u7b7e\u5f02\u5e38\uff1a{}", (Throwable)e);
            return false;
        }
    }

    public static String sign256ToBase64(byte[] data, String privateKey) {
        return RSAUtils.signToBase64(data, privateKey, SIGNATURE_ALGORITHM_256);
    }

    public static String sign512ToBase64(byte[] data, String privateKey) {
        return RSAUtils.signToBase64(data, privateKey, SIGNATURE_ALGORITHM_512);
    }

    public static boolean verifySign256(byte[] data, String sign, String publicKey) {
        return RSAUtils.verifySign(data, sign.getBytes(), publicKey, SIGNATURE_ALGORITHM_256);
    }

    public static boolean verifySign512(byte[] data, String sign, String publicKey) {
        return RSAUtils.verifySign(data, sign.getBytes(), publicKey, SIGNATURE_ALGORITHM_512);
    }

    public static String sign(byte[] data, String privateKey) throws Exception {
        byte[] keyBytes = Base64Utils.decode(privateKey);
        PKCS8EncodedKeySpec pkcs8KeySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PrivateKey privateK = keyFactory.generatePrivate(pkcs8KeySpec);
        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        signature.initSign(privateK);
        signature.update(data);
        return Base64Utils.encode(signature.sign());
    }

    public static boolean verify(byte[] data, String publicKey, String sign) throws Exception {
        byte[] keyBytes = Base64Utils.decode(publicKey);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PublicKey publicK = keyFactory.generatePublic(keySpec);
        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        signature.initVerify(publicK);
        signature.update(data);
        return signature.verify(Base64Utils.decode(sign));
    }

    public static byte[] decryptByPrivateKey(byte[] encryptedData, String privateKey) throws Exception {
        byte[] keyBytes = Base64Utils.decode(privateKey);
        PKCS8EncodedKeySpec pkcs8KeySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PrivateKey privateK = keyFactory.generatePrivate(pkcs8KeySpec);
        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(2, privateK);
        int inputLen = encryptedData.length;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int offSet = 0;
        int i = 0;
        while (inputLen - offSet > 0) {
            byte[] cache = inputLen - offSet > 128 ? cipher.doFinal(encryptedData, offSet, 128) : cipher.doFinal(encryptedData, offSet, inputLen - offSet);
            out.write(cache, 0, cache.length);
            offSet = ++i * 128;
        }
        byte[] decryptedData = out.toByteArray();
        out.close();
        return decryptedData;
    }

    public static byte[] decryptByPublicKey(byte[] encryptedData, String publicKey) throws Exception {
        byte[] keyBytes = Base64Utils.decode(publicKey);
        X509EncodedKeySpec x509KeySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PublicKey publicK = keyFactory.generatePublic(x509KeySpec);
        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(2, publicK);
        int inputLen = encryptedData.length;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int offSet = 0;
        int i = 0;
        while (inputLen - offSet > 0) {
            byte[] cache = inputLen - offSet > 128 ? cipher.doFinal(encryptedData, offSet, 128) : cipher.doFinal(encryptedData, offSet, inputLen - offSet);
            out.write(cache, 0, cache.length);
            offSet = ++i * 128;
        }
        byte[] decryptedData = out.toByteArray();
        out.close();
        return decryptedData;
    }

    public static byte[] encryptByPublicKey(byte[] data, String publicKey) throws Exception {
        byte[] keyBytes = Base64Utils.decode(publicKey);
        X509EncodedKeySpec x509KeySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PublicKey publicK = keyFactory.generatePublic(x509KeySpec);
        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(1, publicK);
        int inputLen = data.length;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int offSet = 0;
        int i = 0;
        while (inputLen - offSet > 0) {
            byte[] cache = inputLen - offSet > 117 ? cipher.doFinal(data, offSet, 117) : cipher.doFinal(data, offSet, inputLen - offSet);
            out.write(cache, 0, cache.length);
            offSet = ++i * 117;
        }
        byte[] encryptedData = out.toByteArray();
        out.close();
        return encryptedData;
    }

    public static byte[] encryptByPrivateKey(byte[] data, String privateKey) throws Exception {
        byte[] keyBytes = Base64Utils.decode(privateKey);
        PKCS8EncodedKeySpec pkcs8KeySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PrivateKey privateK = keyFactory.generatePrivate(pkcs8KeySpec);
        Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
        cipher.init(1, privateK);
        int inputLen = data.length;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int offSet = 0;
        int i = 0;
        while (inputLen - offSet > 0) {
            byte[] cache = inputLen - offSet > 117 ? cipher.doFinal(data, offSet, 117) : cipher.doFinal(data, offSet, inputLen - offSet);
            out.write(cache, 0, cache.length);
            offSet = ++i * 117;
        }
        byte[] encryptedData = out.toByteArray();
        out.close();
        return encryptedData;
    }
}

