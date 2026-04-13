/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.utils;

import com.cornucopia.framework.utils.encryption.Base64Utils;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VerifyCodeUtils {
    private static final Logger log = LoggerFactory.getLogger(VerifyCodeUtils.class);
    public static final String VERIFY_TYPE_COMMENT = "VERIFY_TYPE_COMMENT";
    public static final int TYPE_NUM_ONLY = 0;
    public static final int TYPE_LETTER_ONLY = 1;
    public static final int TYPE_ALL_MIXED = 2;
    public static final int TYPE_NUM_UPPER = 3;
    public static final int TYPE_NUM_LOWER = 4;
    public static final int TYPE_UPPER_ONLY = 5;
    public static final int TYPE_LOWER_ONLY = 6;

    private VerifyCodeUtils() {
    }

    public static String generateTextCode(int type, int length, String exChars) {
        if (length <= 0) {
            return "";
        }
        StringBuffer code = new StringBuffer();
        int i = 0;
        Random r = new Random();
        switch (type) {
            case 0: {
                while (i < length) {
                    int t = r.nextInt(10);
                    if (exChars != null && exChars.indexOf(t + "") >= 0) continue;
                    code.append(t);
                    ++i;
                }
                break;
            }
            case 1: {
                while (i < length) {
                    int t = r.nextInt(123);
                    if (t < 97 && (t < 65 || t > 90) || exChars != null && exChars.indexOf((char)t) >= 0) continue;
                    code.append((char)t);
                    ++i;
                }
                break;
            }
            case 2: {
                while (i < length) {
                    int t = r.nextInt(123);
                    if (t < 97 && (t < 65 || t > 90) && (t < 48 || t > 57) || exChars != null && exChars.indexOf((char)t) >= 0) continue;
                    code.append((char)t);
                    ++i;
                }
                break;
            }
            case 3: {
                while (i < length) {
                    int t = r.nextInt(91);
                    if (t < 65 && (t < 48 || t > 57) || exChars != null && exChars.indexOf((char)t) >= 0) continue;
                    code.append((char)t);
                    ++i;
                }
                break;
            }
            case 4: {
                while (i < length) {
                    int t = r.nextInt(123);
                    if (t < 97 && (t < 48 || t > 57) || exChars != null && exChars.indexOf((char)t) >= 0) continue;
                    code.append((char)t);
                    ++i;
                }
                break;
            }
            case 5: {
                while (i < length) {
                    int t = r.nextInt(91);
                    if (t < 65 || exChars != null && exChars.indexOf((char)t) >= 0) continue;
                    code.append((char)t);
                    ++i;
                }
                break;
            }
            case 6: {
                while (i < length) {
                    int t = r.nextInt(123);
                    if (t < 97 || exChars != null && exChars.indexOf((char)t) >= 0) continue;
                    code.append((char)t);
                    ++i;
                }
                break;
            }
        }
        return code.toString();
    }

    public static BufferedImage generateImageCode(String textCode, int width, int height, int interLine, boolean randomLocation, Color backColor, Color foreColor, Color lineColor) {
        BufferedImage bim = new BufferedImage(width, height, 1);
        Graphics g = bim.getGraphics();
        g.setColor(backColor == null ? VerifyCodeUtils.getRandomColor() : backColor);
        g.fillRect(0, 0, width, height);
        Random r = new Random();
        if (interLine > 0) {
            int x = 0;
            int y = 0;
            int x1 = width;
            int y1 = 0;
            for (int i = 0; i < interLine; ++i) {
                g.setColor(lineColor == null ? VerifyCodeUtils.getRandomColor() : lineColor);
                y = r.nextInt(height);
                y1 = r.nextInt(height);
                g.drawLine(x, y, x1, y1);
            }
        }
        int fsize = (int)((double)height * 0.8);
        int fx = height - fsize;
        int fy = fsize;
        g.setFont(new Font("Times New Roman", 1, 20));
        for (int i = 0; i < textCode.length(); ++i) {
            fy = randomLocation ? (int)((Math.random() * 0.3 + 0.6) * (double)height) : fy;
            g.setColor(foreColor == null ? VerifyCodeUtils.getRandomColor() : foreColor);
            g.drawString(textCode.charAt(i) + "", fx, fy);
            fx = (int)((double)fx + (double)fsize * 0.9);
        }
        g.dispose();
        return bim;
    }

    public static BufferedImage generateImageCode(int type, int length, String exChars, int width, int height, int interLine, boolean randomLocation, Color backColor, Color foreColor, Color lineColor) {
        String textCode = VerifyCodeUtils.generateTextCode(type, length, exChars);
        BufferedImage bim = VerifyCodeUtils.generateImageCode(textCode, width, height, interLine, randomLocation, backColor, foreColor, lineColor);
        return bim;
    }

    private static Color getRandomColor() {
        Random r = new Random();
        Color c = new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255));
        return c;
    }

    public static String getVerify() {
        String verifyCode = null;
        String encode = null;
        try {
            verifyCode = VerifyCodeUtils.generateTextCode(3, 4, "0oOilJI1");
            BufferedImage bim = VerifyCodeUtils.generateImageCode(verifyCode, 70, 22, 15, true, Color.WHITE, Color.BLACK, null);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ImageIO.write((RenderedImage)bim, "gif", bos);
            encode = Base64Utils.encode(bos.toByteArray());
        }
        catch (IOException e) {
            log.error("program error", (Throwable)e);
        }
        return verifyCode + encode;
    }
}

