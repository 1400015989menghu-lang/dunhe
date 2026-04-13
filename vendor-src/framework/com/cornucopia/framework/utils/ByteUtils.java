/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils;

public class ByteUtils {
    public static byte char2byte(char c) throws NumberFormatException {
        if (c >= '0' && c <= '9') {
            return (byte)(c - 48);
        }
        if (c >= 'A' && c <= 'F') {
            return (byte)(c - 55);
        }
        if (c >= 'a' && c <= 'f') {
            return (byte)(c - 87);
        }
        throw new NumberFormatException("unknown char: " + c);
    }

    public static char byte2char(byte b, boolean upper) throws NumberFormatException {
        if (b >= 0 && b <= 9) {
            return (char)(b + 48);
        }
        if (b >= 10 && b <= 15) {
            if (upper) {
                return (char)(b + 55);
            }
            return (char)(b + 87);
        }
        throw new NumberFormatException("unknown byte: " + b);
    }

    public static String toHexString(byte data, boolean upper) {
        char[] result = new char[2];
        byte d = (byte)(data >> 4 & 0xF);
        result[0] = ByteUtils.byte2char(d, upper);
        d = (byte)(data & 0xF);
        result[1] = ByteUtils.byte2char(d, upper);
        return new String(result);
    }
}

