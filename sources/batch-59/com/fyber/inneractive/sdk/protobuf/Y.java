package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class Y extends E {
    public final E0 a;
    public final Object b;
    public final E0 c;
    public final X d;

    public Y(E0 e0, Object obj, E0 e1, X x) {
        if (e0 != null) {
            if (x.c == K1.MESSAGE && e1 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.a = e0;
            this.b = obj;
            this.c = e1;
            this.d = x;
            return;
        }
        throw new IllegalArgumentException("Null containingTypeDefaultInstance");
    }
}
