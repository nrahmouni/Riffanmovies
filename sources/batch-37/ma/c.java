package ma;

import android.content.Context;
import com.mgs.carparking.widgets.cache.model.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LoaderFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c {
    public final Context a;
    public final Map<String, d> b = new HashMap();
    public final Map<String, d> c = new HashMap();

    public synchronized <D> d<D> a(String str, Type type) {
        return b(str, type);
    }

    public final synchronized <D> d<D> b(String str, Type type) {
        d<D> dVarC = c(str, type);
        if (dVarC != null) {
            return dVarC;
        }
        d<D> eVar = null;
        int i = a.a[type.ordinal()];
        if (i == 1) {
            eVar = new e<>(str, this.a);
            this.b.put(str, eVar);
        } else if (i == 2) {
            eVar = new b<>(str, this.a);
            this.c.put(str, eVar);
        }
        return eVar;
    }

    /* JADX INFO: compiled from: LoaderFactory.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Type.values().length];
            a = iArr;
            try {
                iArr[Type.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Type.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final <D> d<D> c(String str, Type type) {
        int i = a.a[type.ordinal()];
        if (i == 1) {
            return this.b.get(str);
        }
        if (i != 2) {
            return null;
        }
        return this.c.get(str);
    }

    public c(Context context) {
        this.a = context.getApplicationContext();
    }
}
