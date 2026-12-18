package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x1 extends K1 {
    public final z1 R;

    public final void a(B1 b1) {
        wh.p.g(b1, "audioStatusInternal");
        E0 e0R = r();
        if (e0R != null) {
            e0R.a(b1);
        }
        z1 z1Var = this.R;
        z1Var.getClass();
        wh.p.g(b1, "audioStatusInternal");
        if (!z1Var.a && b1 == B1.e) {
            z1Var.a = true;
            X4 x4 = X4.c;
            ((Q1) x4).a = System.currentTimeMillis();
            ((Q1) x4).b++;
        }
    }

    public final String q() {
        return "audio";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(Context context, Y y, E0 e0) {
        super(context, y, e0);
        wh.p.g(context, "context");
        wh.p.g(y, "placement");
        this.R = new z1();
    }

    public final boolean D0() {
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).c(strE, "canProceedToLoad");
        }
        if (f0()) {
            f5 f5Var2 = ((Q0) this).j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).b(strE2, "Some of the dependency libraries for Banner not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        }
        if (1 == Q() || 2 == Q()) {
            String strE3 = Q0.e();
            wh.p.f(strE3, "<get-TAG>(...)");
            I6.a((byte) 1, strE3, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            f5 f5Var3 = ((Q0) this).j;
            if (f5Var3 != null) {
                String strE4 = Q0.e();
                wh.p.f(strE4, "<get-TAG>(...)");
                ((g5) f5Var3).b(strE4, "ad load in progress. ignore load");
            }
            a((short) 53);
            return false;
        }
        if (7 == Q()) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 15);
            I6.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + I().l());
            f5 f5Var4 = ((Q0) this).j;
            if (f5Var4 != null) {
                String strE5 = Q0.e();
                wh.p.f(strE5, "<get-TAG>(...)");
                ((g5) f5Var4).b(strE5, "Ad is active. ignore load");
            }
            return false;
        }
        if (Q() == 4) {
            if (!W()) {
                f5 f5Var5 = ((Q0) this).j;
                if (f5Var5 != null) {
                    String strE6 = Q0.e();
                    wh.p.f(strE6, "<get-TAG>(...)");
                    ((g5) f5Var5).c(strE6, "signalCanShowForStateReady");
                }
                f5 f5Var6 = ((Q0) this).j;
                if (f5Var6 != null) {
                    String strE7 = Q0.e();
                    wh.p.f(strE7, "<get-TAG>(...)");
                    ((g5) f5Var6).a(strE7, "An ad is ready with the ad unit. Signaling ad load success ...");
                }
                E0 e0R = r();
                if (e0R == null) {
                    I6.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    f5 f5Var7 = ((Q0) this).j;
                    if (f5Var7 != null) {
                        String strE8 = Q0.e();
                        wh.p.f(strE8, "<get-TAG>(...)");
                        ((g5) f5Var7).b(strE8, "listener is null. load show callback missed");
                    }
                } else {
                    f5 f5Var8 = ((Q0) this).j;
                    if (f5Var8 != null) {
                        String strE9 = Q0.e();
                        wh.p.f(strE9, "<get-TAG>(...)");
                        ((g5) f5Var8).a(strE9, "callback - onLoadSuccess");
                    }
                    f(e0R);
                }
                return false;
            }
            f5 f5Var9 = ((Q0) this).j;
            if (f5Var9 != null) {
                String strE10 = Q0.e();
                wh.p.f(strE10, "<get-TAG>(...)");
                ((g5) f5Var9).b(strE10, "ad is expired, clearing");
            }
            g();
        }
        e0();
        return true;
    }

    public final void d(short s) {
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).c(strE, "onShowFailure");
        }
        E0 e0R = r();
        if (e0R == null) {
            I6.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
            f5 f5Var2 = ((Q0) this).j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).b(strE2, "listener is null. show fail callback missed. ");
            }
        } else {
            f5 f5Var3 = ((Q0) this).j;
            if (f5Var3 != null) {
                String strE3 = Q0.e();
                wh.p.f(strE3, "<get-TAG>(...)");
                ((g5) f5Var3).b(strE3, "callback - onAdShowFailed");
            }
            e0R.d();
        }
        if (s != 0) {
            f5 f5Var4 = ((Q0) this).j;
            if (f5Var4 != null) {
                String strE4 = Q0.e();
                ((g5) f5Var4).b(strE4, x8.a(strE4, "<get-TAG>(...)", "show failed - ", s));
            }
            c(s);
        }
    }

    public final void i(Ya ya) {
        E0 e0R;
        wh.p.g(ya, "renderView");
        f5 f5Var = ((Q0) this).j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).c(strE, "onRenderViewVisible");
        }
        if (Q() == 4 && (e0R = r()) != null) {
            f5 f5Var2 = ((Q0) this).j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).a(strE2, "callback - onAdDisplayed");
            }
            d(e0R);
        }
        super.i(ya);
    }

    public final void a(boolean z) {
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6 e6VarA = d6.a(contextD, "audio_pref_file");
        wh.p.g("user_mute_count", "key");
        int i = e6VarA.a.getInt("user_mute_count", 0);
        e6.a(e6VarA, "user_mute_count", z ? Math.max(0, i - 1) : i + 1, false, 4, (Object) null);
    }
}
