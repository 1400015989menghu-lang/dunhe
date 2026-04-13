/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.ServletOutputStream
 *  javax.servlet.http.HttpServletResponse
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.utils;

import com.cornucopia.framework.exception.ApiException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileUtils {
    private static final Logger log = LoggerFactory.getLogger(FileUtils.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void byte2File(byte[] bytes, String filePath, String fileName) {
        FilterOutputStream bos = null;
        FileOutputStream fos = null;
        File file = null;
        try {
            File dir = new File(filePath);
            if (!dir.exists() && !dir.isDirectory()) {
                dir.mkdirs();
            }
            file = new File(filePath + fileName);
            fos = new FileOutputStream(file);
            bos = new BufferedOutputStream(fos);
            bos.write(bytes);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        finally {
            try {
                if (bos != null) {
                    bos.close();
                }
                if (fos != null) {
                    fos.close();
                }
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public static byte[] file2Byte(File tradeFile) {
        byte[] buffer = null;
        try {
            int n;
            FileInputStream fis = new FileInputStream(tradeFile);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] b = new byte[1024];
            while ((n = fis.read(b)) != -1) {
                bos.write(b, 0, n);
            }
            fis.close();
            bos.close();
            buffer = bos.toByteArray();
        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return buffer;
    }

    public static void exportFile(HttpServletResponse response, File file) {
        ServletOutputStream os = null;
        try {
            os = response.getOutputStream();
            response.setContentType("application/octet-stream;charset=UTF-8");
            String fileName = URLEncoder.encode(file.getName(), "UTF-8");
            response.setHeader("Content-disposition", "attachment; filename=" + fileName);
            response.addHeader("Content-Length", "" + file.length());
            os.write(FileUtils.file2Byte(file));
            os.flush();
        }
        catch (IOException e) {
            log.error("\u5bfc\u51fa\u6587\u4ef6\u5931\u8d25...", (Throwable)e);
            throw new ApiException("\u5bfc\u51fa\u6587\u4ef6\u5931\u8d25");
        }
        finally {
            try {
                if (os != null) {
                    os.close();
                }
            }
            catch (Exception e2) {
                log.error("\u5bfc\u51fa\u6587\u4ef6->\u5173\u95ed\u6d41\u5931\u8d25...", (Throwable)e2);
            }
        }
    }

    public static File zipFiles(List<String> filePaths, String zipFilePath, String zipFileName) {
        File zipFileDirectory = new File(zipFilePath);
        if (!zipFileDirectory.exists()) {
            zipFileDirectory.mkdir();
        }
        File zipFile = new File(zipFilePath + File.separator + zipFileName);
        FileOutputStream fos = null;
        ZipOutputStream zos = null;
        try {
            fos = new FileOutputStream(zipFile);
            zos = new ZipOutputStream(fos);
            for (int i = 0; i < filePaths.size(); ++i) {
                String filePath = filePaths.get(i);
                File file = new File(filePath);
                file.setWritable(true, false);
                file.setReadable(true, false);
                if (!file.exists()) continue;
                FileUtils.zipFile(file, zos);
            }
            zos.close();
            fos.close();
        }
        catch (Exception e) {
            try {
                throw new RuntimeException(e);
            }
            catch (Throwable throwable) {
                FileUtils.closeQuietly(zos, fos);
                throw throwable;
            }
        }
        FileUtils.closeQuietly(zos, fos);
        return zipFile;
    }

    private static void zipFile(File inputFile, ZipOutputStream outputstream) {
        try {
            if (inputFile.exists()) {
                if (inputFile.isFile()) {
                    byte[] inOutbyte;
                    FileInputStream inStream = new FileInputStream(inputFile);
                    BufferedInputStream bInStream = new BufferedInputStream(inStream);
                    ZipEntry entry = new ZipEntry(inputFile.getName());
                    outputstream.putNextEntry(entry);
                    int MAX_BYTE = 0xA00000;
                    long streamTotal = 0L;
                    int streamNum = 0;
                    int leaveByte = 0;
                    streamTotal = bInStream.available();
                    streamNum = (int)Math.floor(streamTotal / 0xA00000L);
                    leaveByte = (int)streamTotal % 0xA00000;
                    if (streamNum > 0) {
                        for (int j = 0; j < streamNum; ++j) {
                            inOutbyte = new byte[0xA00000];
                            bInStream.read(inOutbyte, 0, 0xA00000);
                            outputstream.write(inOutbyte, 0, 0xA00000);
                        }
                    }
                    inOutbyte = new byte[leaveByte];
                    bInStream.read(inOutbyte, 0, leaveByte);
                    outputstream.write(inOutbyte);
                    outputstream.closeEntry();
                    bInStream.close();
                    inStream.close();
                }
            } else {
                log.error("FileDownLoadBatchController.zipFile:Not Found File!");
            }
        }
        catch (IOException e) {
            log.error("FileDownLoadBatchController.zipFile:", (Throwable)e);
        }
    }

    public static void unzip(String filePath) {
        File source = new File(filePath);
        if (source.exists()) {
            ZipInputStream zis = null;
            BufferedOutputStream bos = null;
            try {
                zis = new ZipInputStream(new FileInputStream(source));
                ZipEntry entry = null;
                while ((entry = zis.getNextEntry()) != null && !entry.isDirectory()) {
                    File target = new File(source.getParent(), entry.getName());
                    if (!target.getParentFile().exists()) {
                        target.getParentFile().mkdirs();
                    }
                    bos = new BufferedOutputStream(new FileOutputStream(target));
                    int read = 0;
                    byte[] buffer = new byte[10240];
                    while ((read = zis.read(buffer, 0, buffer.length)) != -1) {
                        bos.write(buffer, 0, read);
                    }
                    bos.flush();
                }
                zis.closeEntry();
            }
            catch (IOException e) {
                try {
                    throw new RuntimeException(e);
                }
                catch (Throwable throwable) {
                    FileUtils.closeQuietly(zis, bos);
                    throw throwable;
                }
            }
            FileUtils.closeQuietly(zis, bos);
        }
    }

    private static void close(Closeable ... closeables) throws IOException {
        if (closeables != null) {
            for (Closeable closeable : closeables) {
                if (closeable == null) continue;
                closeable.close();
            }
        }
    }

    private static void closeQuietly(Closeable ... closeables) {
        try {
            FileUtils.close(closeables);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public static boolean deleteFolder(String path) {
        String regex = "[A-Za-z]:\\\\[^:?\"><*]*";
        if (path == null || !path.matches(regex)) {
            System.out.println("path=" + path);
            return false;
        }
        File file = new File(path);
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return FileUtils.deleteFile(path);
        }
        return FileUtils.deleteDirectory(path);
    }

    private static boolean deleteFile(String path) {
        File file = new File(path);
        if (file.isFile() && file.exists()) {
            file.delete();
            return true;
        }
        return false;
    }

    private static boolean deleteDirectory(String path) {
        File dirFile;
        if (!path.endsWith(File.separator)) {
            path = path + File.separator;
        }
        if (!(dirFile = new File(path)).exists() || !dirFile.isDirectory()) {
            return false;
        }
        boolean flag = true;
        File[] files = dirFile.listFiles();
        for (int i = 0; i < files.length; ++i) {
            flag = files[i].isFile() ? FileUtils.deleteFile(files[i].getAbsolutePath()) : FileUtils.deleteDirectory(files[i].getAbsolutePath());
            if (flag) continue;
            return flag;
        }
        return dirFile.delete();
    }
}

