package l8;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: DownloadFileUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g {

    /* JADX INFO: compiled from: DownloadFileUtils.java */
    public class a extends PictureThreadUtils.d<String> {
        public final /* synthetic */ String h;
        public final /* synthetic */ Context i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f25j;
        public final /* synthetic */ c8.d k;

        public a(String str, Context context, String str2, c8.d dVar) {
            this.h = str;
            this.i = context;
            this.f25j = str2;
            this.k = dVar;
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public String g() {
            Uri uriInsert;
            InputStream inputStreamA;
            try {
                ContentValues contentValues = new ContentValues();
                String strG = s.g(Long.valueOf(System.currentTimeMillis()));
                if (x7.d.d(this.h)) {
                    contentValues.put("_display_name", d.c("AUD_"));
                    contentValues.put("mime_type", (TextUtils.isEmpty(this.h) || this.h.startsWith("video") || this.h.startsWith("image")) ? "audio/mpeg" : this.h);
                    if (l.e()) {
                        contentValues.put("datetaken", strG);
                        contentValues.put("relative_path", Environment.DIRECTORY_MUSIC);
                    } else {
                        contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : new File(h.b(this.i, 3))).getAbsolutePath() + File.separator + d.c("AUD_") + ".amr");
                    }
                    uriInsert = this.i.getContentResolver().insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
                } else if (x7.d.i(this.h)) {
                    contentValues.put("_display_name", d.c("VID_"));
                    contentValues.put("mime_type", (TextUtils.isEmpty(this.h) || this.h.startsWith("audio") || this.h.startsWith("image")) ? "video/mp4" : this.h);
                    if (l.e()) {
                        contentValues.put("datetaken", strG);
                        contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
                    } else {
                        contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) : new File(h.b(this.i, 2))).getAbsolutePath() + File.separator + d.c("VID_") + ".mp4");
                    }
                    uriInsert = this.i.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                } else {
                    contentValues.put("_display_name", d.c("IMG_"));
                    contentValues.put("mime_type", (TextUtils.isEmpty(this.h) || this.h.startsWith("audio") || this.h.startsWith("video")) ? "image/jpeg" : this.h);
                    if (l.e()) {
                        contentValues.put("datetaken", strG);
                        contentValues.put("relative_path", "DCIM/Camera");
                    } else if (x7.d.f(this.h) || x7.d.m(this.f25j)) {
                        contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) : new File(h.b(this.i, 1))).getAbsolutePath() + File.separator + d.c("IMG_") + ".gif");
                    }
                    uriInsert = this.i.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                }
                if (uriInsert == null) {
                    return null;
                }
                if (x7.d.g(this.f25j)) {
                    inputStreamA = new URL(this.f25j).openStream();
                } else {
                    inputStreamA = x7.d.c(this.f25j) ? w7.e.a(this.i, Uri.parse(this.f25j)) : new FileInputStream(this.f25j);
                }
                if (k.q(inputStreamA, w7.e.b(this.i, uriInsert))) {
                    return k.h(this.i, uriInsert);
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(String str) {
            PictureThreadUtils.d(this);
            c8.d dVar = this.k;
            if (dVar != null) {
                dVar.a(str);
            }
        }
    }

    public static void a(Context context, String str, String str2, c8.d<String> dVar) {
        PictureThreadUtils.h(new a(str2, context, str, dVar));
    }
}
