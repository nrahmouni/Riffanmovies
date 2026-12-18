package l8;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: PictureFileUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class k {
    public static boolean q(InputStream inputStream, OutputStream outputStream) throws Throwable {
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                bufferedOutputStream = new BufferedOutputStream(outputStream);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = bufferedInputStream2.read(bArr);
                        if (i == -1) {
                            outputStream.flush();
                            a(bufferedInputStream2);
                            a(bufferedOutputStream);
                            return true;
                        }
                        outputStream.write(bArr, 0, i);
                    }
                } catch (Exception e2) {
                    e = e2;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        e.printStackTrace();
                        a(bufferedInputStream);
                        a(bufferedOutputStream);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        a(bufferedInputStream);
                        a(bufferedOutputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = bufferedInputStream2;
                    a(bufferedInputStream);
                    a(bufferedOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream = null;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
        }
    }

    public static void a(@Nullable Closeable closeable) {
        if (closeable instanceof Closeable) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    @SuppressLint({"DefaultLocale"})
    public static String e(long j4) {
        if (j4 < 0) {
            throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
        }
        if (j4 < 1000) {
            Object objValueOf = String.format("%.2f", Double.valueOf(j4));
            double dA = s.a(objValueOf);
            long jRound = Math.round(dA);
            StringBuilder sb = new StringBuilder();
            if (jRound - dA == 0.0d) {
                objValueOf = Long.valueOf(jRound);
            }
            sb.append(objValueOf);
            sb.append("B");
            return sb.toString();
        }
        if (j4 < 1000000) {
            Object objValueOf2 = String.format("%.2f", Double.valueOf(j4 / 1000.0d));
            double dA2 = s.a(objValueOf2);
            long jRound2 = Math.round(dA2);
            StringBuilder sb2 = new StringBuilder();
            if (jRound2 - dA2 == 0.0d) {
                objValueOf2 = Long.valueOf(jRound2);
            }
            sb2.append(objValueOf2);
            sb2.append("KB");
            return sb2.toString();
        }
        if (j4 < 1000000000) {
            Object objValueOf3 = String.format("%.2f", Double.valueOf(j4 / 1000000.0d));
            double dA3 = s.a(objValueOf3);
            long jRound3 = Math.round(dA3);
            StringBuilder sb3 = new StringBuilder();
            if (jRound3 - dA3 == 0.0d) {
                objValueOf3 = Long.valueOf(jRound3);
            }
            sb3.append(objValueOf3);
            sb3.append("MB");
            return sb3.toString();
        }
        Object objValueOf4 = String.format("%.2f", Double.valueOf(j4 / 1.0E9d));
        double dA4 = s.a(objValueOf4);
        long jRound4 = Math.round(dA4);
        StringBuilder sb4 = new StringBuilder();
        if (jRound4 - dA4 == 0.0d) {
            objValueOf4 = Long.valueOf(jRound4);
        }
        sb4.append(objValueOf4);
        sb4.append("GB");
        return sb4.toString();
    }

    @SuppressLint({"DefaultLocale"})
    public static String f(long j4) {
        if (j4 < 0) {
            throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
        }
        if (j4 < 1024) {
            Object objValueOf = String.format("%.2f", Double.valueOf(j4));
            double dA = s.a(objValueOf);
            long jRound = Math.round(dA);
            StringBuilder sb = new StringBuilder();
            if (jRound - dA == 0.0d) {
                objValueOf = Long.valueOf(jRound);
            }
            sb.append(objValueOf);
            sb.append("B");
            return sb.toString();
        }
        if (j4 < 1048576) {
            Object objValueOf2 = String.format("%.2f", Double.valueOf(j4 / 1024.0d));
            double dA2 = s.a(objValueOf2);
            long jRound2 = Math.round(dA2);
            StringBuilder sb2 = new StringBuilder();
            if (jRound2 - dA2 == 0.0d) {
                objValueOf2 = Long.valueOf(jRound2);
            }
            sb2.append(objValueOf2);
            sb2.append("KB");
            return sb2.toString();
        }
        if (j4 < 1073741824) {
            Object objValueOf3 = String.format("%.2f", Double.valueOf(j4 / 1048576.0d));
            double dA3 = s.a(objValueOf3);
            long jRound3 = Math.round(dA3);
            StringBuilder sb3 = new StringBuilder();
            if (jRound3 - dA3 == 0.0d) {
                objValueOf3 = Long.valueOf(jRound3);
            }
            sb3.append(objValueOf3);
            sb3.append("MB");
            return sb3.toString();
        }
        Object objValueOf4 = String.format("%.2f", Double.valueOf(j4 / 1.073741824E9d));
        double dA4 = s.a(objValueOf4);
        long jRound4 = Math.round(dA4);
        StringBuilder sb4 = new StringBuilder();
        if (jRound4 - dA4 == 0.0d) {
            objValueOf4 = Long.valueOf(jRound4);
        }
        sb4.append(objValueOf4);
        sb4.append("GB");
        return sb4.toString();
    }

    public static String g(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    cursorQuery.close();
                    return string;
                }
                if (cursorQuery == null) {
                    return "";
                }
            } catch (IllegalArgumentException e) {
                Log.i("PictureFileUtils", String.format(Locale.getDefault(), "getDataColumn: _data - [%s]", e.getMessage()));
                if (cursorQuery == null) {
                    return "";
                }
            }
            cursorQuery.close();
            return "";
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public static boolean n(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 2;
        BitmapFactory.decodeFile(str, options);
        return options.outWidth > 0 && options.outHeight > 0;
    }

    public static Uri p(Context context, File file) {
        return FileProvider.getUriForFile(context, context.getPackageName() + ".luckProvider", file);
    }

    public static File b(Context context, int i, String str, String str2, String str3) {
        return c(context, i, str, str2, str3);
    }

    public static File c(Context context, int i, String str, String str2, String str3) {
        return d(context, i, str, str2, str3);
    }

    public static File d(Context context, int i, String str, String str2, String str3) {
        File file;
        File fileI;
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str3)) {
            if (TextUtils.equals("mounted", Environment.getExternalStorageState())) {
                fileI = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
                StringBuilder sb = new StringBuilder();
                sb.append(fileI.getAbsolutePath());
                String str4 = File.separator;
                sb.append(str4);
                sb.append("Camera");
                sb.append(str4);
                file = new File(sb.toString());
            } else {
                fileI = i(applicationContext, i);
                file = new File(fileI.getAbsolutePath() + File.separator);
            }
            if (!fileI.exists()) {
                fileI.mkdirs();
            }
        } else {
            File file2 = new File(str3);
            File parentFile = file2.getParentFile();
            Objects.requireNonNull(parentFile);
            if (!parentFile.exists()) {
                file2.getParentFile().mkdirs();
            }
            file = file2;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (i != 2) {
            if (i != 3) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = ".jpg";
                }
                if (zIsEmpty) {
                    str = d.c("IMG_") + str2;
                }
                return new File(file, str);
            }
            if (zIsEmpty) {
                str = d.c("AUD_") + ".amr";
            }
            return new File(file, str);
        }
        if (zIsEmpty) {
            str = d.c("VID_") + ".mp4";
        }
        return new File(file, str);
    }

    @SuppressLint({"NewApi"})
    public static String h(Context context, Uri uri) {
        Context applicationContext = context.getApplicationContext();
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(applicationContext, uri)) {
            if (k(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    if (l.e()) {
                        return applicationContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES) + "/" + strArrSplit[1];
                    }
                    return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                }
                return "";
            }
            if (j(uri)) {
                return g(applicationContext, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), s.e(DocumentsContract.getDocumentId(uri))), null, null);
            }
            if (o(uri)) {
                String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                String str = strArrSplit2[0];
                if ("image".equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return g(applicationContext, uri2, "_id=?", new String[]{strArrSplit2[1]});
            }
            return "";
        }
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            if (m(uri)) {
                return uri.getLastPathSegment();
            }
            return g(applicationContext, uri, null, null);
        }
        if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return "";
    }

    public static File i(Context context, int i) {
        return new File(h.b(context, i));
    }

    public static boolean j(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean k(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean l(String str) {
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            return true;
        }
        return false;
    }

    public static boolean m(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static boolean o(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }
}
