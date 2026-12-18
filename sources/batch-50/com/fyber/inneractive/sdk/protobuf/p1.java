package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p1 {
    public static void a(Object obj, Object obj2) {
        ((a0) obj).unknownFields = (o1) obj2;
    }

    public static boolean a(Object obj, T0 t0) throws o0 {
        int iE = t0.e();
        int i = iE >>> 3;
        int i2 = iE & 7;
        if (i2 == 0) {
            ((o1) obj).a(i << 3, Long.valueOf(t0.o()));
            return true;
        }
        if (i2 == 1) {
            ((o1) obj).a((i << 3) | 1, Long.valueOf(t0.g()));
            return true;
        }
        if (i2 == 2) {
            ((o1) obj).a((i << 3) | 2, t0.a());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 == 5) {
                ((o1) obj).a((i << 3) | 5, Integer.valueOf(t0.q()));
                return true;
            }
            int i3 = o0.a;
            throw new n0();
        }
        o1 o1Var = new o1();
        int i4 = i << 3;
        int i5 = i4 | 4;
        while (t0.s() != Integer.MAX_VALUE && a((Object) o1Var, t0)) {
        }
        if (i5 == t0.e()) {
            o1Var.e = false;
            ((o1) obj).a(i4 | 3, o1Var);
            return true;
        }
        throw new o0("Protocol message end-group tag did not match expected tag.");
    }
}
