package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ra extends Lambda implements vh.l {
    public final /* synthetic */ wa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(wa waVar) {
        super(1);
        this.a = waVar;
    }

    public final Object invoke(Object obj) {
        ga gaVar = (ga) obj;
        wh.p.g(gaVar, "data");
        int iIncrementAndGet = this.a.c.incrementAndGet();
        wa waVar = this.a;
        if (iIncrementAndGet == waVar.e) {
            if (gaVar.a == 0 && gaVar.b == 0) {
                waVar.a(new ia((short) 2234), (ga) null);
            } else {
                fi.r.l("No of In-App Purchases: " + gaVar.a + "\n                                    | and No of Subscriptions: " + gaVar.b, null, 1, null);
                this.a.a(ja.a, gaVar);
            }
        }
        return ih.s.a;
    }
}
