/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.utils;

import com.cornucopia.framework.utils.ByteUtils;
import java.io.Serializable;
import java.util.Random;
import org.springframework.util.StringUtils;

public class Bigger
extends ByteUtils
implements Serializable {
    private static Random RANDOM = new Random(System.nanoTime());
    protected long high;
    protected long low;

    public Bigger() {
        this.high = 0L;
        this.low = 0L;
    }

    public Bigger(long high, long low) {
        this.high = high;
        this.low = low;
    }

    public Bigger(String data) throws NumberFormatException {
        this.high = 0L;
        this.low = 0L;
        Bigger.parseBigger(data, this);
    }

    public Bigger(byte[] data) throws NumberFormatException {
        this.high = 0L;
        this.low = 0L;
        Bigger.parseBigger(data, this);
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        Bigger dl = (Bigger)object;
        return dl.high == this.high && dl.low == this.low;
    }

    public static Bigger parseBigger(String data) throws NumberFormatException {
        Bigger dl = new Bigger();
        Bigger.parseBigger(data, dl);
        return dl;
    }

    public static Bigger parseBigger(byte[] data) throws NumberFormatException {
        Bigger dl = new Bigger();
        Bigger.parseBigger(data, dl);
        return dl;
    }

    public long getLow() {
        return this.low;
    }

    public void setLow(long low) {
        this.low = low;
    }

    public long getHigh() {
        return this.high;
    }

    public void setHigh(long high) {
        this.high = high;
    }

    public int hashCode() {
        return (int)(this.high ^ this.high >>> 32 ^ (this.low ^ this.low >>> 32));
    }

    public String toString() {
        char c;
        int i;
        StringBuffer sb = new StringBuffer();
        for (i = 0; i < 16; ++i) {
            c = (char)(this.high >> (15 - i << 2) & 0xFL);
            if (c > '\t') {
                sb.append((char)(c + 87));
                continue;
            }
            sb.append((char)(c + 48));
        }
        for (i = 0; i < 16; ++i) {
            c = (char)(this.low >> (15 - i << 2) & 0xFL);
            if (c > '\t') {
                sb.append((char)(c + 87));
                continue;
            }
            sb.append((char)(c + 48));
        }
        return sb.toString();
    }

    public byte[] toBytes() {
        int i;
        int count = 0;
        byte[] data = new byte[16];
        for (i = 0; i < 8; ++i) {
            data[count++] = (byte)(this.high >> (7 - i << 3) & 0xFFL);
        }
        for (i = 0; i < 8; ++i) {
            data[count++] = (byte)(this.low >> (7 - i << 3) & 0xFFL);
        }
        return data;
    }

    private static void parseBigger(String data, Bigger dl) throws NumberFormatException {
        if (data != null) {
            long d;
            char c;
            int i;
            int length = data.length();
            if (length > 32) {
                throw new NumberFormatException("out of maximum " + data);
            }
            int end = 16;
            if (length < 16) {
                end = length;
            }
            for (i = 0; i < end; ++i) {
                c = data.charAt(i);
                d = Bigger.char2byte(c);
                dl.low = dl.low << 4 | d;
            }
            if (length > 16) {
                dl.high = dl.low;
                dl.low = 0L;
                for (i = 16; i < length; ++i) {
                    c = data.charAt(i);
                    d = Bigger.char2byte(c);
                    dl.low = dl.low << 4 | d;
                }
            }
        }
    }

    private static void parseBigger(byte[] data, Bigger dl) throws NumberFormatException {
        if (data != null) {
            long d;
            int i;
            int length = data.length;
            if (length > 16) {
                throw new NumberFormatException("out of maximum " + data);
            }
            int end = 8;
            if (length < 8) {
                end = length;
            }
            for (i = 0; i < end; ++i) {
                d = data[i] & 0xFF;
                dl.low = dl.low << 8 | d;
            }
            if (length > 8) {
                dl.high = dl.low;
                dl.low = 0L;
                for (i = 8; i < length; ++i) {
                    d = data[i] & 0xFF;
                    dl.low = dl.low << 8 | d;
                }
            }
        }
    }

    public static final Bigger uuid2Bigger(String data) throws NumberFormatException {
        if (data != null) {
            if (data.length() > 40 || data.length() < 32) {
                throw new NumberFormatException("string length error" + data);
            }
            StringBuilder sb = new StringBuilder();
            for (int idx = 0; idx < data.length(); ++idx) {
                char c = data.charAt(idx);
                if (!(c >= '0' && c <= '9' || c >= 'A' && c <= 'F') && (c < 'a' || c > 'f')) continue;
                sb.append(c);
            }
            String dst = sb.toString();
            if (dst.length() != 32) {
                throw new NumberFormatException("string length error" + data);
            }
            return Bigger.parseBigger(dst);
        }
        return null;
    }

    public static final Bigger randomBigger() {
        return new Bigger(RANDOM.nextLong(), RANDOM.nextLong());
    }

    public final String generateUUID() {
        String uuid = Bigger.digits(this.high >> 32, 8) + "-" + Bigger.digits(this.high >> 16, 4) + "-" + Bigger.digits(this.high, 4) + "-" + Bigger.digits(this.low >> 48, 4) + "-" + Bigger.digits(this.low, 12);
        return uuid;
    }

    private static String digits(long val, int digits) {
        long hi = 1L << digits * 4;
        return Long.toHexString(hi | val & hi - 1L).substring(1);
    }

    public static final String bigger2UUID(String data) {
        if (!StringUtils.hasText((String)data)) {
            return data;
        }
        if (data.length() != 32) {
            return data;
        }
        StringBuffer buffer = new StringBuffer();
        buffer.append(data.substring(0, 8)).append("-").append(data.substring(8, 12)).append("-").append(data.substring(12, 16)).append("-").append(data.substring(16, 20)).append("-").append(data.substring(20));
        return buffer.toString();
    }
}

