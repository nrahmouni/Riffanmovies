package ka;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mgs.carparking.widgets.cache.model.Type;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public static volatile a c;
    public final ma.c a;
    public final Handler b = new Handler(Looper.getMainLooper());

    public static <D> ma.d<D> a(String str, Context context, Type type) {
        la.d.e(str, "path can't be null");
        return c(context).d().a(str, type);
    }

    public static <D> ma.d<D> b(String str, Context context) {
        return a(str, context, Type.NORMAL);
    }

    public static a c(Context context) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(context.getApplicationContext());
                }
            }
        }
        return c;
    }

    public ma.c d() {
        return this.a;
    }

    public a(Context context) {
        this.a = new ma.c(context);
    }

    public static b e(Context context) {
        return d.d().b(context);
    }
}
