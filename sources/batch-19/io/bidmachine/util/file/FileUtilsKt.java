package io.bidmachine.util.file;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import fi.y;
import java.io.File;
import th.g;
import wh.p;

/* JADX INFO: compiled from: FileUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class FileUtilsKt {
    public static final Uri toUriSafely(File file) {
        if (file == null) {
            return null;
        }
        try {
            return toUri(file);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final File createFile(File file, String str) {
        p.g(str, "childPathname");
        return new File(file, str);
    }

    public static final File createFileByUrl(File file, String str) {
        p.g(str, "url");
        String strGenerateFileName = FileUtils.generateFileName(str);
        if (strGenerateFileName != null) {
            return createFile(file, strGenerateFileName);
        }
        return null;
    }

    public static final File createSubDir(File file, String str) {
        p.g(str, "childPathname");
        File fileCreateFile = createFile(file, str);
        if (existsSafely(fileCreateFile) || fileCreateFile.mkdirs()) {
            return fileCreateFile;
        }
        return null;
    }

    public static final File createTempFile(File file, String str) {
        p.g(str, "tempFilePrefix");
        return createFile(file, str + System.nanoTime());
    }

    public static /* synthetic */ File createTempFile$default(File file, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "temp";
        }
        return createTempFile(file, str);
    }

    public static final boolean deleteFile(File file) {
        Boolean boolValueOf;
        File[] fileArrListFiles;
        if (file == null || !existsSafely(file)) {
            return true;
        }
        try {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                p.f(fileArrListFiles, "listFiles()");
                for (File file2 : fileArrListFiles) {
                    FileUtils.deleteFile(file2);
                }
            }
            boolValueOf = Boolean.valueOf(file.delete());
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return p.b(boolValueOf, Boolean.TRUE);
    }

    public static final void deleteFiles(File file, String str) {
        p.g(file, "<this>");
        p.g(str, "filePrefix");
        new PrefixCleanStrategy(str).clean(file);
    }

    public static final void deleteTempFiles(File file) {
        p.g(file, "<this>");
        deleteFiles(file, "temp");
    }

    public static final boolean existsSafely(File file) {
        Boolean boolValueOf;
        p.g(file, "<this>");
        try {
            boolValueOf = Boolean.valueOf(file.exists());
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return p.b(boolValueOf, Boolean.TRUE);
    }

    public static final File getExternalDir(Context context) {
        p.g(context, "<this>");
        if (FileUtils.canUseExternalFilesDir()) {
            return context.getExternalFilesDir(null);
        }
        return null;
    }

    public static final File getExternalDirDirty(Context context) {
        p.g(context, "<this>");
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return null;
            }
            p.f(externalStorageDirectory, "Environment.getExternalS…irectory() ?: return null");
            return new File(externalStorageDirectory, "/Android/data/" + context.getPackageName() + "/files");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean hasContent(File file) {
        return file != null && existsSafely(file) && file.length() > 0;
    }

    public static final String readSafely(File file) {
        p.g(file, "<this>");
        try {
            return g.k(file, null, 1, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean renameToSafely(File file, File file2) {
        Boolean boolValueOf;
        p.g(file, "<this>");
        p.g(file2, "to");
        try {
            boolValueOf = Boolean.valueOf(file.renameTo(file2));
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return p.b(boolValueOf, Boolean.TRUE);
    }

    public static final boolean startWith(File file, String str) {
        p.g(file, "<this>");
        p.g(str, "prefix");
        String name = file.getName();
        p.f(name, "name");
        return y.O(name, str, false, 2, null);
    }

    public static final Uri toUri(File file) {
        p.g(file, "<this>");
        Uri uriFromFile = Uri.fromFile(file);
        p.f(uriFromFile, "fromFile(this)");
        return uriFromFile;
    }

    public static final boolean writeSafely(File file, String str) {
        p.g(file, "<this>");
        p.g(str, "text");
        Boolean bool = null;
        try {
            g.n(file, str, null, 2, null);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
        }
        return p.b(bool, Boolean.TRUE);
    }
}
