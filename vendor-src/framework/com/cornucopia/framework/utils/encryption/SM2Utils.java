/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.JavaVersion
 *  org.apache.commons.lang3.SystemUtils
 *  org.bouncycastle.crypto.AsymmetricCipherKeyPair
 *  org.bouncycastle.crypto.CipherParameters
 *  org.bouncycastle.crypto.CryptoException
 *  org.bouncycastle.crypto.InvalidCipherTextException
 *  org.bouncycastle.crypto.KeyGenerationParameters
 *  org.bouncycastle.crypto.engines.SM2Engine
 *  org.bouncycastle.crypto.generators.ECKeyPairGenerator
 *  org.bouncycastle.crypto.params.ECDomainParameters
 *  org.bouncycastle.crypto.params.ECKeyGenerationParameters
 *  org.bouncycastle.crypto.params.ECPrivateKeyParameters
 *  org.bouncycastle.crypto.params.ECPublicKeyParameters
 *  org.bouncycastle.crypto.params.ParametersWithRandom
 *  org.bouncycastle.crypto.signers.SM2Signer
 *  org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPrivateKey
 *  org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey
 *  org.bouncycastle.jce.provider.BouncyCastleProvider
 *  org.bouncycastle.jce.spec.ECParameterSpec
 *  org.bouncycastle.math.ec.ECCurve
 *  org.bouncycastle.math.ec.ECPoint
 *  org.bouncycastle.math.ec.custom.gm.SM2P256V1Curve
 */
package com.cornucopia.framework.utils.encryption;

import com.cornucopia.framework.utils.encryption.Base64Utils;
import com.cornucopia.framework.utils.encryption.JCEUtils;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.apache.commons.lang3.JavaVersion;
import org.apache.commons.lang3.SystemUtils;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.engines.SM2Engine;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.SM2Signer;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECParameterSpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.ec.custom.gm.SM2P256V1Curve;

public class SM2Utils {
    public static final SM2P256V1Curve CURVE;
    public static final BigInteger SM2_ECC_P;
    public static final BigInteger SM2_ECC_A;
    public static final BigInteger SM2_ECC_B;
    public static final BigInteger SM2_ECC_N;
    public static final BigInteger SM2_ECC_H;
    public static final BigInteger SM2_ECC_GX;
    public static final BigInteger SM2_ECC_GY;
    public static final ECPoint G_POINT;
    public static final ECDomainParameters DOMAIN_PARAMS;

    public static void main(String[] args) throws Exception {
        SM2KeyPair k = SM2Utils.generateKeyPair();
        System.out.println("publicKey\uff1a" + k.getPublicKey());
        System.out.println("privateKey\uff1a" + k.getPrivateKey());
    }

    public static SM2KeyPair generateKeyPair() {
        try {
            ECKeyGenerationParameters keyGenerationParams = new ECKeyGenerationParameters(DOMAIN_PARAMS, new SecureRandom());
            ECKeyPairGenerator keyGen = new ECKeyPairGenerator();
            keyGen.init((KeyGenerationParameters)keyGenerationParams);
            AsymmetricCipherKeyPair keyPair = keyGen.generateKeyPair();
            ECPrivateKeyParameters priKeyParams = (ECPrivateKeyParameters)keyPair.getPrivate();
            ECPublicKeyParameters pubKeyParams = (ECPublicKeyParameters)keyPair.getPublic();
            ECDomainParameters domainParams = priKeyParams.getParameters();
            ECParameterSpec spec = new ECParameterSpec(domainParams.getCurve(), domainParams.getG(), domainParams.getN(), domainParams.getH());
            BCECPublicKey publicKey = new BCECPublicKey("EC", pubKeyParams, spec, BouncyCastleProvider.CONFIGURATION);
            BCECPrivateKey privateKey = new BCECPrivateKey("EC", priKeyParams, publicKey, spec, BouncyCastleProvider.CONFIGURATION);
            SM2KeyPair sm = new SM2KeyPair();
            sm.setPrivateKey(Base64Utils.encode(privateKey.getEncoded()));
            sm.setPublicKey(Base64Utils.encode(publicKey.getEncoded()));
            return sm;
        }
        catch (Exception e) {
            throw new RuntimeException("\u751f\u6210SM2\u5bc6\u94a5\u51fa\u9519", e);
        }
    }

    public static String decrypt(String data, String privateKey) {
        try {
            ECPrivateKeyParameters priKeyParameters = SM2Utils.convertPrivateKey(privateKey);
            return SM2Utils.decrypt(priKeyParameters, Base64Utils.decode(data));
        }
        catch (Exception e) {
            throw new RuntimeException("SM2\u89e3\u5bc6\u5931\u8d25\uff1a" + e.getMessage(), e);
        }
    }

    private static ECPrivateKeyParameters convertPrivateKey(String privateKey) throws Exception {
        PKCS8EncodedKeySpec peks = new PKCS8EncodedKeySpec(Base64Utils.decode(privateKey));
        KeyFactory kf1 = KeyFactory.getInstance("EC", "BC");
        BCECPrivateKey ecPriKey = (BCECPrivateKey)kf1.generatePrivate(peks);
        ECParameterSpec parameterSpec = ecPriKey.getParameters();
        ECDomainParameters domainParameters = new ECDomainParameters(parameterSpec.getCurve(), parameterSpec.getG(), parameterSpec.getN(), parameterSpec.getH());
        return new ECPrivateKeyParameters(ecPriKey.getD(), domainParameters);
    }

    private static String decrypt(ECPrivateKeyParameters priKeyParameters, byte[] sm2Cipher) throws Exception {
        SM2Engine engine = new SM2Engine();
        engine.init(false, (CipherParameters)priKeyParameters);
        byte[] result = engine.processBlock(sm2Cipher, 0, sm2Cipher.length);
        return new String(result, "UTF-8");
    }

    private static ECPublicKeyParameters convertPublicKey(String publicKey) throws Exception {
        X509EncodedKeySpec eks = new X509EncodedKeySpec(Base64Utils.decode(publicKey));
        KeyFactory kf = KeyFactory.getInstance("EC", "BC");
        BCECPublicKey ecPubKey = (BCECPublicKey)kf.generatePublic(eks);
        ECParameterSpec parameterSpec = ecPubKey.getParameters();
        ECDomainParameters domainParameters = new ECDomainParameters(parameterSpec.getCurve(), parameterSpec.getG(), parameterSpec.getN(), parameterSpec.getH());
        return new ECPublicKeyParameters(ecPubKey.getQ(), domainParameters);
    }

    public static String encrypt(String data, String publicKey) {
        try {
            ECPublicKeyParameters pubKeyParameters = SM2Utils.convertPublicKey(publicKey);
            return SM2Utils.encrypt(pubKeyParameters, data.getBytes("UTF-8"));
        }
        catch (Exception e) {
            throw new RuntimeException("SM2\u52a0\u5bc6\u5931\u8d25\uff1a" + e.getMessage(), e);
        }
    }

    private static String encrypt(ECPublicKeyParameters pubKeyParameters, byte[] srcData) throws InvalidCipherTextException {
        SM2Engine engine = new SM2Engine();
        ParametersWithRandom pwr = new ParametersWithRandom((CipherParameters)pubKeyParameters, new SecureRandom());
        engine.init(true, (CipherParameters)pwr);
        byte[] result = engine.processBlock(srcData, 0, srcData.length);
        return Base64Utils.encode(result);
    }

    public static String sign(String data, String privateKey) {
        try {
            ECPrivateKeyParameters priKeyParameters = SM2Utils.convertPrivateKey(privateKey);
            return SM2Utils.sign(priKeyParameters, data.getBytes("UTF-8"));
        }
        catch (Exception e) {
            throw new RuntimeException("SM2\u7b7e\u540d\u5931\u8d25\uff1a" + e.getMessage(), e);
        }
    }

    private static String sign(ECPrivateKeyParameters priKeyParameters, byte[] srcData) throws CryptoException {
        ParametersWithRandom pwr;
        SM2Signer signer = new SM2Signer();
        ParametersWithRandom param = null;
        param = pwr = new ParametersWithRandom((CipherParameters)priKeyParameters, new SecureRandom());
        signer.init(true, (CipherParameters)param);
        signer.update(srcData, 0, srcData.length);
        byte[] result = signer.generateSignature();
        return Base64Utils.encode(result);
    }

    public static boolean verify(String data, String sign, String publicKey) {
        try {
            ECPublicKeyParameters pubKeyParameters = SM2Utils.convertPublicKey(publicKey);
            return SM2Utils.verify(pubKeyParameters, data.getBytes("UTF-8"), Base64Utils.decode(sign));
        }
        catch (Exception e) {
            throw new RuntimeException("SM2\u9a8c\u7b7e\u5931\u8d25\uff1a" + e.getMessage(), e);
        }
    }

    private static boolean verify(ECPublicKeyParameters pubKeyParameters, byte[] srcData, byte[] sign) {
        SM2Signer signer = new SM2Signer();
        ECPublicKeyParameters param = pubKeyParameters;
        signer.init(false, (CipherParameters)param);
        signer.update(srcData, 0, srcData.length);
        return signer.verifySignature(sign);
    }

    static {
        Security.addProvider((Provider)new BouncyCastleProvider());
        if (!SystemUtils.isJavaVersionAtLeast((JavaVersion)JavaVersion.JAVA_1_8)) {
            JCEUtils.removeCryptographyRestrictions();
        }
        CURVE = new SM2P256V1Curve();
        SM2_ECC_P = CURVE.getQ();
        SM2_ECC_A = CURVE.getA().toBigInteger();
        SM2_ECC_B = CURVE.getB().toBigInteger();
        SM2_ECC_N = CURVE.getOrder();
        SM2_ECC_H = CURVE.getCofactor();
        SM2_ECC_GX = new BigInteger("32C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7", 16);
        SM2_ECC_GY = new BigInteger("BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0", 16);
        G_POINT = CURVE.createPoint(SM2_ECC_GX, SM2_ECC_GY);
        DOMAIN_PARAMS = new ECDomainParameters((ECCurve)CURVE, G_POINT, SM2_ECC_N, SM2_ECC_H);
    }

    public static class SM2KeyPair {
        private String privateKey;
        private String publicKey;

        public String getPrivateKey() {
            return this.privateKey;
        }

        public void setPrivateKey(String privateKey) {
            this.privateKey = privateKey;
        }

        public String getPublicKey() {
            return this.publicKey;
        }

        public void setPublicKey(String publicKey) {
            this.publicKey = publicKey;
        }
    }
}

