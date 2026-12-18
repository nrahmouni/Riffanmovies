package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class P1 extends Mc {
    private final String o = "InMobi";
    private final String p = P1.class.getSimpleName();
    private K1 q;
    private K1 r;
    private K1 s;
    private K1 t;

    public final void a(Context context, Y9 y9, String str, String str2) {
        wh.p.g(context, "context");
        wh.p.g(y9, "pubSettings");
        wh.p.g(str, "adSize");
        wh.p.g(str2, "logType");
        wh.p.f(this.p, "TAG");
        W w = new W("banner");
        wh.p.g(context, "context");
        Y yA = w.d(context instanceof Activity ? "activity" : "others").a(y9.a).c(y9.b).a(y9.c).a(str).a(y9.d).e(y9.e).b(y9.f).a();
        String str3 = y9.e;
        if (str3 != null) {
            f5 f5VarP = p();
            if (f5VarP != null) {
                ((g5) f5VarP).a();
            }
            a(Ea.a(str2, str3, false));
        }
        K1 k1 = this.q;
        if (k1 == null || this.r == null) {
            this.q = new K1(context, yA, this);
            K1 k2 = new K1(context, yA, this);
            this.r = k2;
            this.t = this.q;
            this.s = k2;
        } else {
            k1.a(context, yA, this);
            K1 k3 = this.r;
            if (k3 != null) {
                k3.a(context, yA, this);
            }
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            K1 k4 = this.q;
            if (k4 != null) {
                k4.a(f5VarP2);
            }
            K1 k6 = this.r;
            if (k6 != null) {
                k6.a(f5VarP2);
            }
            f5 f5VarP3 = p();
            if (f5VarP3 != null) {
                String str4 = this.p;
                wh.p.f(str4, "TAG");
                ((g5) f5VarP3).a(str4, "adding mBannerAdUnit1 to reference tracker");
            }
            B6 b6 = Ea.a;
            K1 k7 = this.q;
            wh.p.d(k7);
            Ea.a(k7, p());
            f5 f5VarP4 = p();
            if (f5VarP4 != null) {
                String str5 = this.p;
                wh.p.f(str5, "TAG");
                ((g5) f5VarP4).a(str5, "adding mBannerAdUnit2 to reference tracker");
            }
            K1 k8 = this.r;
            wh.p.d(k8);
            Ea.a(k8, p());
        }
        WatermarkData watermarkDataT = t();
        if (watermarkDataT != null) {
            K1 k9 = this.q;
            if (k9 != null) {
                k9.a(watermarkDataT);
            }
            K1 k10 = this.r;
            if (k10 != null) {
                k10.a(watermarkDataT);
            }
        }
    }

    @Override // com.inmobi.media.Mc
    public void b(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "onAdFetchSuccess ", this));
        }
        d(adMetaInfo);
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        K1 k1 = this.t;
        if ((k1 != null ? k1.m() : null) == null) {
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                String str2 = this.p;
                wh.p.f(str2, "TAG");
                ((g5) f5VarP2).b(str2, "backgroundAdUnit ad object is null");
            }
            a((Q0) null, inMobiAdRequestStatus);
            b((short) 2189);
            return;
        }
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            String str3 = this.p;
            wh.p.f(str3, "TAG");
            ((g5) f5VarP3).a(str3, "Ad fetch successful, calling loadAd()");
        }
        super.b(adMetaInfo);
        s().post(new z6.s1(this, adMetaInfo));
    }

    public final boolean x() {
        K1 k1;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "canProceedForSuccess ", this));
        }
        if (this.s != null && (k1 = this.t) != null) {
            k1.Q();
        }
        return true;
    }

    public final boolean y() {
        K1 k1;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "canScheduleRefresh ", this));
        }
        K1 k2 = this.t;
        if (k2 == null) {
            return false;
        }
        Byte bValueOf = Byte.valueOf(k2.Q());
        if ((bValueOf == null || bValueOf.byteValue() != 4) && ((bValueOf == null || bValueOf.byteValue() != 1) && ((bValueOf == null || bValueOf.byteValue() != 2) && ((k1 = this.s) == null || k1.Q() != 7)))) {
            return true;
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = this.p;
            wh.p.f(str2, "TAG");
            ((g5) f5VarP2).a(str2, "Ignoring an attempt to schedule refresh when an ad is already loading or active.");
        }
        return false;
    }

    public final void z() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).a(str, O1.a(str, "TAG", "clear ", this));
        }
        L();
        K1 k1 = this.q;
        if (k1 != null) {
            k1.g();
        }
        this.q = null;
        K1 k2 = this.r;
        if (k2 != null) {
            k2.g();
        }
        this.r = null;
        a((f5) null);
        this.s = null;
        this.t = null;
        a((Boolean) null);
    }

    private final boolean I() {
        K1 k1 = this.s;
        Byte bValueOf = k1 != null ? Byte.valueOf(k1.Q()) : null;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).c(str, "shouldUseForegroundUnit " + this + " state - " + bValueOf);
        }
        return (bValueOf != null && bValueOf.byteValue() == 4) || (bValueOf != null && bValueOf.byteValue() == 7) || (bValueOf != null && bValueOf.byteValue() == 6);
    }

    public final boolean B() {
        wh.p.f(this.p, "TAG");
        wh.p.b(this.s, this.q);
        wh.p.f(this.p, "TAG");
        wh.p.b(this.t, this.q);
        wh.p.f(this.p, "TAG");
        wh.p.b(this.s, this.r);
        wh.p.f(this.p, "TAG");
        wh.p.b(this.t, this.r);
        wh.p.f(this.p, "TAG");
        K1 k1 = this.q;
        if (k1 != null) {
            k1.E0();
        }
        K1 k2 = this.q;
        if (k2 != null) {
            k2.Q();
        }
        Objects.toString(this.q);
        wh.p.f(this.p, "TAG");
        K1 k3 = this.r;
        if (k3 != null) {
            k3.E0();
        }
        K1 k4 = this.r;
        if (k4 != null) {
            k4.Q();
        }
        Objects.toString(this.r);
        K1 k6 = this.s;
        if (k6 != null) {
            return k6.E0();
        }
        return false;
    }

    public final boolean C() {
        h hVarM;
        K1 k1 = this.s;
        if (k1 == null || (hVarM = k1.m()) == null) {
            return false;
        }
        return wh.p.b(hVarM.p(), "audio");
    }

    public boolean D() {
        return (this.q == null || this.r == null) ? false : true;
    }

    @Override // com.inmobi.media.Mc
    public void c(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "onAdLoadSucceeded ", this));
        }
        super.c(adMetaInfo);
        a((byte) 0);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = this.p;
            wh.p.f(str2, "TAG");
            ((g5) f5VarP2).a(str2, "Ad load successful, providing callback");
        }
        s().post(new z6.u1(this, adMetaInfo));
    }

    private final void J() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "submitAdShowFail ", this));
        }
        Q0 q0J = j();
        if (q0J != null) {
            q0J.c((short) 2239);
        }
    }

    public final int A() {
        AdConfig adConfigJ;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "defaultRefreshInterval ", this));
        }
        Q0 q0J = j();
        if (q0J != null && (adConfigJ = q0J.j()) != null) {
            return adConfigJ.getDefaultRefreshInterval();
        }
        return -1;
    }

    public final void E() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).a(str, O1.a(str, "TAG", "pause ", this));
        }
        K1 k1 = this.s;
        if (k1 != null) {
            k1.F0();
        }
    }

    public final void F() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "registerLifeCycleCallbacks ", this));
        }
        K1 k1 = this.q;
        if (k1 != null) {
            k1.H0();
        }
        K1 k2 = this.r;
        if (k2 != null) {
            k2.H0();
        }
    }

    public final void G() throws IllegalStateException {
        K1 k1;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).a(str, O1.a(str, "TAG", "render ", this));
        }
        K1 k2 = this.t;
        if (k2 != null) {
            if (a(this.o, k2.I().toString())) {
                if (v() && (k1 = this.t) != null) {
                    k1.e((byte) 1);
                }
                a((byte) 8);
                k2.j0();
                return;
            }
            return;
        }
        throw new IllegalStateException(Mc.m);
    }

    public final void H() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).a(str, O1.a(str, "TAG", "resume ", this));
        }
        K1 k1 = this.s;
        if (k1 != null) {
            k1.G0();
        }
    }

    public final void K() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "swapAdUnits ", this));
        }
        K1 k1 = this.s;
        if (k1 == null) {
            this.s = this.q;
            this.t = this.r;
        } else if (wh.p.b(k1, this.q)) {
            this.s = this.r;
            this.t = this.q;
        } else if (wh.p.b(k1, this.r)) {
            this.s = this.q;
            this.t = this.r;
        }
    }

    public final void L() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "unregisterLifeCycleCallbacks ", this));
        }
        K1 k1 = this.q;
        if (k1 != null) {
            k1.J0();
        }
        K1 k2 = this.r;
        if (k2 != null) {
            k2.J0();
        }
    }

    @Override // com.inmobi.media.Mc
    public Q0 j() {
        if (I()) {
            return this.s;
        }
        return this.t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(P1 p1, AdMetaInfo adMetaInfo) {
        ih.s sVar;
        wh.p.g(p1, "this$0");
        wh.p.g(adMetaInfo, "$info");
        f5 f5VarP = p1.p();
        if (f5VarP != null) {
            String str = p1.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacksL = p1.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdLoadSucceeded(adMetaInfo);
            sVar = ih.s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            p1.b((short) 2184);
        }
    }

    @Override // com.inmobi.media.Mc
    public void b() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "onAdDismissed ", this));
        }
        a((byte) 0);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = this.p;
            wh.p.f(str2, "TAG");
            ((g5) f5VarP2).d(str2, "AdManager state - CREATED");
        }
        super.b();
    }

    private final void b(RelativeLayout relativeLayout) {
        Y yI;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).a(str, O1.a(str, "TAG", "displayInternal ", this));
        }
        K1 k1 = this.s;
        if (k1 == null) {
            return;
        }
        x xVarK = k1.k();
        Ya ya = xVarK instanceof Ya ? (Ya) xVarK : null;
        if (ya == null) {
            return;
        }
        md viewableAd = ya.getViewableAd();
        K1 k2 = this.s;
        if (k2 != null && (yI = k2.I()) != null && yI.p()) {
            ya.e();
        }
        View viewD = viewableAd.d();
        viewableAd.a(new HashMap());
        ViewParent parent = ya.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (viewGroup == null) {
            relativeLayout.addView(viewD, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewD, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(P1 p1, AdMetaInfo adMetaInfo) {
        wh.p.g(p1, "this$0");
        wh.p.g(adMetaInfo, "$info");
        f5 f5VarP = p1.p();
        if (f5VarP != null) {
            String str = p1.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacksL = p1.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdFetchSuccessful(adMetaInfo);
            return;
        }
        f5 f5VarP2 = p1.p();
        if (f5VarP2 != null) {
            String str2 = p1.p;
            wh.p.f(str2, "TAG");
            ((g5) f5VarP2).b(str2, "callback null");
        }
    }

    @UiThread
    public void a(int i, int i2, Ya ya) {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "onShowNextPodAd ", this));
        }
        super.a(i, i2, ya);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = this.p;
            ((g5) f5VarP2).a(str2, x8.a(str2, "TAG", "on Show next pod ad index: ", i));
        }
        try {
            ViewParent parent = ya != null ? ya.getParent() : null;
            InMobiBanner inMobiBanner = parent instanceof InMobiBanner ? (InMobiBanner) parent : null;
            if (inMobiBanner != null) {
                K1 k1 = this.s;
                if (k1 != null) {
                    k1.b(i2, true);
                }
                b(inMobiBanner);
                s().post(new z6.t1(this, i2));
                return;
            }
            K1 k2 = this.s;
            if (k2 != null) {
                k2.f(i2);
            }
            K1 k3 = this.s;
            if (k3 != null) {
                k3.b(i2, false);
            }
        } catch (Exception unused) {
            K1 k4 = this.s;
            if (k4 != null) {
                k4.f(i2);
            }
            K1 k6 = this.s;
            if (k6 != null) {
                k6.b(i2, false);
            }
        }
    }

    public final void b(short s) {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "submitAdLoadFailed ", this));
        }
        Q0 q0J = j();
        if (q0J != null) {
            q0J.b(s);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(P1 p1, int i) {
        wh.p.g(p1, "this$0");
        K1 k1 = p1.s;
        if (k1 != null) {
            k1.a(i, false);
        }
    }

    @UiThread
    public final void a(PublisherCallbacks publisherCallbacks, String str, boolean z) {
        K1 k1;
        wh.p.g(publisherCallbacks, "callbacks");
        wh.p.g(str, "adSize");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str2 = this.p;
            ((g5) f5VarP).c(str2, O1.a(str2, "TAG", "load 1 ", this));
        }
        if (wh.p.b(u(), Boolean.FALSE)) {
            b(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            K1 k2 = this.t;
            if (k2 != null) {
                k2.a((short) 2006);
            }
            I6.a((byte) 1, this.o, "Cannot call load() API after calling load(byte[])");
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                String str3 = this.p;
                wh.p.f(str3, "TAG");
                ((g5) f5VarP2).b(str3, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        a(Boolean.TRUE);
        if (l() == null) {
            b(publisherCallbacks);
        }
        K1 k3 = this.t;
        if (k3 == null || !a(this.o, String.valueOf(k3.I()), publisherCallbacks) || (k1 = this.t) == null || !k1.e(o())) {
            return;
        }
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            String str4 = this.p;
            wh.p.f(str4, "TAG");
            ((g5) f5VarP3).d(str4, "AdManager state - LOADING");
        }
        a((byte) 1);
        d(null);
        K1 k4 = this.t;
        wh.p.d(k4);
        k4.e(str);
        K1 k6 = this.t;
        wh.p.d(k6);
        k6.e(z);
    }

    @Override // com.inmobi.media.Mc
    public void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        K1 k1;
        wh.p.g(publisherCallbacks, "callbacks");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).a(str, O1.a(str, "TAG", "load 2 ", this));
        }
        if (wh.p.b(u(), Boolean.TRUE)) {
            I6.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                String str2 = this.p;
                wh.p.f(str2, "TAG");
                ((g5) f5VarP2).b(str2, "Cannot call load(byte[]) API after load() API is called");
                return;
            }
            return;
        }
        a(Boolean.FALSE);
        a((byte) 1);
        b(publisherCallbacks);
        if (this.t != null) {
            K1 k2 = this.s;
            if ((k2 == null || !k2.Y()) && (k1 = this.t) != null && k1.e((byte) 1)) {
                f5 f5VarP3 = p();
                if (f5VarP3 != null) {
                    String str3 = this.p;
                    wh.p.f(str3, "TAG");
                    ((g5) f5VarP3).a(str3, "timer started - load banner");
                }
                K1 k3 = this.t;
                if (k3 != null) {
                    k3.e0();
                }
                K1 k4 = this.t;
                if (k4 != null) {
                    k4.a(bArr);
                }
            }
        }
    }

    public final void a(RelativeLayout relativeLayout) {
        Y yI;
        wh.p.g(relativeLayout, "banner");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).a(str, O1.a(str, "TAG", "displayAd ", this));
        }
        K1 k1 = this.s;
        x xVarK = k1 != null ? k1.k() : null;
        Ya ya = xVarK instanceof Ya ? (Ya) xVarK : null;
        if (ya == null) {
            return;
        }
        md viewableAd = ya.getViewableAd();
        K1 k2 = this.s;
        if (k2 != null && (yI = k2.I()) != null && yI.p()) {
            ya.e();
        }
        ViewParent parent = ya.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View viewD = viewableAd.d();
        viewableAd.a(new HashMap());
        K1 k3 = this.t;
        if (k3 != null) {
            k3.F0();
        }
        K1 k4 = this.s;
        if (k4 != null && k4.Q() == 8) {
            View view = new View(relativeLayout.getContext());
            view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            view.setBackgroundColor(-16777216);
            a(viewGroup, relativeLayout, layoutParams, view);
            J();
        } else {
            a(viewGroup, relativeLayout, layoutParams, viewD);
        }
        K1 k6 = this.t;
        if (k6 != null) {
            k6.g();
        }
    }

    private static final void a(ViewGroup viewGroup, RelativeLayout relativeLayout, RelativeLayout.LayoutParams layoutParams, View view) {
        if (viewGroup == null) {
            relativeLayout.addView(view, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(view, layoutParams);
        }
    }

    @Override // com.inmobi.media.Mc
    public void a(WatermarkData watermarkData) {
        wh.p.g(watermarkData, "watermarkData");
        super.a(watermarkData);
        K1 k1 = this.q;
        if (k1 != null) {
            k1.a(watermarkData);
        }
        K1 k2 = this.r;
        if (k2 != null) {
            k2.a(watermarkData);
        }
    }

    public final int a(int i, int i2) {
        AdConfig adConfigJ;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "getRefreshInterval ", this));
        }
        K1 k1 = this.t;
        if (k1 == null || (adConfigJ = k1.j()) == null) {
            return i2;
        }
        return i < adConfigJ.getMinimumRefreshInterval() ? adConfigJ.getMinimumRefreshInterval() : i;
    }

    public final boolean a(long j) {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            ((g5) f5VarP).c(str, O1.a(str, "TAG", "checkForRefreshRate ", this));
        }
        K1 k1 = this.t;
        if (k1 == null) {
            return false;
        }
        AdConfig adConfigJ = k1.j();
        wh.p.d(adConfigJ);
        int minimumRefreshInterval = adConfigJ.getMinimumRefreshInterval();
        if (SystemClock.elapsedRealtime() - j >= minimumRefreshInterval * 1000) {
            return true;
        }
        a((short) 2175);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = this.p;
            wh.p.f(str2, "TAG");
            ((g5) f5VarP2).b(str2, "Early refresh request");
        }
        b(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + minimumRefreshInterval + " seconds"));
        String str3 = this.p;
        wh.p.f(str3, "TAG");
        StringBuilder sb = new StringBuilder("Ad cannot be refreshed before ");
        sb.append(minimumRefreshInterval);
        sb.append(" seconds (AdPlacement Id = ");
        K1 k2 = this.t;
        sb.append(k2 != null ? k2.I() : null);
        sb.append(')');
        I6.a((byte) 1, str3, sb.toString());
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            String str4 = this.p;
            wh.p.f(str4, "TAG");
            StringBuilder sb2 = new StringBuilder("Ad cannot be refreshed before ");
            sb2.append(minimumRefreshInterval);
            sb2.append(" seconds (AdPlacement Id = ");
            K1 k3 = this.t;
            sb2.append(k3 != null ? k3.I() : null);
            sb2.append(')');
            ((g5) f5VarP3).b(str4, sb2.toString());
        }
        return false;
    }
}
