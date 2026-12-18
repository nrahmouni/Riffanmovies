package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.a;
import com.safedk.android.analytics.brandsafety.creatives.e;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.io.Serializable;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class CreativeInfo implements Serializable {
    public static final String A = "details?id=";
    public static final String B = "isVideoAd";
    public static final String C = "isPlayable";
    public static final String D = "campaign_id";
    public static final String L = "buyer_id";
    public static final String S = "ad_system";
    private static final String a = "CreativeInfo";
    public static final String aF = "native";
    public static final String aG = "native_banner";
    public static final String aH = "/ad_count_";
    public static final String aI = "/multiple_ads";
    public static final String aJ = "/multi_ad";
    public static final String aK = "webview_resource_urls_expanded";
    public static final String aL = "matchingMethodAddress";
    public static final String aM = "title:";
    public static final String aN = "mainImg:";
    public static final String aO = "icon:";
    public static final String aP = "body:";
    public static final String aQ = "cta:";
    public static final String aR = "star:";
    public static final String aS = "advertiser:";
    public static final String aT = "element:";
    public static final String aU = "ad_domain";
    public static final String ak = "end_card_url";
    public static final String al = "html";
    public static final String am = "vast_ad_tag_uris";
    public static final String an = "log";
    public static final String ao = "event_id";
    public static final String ap = "text:";
    public static final String aq = "video:";
    public static final String b = "prefetchTimestamp";
    public static final String c = "ad_id";
    public static final String d = "creative_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f19e = "video_url";
    public static final String f = "ci_matching_method";
    public static final String g = "ci_debug_info";
    public static final String h = "exact_";
    public static final String i = "exact_fbLabel";
    public static final String j = "exact_markup";
    public static final String k = "exact_video";
    public static final String l = "exact_resource";
    public static final String m = "exact_ad_id";
    public static final String n = "exact_ad_object";
    public static final String o = "heuristic_mediation";
    public static final String p = "heuristic_pending";
    public static final String q = "downstream_struct";
    public static final String r = "vast";
    public static final String s = "survey";
    private static final long serialVersionUID = 4107472620437040927L;
    public static final String t = "text";
    public static final String u = "playable";
    public static final String v = "image";
    public static final String w = "mraid";
    public static final String x = "dsp_creative_id";
    public static final String y = "webview_resource_urls";
    public static final String z = "prefetch_resource_urls";
    private BrandSafetyUtils.AdType E;
    protected String F;
    protected boolean G;
    protected boolean H;
    protected boolean I;
    protected String J;
    protected String K;
    protected String M;
    protected final HashSet<String> N;
    protected final HashSet<String> O;
    protected final HashSet<String> P;
    public String Q;
    Timestamp R;
    boolean T;
    boolean U;
    boolean V;
    boolean W;
    protected String X;
    private String Y;
    private boolean Z;
    private String aA;
    private String aB;
    private boolean aC;
    private String aD;
    private String aE;
    protected String aV;
    protected String aW;
    protected String aX;
    protected String aY;
    protected final HashSet<String> aZ;
    private String aa;
    private long ab;
    private String ac;
    private String ad;
    private int ae;
    private boolean af;
    private boolean ag;
    private String ah;
    private String ai;
    private List<String> aj;
    protected String ar;
    protected String as;
    protected String at;
    protected final HashSet<String> au;
    boolean av;
    public final ArrayList<String> aw;
    public final Set<String> ax;
    public boolean ay;
    private transient View az;
    boolean ba;
    public boolean bb;
    protected boolean bc;
    protected final ImpressionLog bd;
    private final List<String> be;
    private boolean bf;
    private boolean bg;

    public void e() {
        this.af = true;
    }

    public View f() {
        return this.az;
    }

    public void a(View view) {
        this.az = view;
    }

    public boolean g() {
        return this.Z;
    }

    public String h() {
        return this.F;
    }

    public void c(String str) {
        this.F = str;
    }

    public void d(String str) {
        if (str != null) {
            if (this.F == null) {
                this.F = "";
            }
            this.F += str;
        }
    }

    public String i() {
        Logger.d(a, "getAdUnitId started with the stored value: " + this.aV);
        return this.aV;
    }

    public void e(String str) {
        Logger.d(a, "setAdUnitId started with ad unit id: " + str);
        this.aV = str;
    }

    public boolean j() {
        return this.I;
    }

    public String k() {
        return this.as;
    }

    public void a(boolean z2) {
        this.aC = z2;
    }

    public boolean l() {
        return this.aC;
    }

    public String m() {
        return this.aD;
    }

    public void f(String str) {
        this.aD = str;
    }

    public void g(String str) {
        this.aY = str;
    }

    public String n() {
        return this.aY;
    }

    public void h(String str) {
        this.K = str;
    }

    public String o() {
        return this.M;
    }

    public HashSet<String> p() {
        return this.N;
    }

    public HashSet<String> q() {
        return this.O;
    }

    public HashSet<String> r() {
        return this.aZ;
    }

    public HashSet<String> s() {
        return this.P;
    }

    public String t() {
        return this.Q;
    }

    public HashSet<String> u() {
        return this.au;
    }

    public void b(boolean z2) {
        this.V = z2;
    }

    public void c(boolean z2) {
        this.av = z2;
    }

    public boolean v() {
        return this.T || this.V;
    }

    public boolean w() {
        return this.W;
    }

    public void d(boolean z2) {
        Logger.d(a, "VideoAd property has been set to " + z2);
        this.T = z2;
    }

    public boolean x() {
        return this.U;
    }

    public void e(boolean z2) {
        this.U = z2;
    }

    public boolean y() {
        return this.V;
    }

    public boolean z() {
        return this.av;
    }

    public String A() {
        return this.X;
    }

    public boolean B() {
        return this.bc;
    }

    public void f(boolean z2) {
        this.bc = z2;
    }

    public void C() {
        this.bg = true;
    }

    public boolean D() {
        return this.bg;
    }

    public ImpressionLog E() {
        return this.bd;
    }

    public CreativeInfo() {
        this.af = false;
        this.be = new ArrayList();
        this.az = null;
        this.Z = false;
        this.aV = null;
        this.G = false;
        this.H = false;
        this.ab = 0L;
        this.aC = false;
        this.ag = false;
        this.bf = true;
        this.ah = null;
        this.N = new HashSet<>();
        this.O = new HashSet<>();
        this.aZ = new HashSet<>();
        this.P = new HashSet<>();
        this.au = new LinkedHashSet();
        this.T = false;
        this.U = false;
        this.av = false;
        this.V = false;
        this.W = false;
        this.ba = false;
        this.bb = false;
        this.bc = false;
        this.bd = new ImpressionLog();
        this.aw = new ArrayList<>();
        this.ax = new HashSet();
        this.ay = false;
    }

    public CreativeInfo(BrandSafetyUtils.AdType adType, String sdk, String id, String creativeId, String clickUrl, String videoUrl, String downstreamStruct) {
        this.af = false;
        this.be = new ArrayList();
        this.az = null;
        this.Z = false;
        this.aV = null;
        this.G = false;
        this.H = false;
        this.ab = 0L;
        this.aC = false;
        this.ag = false;
        this.bf = true;
        this.ah = null;
        this.N = new HashSet<>();
        this.O = new HashSet<>();
        this.aZ = new HashSet<>();
        this.P = new HashSet<>();
        this.au = new LinkedHashSet();
        this.T = false;
        this.U = false;
        this.av = false;
        this.V = false;
        this.W = false;
        this.ba = false;
        this.bb = false;
        this.bc = false;
        this.bd = new ImpressionLog();
        this.aw = new ArrayList<>();
        this.ax = new HashSet();
        this.ay = false;
        this.E = adType;
        this.aa = sdk;
        this.Y = id;
        i(creativeId);
        t(clickUrl);
        o(videoUrl);
        this.ag = true;
        this.ab = k.b(SystemClock.elapsedRealtime());
        this.F = downstreamStruct;
        this.T = TextUtils.isEmpty(videoUrl) ? false : true;
        this.bd.a("pre", new ImpressionLog.a[0]);
        ac();
    }

    public void i(String str) {
        this.ac = str;
    }

    public void j(String str) {
        this.aB = str;
    }

    public void k(String str) {
        this.ar = str;
    }

    public void l(String str) {
        this.aA = str;
    }

    public void m(String str) {
        this.as = str;
    }

    public static CreativeInfo n(String str) {
        CreativeInfo creativeInfo = new CreativeInfo();
        creativeInfo.Y = str;
        return creativeInfo;
    }

    public String F() {
        return this.K;
    }

    public String G() {
        StringBuilder sb = new StringBuilder();
        if (this.G) {
            sb.append(this.Y);
        }
        sb.append(this.ac);
        sb.append(this.J);
        return sb.toString();
    }

    public String H() {
        return this.J;
    }

    public void o(String str) {
        this.J = D(str);
        z(this.J);
    }

    public String I() {
        return this.aE;
    }

    public void p(String str) {
        if (BrandSafetyEvent.AdFormatType.d.name().equals(str)) {
            this.aE = BrandSafetyEvent.AdFormatType.c.name();
        } else {
            this.aE = str;
        }
    }

    public void q(String str) {
        this.M = str;
    }

    public void a(String str, Set<String> set) {
        a(Arrays.asList(str), set);
    }

    public void a(List<String> list, Set<String> set) {
        Logger.d(a, "add recommendations: " + list + ", resources list: " + set);
        if (list != null) {
            synchronized (this.aw) {
                this.aw.addAll(list);
            }
            Logger.d(a, "add recommendations added : " + list);
        }
        if (set != null) {
            synchronized (this.ax) {
                this.ax.addAll(set);
            }
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String strD = D(it.next());
                if (!TextUtils.isEmpty(strD)) {
                    synchronized (this.ax) {
                        this.ax.add(strD);
                    }
                    synchronized (this.O) {
                        if (this.O.contains(strD)) {
                            Logger.d(a, "removing recommendation resource " + strD + " from WebView resource urls");
                            this.O.remove(strD);
                        }
                    }
                }
            }
        }
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        boolean zA = CreativeInfoManager.a(this.aa, AdNetworkConfiguration.W, true);
        if (!TextUtils.isEmpty(this.Y) && zA) {
            bundle.putString(c, this.Y);
        }
        if (this.H) {
            bundle.putLong(b, this.ab);
        }
        if (!TextUtils.isEmpty(this.ac)) {
            bundle.putString(d, this.ac);
        }
        if (!TextUtils.isEmpty(this.aB)) {
            bundle.putString(x, this.aB);
        }
        if (!TextUtils.isEmpty(this.ar)) {
            bundle.putString(L, this.ar);
        }
        if (!TextUtils.isEmpty(this.as)) {
            bundle.putString(S, this.as);
        }
        if (!TextUtils.isEmpty(this.J)) {
            bundle.putString(f19e, this.J);
        }
        if (!TextUtils.isEmpty(this.at)) {
            bundle.putString(ak, this.at);
        }
        if (!TextUtils.isEmpty(this.ah)) {
            bundle.putString(f, this.ah);
        }
        if (!TextUtils.isEmpty(this.ai)) {
            bundle.putString(g, this.ai);
        }
        if (!TextUtils.isEmpty(this.F)) {
            bundle.putString(q, this.F);
        }
        if (!TextUtils.isEmpty(this.K)) {
            bundle.putString("zone_id", this.K);
        }
        bundle.putString("ad_format_type", this.aE);
        if (!TextUtils.isEmpty(this.M)) {
            bundle.putString("app_package_name", this.M);
        }
        bundle.putString("sdk_version", this.Q);
        if (!TextUtils.isEmpty(this.aY)) {
            bundle.putString(aU, this.aY);
        }
        synchronized (this.N) {
            if (this.N != null && !this.N.isEmpty()) {
                bundle.putStringArrayList("dsp_domains", new ArrayList<>(this.N));
            }
        }
        synchronized (this.O) {
            if (this.O != null && !this.O.isEmpty()) {
                bundle.putStringArrayList(y, new ArrayList<>(this.O));
            }
        }
        synchronized (this.aZ) {
            if (this.aZ != null && !this.aZ.isEmpty()) {
                bundle.putStringArrayList(aK, new ArrayList<>(this.aZ));
            }
        }
        synchronized (this.P) {
            if (this.P != null && !this.P.isEmpty()) {
                bundle.putStringArrayList(z, new ArrayList<>(this.P));
            }
        }
        synchronized (this.au) {
            if (this.au != null && !this.au.isEmpty()) {
                bundle.putStringArrayList(am, new ArrayList<>(this.au));
            }
        }
        synchronized (this.aw) {
            if (this.ay && this.aw != null && !this.aw.isEmpty()) {
                bundle.putStringArrayList("ad_recommendations", new ArrayList<>(this.aw));
            }
        }
        return bundle;
    }

    public boolean c() {
        return this.ac == null;
    }

    public boolean J() {
        return !this.ag;
    }

    public BrandSafetyUtils.AdType K() {
        return this.E;
    }

    public void a(BrandSafetyUtils.AdType adType) {
        if (adType == null) {
            Logger.d(a, "setAdType - ad type is null, not setting");
            return;
        }
        Logger.d(a, "setAdType - set to ad type: " + adType + " for ci with id: " + this.Y);
        this.E = adType;
        ac();
    }

    public String L() {
        return this.Y;
    }

    public void r(String str) {
        this.Y = str;
    }

    public String M() {
        return this.ad;
    }

    public String N() {
        return this.ac;
    }

    public String O() {
        return this.aB;
    }

    public String P() {
        return this.ar;
    }

    public String Q() {
        return this.aa;
    }

    public void s(String str) {
        this.aa = str;
    }

    public String R() {
        return this.aA;
    }

    public int S() {
        return this.ae;
    }

    public void a(int i2) {
        this.ae = i2;
    }

    public void t(String str) {
        this.ad = str;
        if (TextUtils.isEmpty(this.M)) {
            this.M = a(str);
        }
    }

    public void g(boolean z2) {
        this.I = z2;
    }

    public void a(String str, String str2) {
        this.ah = str;
        u("mi=" + str2);
    }

    public void u(String str) {
        if (str != null) {
            if (this.ai == null) {
                this.ai = str;
            } else if (!this.ai.contains(str)) {
                this.ai += "||" + str;
            } else {
                Logger.d(a, "setDebugInfo ci debug info already contains the string. skipping. content : " + str);
            }
        }
    }

    public void T() {
        this.ai = null;
    }

    public String U() {
        return this.ai;
    }

    public String V() {
        return this.ah;
    }

    public boolean a(Map<Integer, CreativeInfo> map) {
        if (this.ae == 0) {
            return false;
        }
        synchronized (map) {
            map.put(Integer.valueOf(this.ae), this);
        }
        return true;
    }

    public boolean b(Map<Integer, CreativeInfo> map) {
        CreativeInfo creativeInfoRemove;
        if (this.ae == 0) {
            return false;
        }
        synchronized (map) {
            creativeInfoRemove = map.remove(Integer.valueOf(this.ae));
        }
        return creativeInfoRemove != null;
    }

    public boolean c(Map<String, CreativeInfo> map) {
        CreativeInfo creativeInfoRemove;
        if (!WebView.class.getCanonicalName().equals(this.aW)) {
            return false;
        }
        synchronized (map) {
            creativeInfoRemove = map.remove(this.aW);
        }
        return creativeInfoRemove != null;
    }

    public void a(List<String> list) {
        this.aj = list;
    }

    public List<String> W() {
        return this.aj;
    }

    public void b(List<String> list) {
        if (list != null) {
            for (String str : list) {
                String strD = D(str);
                String strE = E(str);
                if (!TextUtils.isEmpty(strD)) {
                    if (b(str) || b(strD) || b(strE) || str.startsWith(aT)) {
                        Logger.d(a, "classifyPrefetchUrl " + this.aa + " url is a prefetch url " + str);
                        z(strD);
                    } else if (v(strD) && !strD.equals(this.ad)) {
                        Logger.d(a, "classifyPrefetchUrl " + this.aa + " url is a dsp url " + str);
                        x(strD);
                    } else {
                        Logger.d(a, "classifyPrefetchUrl " + this.aa + " url is not a prefetch nor a dsp url and will be discarded : " + str);
                    }
                }
            }
        }
    }

    public void c(List<String> list) {
        if (list != null) {
            k.b(a, "add prefetch urls : " + list.toString());
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                z(it.next());
            }
        }
    }

    protected boolean v(String str) {
        return e.a(this.aa, str);
    }

    protected boolean b(String str) {
        return k.a(str, null);
    }

    public void w(String str) {
        if (v(str)) {
            x(str);
        }
    }

    public void a(ArrayList<String> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                x(it.next());
            }
        }
    }

    public void x(String str) {
        String strD = D(str);
        if (!TextUtils.isEmpty(strD) && !this.au.contains(strD)) {
            if (!this.ax.contains(strD)) {
                Logger.d(a, "add dsp domain url - adding the following url: " + strD);
                synchronized (this.N) {
                    this.N.add(strD);
                }
                return;
            }
            Logger.d(a, "add dsp domain url: avoid adding a recommendation resource" + strD);
            this.ay = true;
        }
    }

    public void y(String str) {
        String strD = !str.startsWith(ap) ? D(str) : str;
        if (!TextUtils.isEmpty(strD)) {
            if (!this.ax.contains(strD)) {
                if (this.be != null && !this.be.contains(strD)) {
                    if (this.af) {
                        if (!str.startsWith(ap)) {
                            this.aZ.add(strD);
                            return;
                        }
                        return;
                    } else {
                        synchronized (this.O) {
                            this.O.add(strD);
                        }
                        Logger.d(a, "Resource was added successfully to CI, resource: " + strD);
                        return;
                    }
                }
                Logger.d(a, "add resource url: Url is in the WebView urls exclusion list, will not be added : " + strD);
                return;
            }
            Logger.d(a, "add resource url: avoid adding a recommendation resource: " + strD);
            this.ay = true;
        }
    }

    public void b(ArrayList<String> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                y(it.next());
            }
        }
    }

    public void z(String str) {
        String strD = D(str);
        if (!TextUtils.isEmpty(strD)) {
            if (this.be != null && !this.be.contains(strD)) {
                synchronized (this.P) {
                    this.P.add(strD);
                }
                return;
            }
            Logger.d(a, "add prefetch Url: Url is in the WebView urls exclusion list , will not be added : " + strD);
        }
    }

    public void A(String str) {
        if (str != null) {
            if (this.be != null && !this.be.contains(str)) {
                synchronized (this.P) {
                    this.P.add(ap + str.trim());
                }
                return;
            }
            Logger.d(a, "add prefetch text: already in the list, will not be added: " + str);
        }
    }

    public void B(String str) {
        if (str != null) {
            if (this.be != null && !this.be.contains(str)) {
                synchronized (this.P) {
                    this.P.add(aT + str);
                }
                return;
            }
            Logger.d(a, "add prefetch element: already in the list, will not be added: " + str);
        }
    }

    public void C(String str) {
        String strD = D(str);
        if (!TextUtils.isEmpty(strD)) {
            synchronized (this.au) {
                this.au.add(strD);
            }
        }
        synchronized (this.N) {
            this.N.remove(strD);
        }
    }

    public String toString() {
        Bundle bundleD = d();
        bundleD.putBoolean(B, this.T | this.V);
        bundleD.putBoolean(C, this.W);
        return "matchingObjectAddress=" + this.aW + ", " + ao + "=" + this.aD + ", id=" + this.Y + ", " + bundleD;
    }

    public String X() {
        Bundle bundle = new Bundle();
        bundle.putString(c, this.Y);
        if (this.aW != null) {
            bundle.putString(aL, this.aW);
        }
        if (this.aD != null) {
            bundle.putString(ao, this.aD);
        }
        return bundle.toString();
    }

    private String a(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(A)) == -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf("&", iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        return str.substring(iIndexOf + A.length(), iIndexOf2);
    }

    public Timestamp Y() {
        return this.R;
    }

    public static String D(String str) {
        if (!TextUtils.isEmpty(str)) {
            return k.k(k.E(str));
        }
        return str;
    }

    protected String E(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (Throwable th) {
                Logger.d(a, "Failure in encode url. This url will be sent as is in the next event. " + th.getMessage() + ". Url=" + str);
                return str;
            }
        }
        return str;
    }

    public void Z() {
        this.Z = true;
    }

    public void F(String str) {
        this.X = str;
    }

    public String aa() {
        return this.ac;
    }

    public long ab() {
        return this.ab;
    }

    public void ac() {
        a aVarI = CreativeInfoManager.i(this.aa);
        if (aVarI != null) {
            if (K().equals(BrandSafetyUtils.AdType.a)) {
                this.R = new Timestamp(System.currentTimeMillis() + aVarI.e(AdNetworkConfiguration.ag));
                Logger.d(a, "set expiration time - sdk: " + this.aa + ", inter max age: " + aVarI.e(AdNetworkConfiguration.J));
            } else if (K().equals(BrandSafetyUtils.AdType.c) || K().equals(BrandSafetyUtils.AdType.b) || K().equals(BrandSafetyUtils.AdType.d)) {
                this.R = new Timestamp(System.currentTimeMillis() + aVarI.e(AdNetworkConfiguration.ah));
                Logger.d(a, "set expiration time - sdk: " + this.aa + ", banner/mrec/native max age: " + aVarI.e(AdNetworkConfiguration.J));
            }
        }
    }

    public boolean ad() {
        return this.bf;
    }

    public void h(boolean z2) {
        this.bf = z2;
    }

    public String ae() {
        return this.aX;
    }

    public String af() {
        return this.aW;
    }

    public void a(Object obj) {
        if (obj != null) {
            this.aX = obj.getClass().getCanonicalName();
            this.aW = BrandSafetyUtils.a(obj);
            Logger.d(a, "set matching object - type: " + this.aX + ", address: " + this.aW + ", ad id: " + this.Y);
        }
    }

    public void b(String str, String str2) {
        this.aW = str;
        this.aX = str2;
    }

    public void ag() {
        long j2 = this.ab;
        this.ab = k.b(SystemClock.elapsedRealtime());
        Logger.d(a, "prefetch timestamp reset. old value = " + j2 + ", new value = " + this.ab);
    }

    public void G(String str) {
        String strD = D(str);
        this.be.add(strD);
        H(strD);
    }

    private void H(String str) {
        if (this.O.contains(str)) {
            Logger.d(a, "removing url from WebView resource urls : " + str);
            this.O.remove(str);
        }
    }

    public boolean ah() {
        return this.ba;
    }

    public void ai() {
        this.ba = true;
    }

    public void a(CreativeInfo creativeInfo) {
    }

    public static List<String> a(List<CreativeInfo> list, String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null || list == null || list.size() == 0) {
            return arrayList;
        }
        String lowerCase = str.toLowerCase();
        for (CreativeInfo creativeInfo : list) {
            if (lowerCase.equals("id")) {
                arrayList.add(creativeInfo.ac);
            } else if (lowerCase.equals("clickurl")) {
                arrayList.add(creativeInfo.ad);
            } else if (lowerCase.equals("adid")) {
                arrayList.add(creativeInfo.Y);
            }
        }
        return arrayList;
    }

    public void a(String str, ImpressionLog.a... aVarArr) {
        try {
            this.bd.a(str, aVarArr);
        } catch (NullPointerException e2) {
            Logger.d(a, "add impression log event failed: type=" + str + ", impressionLog=" + this.bd);
        }
    }

    public void a(Long l2, Long l3, String str, ImpressionLog.a... aVarArr) {
        try {
            this.bd.a(l2, l3, str, aVarArr);
        } catch (NullPointerException e2) {
            Logger.d(a, "add impression log event failed: type=" + str + ", impressionLog=" + this.bd);
        }
    }
}
