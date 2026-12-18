package com.inmobi.media;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pb implements Runnable {
    public final mb a;
    public final nb b;

    public pb(mb mbVar, nb nbVar) {
        wh.p.g(mbVar, "request");
        this.a = mbVar;
        this.b = nbVar;
    }

    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.jvm.internal.Lambda, vh.l] */
    public static final void a(pb pbVar, qb qbVar) {
        wh.p.g(pbVar, "this$0");
        wh.p.g(qbVar, "$response");
        mb mbVar = pbVar.a;
        mbVar.getClass();
        wh.p.g(qbVar, "response");
        k9 k9Var = mbVar.l;
        if (k9Var != null) {
            wh.p.g(qbVar, "response");
            wh.p.g(qbVar, "<this>");
            m9 m9Var = new m9();
            byte[] bArr = qbVar.c;
            if (bArr != null) {
                wh.p.g(bArr, "value");
                if (bArr.length == 0) {
                    m9Var.b = new byte[0];
                } else {
                    byte[] bArr2 = new byte[bArr.length];
                    m9Var.b = bArr2;
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                }
            }
            m9Var.e = qbVar.b;
            m9Var.d = qbVar.e;
            m9Var.c = qbVar.a;
            l9 l9Var = k9Var.a;
            wh.p.g(m9Var, "response");
            wh.p.g(l9Var, "request");
            k9Var.b.invoke(m9Var);
        }
        mbVar.l = null;
        Set set = ob.a;
        wh.p.g(mbVar, "request");
        try {
            ob.a.remove(mbVar);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getClass();
        int i = h9.a;
        qb qbVarA = h9.a(this.a, this.b);
        i9 i9Var = qbVarA.a;
        if ((i9Var != null ? i9Var.a : null) != c4.m) {
            P6 p6 = (P6) m4.d.getValue();
            z6.v5 v5Var = new z6.v5(this, qbVarA);
            p6.getClass();
            wh.p.g(v5Var, "runnable");
            p6.a.post(v5Var);
            this.a.getClass();
        }
    }
}
