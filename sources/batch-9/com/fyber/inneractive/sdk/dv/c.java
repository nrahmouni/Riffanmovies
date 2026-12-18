package com.fyber.inneractive.sdk.dv;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.flow.k;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.query.AdInfo;
import com.google.android.gms.ads.query.QueryInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends k {
    public final boolean m;

    public final String d() {
        return null;
    }

    public final void a() {
        x xVar = ((k) this).c;
        if (xVar != null) {
            a aVar = (a) xVar;
            aVar.g = null;
            aVar.i = null;
        }
        super.a();
    }

    public final void cancel() {
        x xVar = ((k) this).c;
        if (xVar != null) {
            a aVar = (a) xVar;
            aVar.g = null;
            aVar.i = null;
        }
        ((k) this).k.a();
        IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", new Object[]{IAlog.a(this)});
        r.b.removeCallbacks(((k) this).l);
        ((k) this).a = null;
        ((k) this).b = null;
        ((k) this).c = null;
        ((k) this).d = null;
        ((k) this).e = null;
        ((k) this).f = null;
    }

    public final void g() {
        x dVar;
        com.fyber.inneractive.sdk.response.e eVar = ((k) this).b;
        if (eVar == null || ((com.fyber.inneractive.sdk.response.e) ((i) eVar)).u == null) {
            i();
            return;
        }
        InneractiveAdRequest inneractiveAdRequest = ((k) this).a;
        if (inneractiveAdRequest != null) {
            boolean muteVideo = inneractiveAdRequest.getMuteVideo();
            try {
                MobileAds.setAppMuted(muteVideo);
                MobileAds.setAppVolume(muteVideo ? 0.0f : 1.0f);
            } catch (Throwable unused) {
            }
        }
        i iVar = (i) ((k) this).b;
        UnitDisplayType unitDisplayType = ((com.fyber.inneractive.sdk.response.e) iVar).p;
        QueryInfo queryInfo = ((com.fyber.inneractive.sdk.response.e) iVar).u.a;
        int i = b.a[unitDisplayType.ordinal()];
        if (i == 1) {
            dVar = this.m ? new com.fyber.inneractive.sdk.dv.interstitial.d(e(), ((k) this).g, (i) ((k) this).b) : new com.fyber.inneractive.sdk.dv.interstitial.g(e(), ((k) this).g, (i) ((k) this).b);
        } else if (i == 2 || i == 3) {
            dVar = new com.fyber.inneractive.sdk.dv.banner.b(e(), ((k) this).g, (i) ((k) this).b);
        } else if (i != 4) {
            dVar = null;
        } else {
            dVar = this.m ? new com.fyber.inneractive.sdk.dv.rewarded.d(e(), ((k) this).g, (i) ((k) this).b) : new com.fyber.inneractive.sdk.dv.rewarded.g(e(), ((k) this).g, (i) ((k) this).b);
        }
        ((k) this).c = dVar;
        if (queryInfo == null || dVar == null || ((k) this).b == null) {
            i();
            return;
        }
        try {
            AdRequest.Builder builder = new AdRequest.Builder();
            try {
                AdRequest.Builder.class.getMethod("setAdString", String.class).invoke(builder, ((i) ((k) this).b).N);
            } catch (Exception unused2) {
                builder.setAdInfo(new AdInfo(queryInfo, ((i) ((k) this).b).N));
            }
            ((a) ((k) this).c).a(builder.build(), this);
        } catch (Throwable unused3) {
            i();
        }
    }

    public final void i() {
        a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.NETWORK_ERROR));
    }

    public c() {
        boolean z;
        try {
            Class.forName("com.google.android.gms.ads.InterstitialAd");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        this.m = !z;
    }
}
