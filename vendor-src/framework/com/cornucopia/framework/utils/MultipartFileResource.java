/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.core.io.InputStreamResource
 */
package com.cornucopia.framework.utils;

import java.io.IOException;
import java.io.InputStream;
import org.springframework.core.io.InputStreamResource;

public class MultipartFileResource
extends InputStreamResource {
    private String filename;

    public MultipartFileResource(InputStream inputStream, String filename) {
        super(inputStream);
        this.filename = filename;
    }

    public String getFilename() {
        return this.filename;
    }

    public long contentLength() throws IOException {
        return -1L;
    }
}

