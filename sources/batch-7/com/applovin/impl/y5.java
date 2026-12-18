package com.applovin.impl;

import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class y5 extends w4 {
    private final f7 g;
    private final AppLovinAdLoadListener h;

    public y5(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskRenderVastAd", kVar);
        this.h = appLovinAdLoadListener;
        this.g = f7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Rendering VAST ad...");
        }
        int size = this.g.a().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String strA = "";
        k7 k7VarA = null;
        o7 o7VarA = null;
        e7 e7VarA = null;
        d7 d7VarA = null;
        String strA2 = "";
        for (c8 c8Var : this.g.a()) {
            if (n7.b(c8Var)) {
                str = "Wrapper";
            } else {
                str = "InLine";
            }
            c8 c8VarB = c8Var.b(str);
            if (c8VarB != null) {
                c8 c8VarB2 = c8VarB.b("AdSystem");
                if (c8VarB2 != null) {
                    k7VarA = k7.a(c8VarB2, k7VarA, ((w4) this).a);
                }
                strA = n7.a(c8VarB, "AdTitle", strA);
                strA2 = n7.a(c8VarB, "Description", strA2);
                n7.a(c8VarB.a("Impression"), hashSet, this.g, ((w4) this).a);
                c8 c8VarC = c8VarB.c("ViewableImpression");
                if (c8VarC != null) {
                    n7.a(c8VarC.a("Viewable"), hashSet, this.g, ((w4) this).a);
                }
                c8 c8VarB3 = c8VarB.b("AdVerifications");
                if (c8VarB3 != null) {
                    d7VarA = d7.a(c8VarB3, d7VarA, this.g, ((w4) this).a);
                }
                n7.a(c8VarB.a("Error"), hashSet2, this.g, ((w4) this).a);
                c8 c8VarC2 = c8VarB.c("Creatives");
                if (c8VarC2 != null) {
                    for (c8 c8Var2 : c8VarC2.b()) {
                        c8 c8VarC3 = c8Var2.c("Linear");
                        if (c8VarC3 != null) {
                            o7VarA = o7.a(c8VarC3, o7VarA, this.g, ((w4) this).a);
                        } else {
                            c8 c8VarB4 = c8Var2.b("CompanionAds");
                            if (c8VarB4 != null) {
                                c8 c8VarB5 = c8VarB4.b("Companion");
                                if (c8VarB5 != null) {
                                    e7VarA = e7.a(c8VarB5, e7VarA, this.g, ((w4) this).a);
                                }
                            } else if (com.applovin.impl.sdk.o.a()) {
                                ((w4) this).c.b(((w4) this).b, "Received and will skip rendering for an unidentified creative: " + c8Var2);
                            }
                        }
                    }
                }
            } else if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Did not find wrapper or inline response for node: " + c8Var);
            }
        }
        b7 b7VarA = new b7.b().a(((w4) this).a).a(this.g.b()).b(this.g.e()).a(this.g.c()).b(strA).a(strA2).a(k7VarA).a(o7VarA).a(e7VarA).a(d7VarA).b(hashSet).a(d7VarA).a(hashSet2).a();
        g7 g7VarC = n7.c(b7VarA);
        if (g7VarC == null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Finished rendering VAST ad: " + b7VarA);
            }
            b7VarA.getAdEventTracker().e();
            ((w4) this).a.q0().a(new b5(b7VarA, ((w4) this).a, this.h), r5.b.b);
            return;
        }
        n7.a(this.g, this.h, g7VarC, -6, ((w4) this).a);
    }
}
