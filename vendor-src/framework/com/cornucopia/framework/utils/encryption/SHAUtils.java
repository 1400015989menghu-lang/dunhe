/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bouncycastle.util.encoders.Base64
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.utils.encryption;

import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.encoders.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SHAUtils {
    private static final Logger logger = LoggerFactory.getLogger(SHAUtils.class);
    private static final String ENCODING = "UTF-8";
    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";
    public static final String KEY_ALGORITHM = "RSA";
    public static final String PUBLIC_KEY = "publicKey";
    public static final String PRIVATE_KEY = "privateKey";
    public static final int KEY_SIZE = 2048;

    public static byte[] sign256(String data, PrivateKey privateKey) {
        try {
            Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
            signature.initSign(privateKey);
            signature.update(data.getBytes(ENCODING));
            return signature.sign();
        }
        catch (Exception e) {
            logger.error("\u8ba1\u7b97SHA256withRSA\u7b7e\u540d\u503c\u5931\u8d25\uff1a{}", (Throwable)e);
            return null;
        }
    }

    public static boolean verify256(String data, byte[] sign, PublicKey publicKey) {
        if (data == null || sign == null || publicKey == null) {
            return false;
        }
        try {
            Signature signCheck = Signature.getInstance(SIGNATURE_ALGORITHM);
            signCheck.initVerify(publicKey);
            signCheck.update(data.getBytes(ENCODING));
            return signCheck.verify(sign);
        }
        catch (Exception e) {
            logger.error("SHA256WithRSA \u9a8c\u8bc1\u7b7e\u540d\u5931\u8d25\uff1a{}", (Throwable)e);
            return false;
        }
    }

    public static Map<String, byte[]> generateKeyBytes() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(KEY_ALGORITHM);
            keyPairGenerator.initialize(2048);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();
            RSAPublicKey publicKey = (RSAPublicKey)keyPair.getPublic();
            RSAPrivateKey privateKey = (RSAPrivateKey)keyPair.getPrivate();
            HashMap<String, byte[]> keyMap = new HashMap<String, byte[]>(2);
            keyMap.put(PUBLIC_KEY, publicKey.getEncoded());
            keyMap.put(PRIVATE_KEY, privateKey.getEncoded());
            return keyMap;
        }
        catch (NoSuchAlgorithmException e) {
            logger.error("\u968f\u673a\u751f\u6210\u516c\u79c1\u5bc6\u94a5\u5bf9\u5931\u8d25\uff0c{}", (Throwable)e);
            return null;
        }
    }

    public static PublicKey restorePublicKey(byte[] keyBytes) {
        try {
            X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(keyBytes);
            KeyFactory factory = KeyFactory.getInstance(KEY_ALGORITHM);
            PublicKey publicKey = factory.generatePublic(x509EncodedKeySpec);
            return publicKey;
        }
        catch (Exception e) {
            logger.error("\u4ece\u5b57\u7b26\u4e32\u5bc6\u94a5\u8fd8\u539f\u516c\u94a5\u503c\u5931\u8d25\uff0c{}", (Throwable)e);
            return null;
        }
    }

    public static PrivateKey restorePrivateKey(byte[] keyBytes) {
        try {
            PKCS8EncodedKeySpec pkcs8EncodedKeySpec = new PKCS8EncodedKeySpec(keyBytes);
            KeyFactory factory = KeyFactory.getInstance(KEY_ALGORITHM);
            PrivateKey privateKey = factory.generatePrivate(pkcs8EncodedKeySpec);
            return privateKey;
        }
        catch (Exception e) {
            logger.error("\u4ece\u5b57\u7b26\u4e32\u5bc6\u94a5\u8fd8\u539f\u79c1\u94a5\u503c\u5931\u8d25\uff0c{}", (Throwable)e);
            return null;
        }
    }

    public static void main(String[] args) throws Exception {
        Map<String, byte[]> keyMap = SHAUtils.generateKeyBytes();
        PublicKey publicKey = SHAUtils.restorePublicKey(keyMap.get(PUBLIC_KEY));
        logger.info("\u516c\u94a5=" + Base64.encode((byte[])publicKey.getEncoded()));
        PrivateKey privateKey = SHAUtils.restorePrivateKey(keyMap.get(PRIVATE_KEY));
        logger.info("\u79c1\u94a5=" + Base64.encode((byte[])privateKey.getEncoded()));
        String src = "acq_charge=50&bank_type=ICBC&charset=UTF-8&fee_type=CNY&mch_id=105456456456132&merchant_acc=621545678945642&nonce_str=12312456457897945465412313&other_charge=50&pay_result=0&result_code=0&settlement_amount=900&sign_type=RSA_1_256&sp_charge=50&status=0&time_end=20091227091010&total_fee=1000&transaction_id=2018071720551313212313132&version=2.0&wallet_id=7535845125";
        byte[] sign256 = SHAUtils.sign256(src, privateKey);
        logger.info(Base64.encode((byte[])sign256).toString());
        String sign = Base64.encode((byte[])sign256).toString();
        logger.info("sign=" + sign);
        boolean result = SHAUtils.verify256(src, sign256, publicKey);
        logger.info(result + "");
        String key = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA00sjBhXThh+vCb62JE+iO+QfAgv8cDmgQ3iB2Ham5iquEXUDWMKIg2U+bV9RVt0h6S3a2GsUitafAbVYgvihZ3biw9LIYSzqYGUkMxWpqnRcIDrcpIPJufXZICWUCCqzB7eC+YoavVE+MFZsdaE7bUjHPo9mr9SNukpwfBNP5zh9WO1hkm76kiLNl79/JFpcmU8XMBBWMGiIPred3fY9T570fEYVx7BMR2bn4LHKQypoMaklOxP5tTBpFpKJVcPSOhL4WVORO7PX5abXWFsjWbGOO7ojeay+gsv1azeKSRnU1wEkHiSUvfLqppHzctgji95cxv6jkLolbNuuujDUCwIDAQAB";
        publicKey = SHAUtils.restorePublicKey(Base64.decode((byte[])key.getBytes(ENCODING)));
        logger.info("publicKey {}", (Object)publicKey);
        src = "{\"order_id\":\"test_wx_nontax_order_id\",\"status\":3,\"pay_channel\":\"wx_nontax\",\"pay_finish_time\":1551082658,\"nonce_str\":\"419020a8956cfafeab8a72c30f18ebd0\"}";
        String signData = "WhEjqZkqzhMSCkcH6WS80jlRAS6WOuP2CcmmNYCgncPTYbCY1+vzQeF0R9SU5XDCZCyrhRCNKR1ZCib64KoHAtr+4U5BJwdIhSy48gj9NjfxF4S2gBg1HlVVpsOaFugmXh8jzD6+VAcAlR/BuyKt/aB6ZsPUI1Fb5g5eR4K1JnTpo5JIQ7GTLsSnaed3RPNT4Oh9C4CvxIRlJHYqemsE0aaTAVDfJK9cjEhFN9y/0eCBdf3E4P9xcX5aEwPwAT+Lixn6KExnt6eLvz5LDaJ5Uo8+or4NQqdEbGVKt7b0Qha7vwtuIpW4afwwbr3bnaWceLuLn3AV1t3O03lP9I6hZw==";
        result = SHAUtils.verify256(src, Base64.decode((String)signData), publicKey);
        logger.info("verity result {}", (Object)result);
    }
}

