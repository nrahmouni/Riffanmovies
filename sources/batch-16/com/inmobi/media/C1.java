package com.inmobi.media;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class C1 extends Mc {
    public x1 o;
    public x1 p;
    public x1 q;
    public x1 r;

    public final void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        wh.p.g(publisherCallbacks, "callbacks");
    }

    @Override // com.inmobi.media.E0
    public final void b(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).c(str, "onAdFetchSuccess " + this);
        }
        x1 x1Var = this.r;
        if ((x1Var != null ? x1Var.m() : null) == null) {
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                String str2 = D1.a;
                wh.p.f(str2, "access$getTAG$p(...)");
                ((g5) f5VarP2).b(str2, "adObject is null, fetch failed");
            }
            a((Q0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            String str3 = D1.a;
            wh.p.f(str3, "access$getTAG$p(...)");
            ((g5) f5VarP3).a(str3, "Ad fetch successful, calling loadIntoView()");
        }
        super.b(adMetaInfo);
        s().post(new z6.g(this, adMetaInfo));
    }

    public C1(InMobiAudio.a aVar) {
        wh.p.g(aVar, "callbacks");
        b(aVar);
    }

    public static final void a(C1 c1, AdMetaInfo adMetaInfo) {
        wh.p.g(c1, "this$0");
        wh.p.g(adMetaInfo, "$info");
        PublisherCallbacks publisherCallbacksL = c1.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdFetchSuccessful(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.E0
    public final void c(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).c(str, "onAdLoadSucceeded " + this);
        }
        super.c(adMetaInfo);
        a((byte) 0);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = D1.a;
            wh.p.f(str2, "access$getTAG$p(...)");
            ((g5) f5VarP2).d(str2, "AdManager state - CREATED");
        }
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            String str3 = D1.a;
            wh.p.f(str3, "access$getTAG$p(...)");
            ((g5) f5VarP3).a(str3, "Ad load successful, providing callback");
        }
        s().post(new z6.f(this, adMetaInfo));
    }

    @Override // com.inmobi.media.E0
    public final void a(Q0 q0, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "status");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).b(str, "onAdLoadFailed");
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).a();
        }
    }

    @Override // com.inmobi.media.E0
    public final void d() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "onAdShowFailed " + this);
        }
        s().post(new z6.e(this));
    }

    public final Q0 j() {
        Byte bValueOf;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).c(str, "shouldUseForegroundUnit " + this);
        }
        x1 x1Var = this.q;
        if (x1Var != null) {
            bValueOf = Byte.valueOf(x1Var.Q());
        } else {
            bValueOf = null;
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = D1.a;
            wh.p.f(str2, "access$getTAG$p(...)");
            ((g5) f5VarP2).d(str2, "State - " + bValueOf);
        }
        if ((bValueOf != null && bValueOf.byteValue() == 4) || ((bValueOf != null && bValueOf.byteValue() == 7) || (bValueOf != null && bValueOf.byteValue() == 6))) {
            return this.q;
        }
        return this.r;
    }

    public final void w() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "submitAdLoadCalled " + this);
        }
        x1 x1Var = this.r;
        if (x1Var != null) {
            x1Var.t0();
        }
    }

    public final void x() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).c(str, "registerLifeCycleCallbacks " + this);
        }
        x1 x1Var = this.o;
        if (x1Var != null) {
            x1Var.H0();
        }
        x1 x1Var2 = this.p;
        if (x1Var2 != null) {
            x1Var2.H0();
        }
    }

    public final void y() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "loadIntoView " + this);
        }
        x1 x1Var = this.r;
        if (x1Var != null) {
            if (a("InMobi", x1Var.I().toString())) {
                a((byte) 8);
                f5 f5VarP2 = p();
                if (f5VarP2 != null) {
                    String str2 = D1.a;
                    wh.p.f(str2, "access$getTAG$p(...)");
                    ((g5) f5VarP2).d(str2, "AdManager state - LOADING_INTO_VIEW");
                }
                x1Var.j0();
                return;
            }
            return;
        }
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
    }

    public static final void a(C1 c1) {
        wh.p.g(c1, "this$0");
        f5 f5VarP = c1.p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacksL = c1.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDisplayFailed();
        }
        f5 f5VarP2 = c1.p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).a();
        }
    }

    @Override // com.inmobi.media.E0
    public final void a(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "onAdDisplayed");
        }
        super.a(adMetaInfo);
        Q0 q0J = j();
        if (q0J != null) {
            q0J.x0();
        }
    }

    public static final void b(C1 c1, AdMetaInfo adMetaInfo) {
        wh.p.g(c1, "this$0");
        wh.p.g(adMetaInfo, "$info");
        PublisherCallbacks publisherCallbacksL = c1.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdLoadSucceeded(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.E0
    public final void b() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "onAdDismissed " + this);
        }
        a((byte) 0);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = D1.a;
            wh.p.f(str2, "access$getTAG$p(...)");
            ((g5) f5VarP2).d(str2, "AdManager state - CREATED");
        }
        f5 f5VarP3 = p();
        if (f5VarP3 != null) {
            ((g5) f5VarP3).a();
        }
        super.b();
    }

    public final void a(InMobiAudio inMobiAudio) {
        wh.p.g(inMobiAudio, "audio");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "show called");
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                a((RelativeLayout) inMobiAudio);
            } else {
                s().post(new z6.d(this, inMobiAudio));
            }
        } catch (Exception e) {
            x1 x1Var = this.r;
            if (x1Var != null) {
                x1Var.d((short) 26);
            }
            String str2 = D1.a;
            wh.p.f(str2, "access$getTAG$p(...)");
            I6.a((byte) 1, str2, "Unable to show ad; SDK encountered an unexpected error");
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                ((g5) f5VarP2).b(str2, Ed.a(e, j6.a(str2, "access$getTAG$p(...)", "Show failed with unexpected error: ")));
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void b(String str) {
        wh.p.g(str, "adSize");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str2 = D1.a;
            wh.p.f(str2, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str2, "load 1 " + this);
        }
        x1 x1Var = this.r;
        if (x1Var != null && a("InMobi", x1Var.I().toString(), l()) && x1Var.e((byte) 1)) {
            a((byte) 1);
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                String str3 = D1.a;
                wh.p.f(str3, "access$getTAG$p(...)");
                ((g5) f5VarP2).d(str3, "AdManager state - LOADING");
            }
            d(null);
            x1Var.e(str);
            x1Var.e(false);
        }
    }

    public static final void a(C1 c1, RelativeLayout relativeLayout) {
        wh.p.g(c1, "this$0");
        wh.p.g(relativeLayout, "$audio");
        c1.a(relativeLayout);
    }

    public final void a(RelativeLayout relativeLayout) {
        x xVarK;
        Y yI;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).a(str, "showAudioAd");
        }
        x1 x1Var = this.q;
        if (x1Var != null ? x1Var.E0() : false) {
            String str2 = D1.a;
            wh.p.f(str2, "access$getTAG$p(...)");
            I6.a((byte) 1, str2, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                wh.p.f(str2, "access$getTAG$p(...)");
                ((g5) f5VarP2).b(str2, "ad is active");
            }
            x1 x1Var2 = this.r;
            if (x1Var2 != null) {
                x1Var2.d((short) 15);
                return;
            }
            return;
        }
        x1 x1Var3 = this.r;
        if (x1Var3 != null) {
            f5 f5Var = ((Q0) x1Var3).j;
            if (f5Var != null) {
                String strE = Q0.e();
                wh.p.f(strE, "<get-TAG>(...)");
                ((g5) f5Var).c(strE, "canProceedToShow");
            }
            if (x1Var3.W()) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                I6.a((byte) 1, strE2, "Ad Show has failed because current ad is expired. Please call load() again.");
                f5 f5Var2 = ((Q0) x1Var3).j;
                if (f5Var2 != null) {
                    String strE3 = Q0.e();
                    wh.p.f(strE3, "<get-TAG>(...)");
                    ((g5) f5Var2).b(strE3, "ad is expired");
                }
                f5 f5Var3 = ((Q0) x1Var3).j;
                if (f5Var3 != null) {
                    String strE4 = Q0.e();
                    wh.p.f(strE4, "<get-TAG>(...)");
                    ((g5) f5Var3).d(strE4, "AdUnit " + x1Var3 + " state - CREATED");
                }
                x1Var3.d((byte) 0);
                x1Var3.d((short) 2153);
                return;
            }
            byte bQ = x1Var3.Q();
            if (bQ == 1 || bQ == 2) {
                I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
                f5 f5Var4 = ((Q0) x1Var3).j;
                if (f5Var4 != null) {
                    String strE5 = Q0.e();
                    wh.p.f(strE5, "<get-TAG>(...)");
                    ((g5) f5Var4).b(strE5, "ad is not ready");
                }
                f5 f5Var5 = ((Q0) x1Var3).j;
                if (f5Var5 != null) {
                    String strE6 = Q0.e();
                    wh.p.f(strE6, "<get-TAG>(...)");
                    ((g5) f5Var5).a(strE6, "callback - onShowFailure");
                }
                x1Var3.d((short) 2152);
                return;
            }
            if (bQ == 3) {
                I6.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                x1Var3.d((short) 0);
                f5 f5Var6 = ((Q0) x1Var3).j;
                if (f5Var6 != null) {
                    String strE7 = Q0.e();
                    wh.p.f(strE7, "<get-TAG>(...)");
                    ((g5) f5Var6).a(strE7, "callback - onShowFailure");
                }
                f5 f5Var7 = ((Q0) x1Var3).j;
                if (f5Var7 != null) {
                    String strE8 = Q0.e();
                    wh.p.f(strE8, "<get-TAG>(...)");
                    ((g5) f5Var7).b(strE8, "ad is failed");
                    return;
                }
                return;
            }
            if (bQ == 8) {
                I6.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                x1Var3.d((short) 0);
                f5 f5Var8 = ((Q0) x1Var3).j;
                if (f5Var8 != null) {
                    String strE9 = Q0.e();
                    wh.p.f(strE9, "<get-TAG>(...)");
                    ((g5) f5Var8).a(strE9, "callback - onShowFailure");
                }
                f5 f5Var9 = ((Q0) x1Var3).j;
                if (f5Var9 != null) {
                    String strE10 = Q0.e();
                    wh.p.f(strE10, "<get-TAG>(...)");
                    ((g5) f5Var9).b(strE10, "ad is unloaded");
                    return;
                }
                return;
            }
            if (bQ == 0) {
                I6.a((byte) 1, "InMobi", "Ad Show has Failed. Please call load() before calling show().");
                x1Var3.d((short) 0);
                f5 f5Var10 = ((Q0) x1Var3).j;
                if (f5Var10 != null) {
                    String strE11 = Q0.e();
                    wh.p.f(strE11, "<get-TAG>(...)");
                    ((g5) f5Var10).a(strE11, "callback - onShowFailure");
                }
                f5 f5Var11 = ((Q0) x1Var3).j;
                if (f5Var11 != null) {
                    String strE12 = Q0.e();
                    wh.p.f(strE12, "<get-TAG>(...)");
                    ((g5) f5Var11).b(strE12, "show called before load");
                    return;
                }
                return;
            }
            f5 f5VarP3 = p();
            if (f5VarP3 != null) {
                String str3 = D1.a;
                wh.p.f(str3, "access$getTAG$p(...)");
                ((g5) f5VarP3).a(str3, "swapAdUnits " + this);
            }
            x1 x1Var4 = this.q;
            if (wh.p.b(x1Var4, this.o)) {
                this.q = this.p;
                this.r = this.o;
            } else if (wh.p.b(x1Var4, this.p) || x1Var4 == null) {
                this.q = this.o;
                this.r = this.p;
            }
            f5 f5VarP4 = p();
            if (f5VarP4 != null) {
                String str4 = D1.a;
                wh.p.f(str4, "access$getTAG$p(...)");
                ((g5) f5VarP4).a(str4, "displayAd " + this);
            }
            x1 x1Var5 = this.q;
            if (x1Var5 == null || (xVarK = x1Var5.k()) == null) {
                return;
            }
            Ya ya = (Ya) xVarK;
            md viewableAd = ya.getViewableAd();
            x1 x1Var6 = this.q;
            if (x1Var6 != null && (yI = x1Var6.I()) != null && yI.p()) {
                ya.e();
            }
            ViewParent parent = ya.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            View viewD = viewableAd.d();
            viewableAd.a(null);
            x1 x1Var7 = this.r;
            if (x1Var7 != null) {
                x1Var7.F0();
            }
            if (viewGroup == null) {
                relativeLayout.addView(viewD, layoutParams);
            } else {
                viewGroup.removeAllViews();
                viewGroup.addView(viewD, layoutParams);
            }
            x1 x1Var8 = this.r;
            if (x1Var8 != null) {
                x1Var8.g();
            }
        }
    }

    public final void a(short s) {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = D1.a;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5VarP).b(str, "submitAdLoadDroppedAtSDK " + this);
        }
        x1 x1Var = this.r;
        if (x1Var != null) {
            x1Var.a(s);
        }
    }
}
