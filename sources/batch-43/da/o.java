package da;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import com.esmoviecine.movie_es.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: ImgUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o {
    public static final o a = new o();

    public static final void c(Activity activity, Bitmap bitmap) {
        String str;
        wh.p.g(activity, "context");
        if (bitmap == null) {
            ak.p.b("地址为空");
            return;
        }
        String str2 = Build.BRAND;
        if (wh.p.b(str2, "xiaomi")) {
            str = Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera/";
        } else if (wh.p.b(str2, "Huawei")) {
            str = Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera/";
        } else {
            str = Environment.getExternalStorageDirectory().getPath() + "/DCIM/";
        }
        File file = new File(str, System.currentTimeMillis() + ".jpg");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            boolean zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            activity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
            if (zCompress) {
                activity.runOnUiThread(new Runnable() { // from class: da.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.d();
                    }
                });
            } else {
                activity.runOnUiThread(new Runnable() { // from class: da.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.e();
                    }
                });
            }
        } catch (IOException e2) {
            ak.p.b("保存图片找不到文件夹");
            e2.printStackTrace();
        }
    }

    public static final void d() {
        ak.p.b(ak.r.a().getResources().getString(R.string.str_save_sucess));
    }

    public static final void e() {
        ak.p.b(ak.r.a().getResources().getString(R.string.str_save_fail));
    }
}
