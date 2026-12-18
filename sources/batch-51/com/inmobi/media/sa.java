package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class sa extends Lambda implements vh.l {
    public final /* synthetic */ wa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(wa waVar) {
        super(1);
        this.a = waVar;
    }

    public final Object invoke(Object obj) {
        pa paVar = (pa) obj;
        wh.p.g(paVar, "result");
        if (paVar instanceof na) {
            this.a.a(new ha(String.valueOf(((na) paVar).a)), null);
        } else {
            wa waVar = this.a;
            waVar.a(new ra(waVar));
        }
        return ih.s.a;
    }
}
