package com.inmobi.media;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Q4 extends zh.b {
    public final /* synthetic */ R4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q4(I9 i9, R4 r4) {
        super(i9);
        this.a = r4;
    }

    public final void afterChange(di.k kVar, Object obj, Object obj2) {
        wh.p.g(kVar, "property");
        I9 i9 = (I9) obj2;
        if (J9.a((I9) obj) == J9.a(i9)) {
            return;
        }
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((L9) it.next()).a(i9);
        }
    }
}
