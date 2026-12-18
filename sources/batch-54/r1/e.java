package r1;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import o1.t;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: CodelessManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {
    public static SensorManager c;
    public static l d;
    public static String e;
    public static volatile boolean h;
    public static final e a = new e();
    public static final m b = new m();
    public static final AtomicBoolean f = new AtomicBoolean(true);
    public static final AtomicBoolean g = new AtomicBoolean(false);

    public final boolean i() {
        g2.a.d(this);
        return false;
    }

    public static final void d(String str) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            com.facebook.internal.b bVarE = com.facebook.internal.b.f.e(t.l());
            JSONArray jSONArray = new JSONArray();
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            jSONArray.put(str2);
            if ((bVarE == null ? null : bVarE.h()) != null) {
                jSONArray.put(bVarE.h());
            } else {
                jSONArray.put("");
            }
            jSONArray.put("0");
            jSONArray.put(w1.g.f() ? "1" : "0");
            Locale localeY = j0.y();
            jSONArray.put(localeY.getLanguage() + '_' + ((Object) localeY.getCountry()));
            String string = jSONArray.toString();
            p.f(string, "extInfoArray.toString()");
            bundle.putString("device_session_id", g());
            bundle.putString("extinfo", string);
            GraphRequest.c cVar = GraphRequest.n;
            v vVar = v.a;
            boolean z = true;
            String str3 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
            p.f(str3, "java.lang.String.format(locale, format, *args)");
            JSONObject jSONObjectC = cVar.B(null, str3, bundle, null).k().c();
            AtomicBoolean atomicBoolean = g;
            if (jSONObjectC == null || !jSONObjectC.optBoolean("is_app_indexing_enabled", false)) {
                z = false;
            }
            atomicBoolean.set(z);
            if (atomicBoolean.get()) {
                l lVar = d;
                if (lVar != null) {
                    lVar.h();
                }
            } else {
                e = null;
            }
            h = false;
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final void e() {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            f.set(false);
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final void f() {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            f.set(true);
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final String g() {
        if (g2.a.d(e.class)) {
            return null;
        }
        try {
            if (e == null) {
                e = UUID.randomUUID().toString();
            }
            String str = e;
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return null;
        }
    }

    public static final boolean h() {
        if (g2.a.d(e.class)) {
            return false;
        }
        try {
            return g.get();
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return false;
        }
    }

    public static final void j(Activity activity) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            p.g(activity, "activity");
            g.f.a().f(activity);
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final void k(Activity activity) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            p.g(activity, "activity");
            if (f.get()) {
                g.f.a().h(activity);
                l lVar = d;
                if (lVar != null) {
                    lVar.l();
                }
                SensorManager sensorManager = c;
                if (sensorManager == null) {
                    return;
                }
                sensorManager.unregisterListener(b);
            }
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final void l(Activity activity) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            p.g(activity, "activity");
            if (f.get()) {
                g.f.a().e(activity);
                Context applicationContext = activity.getApplicationContext();
                final String strM = t.m();
                final q qVarF = FetchedAppSettingsManager.f(strM);
                if (p.b(qVarF == null ? null : Boolean.valueOf(qVarF.b()), Boolean.TRUE) || a.i()) {
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    if (sensorManager == null) {
                        return;
                    }
                    c = sensorManager;
                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                    l lVar = new l(activity);
                    d = lVar;
                    m mVar = b;
                    mVar.a(new m.b() { // from class: r1.c
                        @Override // r1.m.b
                        public final void a() {
                            e.m(qVarF, strM);
                        }
                    });
                    sensorManager.registerListener(mVar, defaultSensor, 2);
                    if (qVarF != null && qVarF.b()) {
                        lVar.h();
                    }
                }
                e eVar = a;
                if (!eVar.i() || g.get()) {
                    return;
                }
                eVar.c(strM);
            }
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final void m(q qVar, String str) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            p.g(str, "$appId");
            boolean z = qVar != null && qVar.b();
            boolean z2 = t.s();
            if (z && z2) {
                a.c(str);
            }
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public static final void n(boolean z) {
        if (g2.a.d(e.class)) {
            return;
        }
        try {
            g.set(z);
        } catch (Throwable th) {
            g2.a.b(th, e.class);
        }
    }

    public final void c(final String str) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (h) {
                return;
            }
            h = true;
            t.t().execute(new Runnable() { // from class: r1.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.d(str);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
