/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;

public class IdentifyUtils {
    private static final int LOCAL = (IdentifyUtils.getLocal() & 0xFF) << 12;
    public static final long MIN_ID = 1555247923200000000L;
    private static final int RAW_OFFSET = TimeZone.getDefault().getRawOffset();
    private static Random RANDOM = new Random(System.nanoTime());
    private static AtomicInteger sequence = new AtomicInteger(0);

    public static long getId() {
        return IdentifyUtils.getIdByTimestamp(System.currentTimeMillis());
    }

    public static long getIdByDate(int date) {
        return IdentifyUtils.getIdByTimestamp((long)date * 86400000L + (long)RANDOM.nextInt(86400000) - (long)RAW_OFFSET);
    }

    public static long getIdByTime(int time) {
        return IdentifyUtils.getIdByTimestamp((long)time * 1000L + (long)RANDOM.nextInt(1000));
    }

    public static long getIdByTimestamp(long timestamp) {
        return timestamp << 20 | (long)LOCAL | (long)(sequence.incrementAndGet() & 0xFFF);
    }

    public static long getTimestampById(long id) {
        return id >> 20;
    }

    public static int getDateById(long id) {
        return (int)(((id >> 20) + (long)RAW_OFFSET) / 86400000L);
    }

    public static long getTimeById(long id) {
        return (id >> 20) / 1000L;
    }

    private static byte getLocal() {
        try {
            byte[] addr = InetAddress.getLocalHost().getAddress();
            if (addr != null && addr.length > 0) {
                byte ip = 0;
                for (byte d : addr) {
                    ip = (byte)(ip ^ d);
                }
                return ip;
            }
        }
        catch (UnknownHostException unknownHostException) {
            // empty catch block
        }
        return (byte)new Random(System.nanoTime()).nextInt();
    }
}

