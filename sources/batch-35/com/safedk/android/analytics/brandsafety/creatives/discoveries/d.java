package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.PrefetchVastAdTagUri;
import com.safedk.android.analytics.brandsafety.creatives.VastAdTagUri;
import com.safedk.android.analytics.brandsafety.creatives.a;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.k;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class d implements AdNetworkDiscovery {
    private static final String b = "Liftoff.init";
    private static final String c = "LiftoffOuterEnv.init";
    private static final Map<String, ArrayList<String>> d = new HashMap();
    public static final String m = "com.applovin.mediation.nativeAds.MaxNativeAdView";
    public static final String n = "onDataLoadedToWebView";
    public static final String o = "onResourceLoaded";
    protected static final String s = "extra_url";
    private String e;
    private String f;
    protected a p;
    protected ConcurrentHashMap<VastAdTagUri, CreativeInfo> q;
    protected Set<String> r;
    protected String t;
    protected Set<String> u;
    protected Set<String> v;

    protected abstract String a(String str, CreativeInfo creativeInfo);

    protected abstract List<CreativeInfo> b(String str, String str2, Map<String, List<String>> map, c.a aVar) throws JSONException;

    protected abstract boolean b(String str, Bundle bundle);

    protected abstract boolean k(String str);

    private void j() {
        this.p = new a();
        this.p.b(AdNetworkConfiguration.a, false);
        this.p.b(AdNetworkConfiguration.b, true);
        this.p.b(AdNetworkConfiguration.c, true);
        this.p.b(AdNetworkConfiguration.d, false);
        this.p.b(AdNetworkConfiguration.e, false);
        this.p.a(AdNetworkConfiguration.f, 0.15f);
        this.p.a(AdNetworkConfiguration.g, 0.15f);
        this.p.a(AdNetworkConfiguration.h, 0.15f);
        this.p.a(AdNetworkConfiguration.i, 0.15f);
        this.p.b(AdNetworkConfiguration.j, false);
        this.p.b(AdNetworkConfiguration.k, false);
        this.p.b(AdNetworkConfiguration.l, false);
        this.p.b(AdNetworkConfiguration.m, false);
        this.p.b(AdNetworkConfiguration.n, false);
        this.p.b(AdNetworkConfiguration.o, false);
        this.p.b(AdNetworkConfiguration.p, true);
        this.p.b(AdNetworkConfiguration.V, false);
        this.p.b(AdNetworkConfiguration.U, false);
        this.p.b(AdNetworkConfiguration.s, false);
        this.p.b(AdNetworkConfiguration.t, false);
        this.p.b(AdNetworkConfiguration.u, false);
        this.p.b(AdNetworkConfiguration.v, false);
        this.p.b(AdNetworkConfiguration.O, false);
        this.p.b(AdNetworkConfiguration.C, false);
        this.p.b(AdNetworkConfiguration.P, false);
        this.p.b(AdNetworkConfiguration.B, false);
        this.p.b(AdNetworkConfiguration.D, false);
        this.p.b(AdNetworkConfiguration.E, false);
        this.p.b(AdNetworkConfiguration.y, false);
        this.p.b(AdNetworkConfiguration.z, false);
        this.p.b(AdNetworkConfiguration.A, (String) null);
        this.p.a(AdNetworkConfiguration.F, SafeDK.getInstance().H());
        Logger.d(this.f, "SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE setting set for " + this.f + ", value = " + SafeDK.getInstance().H());
        this.p.b(AdNetworkConfiguration.G, false);
        this.p.b(AdNetworkConfiguration.H, true);
        this.p.b(AdNetworkConfiguration.I, false);
        this.p.b(AdNetworkConfiguration.N, false);
        this.p.b(AdNetworkConfiguration.L, (String) null);
        this.p.a(AdNetworkConfiguration.J, 1200000L);
        this.p.b(AdNetworkConfiguration.M, true);
        this.p.b(AdNetworkConfiguration.Q, false);
        this.p.b(AdNetworkConfiguration.K, false);
        this.p.b(AdNetworkConfiguration.R, false);
        this.p.b(AdNetworkConfiguration.S, false);
        this.p.b(AdNetworkConfiguration.T, false);
        this.p.b(AdNetworkConfiguration.X, false);
        this.p.b(AdNetworkConfiguration.Y, false);
        this.p.b(AdNetworkConfiguration.Z, false);
        this.p.b(AdNetworkConfiguration.W, true);
        this.p.b(AdNetworkConfiguration.aa, false);
        this.p.b(AdNetworkConfiguration.ab, false);
        this.p.b(AdNetworkConfiguration.ac, false);
        this.p.b(AdNetworkConfiguration.ac, false);
        this.p.a(AdNetworkConfiguration.ad, 0L);
        this.p.b(AdNetworkConfiguration.ae, false);
        this.p.b(AdNetworkConfiguration.af, (String) null);
        this.p.b(AdNetworkConfiguration.ai, false);
        this.p.b(AdNetworkConfiguration.an, false);
        this.p.a(AdNetworkConfiguration.ag, 1200000L);
        this.p.a(AdNetworkConfiguration.ah, 600000L);
        this.p.b(AdNetworkConfiguration.aj, true);
        this.p.b(AdNetworkConfiguration.ak, "");
        this.p.b(AdNetworkConfiguration.al, false);
        this.p.b(AdNetworkConfiguration.am, false);
        this.p.b(AdNetworkConfiguration.ao, false);
        this.p.b(AdNetworkConfiguration.ap, false);
        this.p.b(AdNetworkConfiguration.aq, false);
        this.p.b(AdNetworkConfiguration.ar, true);
        this.p.b(AdNetworkConfiguration.w, false);
        this.p.b(AdNetworkConfiguration.as, false);
        this.p.b(AdNetworkConfiguration.at, false);
        this.p.b(AdNetworkConfiguration.au, false);
        this.p.b(AdNetworkConfiguration.av, false);
        this.p.b(AdNetworkConfiguration.aw, false);
        this.p.b(AdNetworkConfiguration.ax, false);
        this.p.b(AdNetworkConfiguration.ay, false);
    }

    public void b(CreativeInfo creativeInfo) {
    }

    public boolean a(String str) {
        return a(str, (Bundle) null);
    }

    public boolean a(String str, Bundle bundle) {
        String strE = k.E(str);
        m(str);
        boolean z = b(new VastAdTagUri(strE)) || b(new VastAdTagUri(str));
        boolean z2 = z || str.contains(".rayjump.com/openapi/ad") || b(str, bundle);
        if (z2) {
            Logger.d(this.f, "should follow input stream ? " + z2 + ", vast? " + z + ", url=" + str);
        }
        return z2;
    }

    public boolean b(String str) {
        return false;
    }

    public boolean b(String str, String str2) {
        m(str);
        boolean zContains = this.r.contains(str);
        boolean z = zContains || k(str);
        Logger.d(this.f, "should follow get url? " + z + ", vast media? " + zContains + " url=" + str + " webviewAddress=" + str2);
        return z;
    }

    protected void m(String str) {
        Set<String> setB = b(str, c());
        if (setB != null && setB.size() > 0) {
            str = a(str, setB);
            Logger.d(this.f, "trigger video completed event - event url without query params=" + str);
        }
        if (this.u.remove(str)) {
            Logger.d(this.f, "Video completed event sdk=" + this.e + ", source " + str);
            SafeDK safeDK = SafeDK.getInstance();
            if (safeDK != null && safeDK.y() != null) {
                safeDK.y().a(this.e, null);
            }
        }
    }

    public List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, c.a aVar) {
        CreativeInfo creativeInfoRemove;
        if (str2 != null) {
            try {
                if (str2.length() != 0) {
                    k.b(this.f, "base generate info - url = " + str + ", vast URLs to follow: " + this.q.toString() + ", isOnUiThread = " + k.c());
                    VastAdTagUri vastAdTagUri = new VastAdTagUri(str);
                    if (this.q.containsKey(vastAdTagUri)) {
                        Logger.d(this.f, "vasts redirect url found: " + str);
                        creativeInfoRemove = this.q.remove(vastAdTagUri);
                        a(vastAdTagUri);
                    } else {
                        creativeInfoRemove = null;
                    }
                    String strQ = q(str);
                    k.b(this.f, "decoded URL : " + strQ);
                    if (creativeInfoRemove == null) {
                        VastAdTagUri vastAdTagUri2 = new VastAdTagUri(strQ);
                        if (this.q.containsKey(vastAdTagUri2)) {
                            Logger.d(this.f, "vasts redirect url found: " + str);
                            creativeInfoRemove = this.q.remove(vastAdTagUri2);
                            a(vastAdTagUri2);
                        }
                    }
                    if (creativeInfoRemove == null) {
                        String strReplace = strQ.replace('+', ' ');
                        if (!strReplace.equals(strQ)) {
                            Logger.d(this.f, "decoded URL with spaces : " + strReplace);
                            VastAdTagUri vastAdTagUri3 = new VastAdTagUri(strReplace);
                            if (this.q.containsKey(vastAdTagUri3)) {
                                Logger.d(this.f, "vasts redirect url found: " + str);
                                creativeInfoRemove = this.q.remove(vastAdTagUri3);
                                a(vastAdTagUri3);
                            }
                        }
                    }
                    CreativeInfo creativeInfo = creativeInfoRemove;
                    if (creativeInfo != null) {
                        k.b(this.f, "found vast url: " + str + ", ci: " + creativeInfo + ", content: " + str2);
                        a(creativeInfo, str, str2, true);
                        Logger.d(this.f, "vast processing was done in base.");
                        creativeInfo.h(false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(creativeInfo);
                        return arrayList;
                    }
                    List<CreativeInfo> listB = b(str, str2, map, aVar);
                    if (listB != null) {
                        i();
                        return listB;
                    }
                    return listB;
                }
            } catch (Throwable th) {
                Logger.d(this.f, "generate info error parsing. msg: " + th.getMessage(), th);
                return null;
            }
        }
        return null;
    }

    public List<CreativeInfo> a(WeakReference<View> weakReference, String str, boolean z) {
        return null;
    }

    public CreativeInfo a(Object obj) {
        return null;
    }

    public void a(Object obj, Object obj2) {
    }

    public String a(String str, String str2, WeakReference<WebView> weakReference) {
        return c(str, str2);
    }

    public String c(String str, String str2) {
        return null;
    }

    public Pair<String, List<String>> a(Set<String> set) {
        return null;
    }

    public int c(String str) {
        return 0;
    }

    public void d(String str, String str2) {
    }

    public void a(FileInputStream fileInputStream, String str) {
    }

    public boolean a() {
        return false;
    }

    public void b(Object obj, Object obj2) {
    }

    public String b(Object obj) {
        return null;
    }

    public void a(FileInputStream fileInputStream, FileDescriptor fileDescriptor) {
    }

    public String e(String str, String str2) {
        return null;
    }

    public void d(View view) {
    }

    public void e(View view) {
    }

    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.a;
    }

    public String a(String str, WeakReference<WebView> weakReference) {
        return null;
    }

    public boolean f(View view) {
        if (!BannerFinder.c(view)) {
            return false;
        }
        Logger.d(this.f, "is ad view: " + view.getClass().getName() + " is an instance of a Max native ad view, isOnUiThread = " + k.c());
        return true;
    }

    protected String n(String str) {
        String strA;
        String strA2 = null;
        try {
            if (str.contains(b) && (strA2 = a(com.safedk.android.utils.f.aG(), str)) == null) {
                strA2 = a(com.safedk.android.utils.f.aH(), str);
            }
            if (str.contains(c) && (strA2 = a(com.safedk.android.utils.f.aI(), str)) != null) {
                Logger.d(this.f, "LiftoffOuterEnv.init url found : " + strA2);
            }
            strA = k.E(strA2);
        } catch (Throwable th) {
            Logger.d(this.f, "Exception while getting click_url from dsp ad : " + th.getMessage(), th);
            strA = strA2;
        }
        if (strA == null || strA.isEmpty()) {
            strA = a(com.safedk.android.utils.f.aL(), str);
        }
        return k.E(strA);
    }

    protected String o(String str) {
        if (!str.contains(b)) {
            return null;
        }
        return a(com.safedk.android.utils.f.aJ(), str);
    }

    protected String a(Pattern pattern, String str) {
        try {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find() && matcher.groupCount() > 0) {
                Logger.d(this.f, "extractSubstringViaPattern found pattern=" + pattern + " , value = " + matcher.group(1));
                return matcher.group(1);
            }
        } catch (Throwable th) {
            Logger.d(this.f, "Exception while extracting with regex : " + th.getMessage() + ", pattern : " + pattern, th);
        }
        return null;
    }

    protected boolean a(CreativeInfo creativeInfo, com.safedk.android.analytics.brandsafety.creatives.f.a aVar, String str) {
        if (aVar == null) {
            return false;
        }
        k.b(this.f, "updating vast CI: " + creativeInfo.toString() + ", vast ad info: " + aVar);
        creativeInfo.a("vst", new ImpressionLog.a[0]);
        boolean z = creativeInfo.z() ? false : true;
        creativeInfo.c(true);
        if (z) {
            String strC = aVar.c();
            if (strC != null) {
                creativeInfo.j(strC);
            }
            String strD = aVar.d();
            if (strD != null) {
                creativeInfo.m(strD);
            }
            List<String> listI = aVar.i();
            if (listI != null) {
                for (String str2 : listI) {
                    if (com.safedk.android.analytics.brandsafety.creatives.e.a(creativeInfo.Q(), str2)) {
                        Logger.d(this.f, "adding impression url to dsp domains : " + str2);
                        creativeInfo.x(str2);
                    }
                }
            } else {
                Logger.d(this.f, "impression list is empty");
            }
            List<String> listN = aVar.n();
            if (listN != null) {
                for (String strA : listN) {
                    Set<String> setB = b(strA, c());
                    if (setB != null && setB.size() > 0) {
                        strA = a(strA, setB);
                    }
                    this.u.add(strA);
                    Logger.d(this.f, "adding video completed url : " + strA);
                    this.v.addAll(setB);
                }
                creativeInfo.b(true);
            } else {
                Logger.d(this.f, "no video completed URLs");
            }
            List<String> listO = aVar.o();
            if (listO != null) {
                for (String str3 : listO) {
                    if (com.safedk.android.analytics.brandsafety.creatives.e.a(creativeInfo.Q(), str3)) {
                        Logger.d(this.f, "adding video tracking event url to dsp domains : " + str3);
                        creativeInfo.x(str3);
                    }
                }
            } else {
                Logger.d(this.f, "No video tracking events");
            }
            List<String> listP = aVar.p();
            if (listP != null) {
                for (String str4 : listP) {
                    if (com.safedk.android.analytics.brandsafety.creatives.e.a(creativeInfo.Q(), str4)) {
                        Logger.d(this.f, "adding click tracking url to dsp domains : " + str4);
                        creativeInfo.x(str4);
                    }
                }
            } else {
                Logger.d(this.f, "no click tracking urls");
            }
            List<String> listQ = aVar.q();
            if (listQ != null) {
                for (String str5 : listQ) {
                    if (com.safedk.android.analytics.brandsafety.creatives.e.a(creativeInfo.Q(), str5)) {
                        Logger.d(this.f, "adding companion click tracking url to dsp domains : " + str5);
                        creativeInfo.x(str5);
                    }
                }
            } else {
                Logger.d(this.f, "no companion click tracking urls");
            }
        } else {
            Logger.d(this.f, "inner Vast - don't update dsp creative ID, ad system, impression URLs and tracking URLs in CI");
        }
        String strE = aVar.e();
        if (strE != null) {
            String strE2 = k.E(strE);
            k.b(this.f, "following vast uri: " + strE2);
            PrefetchVastAdTagUri prefetchVastAdTagUri = new PrefetchVastAdTagUri(strE2);
            this.q.put(prefetchVastAdTagUri, creativeInfo);
            com.safedk.android.analytics.brandsafety.creatives.f.c.remove(prefetchVastAdTagUri);
            a(str, (VastAdTagUri) prefetchVastAdTagUri);
            Logger.d(this.f, "adding vast ad url to list. url: " + prefetchVastAdTagUri + ", ci: " + creativeInfo);
            creativeInfo.C(strE);
            return true;
        }
        String strA2 = aVar.a();
        String strB = aVar.b();
        if (strA2 != null) {
            creativeInfo.t(strA2);
            Logger.d(this.f, "will update click url: " + strA2);
        } else {
            Logger.d(this.f, "click url is empty");
        }
        if (strB != null && !aVar.r()) {
            creativeInfo.o(strB);
            Logger.d(this.f, "will update video url : " + strB);
            if (k.p(strB)) {
                String strQ = k.q(strB);
                Logger.d(this.f, "google video added : " + strQ);
                this.r.add(strQ);
            } else {
                Logger.d(this.f, "video added : " + strB);
                this.r.add(strB);
            }
        } else {
            Logger.d(this.f, "video url is empty");
        }
        List<String> listJ = aVar.j();
        if (listJ != null) {
            Iterator<String> it = listJ.iterator();
            while (it.hasNext()) {
                String strA3 = a(it.next(), creativeInfo);
                if (strA3 != null) {
                    Logger.d(this.f, "will add follow url : " + strA3);
                    this.r.add(strA3);
                }
            }
            creativeInfo.b(listJ);
        } else {
            Logger.d(this.f, "no prefetch resource urls");
        }
        List<String> listK = aVar.k();
        creativeInfo.c(listK);
        Logger.d(this.f, "added static resource : " + listK);
        List<String> listL = aVar.l();
        creativeInfo.c(listL);
        Logger.d(this.f, "added iframe resource : " + listL);
        List<String> listM = aVar.m();
        creativeInfo.c(listM);
        Logger.d(this.f, "added html resource : " + listM);
        if (aVar.r()) {
            creativeInfo.Z();
            Logger.d(this.f, "set params " + aVar.f());
            creativeInfo.F(aVar.f());
        }
        List<String> listH = aVar.h();
        if (listH != null) {
            Logger.d(this.f, "vast media list contains " + listH.toString());
            Iterator<String> it2 = listH.iterator();
            while (it2.hasNext()) {
                String strA4 = a(it2.next(), creativeInfo);
                if (strA4 != null) {
                    Logger.d(this.f, "will add followUrl : " + strA4);
                    this.r.add(strA4);
                }
            }
            creativeInfo.c(listH);
        } else {
            Logger.d(this.f, "no prefetch resource urls");
        }
        k.b(this.f, "updated vast CI = " + creativeInfo);
        return true;
    }

    protected void a(String str, VastAdTagUri vastAdTagUri) {
    }

    protected void a(VastAdTagUri vastAdTagUri) {
    }

    protected String a(String str, Set<String> set) {
        if (set != null && set.size() > 0) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                str = k.e(str, it.next());
            }
        }
        return str;
    }

    private static String g(String str, String str2) {
        return str.replaceAll("([?&;]+)(" + str2 + "=.*?)(&|$|;)", "$1");
    }

    protected Set<String> b(String str, Set<String> set) {
        if (set == null || set.size() == 0) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        Map mapB = k.b(str, false);
        if (mapB != null) {
            for (Map.Entry entry : mapB.entrySet()) {
                if (set.contains(entry.getValue())) {
                    Logger.d(this.f, "identified macro : " + ((String) entry.getValue()));
                    hashSet.add(entry.getKey());
                }
            }
        }
        if (hashSet.size() > 0) {
            Logger.d(this.f, "query params to ignore are " + hashSet);
        }
        return hashSet;
    }

    protected boolean a(CreativeInfo creativeInfo, String str, String str2, boolean z) {
        Logger.v(this.f, "updating vast CI: " + creativeInfo.toString() + ", vast xml: " + str2 + ", scan for resources: " + z);
        boolean zB = CreativeInfoManager.q ? true : CreativeInfoManager.i(creativeInfo.Q()).b(AdNetworkConfiguration.b);
        Logger.d(this.f, "sdk " + creativeInfo.Q() + " config item SHOULD_DECODE_EXTRACTED_EXPRESSIONS_FROM_VAST is " + zB);
        return a(creativeInfo, com.safedk.android.analytics.brandsafety.creatives.f.b(str2, zB, creativeInfo.Q()), str);
    }

    protected void h(String str, String str2) {
        SdksMapping.updateSdkVersionIfNeeded(str, str2);
    }

    public Set<String> c() {
        return com.safedk.android.utils.a.b;
    }

    public a d() {
        return this.p;
    }

    protected d(String str, String str2, boolean z) {
        this.q = null;
        this.r = new HashSet();
        this.u = new HashSet();
        this.v = new HashSet();
        this.e = str;
        this.f = str2;
        try {
            if (z) {
                this.q = new PersistentConcurrentHashMap(this.f + "_vastAdTagUriUrlsToFollow");
                Logger.d(this.f, "vast ad tag uri to follow loaded, key set=" + this.q.keySet());
            } else {
                this.q = new ConcurrentHashMap<>();
                Logger.d(this.f, "vast ad tag uri to follow loaded (no persistence)");
            }
        } catch (InvalidParameterException e) {
            Logger.e(this.f, "error initializing caching will not be available", e);
        }
        j();
    }

    private d() {
        this.q = null;
        this.r = new HashSet();
        this.u = new HashSet();
        this.v = new HashSet();
    }

    protected boolean p(String str) {
        String lowerCase = str.toLowerCase();
        return lowerCase.endsWith(".mp4") || lowerCase.endsWith(".webm") || lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".webp");
    }

    public static String q(String str) {
        return k.k(k.E(str));
    }

    public void a(String str, String str2, String str3, String str4) {
    }

    public boolean d(String str) {
        return b(new VastAdTagUri(str));
    }

    public boolean b(VastAdTagUri vastAdTagUri) {
        boolean z = this.q.containsKey(vastAdTagUri) || com.safedk.android.analytics.brandsafety.creatives.f.c.contains(vastAdTagUri);
        if (z) {
            Logger.d(this.f, "is VIV Url result is true");
        }
        return z;
    }

    public void e() {
        Logger.d(this.f, "getting SDK version: " + this.t + ", adapter class name: " + f());
        if (this.t == null && f() != null) {
            if (SdksMapping.getSdkAdaptersUUID().containsKey(f())) {
                String str = (String) SdksMapping.getSdkAdaptersUUID().get(f());
                this.t = (String) SdksMapping.getAllSdkVersionsMap().get(str);
                Logger.d(this.f, "getting SDK version for uuid: " + str + ", version: " + this.t);
                return;
            }
            return;
        }
        Logger.d(this.f, "cannot get version using sdks mapping");
    }

    public List<String> g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(s);
        return arrayList;
    }

    public String a(Bundle bundle) {
        return null;
    }

    public boolean e(String str) {
        return false;
    }

    public String c(View view) {
        String strA;
        if (!f(view)) {
            strA = null;
        } else {
            String name = view.getClass().getName();
            Logger.d(this.f, "get ad ID from view started, ad view: " + view);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList<String> arrayList = d.get(name);
            if (arrayList == null) {
                strA = null;
            } else {
                Logger.d(this.f, "get ad ID from view, found previous traversal path of " + name + ": " + arrayList);
                strA = a(arrayList, (Object) view);
            }
            if (strA == null) {
                HashSet hashSet = new HashSet();
                ArrayList<String> arrayList2 = new ArrayList<>();
                strA = a(view, arrayList2, hashSet);
                if (strA != null) {
                    d.put(name, arrayList2);
                    k.b(this.f, "get ad ID from view, saving traversal path of " + name + " for later use: " + arrayList2);
                }
            }
            Logger.d(this.f, "get ad ID from view - travel time " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        }
        Logger.d(this.f, "get ad ID from view - ad ID: " + strA);
        return strA;
    }

    protected String k() {
        return null;
    }

    private String a(Object obj, List<String> list, Set<Object> set) {
        String strK = k();
        if (strK == null || obj == null || set.contains(obj)) {
            return null;
        }
        set.add(obj);
        Class<?> superclass = obj.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        boolean zA = CreativeInfoManager.a(strK, AdNetworkConfiguration.ax, false);
        while (true) {
            arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
            superclass = superclass.getSuperclass();
            if (superclass == null || (!superclass.getName().startsWith(strK) && !zA)) {
                break;
            }
        }
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                Object obj2 = field.get(obj);
                if (obj2 == null) {
                    continue;
                } else if (obj2.getClass().getName().startsWith(strK)) {
                    list.add(field.getName());
                    String strA = a(obj2, list, set);
                    if (strA == null) {
                        list.remove(list.size() - 1);
                    } else {
                        return strA;
                    }
                } else {
                    String strC = c(obj2);
                    if (strC != null) {
                        list.add(field.getName());
                        return strC;
                    }
                    continue;
                }
            } catch (Throwable th) {
                Logger.d(this.f, "Exception in extract ad info : " + th.getMessage(), th);
            }
        }
        return null;
    }

    private String a(ArrayList<String> arrayList, Object obj) {
        try {
            String strK = k();
            if (strK == null || arrayList == null || obj == null) {
                return null;
            }
            Logger.d(this.f, "extract ad info using saved traversal path: " + arrayList);
            for (String str : arrayList) {
                if (obj == null) {
                    return null;
                }
                Class<?> superclass = obj.getClass();
                Field declaredField = null;
                do {
                    try {
                        declaredField = superclass.getDeclaredField(str);
                    } catch (NoSuchFieldException e) {
                        superclass = superclass.getSuperclass();
                    }
                    if (declaredField != null || superclass == null) {
                        break;
                    }
                } while (superclass.getName().startsWith(strK));
                if (declaredField == null) {
                    Logger.d(this.f, "extract ad info using saved traversal path, field not found");
                    return null;
                }
                declaredField.setAccessible(true);
                obj = declaredField.get(obj);
            }
            if (obj != null) {
                return c(obj);
            }
        } catch (Throwable th) {
            Logger.e(this.f, "extract ad info exception: " + th.getMessage(), th);
        }
        return null;
    }

    protected String c(Object obj) {
        return null;
    }

    public String h() {
        return this.f;
    }

    public WeakReference<WebView> a(List<WeakReference<WebView>> list, String str) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public void i() {
        Logger.d(this.f, "base clear old CIs started");
        com.safedk.android.utils.e.a(this.q, this.f + ":vastAdTagUriUrlsToFollow", false);
    }

    public boolean a(View view) {
        return false;
    }

    public boolean b(View view) {
        return false;
    }

    public boolean a(String str, String str2) {
        return true;
    }

    public RedirectDetails.RedirectType f(String str) {
        return RedirectDetails.RedirectType.a;
    }

    public String g(String str) {
        return str;
    }

    public BrandSafetyUtils.AdType g(View view) {
        return null;
    }

    public long a(CreativeInfo creativeInfo) {
        return SafeDK.getInstance().E();
    }

    public boolean f(String str, String str2) {
        return false;
    }

    public boolean a(String str, WebView webView) {
        return false;
    }

    public void a(WebView webView) {
    }

    public boolean h(String str) {
        return false;
    }

    public boolean a(String str, String str2, ConcurrentHashMap<String, WeakReference<WebView>> concurrentHashMap, ConcurrentHashMap<String, CreativeInfo> concurrentHashMap2, String str3) {
        try {
            k.b(this.f, "tryReverseMatching started with source: " + str + " and dataToWebviewRef keys: " + concurrentHashMap.keySet());
            k.b(this.f, "keyToCIsMap keys: " + concurrentHashMap2.keySet());
            if (str == null || !concurrentHashMap.containsKey(str)) {
                Logger.d(this.f, "tryReverseMatching: source is null or not in sourceToWebviewRef");
                return false;
            }
            WeakReference<WebView> weakReference = concurrentHashMap.get(str);
            if (!k.a(weakReference)) {
                Logger.d(this.f, "tryReverseMatching: webViewRef is null or points to null - webviewRef: " + weakReference);
                return false;
            }
            WebView webView = weakReference.get();
            if (concurrentHashMap2.containsKey(str)) {
                CreativeInfo creativeInfo = concurrentHashMap2.get(str);
                if (creativeInfo != null) {
                    String strL = creativeInfo.L();
                    if ((str3.equals(n) && CreativeInfoManager.b(webView, str2, strL)) || (str3.equals(o) && CreativeInfoManager.a(webView, str2, strL).size() > 0)) {
                        Logger.d(this.f, "tryReverseMatching: found a match using reverse! adId=" + strL);
                        i(strL);
                        return true;
                    }
                }
            } else {
                Logger.d(this.f, "tryReverseMatching: keyToCIsMap does not contain source");
                k.b(this.f, "tryReverseMatching: keyToCIsMap keys are: " + concurrentHashMap2.keySet());
            }
            return false;
        } catch (Throwable th) {
            k.b(this.f, "tryReverseMatching encountered exception: " + th);
        }
    }

    public void i(String str) {
    }

    public View h(View view) {
        return null;
    }

    public List<String> j(String str) {
        return new ArrayList();
    }

    public boolean i(View view) {
        if (view == null || !view.getClass().getName().contains("exoplayer")) {
            return false;
        }
        Logger.d(this.f, "native video player identified, view: " + view);
        return true;
    }

    public boolean j(View view) {
        boolean z;
        if (view.getClass().getName().contains("exoplayer")) {
            return false;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            z = true;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                z = z && j(viewGroup.getChildAt(i));
            }
        } else {
            z = true;
        }
        return z;
    }

    public void a(WebView webView, Object obj) {
    }

    public void a(Object obj, String str) {
    }
}
