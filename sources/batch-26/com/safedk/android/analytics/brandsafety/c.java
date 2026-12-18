package com.safedk.android.analytics.brandsafety;

import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c {
    protected static final String S = "network_name";
    public static final String a = "AdInfo";
    public static final String b = "image_hash";
    public static final String c = "sdk_package";
    public static final String d = "sdk_uid";
    public static final String e = "type";
    public static final String f = "ad_format_type";
    public static final String g = "response_code";
    public static final String h = "image_url";
    public static final String i = "image_id";
    public static final String j = "image_orientation";
    public static final String k = "text";
    public static final String l = "safedk_version";
    public Bundle A;
    String B;
    String C;
    String D;
    boolean E;
    boolean F;
    boolean G;
    boolean H;
    public boolean I;
    AdNetworkDiscovery.WebViewResourceMatchingMethod J;
    String K;
    String L;
    String M;
    boolean N;
    boolean O;
    String P;
    String Q;
    final ImpressionLog R;
    protected boolean T;
    public boolean U;
    private final List<l> V;
    protected List<String> m;
    protected List<String> n;
    long o;
    public BrandSafetyUtils.AdType p;
    protected String q;
    long r;
    String s;
    String t;
    BrandSafetyUtils.ScreenShotOrientation u;
    String v;
    boolean w;
    String x;
    int y;
    int z;

    public c(String[] strArr, int i2, Bundle bundle, String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, BrandSafetyUtils.AdType adType) {
        this(str, str2, str3, screenShotOrientation, null, adType);
        if (strArr != null) {
            this.C = strArr[0];
            this.B = strArr[1];
        }
        this.A = bundle;
        this.z = i2;
    }

    public c(int i2, Bundle bundle, String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, BrandSafetyUtils.AdType adType) {
        this(str, str2, str3, screenShotOrientation, null, adType);
        this.A = bundle;
        this.z = i2;
    }

    public c(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, BrandSafetyUtils.AdType adType) {
        this.m = null;
        this.n = null;
        this.o = 0L;
        this.u = BrandSafetyUtils.ScreenShotOrientation.a;
        this.w = false;
        this.x = null;
        this.y = 0;
        this.B = null;
        this.C = null;
        this.V = new ArrayList();
        this.D = null;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = AdNetworkDiscovery.WebViewResourceMatchingMethod.a;
        this.L = null;
        this.M = null;
        this.N = false;
        this.O = false;
        this.P = null;
        this.Q = null;
        this.R = new ImpressionLog();
        this.U = false;
        Logger.d(a, "AdInfo ctor started, hashValue = " + str + ", fileName = " + str4 + ", maxSdk = " + str2 + ", adType = " + (adType != null ? adType.name() : ShapeEntity.ShapeArgs.DEFAULT_D));
        this.v = str2;
        this.r = System.currentTimeMillis();
        this.p = adType;
        j jVar = new j(str, str4, screenShotOrientation);
        synchronized (this) {
            this.V.add(new l(str3, jVar));
        }
        if (str2 != null) {
            this.J = CreativeInfoManager.a(str2);
        }
    }

    public c(String str, long j2, BrandSafetyUtils.AdType adType) {
        this.m = null;
        this.n = null;
        this.o = 0L;
        this.u = BrandSafetyUtils.ScreenShotOrientation.a;
        this.w = false;
        this.x = null;
        this.y = 0;
        this.B = null;
        this.C = null;
        this.V = new ArrayList();
        this.D = null;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = AdNetworkDiscovery.WebViewResourceMatchingMethod.a;
        this.L = null;
        this.M = null;
        this.N = false;
        this.O = false;
        this.P = null;
        this.Q = null;
        this.R = new ImpressionLog();
        this.U = false;
        Logger.d(a, "AdInfo ctor started, maxSdk = " + str + ", timestamp = " + this.r + ", adType = " + (adType != null ? adType.name() : ShapeEntity.ShapeArgs.DEFAULT_D));
        this.v = str;
        this.r = j2;
        this.p = adType;
    }

    public long a() {
        return this.r;
    }

    public String b() {
        return this.t;
    }

    public void a(String str) {
        this.t = str;
    }

    public String c() {
        return this.v;
    }

    public synchronized void b(String str) {
        this.v = str;
    }

    public boolean d() {
        return this.w;
    }

    public void a(boolean z) {
        this.w = z;
    }

    public String e() {
        return this.x;
    }

    public boolean c(String str) {
        l lVarH = h();
        if (this.x != null || lVarH == null || (lVarH.c() != null && (!TextUtils.isEmpty(lVarH.c().M()) || lVarH.c().ah()))) {
            return false;
        }
        this.x = str;
        return true;
    }

    public boolean f() {
        return this.D != null;
    }

    public void a(CreativeInfo creativeInfo) {
        if (creativeInfo != null) {
            if (CreativeInfoManager.a(this.v, AdNetworkConfiguration.R, false)) {
                if (this.D != null && !creativeInfo.ah()) {
                    creativeInfo.ai();
                    String strH = creativeInfo.h();
                    if (strH != null) {
                        creativeInfo.c(strH + "/multi_ad");
                    }
                }
            } else if (creativeInfo.ah()) {
                if (this.D == null) {
                    this.D = UUID.randomUUID().toString();
                    Logger.d(a, "set CI, generate multi ad UUID: " + this.D);
                } else {
                    synchronized (this) {
                        this.V.add(new l(UUID.randomUUID().toString()));
                        Logger.d(a, "set CI, create new impression for multi ad, impression list: " + this.V);
                    }
                }
            }
            l lVarH = h();
            Logger.d(a, "set CI, impression: " + lVarH);
            if (lVarH != null) {
                if (!creativeInfo.ah() && lVarH.c() != null && lVarH.c().L() != null && !lVarH.c().L().equals(creativeInfo.L())) {
                    Logger.d(a, "set CI, failed to set CI due to unmatched IDs: old: " + creativeInfo.L() + ", new: " + lVarH.c().L());
                    return;
                } else {
                    if (lVarH.b()) {
                        creativeInfo.e();
                    }
                    lVarH.a(creativeInfo);
                }
            }
            Logger.d(a, "set CI, number of CIs: " + j().size() + ", impression IDs: " + E() + ", multi ad UUID: " + this.D);
        }
    }

    public List<l> g() {
        return this.V;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b */
    /* JADX WARN: Code duplicated, block: B:19:0x004c */
    public synchronized l h() {
        l next;
        if (this.m != null && this.D == null) {
            Iterator<l> it = this.V.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.c() == null || !this.m.contains(next.c().af())) {
                }
            }
            if (!this.V.isEmpty()) {
                next = this.V.get(this.V.size() - 1);
            } else {
                Logger.d(a, "Failed to get active impression, view hierarchy: " + this.m + ", impression IDs: " + E());
                next = null;
            }
        } else if (!this.V.isEmpty()) {
            next = this.V.get(this.V.size() - 1);
        } else {
            Logger.d(a, "Failed to get active impression, view hierarchy: " + this.m + ", impression IDs: " + E());
            next = null;
        }
        return next;
    }

    public CreativeInfo i() {
        l lVarH = h();
        if (lVarH != null) {
            return lVarH.c();
        }
        return null;
    }

    public synchronized List<CreativeInfo> j() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (l lVar : this.V) {
            if (lVar.c() != null) {
                arrayList.add(lVar.c());
            }
        }
        return arrayList;
    }

    public synchronized List<CreativeInfo> k() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (l lVar : this.V) {
            if (lVar.c() != null && this.m != null && this.m.contains(lVar.c().af())) {
                arrayList.add(lVar.c());
            }
        }
        return arrayList;
    }

    public j l() {
        l lVarH = h();
        if (lVarH != null) {
            return lVarH.b;
        }
        return null;
    }

    public synchronized j d(String str) {
        j jVar;
        for (l lVar : this.V) {
            if (lVar.a != null && lVar.a.equals(str)) {
                jVar = lVar.b;
            }
        }
        jVar = null;
        return jVar;
    }

    public synchronized List<j> m() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (l lVar : this.V) {
            if (lVar.b != null) {
                arrayList.add(lVar.b);
            }
        }
        return arrayList;
    }

    public String n() {
        l lVarH = h();
        return lVarH != null ? lVarH.a : ShapeEntity.ShapeArgs.DEFAULT_D;
    }

    private synchronized List<String> E() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<l> it = this.V.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a);
        }
        return arrayList;
    }

    public String o() {
        return this.B;
    }

    public String p() {
        return this.C;
    }

    public void a(String[] strArr) {
        this.C = strArr[0];
        this.B = strArr[1];
    }

    public int q() {
        return this.z;
    }

    public Bundle r() {
        return this.A;
    }

    public int s() {
        return this.y;
    }

    public void b(boolean z) {
        this.E = z;
    }

    public void c(boolean z) {
        this.F = z;
    }

    public void d(boolean z) {
        this.G = z;
    }

    public String t() {
        return this.q;
    }

    public void u() {
        l lVarH = h();
        if (lVarH != null && lVarH.c() != null) {
            List listW = lVarH.c().W();
            if (listW != null && !listW.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                Iterator it = listW.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next()).append("\n");
                }
                this.q = sb.toString();
                return;
            }
            return;
        }
        Logger.d(a, "Cannot extract text as Creative info object is null");
    }

    public long v() {
        return this.o;
    }

    public String toString() {
        return " maxAdSdk: " + (this.v != null ? this.v : ShapeEntity.ShapeArgs.DEFAULT_D) + " impression IDs: " + E() + " clickUrl: " + (this.x != null ? this.x : ShapeEntity.ShapeArgs.DEFAULT_D) + " viewAddress: " + (this.K != null ? this.K : ShapeEntity.ShapeArgs.DEFAULT_D);
    }

    public String w() {
        return this.L;
    }

    public List<String> x() {
        return this.m;
    }

    public void a(List<String> list) {
        Logger.d(a, "setting view hierarchy : " + list);
        this.m = list;
    }

    public void b(List<WeakReference<WebView>> list) {
        StringBuilder sb = new StringBuilder("setViewsAddresses added [");
        this.n = new ArrayList();
        synchronized (list) {
            for (WeakReference<WebView> weakReference : list) {
                if (weakReference != null && weakReference.get() != null) {
                    String strA = BrandSafetyUtils.a(weakReference.get());
                    this.n.add(strA);
                    sb.append(strA + " ");
                }
            }
            sb.append("]");
            Logger.d(a, sb.toString());
        }
    }

    public String y() {
        if (this.A == null || !this.A.containsKey("third_party_ad_placement_id") || TextUtils.isEmpty(this.A.getString("third_party_ad_placement_id"))) {
            return null;
        }
        return this.A.getString("third_party_ad_placement_id");
    }

    public String z() {
        if (this.A == null || !this.A.containsKey("creative_id") || TextUtils.isEmpty(this.A.getString("creative_id"))) {
            return null;
        }
        return this.A.getString("creative_id");
    }

    public String A() {
        if (this.A == null || !this.A.containsKey(S) || TextUtils.isEmpty(this.A.getString(S))) {
            return null;
        }
        return this.A.getString(S);
    }

    public String B() {
        return this.Q;
    }

    public void e(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.Q == null) {
                this.Q = str;
            } else if (!this.Q.contains(str)) {
                this.Q += "||" + str;
            }
        }
    }

    public void a(String str, ImpressionLog.a... aVarArr) {
        this.R.a(str, aVarArr);
    }

    public void a(Long l2, Long l3, String str, ImpressionLog.a... aVarArr) {
        this.R.a(l2, l3, str, aVarArr);
    }

    public void b(String str, ImpressionLog.a... aVarArr) {
        this.R.b(str, aVarArr);
    }

    public void a(ImpressionLog impressionLog) {
        this.R.a(impressionLog);
    }

    public synchronized void e(boolean z) {
        this.V.clear();
        this.m = null;
        this.o = 0L;
        this.q = null;
        this.r = System.currentTimeMillis();
        this.s = null;
        this.t = null;
        this.u = BrandSafetyUtils.ScreenShotOrientation.a;
        this.v = null;
        this.w = false;
        this.x = null;
        this.y = 0;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = AdNetworkDiscovery.WebViewResourceMatchingMethod.a;
        this.N = false;
        this.O = false;
        if (z) {
            this.P = null;
        }
        this.Q = null;
    }

    public void C() {
        this.L = null;
        this.K = null;
        this.A = null;
        this.z = 0;
        this.B = null;
        this.C = null;
    }

    public void D() {
        e(true);
        C();
    }

    public void a(d dVar, Bundle bundle, int i2) {
        this.L = dVar.c;
        this.K = dVar.g;
        this.A = bundle;
        this.z = i2;
    }
}
