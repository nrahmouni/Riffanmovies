package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class S5 extends Mc {
    private Q5 o;
    private boolean p;

    @VisibleForTesting
    public static /* synthetic */ void A() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(S5 s5, AdMetaInfo adMetaInfo) {
        wh.p.g(s5, "this$0");
        wh.p.g(adMetaInfo, "$info");
        f5 f5VarP = s5.p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacksL = s5.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdLoadSucceeded(adMetaInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(S5 s5) {
        wh.p.g(s5, "this$0");
        f5 f5VarP = s5.p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacksL = s5.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDisplayFailed();
        }
        f5 f5VarP2 = s5.p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).a();
        }
        s5.y();
    }

    @SuppressLint({"SwitchIntDef"})
    private final boolean x() {
        byte bQ = q();
        if (bQ == 1) {
            f5 f5VarP = p();
            if (f5VarP != null) {
                ((g5) f5VarP).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(false, (short) 2147);
        } else if (bQ == 7) {
            I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            a(false, (short) 2168);
        } else {
            if (bQ != 5) {
                if (!this.p) {
                    return true;
                }
                Q5 q5 = this.o;
                if (q5 != null) {
                    q5.c((short) 2149);
                }
                I6.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
                f5 f5VarP3 = p();
                if (f5VarP3 != null) {
                    ((g5) f5VarP3).b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
                }
                return false;
            }
            if (this.o != null) {
                StringBuilder sb = new StringBuilder("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ");
                Q5 q6 = this.o;
                sb.append(q6 != null ? q6.I() : null);
                I6.a((byte) 1, "InMobi", sb.toString());
                f5 f5VarP4 = p();
                if (f5VarP4 != null) {
                    StringBuilder sb2 = new StringBuilder("An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ");
                    Q5 q7 = this.o;
                    sb2.append(q7 != null ? q7.I() : null);
                    ((g5) f5VarP4).b("InMobi", sb2.toString());
                }
                a(false, (short) 2148);
            }
        }
        return false;
    }

    private final void y() {
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.b((byte) 4);
        }
    }

    public final boolean B() {
        Q5 q5 = this.o;
        if (q5 != null && 2 == q()) {
            return q5.H0();
        }
        return false;
    }

    public final void a(Q5 q5) {
        this.o = q5;
    }

    public final Q5 z() {
        return this.o;
    }

    private final void a(boolean z, short s) {
        Q5 q5;
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).c("InterstitialUnifiedAdManager", "onShowFailure");
        }
        if (s != 0 && (q5 = this.o) != null) {
            q5.c(s);
        }
        s().post(new z6.w2(this));
        if (z) {
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).d("InterstitialUnifiedAdManager", "AdManager state - FAILED");
            }
            a((byte) 6);
            Q5 q6 = this.o;
            if (q6 != null) {
                q6.g();
            }
        }
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            ((g5) f5VarP3).a();
        }
    }

    public boolean C() {
        return this.o != null;
    }

    public final void E() {
        Q5 q5;
        gc gcVarG0;
        Q5 q6 = this.o;
        if ((q6 == null || (gcVarG0 = q6.G0()) == null || !gcVarG0.b) && (q5 = this.o) != null) {
            q5.K0();
        }
    }

    public Q0 j() {
        return this.o;
    }

    private final void e(AdMetaInfo adMetaInfo) {
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).c("InterstitialUnifiedAdManager", "onLoadSuccess");
        }
        super.c(adMetaInfo);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).d("InterstitialUnifiedAdManager", "AdManager state - LOADED");
        }
        a((byte) 2);
        s().post(new z6.u2(this, adMetaInfo));
    }

    public final void D() throws IllegalStateException {
        C0023h c0023hM;
        Q0 q0J;
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "render");
        }
        Q5 q5 = this.o;
        if (q5 != null) {
            if (q5.H0() && n() != null) {
                f5 f5VarP2 = p();
                if (f5VarP2 != null) {
                    ((g5) f5VarP2).c("InterstitialUnifiedAdManager", "already in ready state");
                }
                AdMetaInfo adMetaInfoN = n();
                wh.p.d(adMetaInfoN);
                e(adMetaInfoN);
                return;
            }
            if (this.p) {
                f5 f5VarP3 = p();
                if (f5VarP3 != null) {
                    ((g5) f5VarP3).b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
                }
                I6.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
                b(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                Q5 q6 = this.o;
                if (q6 != null) {
                    q6.b((short) 2128);
                    return;
                }
                return;
            }
            Q5 q7 = this.o;
            Y yI = null;
            if (q7 != null) {
                c0023hM = q7.m();
            } else {
                c0023hM = null;
            }
            Q5 q8 = this.o;
            if (q8 != null) {
                yI = q8.I();
            }
            boolean zA = a("InMobi", String.valueOf(yI));
            if (c0023hM == null) {
                f5 f5VarP4 = p();
                if (f5VarP4 != null) {
                    ((g5) f5VarP4).b("InterstitialUnifiedAdManager", "ad is null. failure");
                }
                b(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                Q5 q9 = this.o;
                if (q9 != null) {
                    q9.a((short) 2166);
                }
            }
            if (n() == null) {
                f5 f5VarP5 = p();
                if (f5VarP5 != null) {
                    ((g5) f5VarP5).b("InterstitialUnifiedAdManager", "ad meta info is null. failure");
                }
                b(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                Q5 q10 = this.o;
                if (q10 != null) {
                    q10.a((short) 2167);
                }
            }
            if (c0023hM != null && zA) {
                if (v() && (q0J = j()) != null) {
                    q0J.e((byte) 1);
                }
                f5 f5VarP6 = p();
                if (f5VarP6 != null) {
                    ((g5) f5VarP6).d("InterstitialUnifiedAdManager", "AdManager state - LOADING_INTO_VIEW");
                }
                a((byte) 8);
                Q5 q11 = this.o;
                if (q11 != null) {
                    q11.j0();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
    }

    public final void F() {
        gc gcVarG0;
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "show");
        }
        Q5 q5 = this.o;
        if (q5 != null) {
            gcVarG0 = q5.G0();
        } else {
            gcVarG0 = null;
        }
        if (gcVarG0 != null) {
            gcVarG0.b = true;
        }
        Q5 q6 = this.o;
        if (q6 != null) {
            q6.w0();
        }
        if (x()) {
            if (!t4.a.a()) {
                if (this.o != null) {
                    a(true, (short) 2141);
                    return;
                }
                return;
            }
            Q5 q7 = this.o;
            if (q7 != null && q7.e((byte) 4)) {
                this.p = true;
                Q5 q8 = this.o;
                if (q8 != null) {
                    q8.j(this);
                }
            }
        }
    }

    public void b(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).c("InterstitialUnifiedAdManager", "onAdFetchSuccess");
        }
        d(adMetaInfo);
        if (this.o == null) {
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).b("InterstitialUnifiedAdManager", "onAdFetchSuccess - adUnit is null - fail");
            }
            a((Q0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            a((short) 2190);
            return;
        }
        super.b(adMetaInfo);
        s().post(new z6.v2(this, adMetaInfo));
    }

    public void d() {
        s().post(new z6.t2(this));
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).d("InterstitialUnifiedAdManager", "AdManager state - DISPLAY_FAILED");
        }
        a((byte) 6);
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.g();
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).a();
        }
    }

    public void g() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "showTimeOut");
        }
        Q0 q0J = j();
        if (q0J != null) {
            if (q0J.Q() != 6 && q0J.Q() != 7) {
                a(true, (short) 2159);
            } else {
                q0J.a(this);
            }
        }
    }

    public void c(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).c("InterstitialUnifiedAdManager", "onAdLoadSucceeded");
        }
        if (this.o == null) {
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).b("InterstitialUnifiedAdManager", "adUnit is null");
            }
            c(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        e(adMetaInfo);
    }

    public static /* synthetic */ void a(S5 s5, Y9 y9, Context context, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            str = "intHtml";
        }
        s5.a(y9, context, z, str);
    }

    public final void a(Y9 y9, Context context, boolean z, String str) {
        Q5 q5;
        Q5 q6;
        wh.p.g(y9, "pubSettings");
        wh.p.g(context, "context");
        wh.p.g(str, "logType");
        if (this.o == null) {
            this.o = new Q5(context, new W("int").a(y9.a).c(y9.b).a(y9.c).e(y9.e).b(y9.f).a(), this);
        }
        if (z) {
            w();
        }
        String str2 = y9.e;
        if (str2 != null) {
            f5 f5VarP = p();
            if (f5VarP != null) {
                ((g5) f5VarP).a();
            }
            a(Ea.a(str, str2, false));
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).a("InterstitialUnifiedAdManager", "Ad Unit initialised");
            }
            f5 f5VarP3 = p();
            if (f5VarP3 != null && (q6 = this.o) != null) {
                q6.a(f5VarP3);
            }
            f5 f5VarP4 = p();
            if (f5VarP4 != null) {
                ((g5) f5VarP4).a("InterstitialUnifiedAdManager", "adding interstitialAdUnit in referenceTracker");
            }
            Q5 q7 = this.o;
            wh.p.d(q7);
            Ea.a(q7, p());
        }
        Q5 q8 = this.o;
        if (q8 != null) {
            q8.a(context);
        }
        Q5 q9 = this.o;
        if (q9 != null) {
            q9.a(y9.c);
        }
        Q5 q10 = this.o;
        if (q10 != null) {
            q10.c("activity");
        }
        if (y9.d && (q5 = this.o) != null) {
            q5.F0();
        }
        WatermarkData watermarkDataT = t();
        if (watermarkDataT != null) {
            Q5 q11 = this.o;
            if (q11 != null) {
                q11.a(watermarkDataT);
            }
            f5 f5VarP5 = p();
            if (f5VarP5 != null) {
                ((g5) f5VarP5).c("InterstitialUnifiedAdManager", "setting up watermark");
            }
        }
    }

    public final void c(PublisherCallbacks publisherCallbacks) {
        Q5 q5;
        wh.p.g(publisherCallbacks, "callbacks");
        if (l() == null) {
            b(publisherCallbacks);
        }
        if (wh.p.b(u(), Boolean.FALSE)) {
            Q5 q6 = this.o;
            if (q6 != null) {
                q6.a((short) 2006);
            }
            publisherCallbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            f5 f5VarP = p();
            if (f5VarP != null) {
                ((g5) f5VarP).b("InMobi", "Cannot call load() API after calling load(byte[])");
            }
            I6.a((byte) 1, "InMobi", "Cannot call load() API after calling load(byte[])");
            return;
        }
        if (this.p) {
            Q5 q7 = this.o;
            if (q7 != null) {
                q7.a((short) 2004);
            }
            publisherCallbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            }
            I6.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            return;
        }
        a(Boolean.TRUE);
        Q5 q8 = this.o;
        if (q8 == null || !a("InMobi", String.valueOf(q8.I()), publisherCallbacks) || (q5 = this.o) == null || !q5.e(o())) {
            return;
        }
        a((byte) 1);
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            StringBuilder sb = new StringBuilder("Fetching an Interstitial ad for placement id: ");
            Q5 q9 = this.o;
            sb.append(q9 != null ? q9.I() : null);
            ((g5) f5VarP3).c("InterstitialUnifiedAdManager", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder("Fetching an Interstitial ad for placement id: ");
        Q5 q10 = this.o;
        sb2.append(q10 != null ? q10.I() : null);
        I6.a((byte) 2, "InterstitialUnifiedAdManager", sb2.toString());
        Q5 q11 = this.o;
        if (q11 != null) {
            q11.g(this);
        }
        Q5 q12 = this.o;
        if (q12 != null) {
            q12.c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(S5 s5) {
        wh.p.g(s5, "this$0");
        f5 f5VarP = s5.p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacksL = s5.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDisplayFailed();
        }
        s5.y();
    }

    public void b() {
        s().post(new z6.s2(this));
        f5 f5VarP = p();
        if (f5VarP != null) {
            ((g5) f5VarP).d("InterstitialUnifiedAdManager", "AdManager state - CREATED");
        }
        a((byte) 0);
        a((Boolean) null);
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.g();
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).a();
        }
    }

    @SuppressLint({"SwitchIntDef"})
    private final void c(Q0 q0, InMobiAdRequestStatus inMobiAdRequestStatus) {
        byte bQ = q();
        if (bQ == 8 || bQ == 1) {
            b(q0, inMobiAdRequestStatus);
            return;
        }
        if (bQ == 2) {
            I6.a((byte) 1, "InMobi", "Unable to Show Ad, canShowAd Failed");
            f5 f5VarP = p();
            if (f5VarP != null) {
                ((g5) f5VarP).b("InMobi", "Unable to Show Ad, canShowAd Failed");
            }
            a(true, (short) 0);
            return;
        }
        if (bQ == 5) {
            I6.a((byte) 1, "InMobi", "Ad will be dismissed, Internal error");
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).b("InMobi", "Ad will be dismissed, Internal error");
            }
            y();
            b();
            return;
        }
        I6.a((byte) 1, "InMobi", "Invalid state passed in fireErrorScenarioCallback");
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            ((g5) f5VarP3).b("InMobi", "Invalid state passed in fireErrorScenarioCallback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(S5 s5, AdMetaInfo adMetaInfo) {
        wh.p.g(s5, "this$0");
        wh.p.g(adMetaInfo, "$info");
        f5 f5VarP = s5.p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacksL = s5.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdFetchSuccessful(adMetaInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(S5 s5) {
        wh.p.g(s5, "this$0");
        f5 f5VarP = s5.p();
        if (f5VarP != null) {
            ((g5) f5VarP).a("InterstitialUnifiedAdManager", "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacksL = s5.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDismissed();
        }
    }

    public void a(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        super.a(adMetaInfo);
        Q0 q0J = j();
        if (q0J != null) {
            q0J.x0();
        }
        this.p = false;
    }

    public void a(WatermarkData watermarkData) {
        wh.p.g(watermarkData, "watermarkData");
        super.a(watermarkData);
        Q5 q5 = this.o;
        if (q5 != null) {
            q5.a(watermarkData);
        }
    }
}
