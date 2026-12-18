package l8;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLConnection;

/* JADX INFO: compiled from: MediaUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class j {

    /* JADX INFO: compiled from: MediaUtils.java */
    public class a extends PictureThreadUtils.d<a8.b> {
        public final /* synthetic */ Context h;
        public final /* synthetic */ String i;
        public final /* synthetic */ c8.d j;

        public a(Context context, String str, c8.d dVar) {
            this.h = context;
            this.i = str;
            this.j = dVar;
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public a8.b g() {
            return j.f(this.h, this.i);
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(a8.b bVar) {
            PictureThreadUtils.d(this);
            c8.d dVar = this.j;
            if (dVar != null) {
                dVar.a(bVar);
            }
        }
    }

    /* JADX INFO: compiled from: MediaUtils.java */
    public class b extends PictureThreadUtils.d<a8.b> {
        public final /* synthetic */ Context h;
        public final /* synthetic */ String i;
        public final /* synthetic */ c8.d j;

        public b(Context context, String str, c8.d dVar) {
            this.h = context;
            this.i = str;
            this.j = dVar;
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public a8.b g() {
            return j.l(this.h, this.i);
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(a8.b bVar) {
            PictureThreadUtils.d(this);
            c8.d dVar = this.j;
            if (dVar != null) {
                dVar.a(bVar);
            }
        }
    }

    public static boolean n(int i, int i2) {
        return i > 0 && i2 > 0 && i2 > i * 3;
    }

    public static Bundle a(String str, String[] strArr, int i, int i2, String str2) {
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 26) {
            bundle.putString("android:query-arg-sql-selection", str);
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
            bundle.putString("android:query-arg-sql-sort-order", str2);
            if (l.f()) {
                bundle.putString("android:query-arg-sql-limit", i + " offset " + i2);
            }
        }
        return bundle;
    }

    public static String c(String str) {
        File file = new File(str);
        return file.getParentFile() != null ? file.getParentFile().getName() : "Camera";
    }

    public static a8.b d(Context context, String str) {
        a8.b bVar = new a8.b();
        if (x7.d.g(str)) {
            return bVar;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                try {
                    if (x7.d.c(str)) {
                        mediaMetadataRetriever.setDataSource(context, Uri.parse(str));
                    } else {
                        mediaMetadataRetriever.setDataSource(str);
                    }
                    bVar.d(s.e(mediaMetadataRetriever.extractMetadata(9)));
                    mediaMetadataRetriever.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                mediaMetadataRetriever.release();
            }
            return bVar;
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008c */
    public static int e(Context context, String str) {
        Cursor cursorA = null;
        try {
            try {
                String[] strArr = {"%" + str + "%"};
                cursorA = l.f() ? e8.c.a(context.getApplicationContext().getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, a("_data like ?", strArr, 1, 0, "_id DESC"), null) : context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                if (cursorA == null || cursorA.getCount() <= 0 || !cursorA.moveToFirst()) {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    return -1;
                }
                int i = d.a(cursorA.getLong(cursorA.getColumnIndex("date_added"))) <= 1 ? cursorA.getInt(cursorA.getColumnIndex("_id")) : -1;
                cursorA.close();
                return i;
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorA != null) {
                    cursorA.close();
                }
                return -1;
            }
        } catch (Throwable th) {
            if (cursorA != null) {
                cursorA.close();
            }
            throw th;
        }
        if (cursorA != null) {
            cursorA.close();
        }
        throw th;
    }

    public static a8.b f(Context context, String str) throws Throwable {
        Exception e;
        Throwable th;
        a8.b bVar = new a8.b();
        if (x7.d.g(str)) {
            return bVar;
        }
        InputStream inputStream = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStreamA = x7.d.c(str) ? w7.e.a(context, Uri.parse(str)) : new FileInputStream(str);
                try {
                    BitmapFactory.decodeStream(inputStreamA, null, options);
                    bVar.g(options.outWidth);
                    bVar.e(options.outHeight);
                    k.a(inputStreamA);
                } catch (Exception e2) {
                    inputStream = inputStreamA;
                    e = e2;
                    e.printStackTrace();
                    k.a(inputStream);
                } catch (Throwable th2) {
                    inputStream = inputStreamA;
                    th = th2;
                    k.a(inputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
        return bVar;
    }

    public static void g(Context context, String str, c8.d<a8.b> dVar) {
        PictureThreadUtils.h(new a(context, str, dVar));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008e */
    public static Long[] j(Context context, String str) {
        Long[] lArr = {0L, 0L};
        Cursor cursorA = null;
        try {
            String[] strArr = {"%" + str + "%"};
            cursorA = l.f() ? e8.c.a(context.getContentResolver(), MediaStore.Files.getContentUri("external"), null, a("_data like ?", strArr, 1, 0, "_id DESC"), null) : context.getContentResolver().query(MediaStore.Files.getContentUri("external"), null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
            if (cursorA != null && cursorA.getCount() > 0 && cursorA.moveToFirst()) {
                lArr[0] = Long.valueOf(cursorA.getLong(cursorA.getColumnIndex("_id")));
                lArr[1] = Long.valueOf(cursorA.getLong(cursorA.getColumnIndex("bucket_id")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursorA != null) {
                cursorA.close();
            }
        }
        return lArr;
    }

    public static a8.b l(Context context, String str) {
        int iC;
        int iC2;
        a8.b bVar = new a8.b();
        if (x7.d.g(str)) {
            return bVar;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                try {
                    if (x7.d.c(str)) {
                        mediaMetadataRetriever.setDataSource(context, Uri.parse(str));
                    } else {
                        mediaMetadataRetriever.setDataSource(str);
                    }
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
                    if (TextUtils.equals("90", strExtractMetadata) || TextUtils.equals("270", strExtractMetadata)) {
                        int iC3 = s.c(mediaMetadataRetriever.extractMetadata(18));
                        iC = iC3;
                        iC2 = s.c(mediaMetadataRetriever.extractMetadata(19));
                    } else {
                        iC2 = s.c(mediaMetadataRetriever.extractMetadata(18));
                        iC = s.c(mediaMetadataRetriever.extractMetadata(19));
                    }
                    bVar.g(iC2);
                    bVar.e(iC);
                    bVar.f(strExtractMetadata);
                    bVar.d(s.e(mediaMetadataRetriever.extractMetadata(9)));
                    mediaMetadataRetriever.release();
                } catch (Exception e) {
                    e.printStackTrace();
                    mediaMetadataRetriever.release();
                }
                return bVar;
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public static void m(Context context, String str, c8.d<a8.b> dVar) {
        PictureThreadUtils.h(new b(context, str, dVar));
    }

    public static void b(Context context, String str) {
        try {
            if (x7.d.c(str)) {
                context.getContentResolver().delete(Uri.parse(str), null, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String h(File file) {
        return URLConnection.getFileNameMap().getContentTypeFor(file.getName());
    }

    public static String i(String str) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str).toLowerCase());
        if (TextUtils.isEmpty(mimeTypeFromExtension)) {
            mimeTypeFromExtension = h(new File(str));
        }
        if (TextUtils.isEmpty(mimeTypeFromExtension)) {
            return "image/jpeg";
        }
        return mimeTypeFromExtension;
    }

    public static String k(long j, String str) {
        Uri contentUri;
        if (x7.d.h(str)) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (x7.d.i(str)) {
            contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else if (x7.d.d(str)) {
            contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MediaStore.Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(contentUri, j).toString();
    }

    public static void o(Context context, int i) {
        try {
            context.getApplicationContext().getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{Long.toString(i)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
