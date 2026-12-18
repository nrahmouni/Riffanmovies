package u1;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a {
    public static final a a = new a();
    public static final String b = a.class.getCanonicalName();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static Boolean d;
    public static Boolean e;
    public static ServiceConnection f;
    public static Application.ActivityLifecycleCallbacks g;
    public static Intent h;
    public static Object i;

    /* JADX INFO: renamed from: u1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.kt */
    public static final class ServiceConnectionC0037a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            p.g(componentName, "name");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            p.g(componentName, "name");
            p.g(iBinder, "service");
            a aVar = a.a;
            i iVar = i.a;
            a.i = i.a(t.l(), iBinder);
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.kt */
    public static final class b implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            p.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            p.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            p.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            p.g(activity, "activity");
            p.g(bundle, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            p.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            p.g(activity, "activity");
            try {
                t.t().execute(new Runnable() { // from class: u1.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b.c();
                    }
                });
            } catch (Exception unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            p.g(activity, "activity");
            try {
                if (p.b(a.e, Boolean.TRUE) && p.b(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                    t.t().execute(new Runnable() { // from class: u1.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.b.d();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }

        public static final void c() {
            Context contextL = t.l();
            i iVar = i.a;
            ArrayList<String> arrayListI = i.i(contextL, a.i);
            a aVar = a.a;
            aVar.f(contextL, arrayListI, false);
            aVar.f(contextL, i.j(contextL, a.i), true);
        }

        public static final void d() {
            Context contextL = t.l();
            i iVar = i.a;
            ArrayList<String> arrayListI = i.i(contextL, a.i);
            if (arrayListI.isEmpty()) {
                arrayListI = i.g(contextL, a.i);
            }
            a.a.f(contextL, arrayListI, false);
        }
    }

    public static final void g() {
        a aVar = a;
        aVar.e();
        if (!p.b(d, Boolean.FALSE) && w1.h.c()) {
            aVar.h();
        }
    }

    public final void e() {
        if (d != null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(m.a("com.android.vending.billing.IInAppBillingService$Stub") != null);
        d = boolValueOf;
        if (p.b(boolValueOf, Boolean.FALSE)) {
            return;
        }
        e = Boolean.valueOf(m.a("com.android.billingclient.api.ProxyBillingActivity") != null);
        i.b();
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
        p.f(intent, "Intent(\"com.android.vending.billing.InAppBillingService.BIND\")\n            .setPackage(\"com.android.vending\")");
        h = intent;
        f = new ServiceConnectionC0037a();
        g = new b();
    }

    public final void h() {
        if (c.compareAndSet(false, true)) {
            Context contextL = t.l();
            if (contextL instanceof Application) {
                Application application = (Application) contextL;
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = g;
                if (activityLifecycleCallbacks == null) {
                    p.y("callbacks");
                    throw null;
                }
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                Intent intent = h;
                if (intent == null) {
                    p.y("intent");
                    throw null;
                }
                ServiceConnection serviceConnection = f;
                if (serviceConnection != null) {
                    contextL.bindService(intent, serviceConnection, 1);
                } else {
                    p.y("serviceConnection");
                    throw null;
                }
            }
        }
    }

    public final void f(Context context, ArrayList<String> arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            try {
                String string = new JSONObject(str).getString("productId");
                p.f(string, "sku");
                p.f(str, "purchase");
                map.put(string, str);
                arrayList2.add(string);
            } catch (JSONException e2) {
                Log.e(b, "Error parsing in-app purchase data.", e2);
            }
        }
        i iVar = i.a;
        for (Map.Entry<String, String> entry : i.k(context, arrayList2, i, z).entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String str2 = (String) map.get(key);
            if (str2 != null) {
                w1.h.f(str2, value, z);
            }
        }
    }
}
