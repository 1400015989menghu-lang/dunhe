/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TemplateParseUtils {
    private static final Pattern PATTERN = Pattern.compile("(\\$\\{[a-zA-Z]+\\})+?");
    private static final Pattern NumberParttern = Pattern.compile("(\\{[0-9]+\\})+?");

    public static String parseTemplate(String template, String ... variables) {
        Matcher matcher = NumberParttern.matcher(template);
        StringBuffer result = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(0);
            Integer index = Integer.parseInt(group.substring(1, group.length() - 1));
            matcher.appendReplacement(result, variables[index]);
        }
        matcher.appendTail(result);
        return result.toString();
    }

    public static String parseTemplate(String template, Map<String, String> paramsMap) {
        Matcher matcher = PATTERN.matcher(template);
        StringBuffer result = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(0);
            String key = group.substring(2, group.length() - 1);
            matcher.appendReplacement(result, paramsMap.get(key));
        }
        matcher.appendTail(result);
        return result.toString();
    }
}

