package sg.bigo.ads.controller.c;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.AdError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b implements sg.bigo.ads.api.core.c {
    public int A;
    public final Map<String, String> B;
    public int C;

    @Nullable
    private JSONObject D;
    private final long E;
    private final long G;

    @NonNull
    private final sg.bigo.ads.api.core.h H;
    private long I;
    private int J;
    private int K;
    private boolean M;
    private long N;
    private final String O;
    private String P;
    private boolean Q;
    private boolean R;
    private String S;
    private final double U;
    private String V;
    private final boolean W;
    private String X;
    private String Y;
    private String Z;

    @Nullable
    public List<sg.bigo.ads.api.core.c> a;
    private sg.bigo.ads.api.core.c.d aa;
    private String ab;
    private int ac;
    private int ad;
    private boolean ae;
    private int af;
    private boolean ag;
    private int ai;
    private int aj;
    private sg.bigo.ads.api.core.q ak;
    private String al;
    private int am;
    private int an;
    private int ao;
    private int ap;

    @NonNull
    public final sg.bigo.ads.api.a.l b;

    @NonNull
    public String c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @Nullable
    public String f;

    @NonNull
    public final String g;
    public int h;
    public int i;
    public long j;

    @Nullable
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public String f41l;

    @Nullable
    public sg.bigo.ads.api.core.c.e m;

    @Nullable
    public sg.bigo.ads.api.core.c.f[] n;

    @Nullable
    public sg.bigo.ads.api.core.c.f[] o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public sg.bigo.ads.api.core.c.f[] f42p;

    @Nullable
    public sg.bigo.ads.api.core.c.f[] q;

    @Nullable
    public List<sg.bigo.ads.api.core.c.c> r;

    @Nullable
    public String s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f43t;

    @Nullable
    public String u;

    @Nullable
    public String v;

    @NonNull
    public sg.bigo.ads.api.core.c.b w;
    public sg.bigo.ads.api.core.c.a x;
    public sg.bigo.ads.api.a.m y;
    public String z;
    private int L = 0;
    private int T = 2;
    private int ah = 1;
    private sg.bigo.ads.api.core.j aq = new sg.bigo.ads.api.core.j();
    private final long F = SystemClock.elapsedRealtime();

    public b(long j, @NonNull sg.bigo.ads.api.core.h hVar, @NonNull sg.bigo.ads.api.a.l lVar, @NonNull JSONObject jSONObject) {
        this.am = 1;
        this.an = 0;
        this.ao = 1;
        this.C = 0;
        this.G = j;
        this.H = hVar;
        this.b = lVar;
        this.c = jSONObject.optString("ad_id", "");
        this.d = jSONObject.optString("title", "");
        this.e = jSONObject.optString("description", "");
        this.f = jSONObject.optString("cta", "");
        String strOptString = jSONObject.optString("dsp_name", "");
        this.g = strOptString;
        this.W = "BigoDsp".equalsIgnoreCase(strOptString);
        this.h = jSONObject.optInt("adx_type", 0);
        this.i = jSONObject.optInt("ad_type", -1);
        this.j = jSONObject.optLong("sid");
        this.k = jSONObject.optString("creative_id", "");
        this.f41l = jSONObject.optString("series_id", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("privacy");
        if (jSONObjectOptJSONObject != null) {
            this.m = new o(jSONObjectOptJSONObject);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("track_clicks_third");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList.add(new q(jSONObjectOptJSONObject2));
                }
            }
            sg.bigo.ads.api.core.c.f[] fVarArr = new sg.bigo.ads.api.core.c.f[arrayList.size()];
            this.o = fVarArr;
            this.o = (sg.bigo.ads.api.core.c.f[]) arrayList.toArray(fVarArr);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("track_impls_third");
        if (jSONArrayOptJSONArray2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject3 != null) {
                    arrayList2.add(new q(jSONObjectOptJSONObject3));
                }
            }
            sg.bigo.ads.api.core.c.f[] fVarArr2 = new sg.bigo.ads.api.core.c.f[arrayList2.size()];
            this.n = fVarArr2;
            this.n = (sg.bigo.ads.api.core.c.f[]) arrayList2.toArray(fVarArr2);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("ad_nurls");
        if (jSONArrayOptJSONArray3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i3);
                if (jSONObjectOptJSONObject4 != null) {
                    arrayList3.add(new q(jSONObjectOptJSONObject4));
                }
            }
            sg.bigo.ads.api.core.c.f[] fVarArr3 = new sg.bigo.ads.api.core.c.f[arrayList3.size()];
            this.f42p = fVarArr3;
            this.f42p = (sg.bigo.ads.api.core.c.f[]) arrayList3.toArray(fVarArr3);
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("ad_lurls");
        if (jSONArrayOptJSONArray4 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray4.optJSONObject(i4);
                if (jSONObjectOptJSONObject5 != null) {
                    arrayList4.add(new q(jSONObjectOptJSONObject5));
                }
            }
            sg.bigo.ads.api.core.c.f[] fVarArr4 = new sg.bigo.ads.api.core.c.f[arrayList4.size()];
            this.q = fVarArr4;
            this.q = (sg.bigo.ads.api.core.c.f[]) arrayList4.toArray(fVarArr4);
        }
        this.r = new ArrayList();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("om_data");
        if (jSONArrayOptJSONArray5 != null) {
            this.r = new ArrayList();
            for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                this.r.add(new m(jSONArrayOptJSONArray5.optJSONObject(i5)));
            }
        }
        this.s = jSONObject.optString("enc_price", "");
        this.w = new k(jSONObject);
        this.x = new f(jSONObject);
        this.f43t = jSONObject.optLong("switch_bit_map", 0L);
        this.u = jSONObject.optString("abflags", "");
        this.E = jSONObject.optLong("expired_interval", 0L);
        this.v = jSONObject.optString("mapping_slot", "");
        this.I = jSONObject.optLong("probe_interval");
        this.J = jSONObject.optInt("playable_ad_switch", 0);
        this.z = jSONObject.optString("req_slot");
        String strOptString2 = jSONObject.optString("interstitial_style_getad_config");
        if (!TextUtils.isEmpty(strOptString2)) {
            try {
                this.y = new sg.bigo.ads.controller.b.j(new JSONObject(strOptString2));
            } catch (JSONException unused) {
            }
        }
        this.aq.a(jSONObject.optString("ad_form"));
        this.P = jSONObject.optString("advertiser");
        this.O = jSONObject.optString("sdk_style_id");
        this.Q = jSONObject.optInt("banner_show_ad", 0) == 1;
        this.R = jSONObject.optInt("banner_show_domain", 0) == 1;
        this.S = jSONObject.optString("ru_ad_marker");
        this.U = (jSONObject.optLong("bid_price", 0L) * 1.0d) / 1.0E8d;
        this.V = jSONObject.optString("adx_country");
        this.aj = jSONObject.optInt("orientation", 0);
        if (sg.bigo.ads.api.core.b.d(this.i)) {
            this.D = jSONObject;
        }
        this.X = jSONObject.optString("ad_bundle_id", "");
        this.Y = jSONObject.optString("pop_h5");
        this.Z = jSONObject.optString("pop_img");
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("pop_page");
        if (jSONObjectOptJSONObject6 != null) {
            this.aa = new n(jSONObjectOptJSONObject6);
        }
        int iOptInt = jSONObject.optInt("ad_resp_type");
        this.A = iOptInt;
        if (iOptInt == 1) {
            a(jSONObject, j, hVar, lVar);
        }
        this.B = sg.bigo.ads.common.utils.l.a(jSONObject.optString("pub_extra_info"));
        this.al = jSONObject.optString("dsp_extra");
        this.am = jSONObject.optInt("native_banner_fill_strategy", 1);
        this.an = jSONObject.optInt("guide_type", 0);
        this.ao = jSONObject.optInt("native_banner_click_type", 0);
        this.ap = jSONObject.optInt("is_interactive", 0);
        this.C = jSONObject.optInt("vpaid_imp_method", 0);
    }

    @Nullable
    public static b a(long j, @NonNull sg.bigo.ads.api.core.h hVar, @NonNull sg.bigo.ads.api.a.l lVar, String str) {
        try {
            return a(j, hVar, lVar, new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    public static b a(long j, sg.bigo.ads.api.core.h hVar, sg.bigo.ads.api.a.l lVar, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("adx_type", 0);
        if (iOptInt != 1 && iOptInt != 2) {
            if (iOptInt == 3) {
                return new d(j, hVar, lVar, jSONObject);
            }
            if (iOptInt != 5) {
                return null;
            }
        }
        return new l(j, hVar, lVar, jSONObject);
    }

    private void a(JSONObject jSONObject, long j, sg.bigo.ads.api.core.h hVar, sg.bigo.ads.api.a.l lVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ads");
        ArrayList arrayList = null;
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    b bVarA = a(j, hVar, lVar, jSONObjectOptJSONObject);
                    if (bVarA != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        bVarA.A = this.A;
                        arrayList.add(bVarA);
                    } else {
                        sg.bigo.ads.core.d.b.a(AdError.ERROR_CODE_INTERNAL_ERROR, 10205, "Error ad in ads");
                    }
                }
            }
        }
        this.a = arrayList;
    }

    @Nullable
    public final String A() {
        return this.f41l;
    }

    @Nullable
    public final sg.bigo.ads.api.core.c.e B() {
        return this.m;
    }

    @Nullable
    public final sg.bigo.ads.api.core.c.f[] C() {
        return this.n;
    }

    @Nullable
    public final sg.bigo.ads.api.core.c.f[] D() {
        return this.o;
    }

    @Nullable
    public final sg.bigo.ads.api.core.c.f[] E() {
        return this.f42p;
    }

    @Nullable
    public final sg.bigo.ads.api.core.c.f[] F() {
        return this.q;
    }

    @Nullable
    public final List<sg.bigo.ads.api.core.c.c> G() {
        return this.r;
    }

    @Nullable
    public final String H() {
        return this.s;
    }

    @Nullable
    public final String I() {
        return this.u;
    }

    public final boolean J() {
        if (!this.M || this.N <= 0) {
            return SystemClock.elapsedRealtime() - this.F >= this.E * 1000;
        }
        return System.currentTimeMillis() > this.N;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e */
    public final long K() {
        long jElapsedRealtime;
        if (this.M) {
            long j = this.N;
            if (j > 0) {
                long j2 = j - (this.E * 1000);
                jElapsedRealtime = j2 > 0 ? System.currentTimeMillis() - j2 : 0L;
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime() - this.F;
            }
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.F;
        }
        if (jElapsedRealtime > 0) {
            return jElapsedRealtime;
        }
        return 0L;
    }

    public final long L() {
        return this.E;
    }

    @Nullable
    public final String M() {
        return this.v;
    }

    @NonNull
    public final sg.bigo.ads.api.core.c.b N() {
        return this.w;
    }

    @Nullable
    public final sg.bigo.ads.api.core.c.a O() {
        return this.x;
    }

    public final int P() {
        return this.A;
    }

    public final String Q() {
        return this.ab;
    }

    public final int R() {
        return this.ac;
    }

    public final void S() {
        this.ac = this.ad;
    }

    public final void T() {
        this.ae = true;
    }

    public final boolean U() {
        return this.ae;
    }

    public final int V() {
        return this.af;
    }

    public final int W() {
        return this.ah;
    }

    public final int X() {
        return this.ai;
    }

    public final sg.bigo.ads.api.core.q Y() {
        return this.ak;
    }

    public final long Z() {
        return this.G;
    }

    @NonNull
    public final long a() {
        return sg.bigo.ads.api.a.i.a.i();
    }

    public final void a(int i, int i2, boolean z) {
        if (!this.ag || z) {
            this.ag = true;
            this.ah = i;
            this.ai = i2;
        }
    }

    public final void a(long j) {
        this.N = j;
    }

    public final void a(String str) {
        this.ab = str;
    }

    public final void a(sg.bigo.ads.api.core.q qVar) {
        this.ak = qVar;
    }

    public final void a(boolean z) {
        this.T = z ? 1 : 2;
    }

    public final boolean a(int i) {
        return (this.f43t & ((long) i)) > 0;
    }

    @NonNull
    public final sg.bigo.ads.api.core.h aa() {
        return this.H;
    }

    public final String ab() {
        int i = this.i;
        if (i == 3 && this.h == 3) {
            return "1999999";
        }
        if (i == 4 && this.h == 3) {
            return "2999999";
        }
        return !sg.bigo.ads.common.utils.q.a(this.O) ? this.O : this.b.p();
    }

    public final boolean ac() {
        return this.J == 1;
    }

    public final int ad() {
        return this.K;
    }

    public final int ae() {
        return this.L;
    }

    @Nullable
    public final JSONObject af() {
        return this.D;
    }

    public final void ag() {
        this.M = true;
    }

    public final boolean ah() {
        return this.M;
    }

    public final double ai() {
        return this.U;
    }

    public final int aj() {
        return this.b.v();
    }

    public final boolean ak() {
        return this.b.v() == 2;
    }

    public final boolean al() {
        return this.W;
    }

    @Nullable
    public final List<sg.bigo.ads.api.core.c> am() {
        return this.a;
    }

    public final String an() {
        return this.al;
    }

    public final int ao() {
        return this.am;
    }

    public final int ap() {
        return this.an;
    }

    public final int aq() {
        return this.ao;
    }

    public final boolean ar() {
        return this.aj == 1;
    }

    public final int as() {
        return this.ap;
    }

    public final int at() {
        return this.C;
    }

    @NonNull
    public final String b() {
        return this.b.l();
    }

    public final String b(String str) {
        if (str == null) {
            return "";
        }
        Map<String, String> map = this.B;
        String str2 = map != null ? map.get(str) : "";
        return str2 == null ? "" : str2;
    }

    public final void b(int i) {
        this.ad = i;
    }

    @NonNull
    public final String c() {
        return this.b.n();
    }

    public final void c(int i) {
        this.af = i;
    }

    @NonNull
    public final sg.bigo.ads.api.a.l d() {
        return this.b;
    }

    public final void d(int i) {
        this.K = i;
    }

    public final sg.bigo.ads.api.a.m e() {
        return this.y;
    }

    public final void e(int i) {
        this.L = i;
    }

    @NonNull
    public final sg.bigo.ads.api.a.e f() {
        return this.aq;
    }

    public final int g() {
        return this.T;
    }

    public final boolean h() {
        sg.bigo.ads.api.a.m mVar = this.y;
        return mVar != null && mVar.a("endpage.ad_component_layout") == 5;
    }

    public final String i() {
        return this.P;
    }

    public final boolean j() {
        return this.Q;
    }

    public final boolean k() {
        return this.R;
    }

    public final String l() {
        return this.S;
    }

    public final String m() {
        return this.V;
    }

    public final String n() {
        return this.X;
    }

    public final String o() {
        return this.Y;
    }

    public final String p() {
        return this.Z;
    }

    public final sg.bigo.ads.api.core.c.d q() {
        return this.aa;
    }

    @NonNull
    public final String r() {
        return this.c;
    }

    @Nullable
    public String s() {
        if (!sg.bigo.ads.common.utils.q.a(this.d)) {
            return this.d;
        }
        sg.bigo.ads.api.core.c.d dVar = this.aa;
        return (dVar == null || sg.bigo.ads.common.utils.q.a(dVar.b())) ? this.d : this.aa.b();
    }

    @Nullable
    public String t() {
        if (!sg.bigo.ads.common.utils.q.a(this.e)) {
            return this.e;
        }
        sg.bigo.ads.api.core.c.d dVar = this.aa;
        return (dVar == null || sg.bigo.ads.common.utils.q.a(dVar.c())) ? this.e : this.aa.c();
    }

    @Nullable
    public final String u() {
        return this.f;
    }

    @NonNull
    public final String v() {
        return this.g;
    }

    public final int w() {
        return this.h;
    }

    public final int x() {
        return this.i;
    }

    public final long y() {
        return this.j;
    }

    @Nullable
    public final String z() {
        return this.k;
    }
}
