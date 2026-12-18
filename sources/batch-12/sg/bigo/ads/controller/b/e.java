package sg.bigo.ads.controller.b;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.n;
import sg.bigo.ads.api.a.o;
import sg.bigo.ads.api.core.l;
import sg.bigo.ads.api.core.m;
import sg.bigo.ads.api.core.s;
import sg.bigo.ads.api.core.t;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class e extends sg.bigo.ads.common.e implements sg.bigo.ads.api.a.h {
    public int A;
    public boolean B;
    public String C;
    public String D;
    public m E;
    public sg.bigo.ads.api.a.g F;
    public n G;
    public o H;

    @Deprecated
    public String I;
    public Map<String, sg.bigo.ads.api.a.c> J;

    @Deprecated
    public String K;
    public String L;
    public c M;
    public int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private final sg.bigo.ads.api.a.b a;
    private int e;
    private int f;
    private String g;
    public sg.bigo.ads.common.a h;
    public sg.bigo.ads.common.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public sg.bigo.ads.common.s.a f23j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public sg.bigo.ads.common.a f24k;
    public long l;
    public boolean m;
    public long n;
    public int o;
    public String p;
    public String q;
    public int r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;

    @Deprecated
    public String y;
    public String z;

    public e(@NonNull Context context) {
        super(context);
        this.r = 1;
        this.E = new m();
        this.F = new l();
        this.G = new s();
        this.H = new t();
        this.J = new HashMap();
        this.M = new c();
        this.a = new b();
        this.S = 0;
        this.T = 0;
    }

    public static long E() {
        return r.a.a(30);
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.O = jSONObject.optInt("host_retry", 0);
            this.P = jSONObject.optInt("retry_times", 3);
            this.Q = jSONObject.optInt("retry_interval", 60);
            this.R = jSONObject.optInt("next_retry_interval", 7);
        } catch (JSONException unused) {
        }
    }

    public final int A() {
        return this.R;
    }

    public final void B() {
        L();
        K();
        M();
    }

    public final int C() {
        boolean z = Math.abs((r.b() / 1000) - this.l) > ((long) this.o);
        if (this.r == 0) {
            return z ? 4 : 5;
        }
        return z ? 3 : 2;
    }

    public final int D() {
        return this.A;
    }

    public final String F() {
        return this.z;
    }

    public final String G() {
        return this.L;
    }

    public final boolean H() {
        return this.m;
    }

    public final String I() {
        return this.C;
    }

    @NonNull
    public final n J() {
        return this.G;
    }

    public final sg.bigo.ads.common.a K() {
        if (this.h == null) {
            this.h = sg.bigo.ads.common.a.a;
        }
        if (this.h.a()) {
            sg.bigo.ads.common.n.d.a(0, new Runnable() { // from class: sg.bigo.ads.controller.b.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = e.this;
                    eVar.h = sg.bigo.ads.common.o.c.a(eVar.b);
                    e.this.a(0L);
                }
            });
        }
        return this.h;
    }

    public final sg.bigo.ads.common.a L() {
        if (this.i == null) {
            this.i = sg.bigo.ads.common.a.a;
        }
        if (this.i.a()) {
            sg.bigo.ads.common.n.d.a(0, new Runnable() { // from class: sg.bigo.ads.controller.b.e.2
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = e.this;
                    eVar.i = sg.bigo.ads.common.l.b.a(eVar.b);
                    e.this.a(0L);
                }
            });
        }
        return this.i;
    }

    public final sg.bigo.ads.common.a M() {
        if (this.f24k == null) {
            this.f24k = sg.bigo.ads.common.a.a;
        }
        if (this.f24k.a()) {
            sg.bigo.ads.common.n.d.a(0, new Runnable() { // from class: sg.bigo.ads.controller.b.e.3
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = e.this;
                    eVar.f24k = sg.bigo.ads.common.k.a.a(eVar.b);
                    e.this.a(0L);
                }
            });
        }
        return this.f24k;
    }

    public final boolean N() {
        return this.l != 0;
    }

    @Override // sg.bigo.ads.common.e
    public final String a() {
        return "bigoad_config.dat";
    }

    @Override // sg.bigo.ads.common.f
    public final void a(@NonNull Parcel parcel) {
        if (this.h == null) {
            this.h = sg.bigo.ads.common.a.a;
        }
        this.h.a(parcel);
        if (this.i == null) {
            this.i = sg.bigo.ads.common.a.a;
        }
        this.i.a(parcel);
        if (this.f23j == null) {
            this.f23j = new sg.bigo.ads.common.s.a(this.b);
        }
        this.f23j.a(parcel);
        parcel.writeInt(this.m ? 1 : 0);
        parcel.writeLong(this.n);
        parcel.writeInt(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeInt(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y);
        parcel.writeString(this.z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B ? 1 : 0);
        parcel.writeString(this.C);
        parcel.writeLong(this.l);
        this.E.a(parcel);
        parcel.writeString(this.D);
        this.F.a(parcel);
        parcel.writeString(this.I);
        Map<String, sg.bigo.ads.api.a.c> map = this.J;
        int size = map == null ? 0 : map.size();
        parcel.writeInt(size);
        if (size != 0) {
            for (Map.Entry<String, sg.bigo.ads.api.a.c> entry : map.entrySet()) {
                String key = entry.getKey();
                sg.bigo.ads.api.a.c value = entry.getValue();
                if (key == null || value == null) {
                    parcel.writeInt(0);
                } else {
                    sg.bigo.ads.common.n.a(parcel, value);
                    parcel.writeString(key);
                }
            }
        }
        parcel.writeString(this.K);
        this.G.a(parcel);
        this.H.a(parcel);
        parcel.writeString(this.L);
        sg.bigo.ads.common.n.a(parcel, this.M);
        parcel.writeInt(this.N);
        sg.bigo.ads.common.n.a(parcel, this.a);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        if (this.f24k == null) {
            this.f24k = sg.bigo.ads.common.a.a;
        }
        this.f24k.a(parcel);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        parcel.writeString(this.g);
    }

    public abstract void a(JSONObject jSONObject);

    @Override // sg.bigo.ads.common.f
    public final void b(@NonNull Parcel parcel) {
        this.h = new sg.bigo.ads.common.a(parcel);
        this.i = new sg.bigo.ads.common.a(parcel);
        this.f23j = new sg.bigo.ads.common.s.a(this.b, parcel);
        this.m = parcel.readInt() != 0;
        this.n = parcel.readLong();
        this.o = parcel.readInt();
        this.p = parcel.readString();
        this.q = parcel.readString();
        this.r = parcel.readInt();
        this.s = parcel.readString();
        this.t = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.x = parcel.readString();
        this.y = parcel.readString();
        this.z = parcel.readString();
        this.A = parcel.readInt();
        this.B = parcel.readInt() != 0;
        this.C = parcel.readString();
        this.l = parcel.readLong();
        if (parcel.dataAvail() > 0) {
            this.E.b(parcel);
        }
        if (parcel.dataAvail() > 0) {
            this.D = parcel.readString();
        }
        if (parcel.dataAvail() > 0) {
            this.F.b(parcel);
        }
        this.I = sg.bigo.ads.common.n.a(parcel, HttpUrl.FRAGMENT_ENCODE_SET);
        this.J = sg.bigo.ads.common.n.a(parcel, sg.bigo.ads.api.a.c.b, new HashMap());
        this.K = sg.bigo.ads.common.n.a(parcel, HttpUrl.FRAGMENT_ENCODE_SET);
        if (parcel.dataAvail() > 0) {
            this.G.b(parcel);
        }
        if (parcel.dataAvail() > 0) {
            this.H.b(parcel);
        }
        this.L = sg.bigo.ads.common.n.a(parcel, HttpUrl.FRAGMENT_ENCODE_SET);
        sg.bigo.ads.common.n.b(parcel, this.M);
        this.N = sg.bigo.ads.common.n.a(parcel, 0);
        sg.bigo.ads.common.n.b(parcel, this.a);
        this.e = sg.bigo.ads.common.n.a(parcel, 0);
        this.f = sg.bigo.ads.common.n.a(parcel, 0);
        this.f24k = new sg.bigo.ads.common.a(parcel);
        this.S = sg.bigo.ads.common.n.a(parcel, 0);
        this.T = sg.bigo.ads.common.n.a(parcel, 0);
        String strA = sg.bigo.ads.common.n.a(parcel, HttpUrl.FRAGMENT_ENCODE_SET);
        this.g = strA;
        a(strA);
    }

    public abstract void b(JSONObject jSONObject);

    public abstract void c(JSONObject jSONObject);

    public final boolean c() {
        return this.E.a(6);
    }

    public abstract void d(JSONObject jSONObject);

    public final boolean d() {
        return this.E.a(7);
    }

    @CallSuper
    public final void e(@NonNull JSONObject jSONObject) {
        this.m = jSONObject.optInt("state", 1) == 1;
        this.n = jSONObject.optLong("config_id", 0L);
        this.o = jSONObject.optInt("conf_interval", 3600);
        this.p = jSONObject.optString("token", HttpUrl.FRAGMENT_ENCODE_SET);
        this.q = jSONObject.optString("anti_ban", HttpUrl.FRAGMENT_ENCODE_SET);
        this.r = jSONObject.optInt("config_strategy", 1);
        this.s = jSONObject.optString("abflags", HttpUrl.FRAGMENT_ENCODE_SET);
        this.t = jSONObject.optString("country", HttpUrl.FRAGMENT_ENCODE_SET);
        this.L = jSONObject.optString("req_country", HttpUrl.FRAGMENT_ENCODE_SET);
        this.N = jSONObject.optInt("app_flag", 0);
        this.e = jSONObject.optInt("ad_net", 0);
        this.f = jSONObject.optInt("orientation", 0);
        this.S = jSONObject.optInt("token_v", 0);
        this.T = jSONObject.optInt("token_exp", 0);
        String strOptString = jSONObject.optString("host_retry_cfg", HttpUrl.FRAGMENT_ENCODE_SET);
        this.g = strOptString;
        a(strOptString);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("creatives");
        if (jSONObjectOptJSONObject != null) {
            this.u = jSONObjectOptJSONObject.toString();
        } else {
            this.u = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("track");
        if (jSONObjectOptJSONObject2 != null) {
            this.v = jSONObjectOptJSONObject2.toString();
        } else {
            this.v = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("cb");
        if (jSONObjectOptJSONObject3 != null) {
            this.w = jSONObjectOptJSONObject3.toString();
        } else {
            this.w = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("report");
        if (jSONObjectOptJSONObject4 != null) {
            this.x = jSONObjectOptJSONObject4.toString();
        } else {
            this.x = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        this.y = HttpUrl.FRAGMENT_ENCODE_SET;
        this.K = HttpUrl.FRAGMENT_ENCODE_SET;
        String strOptString2 = jSONObject.optString("uid", HttpUrl.FRAGMENT_ENCODE_SET);
        if (!TextUtils.isEmpty(strOptString2)) {
            this.z = strOptString2;
        }
        int iOptInt = jSONObject.optInt("concurrent_req_num", 3);
        this.A = iOptInt;
        if (iOptInt <= 0) {
            this.A = Integer.MAX_VALUE;
        }
        this.B = jSONObject.optInt("neg_feedback", 1) == 1;
        this.C = jSONObject.optString("om_js_url", HttpUrl.FRAGMENT_ENCODE_SET);
        this.D = jSONObject.optString("banner_js_url", HttpUrl.FRAGMENT_ENCODE_SET);
        this.F.a(jSONObject.optJSONObject("free_material"));
        this.G.a(jSONObject.optJSONObject("u_running_conf"));
        this.H.a(jSONObject.optJSONObject("u_running_inf"));
        this.E.a = jSONObject.optLong("global_switch", 0L);
        this.I = HttpUrl.FRAGMENT_ENCODE_SET;
        c cVar = this.M;
        String strOptString3 = jSONObject.optString("ad_fill_strategy");
        if (!TextUtils.isEmpty(strOptString3)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString3);
                cVar.a = jSONObject2.optInt("video_resolution", 0);
                cVar.b = jSONObject2.optString("white_dsp", HttpUrl.FRAGMENT_ENCODE_SET);
                cVar.c = jSONObject2.optString("black_dsp", HttpUrl.FRAGMENT_ENCODE_SET);
                cVar.d = jSONObject2.optInt("int_time", 0);
                cVar.e = jSONObject2.optInt("rew_time", 0);
                cVar.f = jSONObject2.optInt("spl_time", 0);
                cVar.g = jSONObject2.optInt("nat_time", 0);
                cVar.h = jSONObject2.optInt("pop_time", 0);
                cVar.i.a(jSONObject2);
                cVar.j.a(jSONObject2);
                cVar.k.a(jSONObject2);
                cVar.l.a(jSONObject2);
                cVar.m.a(jSONObject2);
            } catch (JSONException unused) {
            }
        }
        this.a.a(jSONObject.optString("ad_fill_cost_optimize_strategy"));
        String strOptString4 = jSONObject.optString("global_conf");
        JSONArray jSONArray = null;
        try {
            if (!q.a(strOptString4)) {
                jSONArray = new JSONArray(strOptString4);
            }
        } catch (JSONException unused2) {
        }
        HashMap map = new HashMap();
        for (int i = 0; jSONArray != null && i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject5 = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject5 != null) {
                String strOptString5 = jSONObjectOptJSONObject5.optString("key");
                if (!q.a(strOptString5)) {
                    map.put(strOptString5, new sg.bigo.ads.api.a.c(jSONObjectOptJSONObject5.optString("value", HttpUrl.FRAGMENT_ENCODE_SET)));
                }
            }
        }
        this.J = map;
        a(jSONObjectOptJSONObject2);
        b(jSONObjectOptJSONObject);
        c(jSONObjectOptJSONObject4);
        d(jSONObjectOptJSONObject3);
        this.l = r.b() / 1000;
    }

    public final boolean e() {
        return d();
    }

    public final boolean f() {
        return this.E.a(5);
    }

    public final boolean g() {
        return this.E.a(4);
    }

    public final boolean h() {
        return this.E.a(22);
    }

    public final long i() {
        return this.n;
    }

    public final String j() {
        return this.s;
    }

    public final String k() {
        return this.t;
    }

    public final String l() {
        return this.p;
    }

    @NonNull
    public final sg.bigo.ads.api.a.j n() {
        return this.E;
    }

    public final String o() {
        return this.D;
    }

    @NonNull
    public final sg.bigo.ads.api.a.g p() {
        return this.F;
    }

    @NonNull
    public final sg.bigo.ads.api.a.b q() {
        return this.a;
    }

    public final sg.bigo.ads.api.a.d r() {
        return this.M;
    }

    public final int s() {
        return this.N;
    }

    public final boolean t() {
        return this.e == 1;
    }

    public final int u() {
        return this.f;
    }

    public final int v() {
        return this.S;
    }

    public final int w() {
        return this.T;
    }

    public final boolean x() {
        return 1 == this.O;
    }

    public final int y() {
        return this.P;
    }

    public final int z() {
        return this.Q;
    }
}
