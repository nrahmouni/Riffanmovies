package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class C7 extends Q0 {
    public static final /* synthetic */ int P = 0;
    public WeakReference M;
    public boolean N;
    public int O;

    public final byte J() {
        return (byte) 0;
    }

    public final void a(int i, Ya ya) {
        wh.p.g(ya, "renderView");
    }

    public final void b() {
    }

    public final String q() {
        return "native";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7(Context context, Y y, v8 v8Var) {
        super(context, y, v8Var);
        wh.p.g(context, "context");
        wh.p.g(y, "placement");
        wh.p.f("C7", "TAG");
        y.l();
        a(context, y, v8Var);
    }

    public final void E0() {
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).a("C7", "renderAdPostInternetCheck");
        }
        k0();
        try {
            if (!o0()) {
                S0 s0S = s();
                s0S.getClass();
                s0S.g = SystemClock.elapsedRealtime();
                d0();
                return;
            }
            f5 f5Var2 = ((Q0) this).j;
            if (f5Var2 != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var2).b("C7", "render ad is blocked");
            }
        } catch (IllegalStateException e) {
            f5 f5Var3 = ((Q0) this).j;
            if (f5Var3 != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var3).a("C7", "Exception while loading ad.", e);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2134);
        }
    }

    public final void a(Context context) {
        wh.p.g(context, "context");
        super.a(context);
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "setContainerContext");
        }
        x xVarK = k();
        if (xVarK instanceof t7) {
            ((t7) xVarK).a(context);
        }
    }

    public final void b(E0 e0) {
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "handleAdScreenDisplayed");
        }
        if (Q() == 4) {
            f5 f5Var2 = ((Q0) this).j;
            if (f5Var2 != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var2).d("C7", "AdUnit " + this + " state change - RENDERED");
            }
            d((byte) 6);
        } else if (Q() == 6) {
            this.O++;
        }
        f5 f5Var3 = ((Q0) this).j;
        if (f5Var3 != null) {
            ((g5) f5Var3).a("InMobi", "Successfully displayed fullscreen for placement id: " + I());
        }
        if (this.O == 0) {
            if (e0 != null) {
                f5 f5Var4 = ((Q0) this).j;
                if (f5Var4 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var4).a("C7", "callback - onAdDisplayed");
                }
                d(e0);
                return;
            }
            f5 f5Var5 = ((Q0) this).j;
            if (f5Var5 != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var5).b("C7", "listener is null. cannot give AdDisplayed callback");
            }
        }
    }

    public final HashMap o() {
        HashMap map = new HashMap();
        map.put("a-parentViewWidth", String.valueOf(N3.d().a));
        map.put("a-productVersion", "NS-1.0.0-20160411");
        map.put("trackerType", "url_ping");
        return map;
    }

    public final void r0() {
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "signalSuccess");
        }
        A aV = v();
        int iHashCode = hashCode();
        e8 e8Var = new e8(this);
        aV.getClass();
        A.a(iHashCode, e8Var);
    }

    public final void D0() {
        try {
            super.g();
        } catch (Exception e) {
            f5 f5Var = ((Q0) this).j;
            if (f5Var != null) {
                ((g5) f5Var).b("C7", Ed.a(e, j6.a("C7", "TAG", "SDK encountered unexpected error in destroying native ad unit; ")));
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void c0() {
        if (Z()) {
            f5 f5Var = ((Q0) this).j;
            if (f5Var != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var).b("C7", "Ad unit is already destroyed! Returning ...");
                return;
            }
            return;
        }
        E0 e0R = r();
        if (f0()) {
            f5 f5Var2 = ((Q0) this).j;
            if (f5Var2 != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var2).b("C7", "Some of the dependency libraries for InMobiNative not found");
            }
            if (e0R != null) {
                e0R.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
                return;
            }
            return;
        }
        if (1 != Q() && 2 != Q()) {
            f5 f5Var3 = ((Q0) this).j;
            if (f5Var3 != null) {
                StringBuilder sbA = j6.a("C7", "TAG", "Fetching a Native ad for placement id: ");
                sbA.append(I());
                ((g5) f5Var3).a("C7", sbA.toString());
            }
            if (4 == Q()) {
                if (!W()) {
                    f5 f5Var4 = ((Q0) this).j;
                    if (f5Var4 != null) {
                        wh.p.f("C7", "TAG");
                        ((g5) f5Var4).a("C7", "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    if (e0R != null) {
                        Context contextT = t();
                        f5 f5Var5 = ((Q0) this).j;
                        if (f5Var5 != null) {
                            wh.p.f("C7", "TAG");
                            ((g5) f5Var5).c("C7", "setContainerContext");
                        }
                        x xVarK = k();
                        if (xVarK instanceof t7) {
                            ((t7) xVarK).a(contextT);
                        }
                        f5 f5Var6 = ((Q0) this).j;
                        if (f5Var6 != null) {
                            wh.p.f("C7", "TAG");
                            ((g5) f5Var6).a("C7", "callback - onFetchSuccess");
                        }
                        f5 f5Var7 = ((Q0) this).j;
                        if (f5Var7 != null) {
                            wh.p.f("C7", "TAG");
                            ((g5) f5Var7).a("C7", "callback - onLoadSuccess");
                        }
                        e(e0R);
                        f(e0R);
                        return;
                    }
                    return;
                }
                f5 f5Var8 = ((Q0) this).j;
                if (f5Var8 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var8).b("C7", "ad is expired - destroy");
                }
                D0();
            }
            e0();
            super.c0();
            return;
        }
        f5 f5Var9 = ((Q0) this).j;
        if (f5Var9 != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var9).b("C7", "An ad load is already in progress");
        }
    }

    public final void j0() {
        if (p0()) {
            f5 f5Var = ((Q0) this).j;
            if (f5Var != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var).a("C7", "renderAd without internet check");
            }
            E0();
            return;
        }
        f5 f5Var2 = ((Q0) this).j;
        if (f5Var2 != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var2).a("C7", "renderAd");
        }
        a(new A7(this), new B7(this));
    }

    public final View a(View view, ViewGroup viewGroup, int i) {
        View view2;
        wh.p.g(viewGroup, "parent");
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "getAdView");
        }
        View viewA = null;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            if (!t4.a.a()) {
                D0();
                f5 f5Var2 = ((Q0) this).j;
                if (f5Var2 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var2).b("C7", "dropping because of GDPR");
                }
                return null;
            }
            if (W()) {
                f5 f5Var3 = ((Q0) this).j;
                if (f5Var3 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var3).a("C7", "Ad has expired.");
                }
                D0();
                return null;
            }
            if (Q() != 4 && Q() != 6) {
                f5 f5Var4 = ((Q0) this).j;
                if (f5Var4 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var4).b("C7", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                }
                I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                f5 f5Var5 = ((Q0) this).j;
                if (f5Var5 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var5).b("C7", "Ad Load is not complete");
                }
                WeakReference weakReference = this.M;
                if (weakReference == null || (view2 = (View) weakReference.get()) == null) {
                    return null;
                }
                View view3 = new View(Kb.d());
                view3.setLayoutParams(view2.getLayoutParams());
                return view3;
            }
            t7 t7VarG = G();
            if (t7VarG != null) {
                boolean z = this.N;
                f5 f5Var6 = t7VarG.j;
                if (f5Var6 != null) {
                    String str = t7VarG.m;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var6).c(str, "showOnLockScreen - " + z);
                }
                t7VarG.D = z;
                t7VarG.B = i;
                md viewableAd = t7VarG.getViewableAd();
                viewA = viewableAd != null ? viewableAd.a(view, viewGroup, true) : null;
                this.M = new WeakReference(viewA);
                Handler handlerD = D();
                if (handlerD != null) {
                    handlerD.post(new z6.h(this, viewableAd));
                }
            }
            return viewA;
        }
        f5 f5Var7 = ((Q0) this).j;
        if (f5Var7 != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var7).b("C7", "getPrimaryView called on background thread");
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD), false, (short) 2150);
        return null;
    }

    public static final void a(C7 c7, md mdVar) {
        wh.p.g(c7, "this$0");
        f5 f5Var = ((Q0) c7).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).a("C7", "start tracking for impression");
        }
        if (mdVar != null) {
            mdVar.a(null);
        }
    }

    public final void a(x0 x0Var) {
        wh.p.g(x0Var, "adSet");
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "handleAdFetchSuccessful");
        }
        if (Q() == 1) {
            e(x0Var);
        }
        if (!wh.p.b("html", E()) && !wh.p.b("htmlUrl", E()) && !wh.p.b("unknown", E())) {
            super.a(x0Var);
            return;
        }
        a(I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 57);
        f5 f5Var2 = ((Q0) this).j;
        if (f5Var2 != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var2).b("C7", "invalid markup. fetch failed");
        }
    }

    public final void a(E0 e0) {
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "handleAdScreenDismissed");
        }
        if (Q() == 6) {
            int i = this.O;
            if (i > 0) {
                this.O = i - 1;
            } else {
                f5 f5Var2 = ((Q0) this).j;
                if (f5Var2 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var2).d("C7", "AdUnit " + this + " state - READY");
                }
                d((byte) 4);
            }
        }
        f5 f5Var3 = ((Q0) this).j;
        if (f5Var3 != null) {
            ((g5) f5Var3).a("InMobi", "Successfully dismissed fullscreen for placement id: " + I());
        }
        if (this.O == 0 && Q() == 4) {
            if (e0 != null) {
                f5 f5Var4 = ((Q0) this).j;
                if (f5Var4 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var4).a("C7", "callback - onAdDismissed");
                }
                e0.b();
            } else {
                f5 f5Var5 = ((Q0) this).j;
                if (f5Var5 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var5).b("C7", "Listener was garbage collected. Unable to give callback");
                }
            }
            f5 f5Var6 = ((Q0) this).j;
            if (f5Var6 != null) {
                ((g5) f5Var6).a();
            }
        }
    }

    public final void a(Y y, boolean z) {
        wh.p.g(y, "placement");
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "handleAssetAvailabilityChanged");
        }
        super.a(y, z);
        if (!z) {
            if (wh.p.b(I(), y)) {
                if (2 == Q() || 4 == Q()) {
                    d((byte) 0);
                    f5 f5Var2 = ((Q0) this).j;
                    if (f5Var2 != null) {
                        wh.p.f("C7", "TAG");
                        ((g5) f5Var2).d("C7", "AdUnit " + this + " state - CREATED");
                    }
                    E0 e0R = r();
                    if (e0R != null) {
                        e0R.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!wh.p.b(I(), y) || 2 != Q() || r() == null || t() == null) {
            return;
        }
        if (a0()) {
            c(true);
            f();
        } else {
            r0();
        }
    }

    public final void a(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "status");
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "onDidParseAfterFetch");
        }
        super.a(z, inMobiAdRequestStatus);
        if (Q() == 2) {
            E0 e0R = r();
            if (e0R != null) {
                f5 f5Var2 = ((Q0) this).j;
                if (f5Var2 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var2).a("C7", "callback - onFetchSuccess");
                }
                e(e0R);
                return;
            }
            return;
        }
        f5 f5Var3 = ((Q0) this).j;
        if (f5Var3 != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var3).b("C7", "invalid state - ignore parse callback");
        }
    }

    public final void a(h hVar, boolean z, short s) {
        wh.p.g(hVar, "ad");
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            wh.p.f("C7", "TAG");
            ((g5) f5Var).c("C7", "onVastProcessCompleted");
        }
        try {
            if (!z) {
                f5 f5Var2 = ((Q0) this).j;
                if (f5Var2 != null) {
                    ((g5) f5Var2).b("C7", x8.a("C7", "TAG", "VAST processing failed - ", s));
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
                return;
            }
            try {
                super.a(hVar, z, s);
            } catch (IllegalStateException e) {
                f5 f5Var3 = ((Q0) this).j;
                if (f5Var3 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var3).b("C7", "Exception while onVastProcessCompleted : " + e.getMessage());
                }
            }
            h hVarM = m();
            if (hVarM == null) {
                f5 f5Var4 = ((Q0) this).j;
                if (f5Var4 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var4).b("C7", "current ad is null. failing");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 55);
                return;
            }
            if (T() == 0) {
                if (!hVarM.G()) {
                    f5 f5Var5 = ((Q0) this).j;
                    if (f5Var5 != null) {
                        wh.p.f("C7", "TAG");
                        ((g5) f5Var5).c("C7", "start OMID session for HTML ad");
                    }
                    a(true, (Ya) null);
                }
            } else {
                f5 f5Var6 = ((Q0) this).j;
                if (f5Var6 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var6).c("C7", "start OMID session for current AD");
                }
                a(hVarM);
            }
            if (hVarM.G()) {
                b(true);
                f5 f5Var7 = ((Q0) this).j;
                if (f5Var7 != null) {
                    wh.p.f("C7", "TAG");
                    ((g5) f5Var7).c("C7", "handleInterActive");
                }
                V();
            }
        } catch (Exception e2) {
            f5 f5Var8 = ((Q0) this).j;
            if (f5Var8 != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var8).a("C7", "Exception while loading ad.", e2);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 13);
        }
    }
}
