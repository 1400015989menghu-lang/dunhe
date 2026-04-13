/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.interceptor;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SensitiveWord {
    private SensitiveWordEntity root = new SensitiveWordEntity(null, -1);

    public SensitiveWord(Set<String> words) {
        for (String w : words) {
            if (w == null || w.trim().isEmpty()) continue;
            w = w.toLowerCase();
            this.addEntity(this.root, w.trim(), 0);
        }
    }

    private SensitiveWordEntity addEntity(SensitiveWordEntity entity, String word, int index) {
        boolean isEnd = index == word.length() - 1;
        char c = word.charAt(index);
        SensitiveWordEntity next = entity.getNext(c);
        if (next == null) {
            next = new SensitiveWordEntity(word, index);
            entity.addWord(next);
        }
        if (isEnd) {
            next.setEnd(isEnd);
            return next;
        }
        return this.addEntity(next, word, ++index);
    }

    public String matchAnyOne(String words) {
        words = words.toLowerCase();
        int len = words.length();
        String result = null;
        SensitiveWordEntity sensitive = null;
        block0: for (int i = 0; i < len && sensitive == null; ++i) {
            sensitive = this.root.getNext(words.charAt(i));
            if (sensitive == null) continue;
            for (int j = i + 1; j <= len && sensitive != null; sensitive = sensitive.getNext(words.charAt(j)), ++j) {
                if (!sensitive.isEnd()) continue;
                result = sensitive.getSubStr();
                continue block0;
            }
        }
        return result;
    }

    public Set<String> matchAllWord(String words) {
        words = words.toLowerCase();
        int len = words.length();
        HashSet<String> result = new HashSet<String>();
        SensitiveWordEntity sensitive = null;
        for (int i = 0; i < len; ++i) {
            sensitive = this.root.getNext(words.charAt(i));
            if (sensitive == null) continue;
            for (int j = i + 1; j < len && sensitive != null; sensitive = sensitive.getNext(words.charAt(j)), ++j) {
                if (!sensitive.isEnd()) continue;
                result.add(sensitive.getSubStr());
            }
        }
        return result;
    }

    private class SensitiveWordEntity {
        private char word = '\u0000';
        private String subStr;
        private boolean isEnd = false;
        private Map<Character, SensitiveWordEntity> wordMap = new HashMap<Character, SensitiveWordEntity>();

        public SensitiveWordEntity(String word, int indexChar) {
            if (indexChar == -1) {
                this.subStr = null;
            } else {
                this.word = word.charAt(indexChar);
                this.subStr = word.substring(0, indexChar + 1);
            }
        }

        public char getWord() {
            return this.word;
        }

        public String getSubStr() {
            return this.subStr;
        }

        public SensitiveWordEntity getNext(char w) {
            return this.wordMap.get(Character.valueOf(w));
        }

        public boolean isEnd() {
            return this.isEnd;
        }

        public void setEnd(boolean isEnd) {
            this.isEnd = isEnd;
        }

        public void addWord(SensitiveWordEntity entity) {
            this.wordMap.put(Character.valueOf(entity.getWord()), entity);
        }
    }
}

