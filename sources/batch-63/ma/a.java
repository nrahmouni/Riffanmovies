package ma;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: BaseLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<D> implements d<D> {
    public final int a = 20;
    public String b;
    public la.a c;

    @Override // ma.d
    public <D> List<D> a(String str, Class<D> cls) {
        return null;
    }

    @Override // ma.d
    public boolean b(String str, D d) {
        return false;
    }

    public final void c(Context context) {
        File file = new File(this.b);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            this.c = la.a.s(file, la.d.c(context), 1, 20971520L);
            System.out.println("......create DiskLruCache......");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String d(String str) {
        la.d.e(str, "key can't be null");
        return ka.c.b("cache_" + str);
    }

    public a(String str, Context context) {
        this.b = str;
        c(context);
    }
}
