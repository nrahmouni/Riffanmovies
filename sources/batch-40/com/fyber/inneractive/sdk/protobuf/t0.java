package com.fyber.inneractive.sdk.protobuf;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class t0 extends u0 {
    @Override // com.fyber.inneractive.sdk.protobuf.u0
    public final void a(Object obj, long j) {
        ((c) ((l0) y1.e(obj, j))).a = false;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.u0
    public final List b(Object obj, long j) {
        int i;
        l0 l0Var = (l0) y1.e(obj, j);
        if (!((c) l0Var).a) {
            int size = l0Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size * 2;
            }
            l0 l0VarB = l0Var.b(i);
            y1.a(j, obj, l0VarB);
            return l0VarB;
        }
        return l0Var;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.u0
    public final void a(long j, Object obj, Object obj2) {
        l0 l0VarB = (l0) y1.e(obj, j);
        l0 l0Var = (l0) y1.e(obj2, j);
        int size = l0VarB.size();
        int size2 = l0Var.size();
        if (size > 0 && size2 > 0) {
            if (!((c) l0VarB).a) {
                l0VarB = l0VarB.b(size2 + size);
            }
            l0VarB.addAll(l0Var);
        }
        if (size > 0) {
            l0Var = l0VarB;
        }
        y1.a(j, obj, l0Var);
    }
}
