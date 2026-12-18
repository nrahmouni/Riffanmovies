package io.bidmachine.util.file;

import android.content.Context;
import android.net.Uri;
import fi.c;
import io.bidmachine.util.Utils;
import io.bidmachine.util.UtilsKt;
import java.io.File;
import java.math.BigInteger;
import wh.p;

/* JADX INFO: compiled from: FileUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class FileUtils {
    public static final FileUtils INSTANCE = new FileUtils();
    public static final String TEMP_PREFIX = "temp";

    private FileUtils() {
    }

    public static final File createTempFile(File file) {
        return createTempFile(file, TEMP_PREFIX);
    }

    public static final File createFile(File file, String str) {
        p.g(str, "childPathname");
        return FileUtilsKt.createFile(file, str);
    }

    public static final File createFileByUrl(File file, String str) {
        p.g(str, "url");
        return FileUtilsKt.createFileByUrl(file, str);
    }

    public static final File createSubDir(File file, String str) {
        p.g(str, "childPathname");
        return FileUtilsKt.createSubDir(file, str);
    }

    public static final File createTempFile(File file, String str) {
        p.g(str, "tempFilePrefix");
        return FileUtilsKt.createTempFile(file, str);
    }

    public static /* synthetic */ File createTempFile$default(File file, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = TEMP_PREFIX;
        }
        return createTempFile(file, str);
    }

    public static final void deleteFiles(File file, String str) {
        p.g(file, "dir");
        p.g(str, "filePrefix");
        FileUtilsKt.deleteFiles(file, str);
    }

    public static final void deleteTempFiles(File file) {
        p.g(file, "dir");
        FileUtilsKt.deleteTempFiles(file);
    }

    public static final String generateFileName(String str) {
        p.g(str, "url");
        byte[] bytes = str.getBytes(c.b);
        p.f(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrApplyMD5 = UtilsKt.applyMD5(bytes);
        if (bArrApplyMD5 == null) {
            return null;
        }
        return new BigInteger(bArrApplyMD5).abs().toString(36);
    }

    public static final File getExternalDir(Context context) {
        p.g(context, "context");
        return FileUtilsKt.getExternalDir(context);
    }

    public static final File getExternalDirDirty(Context context) {
        p.g(context, "context");
        return FileUtilsKt.getExternalDirDirty(context);
    }

    public static final String readSafely(File file) {
        p.g(file, "file");
        return FileUtilsKt.readSafely(file);
    }

    public static final boolean renameToSafely(File file, File file2) {
        p.g(file, "from");
        p.g(file2, "to");
        return FileUtilsKt.renameToSafely(file, file2);
    }

    public static final boolean startWith(File file, String str) {
        p.g(file, "file");
        p.g(str, "prefix");
        return FileUtilsKt.startWith(file, str);
    }

    public static final Uri toUri(File file) {
        p.g(file, "file");
        return FileUtilsKt.toUri(file);
    }

    public static final boolean writeSafely(File file, String str) {
        p.g(file, "file");
        p.g(str, "text");
        return FileUtilsKt.writeSafely(file, str);
    }

    public static final boolean canUseExternalFilesDir() {
        return Utils.isExternalMemoryAvailable();
    }

    public static final boolean deleteFile(File file) {
        return FileUtilsKt.deleteFile(file);
    }

    public static final boolean hasContent(File file) {
        return FileUtilsKt.hasContent(file);
    }

    public static final Uri toUriSafely(File file) {
        return FileUtilsKt.toUriSafely(file);
    }
}
