package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class s1 extends r1 {
    private final t1 N;
    private c0 O;
    private long P;
    private final AtomicBoolean Q;

    private long D() {
        com.applovin.impl.sdk.ad.b bVar = ((r1) this).a;
        if (!(bVar instanceof com.applovin.impl.sdk.ad.a)) {
            return 0L;
        }
        float fP1 = ((com.applovin.impl.sdk.ad.a) bVar).p1();
        if (fP1 <= 0.0f) {
            fP1 = ((r1) this).a.s();
        }
        return (long) (a7.c(fP1) * (((double) ((r1) this).a.I()) / 100.0d));
    }

    private int E() {
        c0 c0Var;
        int iMin = 100;
        if (i()) {
            if (!F() && (c0Var = this.O) != null) {
                iMin = (int) Math.min(100.0d, ((this.P - c0Var.b()) / this.P) * 100.0d);
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.a("AppLovinFullscreenActivity", "Ad engaged at " + iMin + "%");
            }
        }
        return iMin;
    }

    public boolean F() {
        if (!(((r1) this).K && ((r1) this).a.j1()) && i()) {
            return this.Q.get();
        }
        return true;
    }

    public void a() {
    }

    public void a(ViewGroup viewGroup) {
        this.N.a(((r1) this).k, ((r1) this).j, ((r1) this).i, viewGroup);
        if (a(false)) {
            return;
        }
        com.applovin.impl.adview.k kVar = ((r1) this).j;
        if (kVar != null) {
            kVar.b();
        }
        SpecialsBridge.appLovinAdViewRenderAd(((r1) this).i, ((r1) this).a);
        a("javascript:al_onPoststitialShow();", ((r1) this).a.H());
        if (i()) {
            long jD = D();
            this.P = jD;
            if (jD > 0) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((r1) this).c.a("AppLovinFullscreenActivity", "Scheduling timer for ad fully watched in " + this.P + "ms...");
                }
                this.O = c0.a(this.P, ((r1) this).b, new ed(this));
            }
        }
        if (((r1) this).k != null) {
            if (((r1) this).a.s() >= 0) {
                a(((r1) this).k, ((r1) this).a.s(), new fd(this));
            } else {
                ((r1) this).k.setVisibility(0);
            }
        }
        J();
        ((r1) this).b.q0().a(new f6(((r1) this).b, "updateMainViewOM", new gd(this)), r5.b.OTHER, TimeUnit.SECONDS.toMillis(1L));
        q();
        super.c(a7.e(((r1) this).b));
    }

    public void b() {
    }

    public void b(long j) {
    }

    public void w() {
    }

    public void x() {
        a((ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.adview.g gVar = ((r1) this).k;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = ((r1) this).j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = ((r1) this).j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        ((r1) this).a.getAdEventTracker().b(((r1) this).i, arrayList);
    }

    public void B() {
        this.N.a(((r1) this).l);
        ((r1) this).q = SystemClock.elapsedRealtime();
        this.Q.set(true);
    }

    public void J() {
        long jZ;
        long millis = 0;
        if (((r1) this).a.Y() >= 0 || ((r1) this).a.Z() >= 0) {
            if (((r1) this).a.Y() >= 0) {
                jZ = ((r1) this).a.Y();
            } else {
                if (((r1) this).a.f1()) {
                    int iP1 = (int) ((com.applovin.impl.sdk.ad.a) ((r1) this).a).p1();
                    if (iP1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iP1);
                    } else {
                        int iS = (int) ((r1) this).a.s();
                        if (iS > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iS);
                        }
                    }
                }
                jZ = (long) (millis * (((double) ((r1) this).a.Z()) / 100.0d));
            }
            c(jZ);
        }
    }

    public s1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.N = new t1(((r1) this).a, ((r1) this).d, ((r1) this).b);
        this.Q = new AtomicBoolean();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.Q.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        ((r1) this).q = SystemClock.elapsedRealtime();
    }

    public void f() {
        super.f();
        B();
    }

    public void g() {
        super.g();
        B();
    }

    public void n() {
        super.a(E(), false, F(), -2L);
    }

    public void y() {
        super.y();
        this.Q.set(true);
    }

    public void a(String str) {
        if (!((Boolean) ((r1) this).b.a(l4.l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = ((r1) this).a;
            if (bVar != null) {
                bVar.a(str);
            }
            n();
        }
        c0 c0Var = this.O;
        if (c0Var != null) {
            c0Var.a();
            this.O = null;
        }
        super.a(str);
    }
}
