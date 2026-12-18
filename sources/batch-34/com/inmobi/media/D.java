package com.inmobi.media;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class D implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        o4 o4Var = (o4) obj2;
        o4 o4Var2 = (o4) obj;
        return lh.a.a(Integer.valueOf(o4Var.c * o4Var.d), Integer.valueOf(o4Var2.c * o4Var2.d));
    }
}
