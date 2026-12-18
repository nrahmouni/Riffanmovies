package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Q0 {
    public static final Q0 c = new Q0();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final y0 a = new y0();

    public final U0 a(Class cls) {
        J0 j0A;
        U0 u0;
        K0 k0;
        Class cls2;
        Charset charset = m0.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        U0 u1 = (U0) this.b.get(cls);
        if (u1 != null) {
            return u1;
        }
        y0 y0Var = this.a;
        y0Var.getClass();
        Class cls3 = V0.a;
        if (!a0.class.isAssignableFrom(cls) && (cls2 = V0.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        S0 s0B = y0Var.a.b(cls);
        if ((s0B.d & 2) == 2) {
            if (a0.class.isAssignableFrom(cls)) {
                k0 = new K0(V0.d, K.a, s0B.a);
            } else {
                p1 p1Var = V0.b;
                J j = K.b;
                if (j == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                k0 = new K0(p1Var, j, s0B.a);
            }
            u0 = k0;
        } else {
            if (a0.class.isAssignableFrom(cls)) {
                j0A = ((s0B.d & 1) == 1 ? P0.PROTO2 : P0.PROTO3) == P0.PROTO2 ? J0.a(s0B, M0.b, u0.b, V0.d, K.a, B0.b) : J0.a(s0B, M0.b, u0.b, V0.d, null, B0.b);
            } else {
                if (((s0B.d & 1) == 1 ? P0.PROTO2 : P0.PROTO3) == P0.PROTO2) {
                    L0 l0 = M0.a;
                    s0 s0Var = u0.a;
                    p1 p1Var2 = V0.b;
                    J j2 = K.b;
                    if (j2 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    j0A = J0.a(s0B, l0, s0Var, p1Var2, j2, B0.a);
                } else {
                    j0A = J0.a(s0B, M0.a, u0.a, V0.c, null, B0.a);
                }
            }
            u0 = j0A;
        }
        U0 u2 = (U0) this.b.putIfAbsent(cls, u0);
        return u2 != null ? u2 : u0;
    }
}
