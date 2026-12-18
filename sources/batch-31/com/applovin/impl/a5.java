package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a5 extends z4 {
    private final com.applovin.impl.sdk.ad.a l;
    private boolean m;
    private boolean n;

    public a5(com.applovin.impl.sdk.ad.a aVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", aVar, kVar, appLovinAdLoadListener);
        this.l = aVar;
    }

    private void n() {
        List<String> listR = this.l.R();
        if (CollectionUtils.isEmpty(listR)) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Caching optional HTML resources...");
        }
        String strO1 = this.l.o1();
        for (String str : listR) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Caching optional resource: " + str);
            }
            String strA = ((w4) this).a.H().a(com.applovin.impl.sdk.k.o(), str, this.l.getCachePrefix(), this.l.c0(), true, true, ((w4) this).a.H().a(str, ((z4) this).g), this.l.i0(), a2.a((AppLovinAdImpl) ((z4) this).g));
            if (StringUtils.isValidString(strA)) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.a(((w4) this).b, "Updating HTML with cached optional resource: " + strA);
                }
                this.l.a(Uri.parse(strA));
                strO1 = strO1.replace(str, strA);
                this.l.d(strO1);
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.b(((w4) this).b, "Failed to cache optional resource: " + str);
                }
                ((w4) this).a.E().a(y1.r0, "cacheOptionalHtmlResource", CollectionUtils.hashMap("url", str));
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Finish caching optional HTML resources for ad #" + this.l.getAdIdNumber());
        }
    }

    public void b(boolean z) {
        this.n = z;
    }

    public void c(boolean z) {
        this.m = z;
    }

    private String d(String str) {
        if (a7.h(com.applovin.impl.sdk.k.o())) {
            str = a7.c(str);
        }
        if (this.l.isOpenMeasurementEnabled()) {
            return ((w4) this).a.d0().a(str, a2.a((AppLovinAdImpl) ((z4) this).g));
        }
        return str;
    }

    private void l() {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Caching non-optional HTML resources...");
        }
        this.l.d(d(a(this.l.o1(), this.l.c0(), this.l)));
        this.l.b(true);
        a(this.l);
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Finish caching non-optional HTML resources for ad #" + this.l.getAdIdNumber());
        }
        ((w4) this).c.f(((w4) this).b, "Ad HTML updated to reference locally cached non-optional resources = " + this.l.o1());
    }

    private void m() {
        Uri uriC;
        if (!k() && (uriC = c(this.l.s1())) != null) {
            this.l.u1();
            this.l.d(uriC);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        super.run();
        boolean zQ0 = this.l.Q0();
        boolean z = this.n;
        if (!zQ0 && !z) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Begin processing for non-streaming ad #" + this.l.getAdIdNumber() + "...");
            }
            i();
            l();
            m();
            e();
            n();
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Begin caching for streaming ad #" + this.l.getAdIdNumber() + "...");
            }
            i();
            if (zQ0) {
                if (this.m) {
                    e();
                }
                l();
                if (!this.m) {
                    e();
                }
                m();
            } else {
                e();
                l();
            }
        }
        j();
    }
}
