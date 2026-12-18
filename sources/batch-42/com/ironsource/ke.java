package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ke {
    private final rf a;
    private final ConcurrentHashMap<String, Object> b;
    private final AtomicBoolean c;
    private final AtomicBoolean d;

    public class a implements Runnable {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ke.this.e(this.a);
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            ke.this.c.set(false);
        }
    }

    public static class b {
        public static volatile ke a = new ke(null);

        private b() {
        }
    }

    private ke() {
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.a = qm.S().f();
        this.b = new ConcurrentHashMap<>();
    }

    public /* synthetic */ ke(a aVar) {
        this();
    }

    private void a() {
        String strA = nv.a.a();
        if (strA != null) {
            HashMap map = new HashMap();
            map.put(je.D1, strA);
            HashMap map2 = new HashMap();
            map2.put(je.F1, map);
            Map<String, Object> map3 = new HashMap<>();
            map3.put(je.C1, map2);
            a(map3);
        }
    }

    private void a(Context context) {
        if (this.c.get()) {
            return;
        }
        try {
            this.c.set(true);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            this.c.set(false);
        }
    }

    private void a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof Boolean) {
                obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
            }
            this.b.put(str, obj);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private boolean a(String str) {
        return str != null && this.b.containsKey(str);
    }

    public static ke b() {
        return b.a;
    }

    private void d(Context context) {
        if (context == null || this.d.getAndSet(true)) {
            return;
        }
        a(je.L0, this.a.t(context));
        a(je.B, this.a.e());
        a(je.t, this.a.g());
        a(je.E, this.a.m());
        a(je.p, this.a.r(context));
        String adQualitySdkVersion = AdQualityBridge.getAdQualitySdkVersion();
        if (!TextUtils.isEmpty(adQualitySdkVersion)) {
            a(je.A1, adQualitySdkVersion);
        }
        String strP = this.a.p();
        if (strP != null) {
            a(je.F, strP.replaceAll("[^0-9/.]", VersionInfo.MAVEN_GROUP));
            a(je.I, strP);
        }
        a(je.a, String.valueOf(this.a.l()));
        String strJ = this.a.j(context);
        if (!TextUtils.isEmpty(strJ)) {
            a(je.O0, strJ);
        }
        String strE = a4.e(context);
        if (!TextUtils.isEmpty(strE)) {
            a(je.o, strE);
        }
        String strI = this.a.i(context);
        if (!TextUtils.isEmpty(strI)) {
            a(je.u0, strI);
        }
        a(je.f, context.getPackageName());
        a(je.v, String.valueOf(this.a.h(context)));
        a(je.a0, "2.0");
        a(je.b0, Long.valueOf(a4.f(context)));
        a(je.Z, Long.valueOf(a4.d(context)));
        a(je.d, a4.b(context));
        a(je.N, Integer.valueOf(w8.f(context)));
        a(je.X, w8.g(context));
        a(je.c1, hp.c(context));
        a(je.G, je.H);
        a("osArch", this.a.i());
        a("mThreshold", this.a.a(this.a.z(context)));
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        if (context == null) {
            return;
        }
        try {
            String strP = this.a.p(context);
            if (!TextUtils.isEmpty(strP)) {
                a("gaid", strP);
            }
            String strA = this.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            a(je.s, Boolean.valueOf(Boolean.parseBoolean(strA)));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private void f(Context context) {
        if (context == null) {
            return;
        }
        a(context);
        String strG = this.a.G(context);
        if (!TextUtils.isEmpty(strG)) {
            a(je.J0, strG);
        } else if (a(je.J0)) {
            b(je.J0);
        }
        a(je.M0, this.a.w(context));
        String strB = this.a.b(context);
        if (!TextUtils.isEmpty(strB)) {
            a(je.q, strB.toUpperCase(Locale.getDefault()));
        }
        a(je.r, this.a.I(context));
        String strB2 = this.a.b();
        if (!TextUtils.isEmpty(strB2)) {
            a(je.e1, strB2);
        }
        String strB3 = x8.b(context);
        if (!TextUtils.isEmpty(strB3) && !strB3.equals("none")) {
            a(je.j, strB3);
        }
        String strD = x8.d(context);
        if (!TextUtils.isEmpty(strD)) {
            a(je.k, strD);
        }
        a("vpn", Boolean.valueOf(x8.e(context)));
        String strN = this.a.n(context);
        if (!TextUtils.isEmpty(strN)) {
            a(je.V0, strN);
        }
        int iB = this.a.B(context);
        if (iB >= 0) {
            a(je.i1, Integer.valueOf(iB));
        }
        a(je.j1, this.a.D(context));
        a(je.k1, this.a.K(context));
        a(je.g0, Float.valueOf(this.a.m(context)));
        a(je.m, String.valueOf(this.a.o()));
        a(je.Q, Integer.valueOf(this.a.d()));
        a(je.P, Integer.valueOf(this.a.k()));
        a(je.W0, String.valueOf(this.a.j()));
        a(je.f1, String.valueOf(this.a.q()));
        a(je.Z0, Integer.valueOf(w8.b(context)));
        a(je.a1, Integer.valueOf(w8.c(context)));
        a(je.S, Boolean.valueOf(this.a.c()));
        a(je.g, Boolean.valueOf(this.a.J(context)));
        a(je.h, Integer.valueOf(this.a.l(context)));
        a(je.b, Boolean.valueOf(this.a.c(context)));
        a(je.J, Boolean.valueOf(this.a.d(context)));
        a(je.O, Boolean.valueOf(this.a.f()));
        a(je.Y, String.valueOf(this.a.h()));
        a(je.e, Integer.valueOf(this.a.y(context)));
        a(je.X0, Boolean.valueOf(this.a.q(context)));
        a(je.c, this.a.f(context));
        a(je.c0, this.a.t());
        y yVar = new y(qm.S().k());
        HashMap map = new HashMap();
        yVar.a(map);
        a(je.C0, map);
        a(je.K, ConfigFile.getConfigFile().getPluginType());
        a(je.L, ConfigFile.getConfigFile().getPluginVersion());
        a(je.M, ConfigFile.getConfigFile().getPluginFrameworkVersion());
    }

    public void a(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        try {
            Object obj = this.b.get(str);
            if (!(obj instanceof JSONArray)) {
                a(str, (Object) jSONArray);
                return;
            }
            JSONArray jSONArray2 = (JSONArray) obj;
            for (int i = 0; i < jSONArray.length(); i++) {
                jSONArray2.put(jSONArray.get(i));
            }
            a(str, (Object) jSONArray2);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public void a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Object obj = this.b.get(str);
            if (!(obj instanceof JSONObject)) {
                a(str, (Object) jSONObject);
                return;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
            }
            a(str, (Object) jSONObject2);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public void a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                if (map.containsKey(str)) {
                    a(str, map.get(str));
                }
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public JSONObject b(Context context) throws JSONException {
        f(context);
        return new JSONObject(me.a(this.b));
    }

    public void b(String str) {
        if (str == null) {
            return;
        }
        try {
            this.b.remove(str);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public void b(String str, Object obj) {
        a(str, obj);
    }

    public void c(Context context) {
        try {
            d(context);
            f(context);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }
}
