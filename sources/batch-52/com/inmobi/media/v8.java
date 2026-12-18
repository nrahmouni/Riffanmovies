package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v8 extends Mc {
    private final String o;
    private final String p;
    private C7 q;

    public static /* synthetic */ void a(v8 v8Var, Y9 y9, Context context, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            str = "native";
        }
        v8Var.a(y9, context, z, str);
    }

    public final String A() {
        x xVarK;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (xVarK = c7.k()) == null) {
            return null;
        }
        Object dataModel = xVarK.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.b) == null) {
            return null;
        }
        return n7.c;
    }

    public final String B() {
        x xVarK;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (xVarK = c7.k()) == null) {
            return null;
        }
        Object dataModel = xVarK.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.b) == null) {
            return null;
        }
        return n7.f;
    }

    public final float C() {
        x xVarK;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 != null && (xVarK = c7.k()) != null) {
            Object dataModel = xVarK.getDataModel();
            P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
            if (p7 != null && (o7 = p7.p) != null && (n7 = o7.b) != null) {
                return n7.e;
            }
        }
        return 0.0f;
    }

    public void b(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).c(str, "onAdFetchSuccess");
        }
        d(adMetaInfo);
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        C7 c7 = this.q;
        if (c7 == null) {
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                String str2 = this.p;
                wh.p.f(str2, "TAG");
                ((g5) f5VarP2).b(str2, "adunit is null. load failed.");
            }
            a((Q0) null, inMobiAdRequestStatus);
            return;
        }
        if (c7.m() == null) {
            f5 f5VarP3 = p();
            if (f5VarP3 != null) {
                String str3 = this.p;
                wh.p.f(str3, "TAG");
                ((g5) f5VarP3).b(str3, "adObject is null. load failed");
            }
            a((Q0) null, inMobiAdRequestStatus);
            return;
        }
        super.b(adMetaInfo);
        s().post(new z6.t6(this, adMetaInfo));
        if (F()) {
            return;
        }
        f5 f5VarP4 = p();
        if (f5VarP4 != null) {
            String str4 = this.p;
            wh.p.f(str4, "TAG");
            ((g5) f5VarP4).a(str4, "ad is ready. start ad render");
        }
        C7 c8 = this.q;
        if (c8 != null) {
            c8.j0();
        }
    }

    public void c(AdMetaInfo adMetaInfo) {
        wh.p.g(adMetaInfo, "info");
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).b(str, "onAdLoadSucceeded");
        }
        super.c(adMetaInfo);
        a((byte) 2);
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str2 = this.p;
            wh.p.f(str2, "TAG");
            ((g5) f5VarP2).d(str2, "AdManager state - LOADED");
        }
        s().post(new z6.y6(this, adMetaInfo));
    }

    public final void x() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "destroy called");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            c7.D0();
        }
        this.q = null;
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).a();
        }
    }

    public final String y() {
        x xVarK;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (xVarK = c7.k()) == null) {
            return null;
        }
        Object dataModel = xVarK.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.b) == null) {
            return null;
        }
        return n7.d;
    }

    public final String z() {
        x xVarK;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (xVarK = c7.k()) == null) {
            return null;
        }
        Object dataModel = xVarK.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.b) == null) {
            return null;
        }
        return n7.b;
    }

    public v8(PublisherCallbacks publisherCallbacks) {
        wh.p.g(publisherCallbacks, "callbacks");
        this.o = "InMobi";
        this.p = v8.class.getSimpleName();
        b(publisherCallbacks);
    }

    public final String D() {
        x xVarK;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 == null || (xVarK = c7.k()) == null) {
            return null;
        }
        Object dataModel = xVarK.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null || (n7 = o7.b) == null) {
            return null;
        }
        return n7.a;
    }

    public final JSONObject E() {
        x xVarK;
        O7 o7;
        C7 c7 = this.q;
        if (c7 == null || (xVarK = c7.k()) == null) {
            return null;
        }
        Object dataModel = xVarK.getDataModel();
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p7 == null || (o7 = p7.p) == null) {
            return null;
        }
        return o7.a;
    }

    public final boolean F() {
        C7 c7 = this.q;
        return c7 != null && c7.Q() == 4;
    }

    public final boolean G() {
        x xVarK;
        O7 o7;
        N7 n7;
        C7 c7 = this.q;
        if (c7 != null && (xVarK = c7.k()) != null) {
            Object dataModel = xVarK.getDataModel();
            P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
            if (p7 != null && (o7 = p7.p) != null && (n7 = o7.b) != null) {
                return n7.g;
            }
        }
        return false;
    }

    public boolean H() {
        return this.q != null;
    }

    public final Boolean I() {
        C7 c7 = this.q;
        if (c7 != null) {
            return Boolean.valueOf(c7.k() instanceof A8);
        }
        return null;
    }

    public final void a(Y9 y9, Context context, boolean z, String str) {
        C7 c7;
        wh.p.g(y9, "pubSettings");
        wh.p.g(context, "context");
        wh.p.g(str, "logType");
        C7 c8 = this.q;
        if (c8 == null) {
            W wA = new W("native").a(y9.a);
            wh.p.g(context, "context");
            this.q = new C7(context, wA.d(context instanceof Activity ? "activity" : "others").c(y9.b).a(y9.c).a(y9.d).e(y9.e).b(y9.f).a(), this);
        } else {
            c8.a(context);
            C7 c9 = this.q;
            if (c9 != null) {
                wh.p.g(context, "context");
                c9.c(context instanceof Activity ? "activity" : "others");
            }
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
            if (f5VarP2 != null && (c7 = this.q) != null) {
                c7.a(f5VarP2);
            }
            f5 f5VarP3 = p();
            if (f5VarP3 != null) {
                String str3 = this.p;
                wh.p.f(str3, "TAG");
                ((g5) f5VarP3).a(str3, "adding mNativeAdUnit to referenceTracker");
            }
            C7 c10 = this.q;
            wh.p.d(c10);
            Ea.a(c10, p());
        }
        f5 f5VarP4 = p();
        if (f5VarP4 != null) {
            String str4 = this.p;
            wh.p.f(str4, "TAG");
            ((g5) f5VarP4).a(str4, "load called");
        }
        C7 c11 = this.q;
        if (c11 != null) {
            c11.a(y9.c);
        }
    }

    public Q0 j() {
        return this.q;
    }

    @UiThread
    public final void J() {
        C7 c7;
        if (wh.p.b(u(), Boolean.FALSE)) {
            f5 f5VarP = p();
            if (f5VarP != null) {
                ((g5) f5VarP).b(this.o, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        a(Boolean.TRUE);
        C7 c8 = this.q;
        if (c8 != null && a(this.o, String.valueOf(c8.I()), l()) && (c7 = this.q) != null && c7.e((byte) 1)) {
            f5 f5VarP2 = p();
            if (f5VarP2 != null) {
                String str = this.p;
                wh.p.f(str, "TAG");
                ((g5) f5VarP2).a(str, "internal load timer started");
            }
            a((byte) 1);
            C7 c9 = this.q;
            if (c9 != null) {
                c9.c0();
            }
        }
    }

    public final void K() {
        t7 t7Var;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "pause called");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            f5 f5Var = ((Q0) c7).j;
            if (f5Var != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var).c("C7", "onPause");
            }
            if (c7.Q() == 4 && !(c7.t() instanceof Activity)) {
                x xVarK = c7.k();
                if (xVarK instanceof t7) {
                    t7Var = (t7) xVarK;
                } else {
                    t7Var = null;
                }
                if (t7Var != null) {
                    t7Var.l();
                }
            }
        }
    }

    public final void L() {
        t7 t7Var;
        P7 p7;
        D7 d7;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).c(str, "reportAdClickAndOpenLandingPage");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            f5 f5Var = ((Q0) c7).j;
            if (f5Var != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var).c("C7", "reportAdClickAndOpenLandingPage");
            }
            x xVarK = c7.k();
            if (xVarK != null) {
                if (xVarK instanceof t7) {
                    t7Var = (t7) xVarK;
                } else {
                    t7Var = null;
                }
                if (t7Var != null) {
                    p7 = t7Var.b;
                } else {
                    p7 = null;
                }
                if (p7 instanceof P7) {
                    O7 o7 = p7.p;
                    if (o7 != null) {
                        d7 = o7.c;
                    } else {
                        d7 = null;
                    }
                    if (d7 != null) {
                        f5 f5Var2 = ((Q0) c7).j;
                        if (f5Var2 != null) {
                            wh.p.f("C7", "TAG");
                            ((g5) f5Var2).a("C7", "reporting ad click and opening landing page");
                        }
                        t7Var.a(null, d7);
                        t7Var.a(d7, true);
                        return;
                    }
                    return;
                }
                return;
            }
            f5 f5Var3 = ((Q0) c7).j;
            if (f5Var3 != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var3).b("C7", "container is null. ignoring");
            }
        }
    }

    public final void M() {
        t7 t7Var;
        ld ldVar;
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "resume called");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            f5 f5Var = ((Q0) c7).j;
            if (f5Var != null) {
                wh.p.f("C7", "TAG");
                ((g5) f5Var).c("C7", "onResume");
            }
            if (c7.Q() == 4 && !(c7.t() instanceof Activity)) {
                x xVarK = c7.k();
                if (xVarK instanceof t7) {
                    t7Var = (t7) xVarK;
                } else {
                    t7Var = null;
                }
                if (t7Var != null) {
                    f5 f5Var2 = t7Var.j;
                    if (f5Var2 != null) {
                        String str2 = t7Var.m;
                        wh.p.f(str2, "TAG");
                        ((g5) f5Var2).c(str2, "onResume");
                    }
                    t7Var.u = false;
                    t8 t8VarA = t7.a(t7Var.g());
                    if (t8VarA != null) {
                        t8VarA.c();
                    }
                    t7Var.p();
                    Context contextD = t7Var.d();
                    if (contextD != null && (ldVar = t7Var.p) != null) {
                        ldVar.a(contextD, (byte) 0);
                    }
                }
            }
        }
    }

    public final void N() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).c(str, "takeAction");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            t7 t7VarG = c7.G();
            if (t7VarG != null) {
                f5 f5Var = t7VarG.j;
                if (f5Var != null) {
                    String str2 = t7VarG.m;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var).c(str2, "takeAction");
                }
                D7 d7 = t7VarG.E;
                String str3 = t7VarG.F;
                Intent intent = t7VarG.G;
                Context context = (Context) t7VarG.x.get();
                if (d7 != null && str3 != null) {
                    t7VarG.a(d7, d7.g, str3, null);
                    return;
                } else {
                    if (intent != null && context != null) {
                        Kb.a.a(context, intent);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            String str4 = this.p;
            wh.p.f(str4, "TAG");
            ((g5) f5VarP2).b(str4, "InMobiNative is not initialized. Ignoring takeAction");
        }
    }

    public void d() {
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).b(str, "onAdShowFailed");
        }
        f5 f5VarP2 = p();
        if (f5VarP2 != null) {
            ((g5) f5VarP2).a();
        }
    }

    public void f() {
        s().post(new z6.x6(this));
    }

    public void i() {
        s().post(new z6.v6(this));
    }

    public void c() {
        s().post(new z6.w6(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(v8 v8Var) {
        wh.p.g(v8Var, "this$0");
        f5 f5VarP = v8Var.p();
        if (f5VarP != null) {
            String str = v8Var.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback - onVideoSkipped");
        }
        PublisherCallbacks publisherCallbacksL = v8Var.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onVideoSkipped();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(v8 v8Var, AdMetaInfo adMetaInfo) {
        wh.p.g(v8Var, "this$0");
        wh.p.g(adMetaInfo, "$info");
        f5 f5VarP = v8Var.p();
        if (f5VarP != null) {
            String str = v8Var.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacksL = v8Var.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdLoadSucceeded(adMetaInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(v8 v8Var) {
        wh.p.g(v8Var, "this$0");
        f5 f5VarP = v8Var.p();
        if (f5VarP != null) {
            String str = v8Var.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback - onVideoCompleted");
        }
        PublisherCallbacks publisherCallbacksL = v8Var.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onVideoCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(v8 v8Var, AdMetaInfo adMetaInfo) {
        wh.p.g(v8Var, "this$0");
        wh.p.g(adMetaInfo, "$info");
        f5 f5VarP = v8Var.p();
        if (f5VarP != null) {
            String str = v8Var.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacksL = v8Var.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdFetchSuccessful(adMetaInfo);
        }
    }

    public final void a(Y9 y9, Context context) {
        wh.p.g(y9, "pubSettings");
        wh.p.g(context, "context");
        if (this.q == null) {
            a(this, y9, context, false, null, 8, null);
        }
        f5 f5VarP = p();
        if (f5VarP != null) {
            String str = this.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).c(str, "showOnLockScreen");
        }
        C7 c7 = this.q;
        if (c7 != null) {
            c7.N = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(v8 v8Var) {
        wh.p.g(v8Var, "this$0");
        f5 f5VarP = v8Var.p();
        if (f5VarP != null) {
            String str = v8Var.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback - onAdImpressed");
        }
        PublisherCallbacks publisherCallbacksL = v8Var.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdImpressed();
        }
    }

    public void a(boolean z) {
        s().post(new z6.u6(this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(v8 v8Var, boolean z) {
        wh.p.g(v8Var, "this$0");
        f5 f5VarP = v8Var.p();
        if (f5VarP != null) {
            String str = v8Var.p;
            wh.p.f(str, "TAG");
            ((g5) f5VarP).a(str, "callback -onAudioStateChanged - " + z);
        }
        PublisherCallbacks publisherCallbacksL = v8Var.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAudioStateChanged(z);
        }
    }
}
