package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h5 extends Lambda implements vh.l {
    public final /* synthetic */ ArrayList a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(ArrayList arrayList) {
        super(1);
        this.a = arrayList;
    }

    public final Object invoke(Object obj) {
        D5 d5 = (D5) obj;
        wh.p.g(d5, "it");
        this.a.add(new H5(d5));
        return ih.s.a;
    }
}
