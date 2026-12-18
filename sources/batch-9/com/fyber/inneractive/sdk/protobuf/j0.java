package com.fyber.inneractive.sdk.protobuf;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j0 extends AbstractList {
    public final List a;
    public final i0 b;

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        i0 i0Var = this.b;
        Object obj = this.a.get(i);
        ((com.fyber.inneractive.sdk.bidder.j) i0Var).getClass();
        com.fyber.inneractive.sdk.bidder.L lA = com.fyber.inneractive.sdk.bidder.L.a(((Integer) obj).intValue());
        return lA == null ? com.fyber.inneractive.sdk.bidder.L.UNRECOGNIZED : lA;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    public j0(List list, i0 i0Var) {
        this.a = list;
        this.b = i0Var;
    }
}
