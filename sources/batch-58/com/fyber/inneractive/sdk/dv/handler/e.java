package com.fyber.inneractive.sdk.dv.handler;

import android.os.Bundle;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.dv.j;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.network.x;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AbstractAdRequestBuilder;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e extends a {
    public static final List e = Arrays.asList(UnitDisplayType.INTERSTITIAL, UnitDisplayType.REWARDED, UnitDisplayType.BANNER);
    public final HashMap a = new HashMap();
    public boolean b = false;
    public final Object c = new Object();
    public int d = 0;

    public static AdRequest a(e eVar) throws IllegalAccessException, InvocationTargetException {
        eVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_3");
        AdRequest.Builder builder = new AdRequest.Builder();
        try {
            Object objInvoke = AbstractAdRequestBuilder.class.getMethod("setRequestAgent", String.class).invoke(builder, "FyberMarketplace-v8.3.7");
            if (objInvoke != null) {
                builder = (AdRequest.Builder) objInvoke;
            }
            Object objInvoke2 = AbstractAdRequestBuilder.class.getMethod("addNetworkExtrasBundle", Class.class, Bundle.class).invoke(builder, AdMobAdapter.class, bundle);
            if (objInvoke2 != null) {
                builder = (AdRequest.Builder) objInvoke2;
            }
        } catch (ClassNotFoundException unused) {
            builder.setRequestAgent("FyberMarketplace-v8.3.7").addNetworkExtrasBundle(AdMobAdapter.class, bundle);
        }
        return builder.build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001b, code lost:
    
        r0 = "na";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b() {
        /*
            java.lang.Class<com.google.android.gms.ads.MobileAds> r0 = com.google.android.gms.ads.MobileAds.class
            java.lang.String r1 = "getVersion"
            r2 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L14 java.lang.Throwable -> L19
            java.lang.Object r0 = r0.invoke(r2, r2)     // Catch: java.lang.NoSuchMethodException -> L14 java.lang.Throwable -> L19
            if (r0 == 0) goto L19
            java.lang.String r0 = r0.toString()     // Catch: java.lang.NoSuchMethodException -> L14 java.lang.Throwable -> L19
            goto L1b
        L14:
            java.lang.String r0 = com.google.android.gms.ads.MobileAds.getVersionString()     // Catch: java.lang.Throwable -> L19
            goto L1b
        L19:
            java.lang.String r0 = "na"
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.dv.handler.e.b():java.lang.String");
    }

    @Override // com.fyber.inneractive.sdk.dv.handler.a
    public final void a() {
        AdFormat adFormat;
        Iterator it = e.iterator();
        while (it.hasNext()) {
            int i = d.a[((UnitDisplayType) it.next()).ordinal()];
            if (i == 1 || i == 2) {
                adFormat = AdFormat.BANNER;
            } else if (i != 3) {
                adFormat = AdFormat.INTERSTITIAL;
            } else {
                adFormat = AdFormat.REWARDED;
            }
            r.a.execute(new c(this, adFormat));
        }
    }

    @Override // com.fyber.inneractive.sdk.dv.handler.a
    public final j a(UnitDisplayType unitDisplayType) {
        AdFormat adFormat;
        j jVar;
        int i = d.a[unitDisplayType.ordinal()];
        if (i == 1 || i == 2) {
            adFormat = AdFormat.BANNER;
        } else if (i != 3) {
            adFormat = AdFormat.INTERSTITIAL;
        } else {
            adFormat = AdFormat.REWARDED;
        }
        QueryInfo queryInfo = (QueryInfo) this.a.get(adFormat);
        if (queryInfo != null) {
            synchronized (this.c) {
                this.a.remove(adFormat);
            }
            jVar = new j(queryInfo);
        } else {
            jVar = null;
        }
        IAlog.a("DVHanlder - get query: %s", new Object[]{jVar});
        r.a.execute(new c(this, adFormat));
        return jVar;
    }

    public static void a(String str, com.fyber.inneractive.sdk.dv.enums.a aVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, String str2) {
        IAlog.a("Firing Event 1001 -Phase - " + aVar.name() + "  Fetch error DV - msg  " + str2, new Object[0]);
        w wVar = new w(t.DV_ERROR_PHASE, inneractiveAdRequest, eVar);
        wVar.f.put(new x().a(str, "spot_id").a(aVar.name().toLowerCase(Locale.US), "phase").a(b(), "version").a(str2, PglCryptUtils.KEY_MESSAGE).a);
        wVar.a(null);
    }
}
