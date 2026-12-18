package com.squareup.wire;

import java.io.IOException;
import rb.b;
import rb.c;
import rb.e;

/* JADX INFO: compiled from: EnumAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a<E extends e> extends ProtoAdapter<E> {
    public abstract E u(int i);

    public a(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
    }

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public final E e(b bVar) throws IOException {
        int iL = bVar.l();
        E e2 = (E) u(iL);
        if (e2 != null) {
            return e2;
        }
        throw new ProtoAdapter.EnumConstantNotFoundException(iL, ((ProtoAdapter) this).b);
    }

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public final void i(c cVar, E e2) throws IOException {
        cVar.q(e2.getValue());
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public final int l(E e2) {
        return c.i(e2.getValue());
    }
}
