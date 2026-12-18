package u1;

import android.content.Context;
import androidx.annotation.RestrictTo;
import fi.y;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseBillingClientWrapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class h {
    public static h u;
    public final Context a;
    public final Object b;
    public final Class<?> c;
    public final Class<?> d;
    public final Class<?> e;
    public final Class<?> f;
    public final Class<?> g;
    public final Class<?> h;
    public final Class<?> i;
    public final Method j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f57k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f58l;
    public final Method m;
    public final Method n;
    public final Method o;
    public final Method p;
    public final l q;
    public final Set<String> r;
    public static final b s = new b(null);
    public static final AtomicBoolean t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final AtomicBoolean f55v = new AtomicBoolean(false);
    public static final Map<String, JSONObject> w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Map<String, JSONObject> f56x = new ConcurrentHashMap();

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapper.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }

        public final synchronized h c(Context context) {
            p.g(context, "context");
            if (h.f().get()) {
                return h.g();
            }
            b(context);
            h.f().set(true);
            return h.g();
        }

        public final Object a(Context context, Class<?> cls) {
            Object objE;
            Object objE2;
            Object objE3;
            Class clsA = m.a("com.android.billingclient.api.BillingClient$Builder");
            Class clsA2 = m.a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (clsA == null || clsA2 == null) {
                return null;
            }
            Method methodD = m.d(cls, "newBuilder", new Class[]{Context.class});
            Method methodD2 = m.d(clsA, "enablePendingPurchases", new Class[0]);
            Method methodD3 = m.d(clsA, "setListener", new Class[]{clsA2});
            Method methodD4 = m.d(clsA, "build", new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || (objE = m.e(cls, methodD, null, new Object[]{context})) == null || (objE2 = m.e(clsA, methodD3, objE, new Object[]{Proxy.newProxyInstance(clsA2.getClassLoader(), new Class[]{clsA2}, new d())})) == null || (objE3 = m.e(clsA, methodD2, objE2, new Object[0])) == null) {
                return null;
            }
            return m.e(clsA, methodD4, objE3, new Object[0]);
        }

        public final void b(Context context) {
            l lVarB = l.g.b();
            if (lVarB == null) {
                return;
            }
            Class<?> clsA = m.a("com.android.billingclient.api.BillingClient");
            Class clsA2 = m.a("com.android.billingclient.api.Purchase");
            Class clsA3 = m.a("com.android.billingclient.api.Purchase$PurchasesResult");
            Class clsA4 = m.a("com.android.billingclient.api.SkuDetails");
            Class clsA5 = m.a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class clsA6 = m.a("com.android.billingclient.api.SkuDetailsResponseListener");
            Class clsA7 = m.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsA == null || clsA3 == null || clsA2 == null || clsA4 == null || clsA6 == null || clsA5 == null || clsA7 == null) {
                return;
            }
            Method methodD = m.d(clsA, "queryPurchases", new Class[]{String.class});
            Method methodD2 = m.d(clsA3, "getPurchasesList", new Class[0]);
            Method methodD3 = m.d(clsA2, "getOriginalJson", new Class[0]);
            Method methodD4 = m.d(clsA4, "getOriginalJson", new Class[0]);
            Method methodD5 = m.d(clsA5, "getOriginalJson", new Class[0]);
            Method methodD6 = m.d(clsA, "querySkuDetailsAsync", new Class[]{lVarB.e(), clsA6});
            Method methodD7 = m.d(clsA, "queryPurchaseHistoryAsync", new Class[]{String.class, clsA7});
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null) {
                return;
            }
            Object objA = a(context, clsA);
            if (objA == null) {
                return;
            }
            h.m(new h(context, objA, clsA, clsA3, clsA2, clsA4, clsA5, clsA6, clsA7, methodD, methodD2, methodD3, methodD4, methodD5, methodD6, methodD7, lVarB, null));
            h hVarG = h.g();
            if (hVarG == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
            }
            h.n(hVarG);
        }

        public final Map<String, JSONObject> d() {
            return h.h();
        }

        public final Map<String, JSONObject> e() {
            return h.k();
        }

        public final AtomicBoolean f() {
            return h.l();
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapper.kt */
    public final class c implements InvocationHandler {
        public Runnable a;
        public final /* synthetic */ h b;

        public c(h hVar, Runnable runnable) {
            p.g(hVar, "this$0");
            p.g(runnable, "runnable");
            this.b = hVar;
            this.a = runnable;
        }

        public final void a(List<?> list) {
            if (g2.a.d(this)) {
                return;
            }
            try {
                for (Object obj : list) {
                    try {
                        m mVar = m.a;
                        Object objE = m.e(h.i(this.b), h.c(this.b), obj, new Object[0]);
                        String str = objE instanceof String ? (String) objE : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            jSONObject.put("packageName", h.b(this.b).getPackageName());
                            if (jSONObject.has("productId")) {
                                String string = jSONObject.getString("productId");
                                h.e(this.b).add(string);
                                Map<String, JSONObject> mapD = h.s.d();
                                p.f(string, "skuID");
                                mapD.put(string, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.a.run();
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            if (g2.a.d(this)) {
                return null;
            }
            try {
                p.g(obj, "proxy");
                p.g(method, "method");
                if (p.b(method.getName(), "onPurchaseHistoryResponse")) {
                    if (objArr == null) {
                        obj2 = null;
                    } else {
                        obj2 = objArr[1];
                    }
                    if (obj2 != null && (obj2 instanceof List)) {
                        a((List) obj2);
                    }
                }
                return null;
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapper.kt */
    public final class e implements InvocationHandler {
        public Runnable a;
        public final /* synthetic */ h b;

        public e(h hVar, Runnable runnable) {
            p.g(hVar, "this$0");
            p.g(runnable, "runnable");
            this.b = hVar;
            this.a = runnable;
        }

        public final void a(List<?> list) {
            if (g2.a.d(this)) {
                return;
            }
            try {
                p.g(list, "skuDetailsObjectList");
                for (Object obj : list) {
                    try {
                        m mVar = m.a;
                        Object objE = m.e(h.j(this.b), h.d(this.b), obj, new Object[0]);
                        String str = objE instanceof String ? (String) objE : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has("productId")) {
                                String string = jSONObject.getString("productId");
                                Map<String, JSONObject> mapE = h.s.e();
                                p.f(string, "skuID");
                                mapE.put(string, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.a.run();
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            if (g2.a.d(this)) {
                return null;
            }
            try {
                p.g(obj, "proxy");
                p.g(method, "m");
                if (p.b(method.getName(), "onSkuDetailsResponse")) {
                    if (objArr == null) {
                        obj2 = null;
                    } else {
                        obj2 = objArr[1];
                    }
                    if (obj2 != null && (obj2 instanceof List)) {
                        a((List) obj2);
                    }
                }
                return null;
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        }
    }

    public h(Context context, Object obj, Class<?> cls, Class<?> cls2, Class<?> cls3, Class<?> cls4, Class<?> cls5, Class<?> cls6, Class<?> cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, l lVar) {
        this.a = context;
        this.b = obj;
        this.c = cls;
        this.d = cls2;
        this.e = cls3;
        this.f = cls4;
        this.g = cls5;
        this.h = cls6;
        this.i = cls7;
        this.j = method;
        this.f57k = method2;
        this.f58l = method3;
        this.m = method4;
        this.n = method5;
        this.o = method6;
        this.p = method7;
        this.q = lVar;
        this.r = new CopyOnWriteArraySet();
    }

    public /* synthetic */ h(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, l lVar, wh.i iVar) {
        this(context, obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, lVar);
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapper.kt */
    public static final class a implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                p.g(obj, "proxy");
                p.g(method, "m");
                if (p.b(method.getName(), "onBillingSetupFinished")) {
                    h.s.f().set(true);
                } else {
                    String name = method.getName();
                    p.f(name, "m.name");
                    if (y.A(name, "onBillingServiceDisconnected", false, 2, null)) {
                        h.s.f().set(false);
                    }
                }
                return null;
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapper.kt */
    public static final class d implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                p.g(obj, "proxy");
                p.g(method, "m");
                return null;
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        }
    }

    public static final /* synthetic */ Context b(h hVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return hVar.a;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Method c(h hVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return hVar.n;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Method d(h hVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return hVar.m;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Set e(h hVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return hVar.r;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean f() {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return t;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ h g() {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return u;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Map h() {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return w;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Class i(h hVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return hVar.g;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Class j(h hVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return hVar.f;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Map k() {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return f56x;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean l() {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            return f55v;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ void m(h hVar) {
        if (g2.a.d(h.class)) {
            return;
        }
        try {
            u = hVar;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
        }
    }

    public static final /* synthetic */ void n(h hVar) {
        if (g2.a.d(h.class)) {
            return;
        }
        try {
            hVar.t();
        } catch (Throwable th) {
            g2.a.b(th, h.class);
        }
    }

    public static final void q(h hVar, Runnable runnable) {
        if (g2.a.d(h.class)) {
            return;
        }
        try {
            p.g(hVar, "this$0");
            p.g(runnable, "$queryPurchaseHistoryRunnable");
            hVar.s("inapp", new ArrayList(hVar.r), runnable);
        } catch (Throwable th) {
            g2.a.b(th, h.class);
        }
    }

    public final void o(String str, Runnable runnable) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(str, "skuType");
            p.g(runnable, "querySkuRunnable");
            m mVar = m.a;
            Object objE = m.e(this.d, this.f57k, m.e(this.c, this.j, this.b, new Object[]{"inapp"}), new Object[0]);
            List list = objE instanceof List ? (List) objE : null;
            if (list == null) {
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    m mVar2 = m.a;
                    Object objE2 = m.e(this.e, this.f58l, obj, new Object[0]);
                    String str2 = objE2 instanceof String ? (String) objE2 : null;
                    if (str2 != null) {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            arrayList.add(string);
                            Map<String, JSONObject> map = w;
                            p.f(string, "skuID");
                            map.put(string, jSONObject);
                        }
                    }
                }
                s(str, arrayList, runnable);
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void p(String str, Runnable runnable) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(str, "skuType");
            p.g(runnable, "queryPurchaseHistoryRunnable");
            r(str, new g(this, runnable));
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void r(String str, Runnable runnable) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(this.i.getClassLoader(), new Class[]{this.i}, new c(this, runnable));
            m mVar = m.a;
            m.e(this.c, this.p, this.b, new Object[]{str, objNewProxyInstance});
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void s(String str, List<String> list, Runnable runnable) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(this.h.getClassLoader(), new Class[]{this.h}, new e(this, runnable));
            Object objD = this.q.d(str, list);
            m mVar = m.a;
            m.e(this.c, this.o, this.b, new Object[]{objD, objNewProxyInstance});
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void t() {
        Method methodD;
        if (g2.a.d(this)) {
            return;
        }
        try {
            Class clsA = m.a("com.android.billingclient.api.BillingClientStateListener");
            if (clsA == null || (methodD = m.d(this.c, "startConnection", new Class[]{clsA})) == null) {
                return;
            }
            m.e(this.c, methodD, this.b, new Object[]{Proxy.newProxyInstance(clsA.getClassLoader(), new Class[]{clsA}, new a())});
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
