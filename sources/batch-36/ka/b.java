package ka;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: CacheManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b {
    public String a;
    public final Context b;
    public final a c;

    public synchronized <D> List<D> b(String str, Class<D> cls) {
        return a().a(str, cls);
    }

    public synchronized <D> boolean d(String str, D d) {
        la.d.e(d, "cache data can't be null");
        return a().b(str, d);
    }

    public final ma.d<Object> a() {
        ma.d<Object> dVarB = a.b(this.a, this.b);
        if (dVarB != null) {
            return dVarB;
        }
        throw new IllegalArgumentException("Unknown type obj . can't be save or nonsupport this type cache!");
    }

    public b c(String str) {
        this.a = str;
        return this;
    }

    public b(Context context) {
        this.b = context;
        this.c = a.c(context);
        if (TextUtils.isEmpty(this.a)) {
            this.a = la.d.d(context);
        }
    }
}
