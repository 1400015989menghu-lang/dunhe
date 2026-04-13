/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 */
package com.cornucopia.framework.utils.encryption;

import java.nio.charset.Charset;
import org.apache.commons.codec.binary.Base64;

public class Base64Utils {
    public static String encode(String data) {
        return Base64.encodeBase64String((byte[])data.getBytes());
    }

    public static String encode(byte[] data) {
        return Base64.encodeBase64String((byte[])data);
    }

    public static String decodeToString(String data) {
        try {
            return new String(Base64.decodeBase64((byte[])data.getBytes(Charset.defaultCharset())), Charset.defaultCharset());
        }
        catch (Exception e) {
            throw new RuntimeException("\u5b57\u7b26\u7f16\u7801\u9519\u8bef", e);
        }
    }

    public static byte[] decode(String data) {
        return Base64.decodeBase64((byte[])data.getBytes(Charset.defaultCharset()));
    }
}

