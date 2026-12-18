package l8;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.luck.picture.lib.thread.PictureThreadUtils;

/* JADX INFO: compiled from: ToastUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class r {
    public static long a;
    public static String b;

    /* JADX INFO: compiled from: ToastUtils.java */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextB = v7.b.c().b();
            if (contextB == null) {
                contextB = this.a.getApplicationContext();
            }
            Toast.makeText(contextB, this.b, 0).show();
            String unused = r.b = this.b;
        }
    }

    public static boolean b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - a < 1000) {
            return true;
        }
        a = jCurrentTimeMillis;
        return false;
    }

    public static void c(Context context, String str) {
        if (b() && TextUtils.equals(str, b)) {
            return;
        }
        Context contextB = v7.b.c().b();
        if (contextB == null) {
            contextB = context.getApplicationContext();
        }
        if (PictureThreadUtils.m()) {
            Toast.makeText(contextB, str, 0).show();
            b = str;
        } else {
            PictureThreadUtils.n(new a(context, str));
        }
    }
}
