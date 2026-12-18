package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f214a;

    public final void a(int i, float f) {
        B b = this.f214a;
        b.getClass();
        b.a(i, Float.floatToRawIntBits(f));
    }

    public C(B b) {
        Charset charset = m0.a;
        if (b != null) {
            this.f214a = b;
            b.f213a = this;
            return;
        }
        throw new NullPointerException("output");
    }

    public final void a(int i, double d) {
        B b = this.f214a;
        b.getClass();
        b.a(i, Double.doubleToRawLongBits(d));
    }

    public final void a(int i, int i2) {
        this.f214a.d(i, B.d(i2));
    }

    public final void a(int i, long j) {
        this.f214a.b(i, B.b(j));
    }

    public final void a(int i, Object obj, U0 u0) {
        B b = this.f214a;
        b.c(i, 3);
        u0.a((E0) obj, b.f213a);
        b.c(i, 4);
    }
}
