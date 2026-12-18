package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: Global.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class k {
    private static volatile String o = "";
    private final String a;
    private final m b;
    private Context c;
    private x d;
    private JSONObject e;
    private List<String> f;
    private List<String> g;
    private volatile c h;
    private volatile l i;
    private volatile d j;
    private volatile j k;
    private volatile s l;
    private volatile boolean m = true;
    private volatile o n;

    public void a(Context context) {
        this.c = context;
    }

    public String t() {
        return "event_table";
    }

    public void a(x xVar) {
        this.d = xVar;
    }

    public x b() {
        x xVar = this.d;
        if (xVar != null) {
            return xVar;
        }
        x xVarA = new x.b().a();
        this.d = xVarA;
        return xVarA;
    }

    public Context c() {
        return this.c;
    }

    public c d() {
        if (y.b(this.h)) {
            synchronized (k.class) {
                if (y.b(this.h)) {
                    String strT = t();
                    this.h = new c(new b(c(), e(), strT), strT);
                }
            }
        }
        return this.h;
    }

    public d f() {
        if (y.b(this.j)) {
            this.j = b().h;
        }
        return this.j;
    }

    public l g() {
        if (y.b(this.i)) {
            synchronized (k.class) {
                if (y.b(this.i)) {
                    this.i = new q(new g(d(), p()));
                }
            }
        }
        return this.i;
    }

    public j h() {
        if (y.b(this.k)) {
            synchronized (k.class) {
                if (y.b(this.k)) {
                    this.k = new j();
                }
            }
        }
        return this.k;
    }

    public o m() {
        if (y.b(this.n)) {
            synchronized (k.class) {
                if (y.b(this.n)) {
                    this.n = new o(k(), n(), r(), q());
                }
            }
        }
        return this.n;
    }

    public JSONObject o() {
        JSONObject jSONObject = this.e;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.e = jSONObject2;
        return jSONObject2;
    }

    public s p() {
        if (y.b(this.l)) {
            synchronized (k.class) {
                if (y.b(this.l)) {
                    this.l = new s(this);
                }
            }
        }
        return this.l;
    }

    public String s() {
        if (!TextUtils.isEmpty(o)) {
            return o;
        }
        String string = UUID.randomUUID().toString();
        o = string;
        return string;
    }

    public m u() {
        return this.b;
    }

    public String v() {
        return this.a;
    }

    public boolean w() {
        return this.m;
    }

    public String x() {
        if (!y.b(this.c) && !y.b(this.d)) {
            try {
                p().j();
                this.m = false;
                if (TextUtils.isEmpty(o)) {
                    o = UUID.randomUUID().toString();
                }
                return o;
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "start error", e);
                }
                this.m = true;
            }
        }
        return "";
    }

    public k(String str, m mVar) {
        this.a = str;
        this.b = mVar;
    }

    public void a(JSONObject jSONObject) {
        this.e = jSONObject;
    }

    public String e() {
        if (TextUtils.isEmpty(v())) {
            return String.format("track_manager_%s.db", "default");
        }
        return String.format("track_manager_%s.db", v());
    }

    public int i() {
        if (b().a < 0) {
            return 50;
        }
        return b().a;
    }

    public int j() {
        return Math.max(b().e, 0);
    }

    public int k() {
        if (b().d <= 0) {
            return 2;
        }
        return b().d;
    }

    public int l() {
        return Math.max(b().b, 0);
    }

    public p n() {
        return b().g;
    }

    public int q() {
        return b().c;
    }

    public w r() {
        return b().i;
    }

    public boolean a(e eVar) {
        if (y.b(eVar)) {
            return false;
        }
        f fVar = b().j;
        if (y.a(fVar)) {
            try {
                return fVar.a(eVar);
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "event filter apply exception", e);
                }
            }
        }
        String strB = eVar.b();
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        List<String> list = this.g;
        if (list != null) {
            try {
                return !list.contains(strB);
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e2);
                }
            }
        }
        List<String> list2 = this.f;
        if (list2 != null) {
            try {
                return list2.contains(strB);
            } catch (Exception e3) {
                if (a.a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e3);
                }
            }
        }
        return true;
    }

    public boolean a() throws IllegalStateException {
        if (!y.b(b())) {
            if (!y.b(f())) {
                if (!y.b(r())) {
                    if (!y.b(n()) && !y.b(n().b())) {
                        if (TextUtils.isEmpty(n().c())) {
                            throw new IllegalStateException("report url is null");
                        }
                        return true;
                    }
                    throw new IllegalStateException("networkStackConfig or stack can not be null");
                }
                throw new IllegalStateException("responseHandler can not be null");
            }
            throw new IllegalStateException("decorate can not be null");
        }
        throw new IllegalStateException("config can not be null");
    }
}
