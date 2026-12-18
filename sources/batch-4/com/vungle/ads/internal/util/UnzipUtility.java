package com.vungle.ads.internal.util;

import androidx.annotation.VisibleForTesting;
import com.safedk.android.internal.partials.LiftoffMonetizeFilesBridge;
import fi.y;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import wh.p;

/* JADX INFO: compiled from: UnzipUtility.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;
    public static final UnzipUtility INSTANCE = new UnzipUtility();
    private static final String TAG = UnzipUtility.class.getCanonicalName();

    /* JADX INFO: compiled from: UnzipUtility.kt */
    public interface Filter {
        boolean matches(String str);
    }

    private UnzipUtility() {
    }

    public final List<File> unzip(String str, String str2) throws IOException {
        p.g(str2, "destDirectory");
        return unzip$default(this, str, str2, null, 4, null);
    }

    /* JADX INFO: compiled from: UnzipUtility.kt */
    public static final class ZipSecurityException extends IOException {
        public ZipSecurityException(String str) {
            super(str);
        }
    }

    public static /* synthetic */ List unzip$default(UnzipUtility unzipUtility, String str, String str2, Filter filter, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            filter = null;
        }
        return unzipUtility.unzip(str, str2, filter);
    }

    private final String validateFilename(String str, String str2) throws IOException {
        String canonicalPath = new File(str).getCanonicalPath();
        String canonicalPath2 = new File(str2).getCanonicalPath();
        p.f(canonicalPath, "canonicalPath");
        p.f(canonicalPath2, "canonicalID");
        if (y.O(canonicalPath, canonicalPath2, false, 2, null)) {
            return canonicalPath;
        }
        Logger.Companion companion = Logger.Companion;
        String str3 = TAG;
        p.f(str3, "TAG");
        companion.e(str3, "File is outside extraction target directory.");
        throw new ZipSecurityException("File is outside extraction target directory.");
    }

    @VisibleForTesting
    public final void extractFile(InputStream inputStream, String str) throws Throwable {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        p.g(inputStream, "zipIn");
        File file = new File(str);
        FileUtility.delete(file);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            fileOutputStreamFileOutputStreamCtor = LiftoffMonetizeFilesBridge.fileOutputStreamCtor(str);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStreamFileOutputStreamCtor);
                try {
                    byte[] bArr = new byte[BUFFER_SIZE];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            FileUtility fileUtility = FileUtility.INSTANCE;
                            fileUtility.closeQuietly(inputStream);
                            fileUtility.closeQuietly(bufferedOutputStream);
                            fileUtility.closeQuietly(fileOutputStreamFileOutputStreamCtor);
                            return;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    FileUtility fileUtility2 = FileUtility.INSTANCE;
                    fileUtility2.closeQuietly(inputStream);
                    fileUtility2.closeQuietly(bufferedOutputStream);
                    fileUtility2.closeQuietly(fileOutputStreamFileOutputStreamCtor);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        } catch (Throwable th4) {
            fileOutputStreamFileOutputStreamCtor = null;
            th = th4;
            bufferedOutputStream = null;
        }
    }

    public final List<File> unzip(String str, String str2, Filter filter) throws Throwable {
        ZipFile zipFile;
        Throwable th;
        p.g(str2, "destDirectory");
        if (str == null || str.length() == 0) {
            throw new IOException("Path is empty");
        }
        File file = new File(str);
        if (!file.exists()) {
            throw new IOException("File does not exist");
        }
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        ArrayList arrayList = new ArrayList();
        try {
            zipFile = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    String str3 = str2 + File.separator + zipEntryNextElement.getName();
                    if (filter == null || filter.matches(str3)) {
                        validateFilename(str3, str2);
                        if (zipEntryNextElement.isDirectory()) {
                            File file3 = new File(str3);
                            if (!file3.exists()) {
                                file3.mkdirs();
                            }
                        } else {
                            InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                            p.f(inputStream, "zipFile.getInputStream(entry)");
                            extractFile(inputStream, str3);
                            arrayList.add(new File(str3));
                        }
                    }
                }
                try {
                    zipFile.close();
                } catch (IOException unused) {
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            zipFile = null;
            th = th3;
        }
    }
}
