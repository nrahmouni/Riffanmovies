package u1;

import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseSkuDetailsWrapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class l {
    public static l h;
    public final Class<?> a;
    public final Class<?> b;
    public final Method c;
    public final Method d;
    public final Method e;
    public final Method f;
    public static final a g = new a(null);
    public static final AtomicBoolean i = new AtomicBoolean(false);

    /* JADX INFO: compiled from: InAppPurchaseSkuDetailsWrapper.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final void a() {
            Class<?> clsA = m.a("com.android.billingclient.api.SkuDetailsParams");
            Class<?> clsA2 = m.a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (clsA == null || clsA2 == null) {
                return;
            }
            Method methodD = m.d(clsA, "newBuilder", new Class[0]);
            Method methodD2 = m.d(clsA2, "setType", String.class);
            Method methodD3 = m.d(clsA2, "setSkusList", List.class);
            Method methodD4 = m.d(clsA2, "build", new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null) {
                return;
            }
            l.c(new l(clsA, clsA2, methodD, methodD2, methodD3, methodD4));
        }

        public final l b() {
            if (l.a().get()) {
                return l.b();
            }
            a();
            l.a().set(true);
            return l.b();
        }
    }

    public l(Class<?> cls, Class<?> cls2, Method method, Method method2, Method method3, Method method4) {
        p.g(cls, "skuDetailsParamsClazz");
        p.g(cls2, "builderClazz");
        p.g(method, "newBuilderMethod");
        p.g(method2, "setTypeMethod");
        p.g(method3, "setSkusListMethod");
        p.g(method4, "buildMethod");
        this.a = cls;
        this.b = cls2;
        this.c = method;
        this.d = method2;
        this.e = method3;
        this.f = method4;
    }

    public static final /* synthetic */ AtomicBoolean a() {
        if (g2.a.d(l.class)) {
            return null;
        }
        try {
            return i;
        } catch (Throwable th2) {
            g2.a.b(th2, l.class);
            return null;
        }
    }

    public static final /* synthetic */ l b() {
        if (g2.a.d(l.class)) {
            return null;
        }
        try {
            return h;
        } catch (Throwable th2) {
            g2.a.b(th2, l.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(l lVar) {
        if (g2.a.d(l.class)) {
            return;
        }
        try {
            h = lVar;
        } catch (Throwable th2) {
            g2.a.b(th2, l.class);
        }
    }

    public final Object d(String str, List<String> list) {
        Object objE;
        Object objE2;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            m mVar = m.a;
            Object objE3 = m.e(this.a, this.c, null, new Object[0]);
            if (objE3 != null && (objE = m.e(this.b, this.d, objE3, str)) != null && (objE2 = m.e(this.b, this.e, objE, list)) != null) {
                return m.e(this.b, this.f, objE2, new Object[0]);
            }
            return null;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final Class<?> e() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            return this.a;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }
}
