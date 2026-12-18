package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0356Vy {
    public static String[] A01 = {"0TBfSTrFZZIPTbjcv3YvZ5KQe5wh6M4Z", "Y", "skEIHJjGP8F0E9LHs3c03M6jOmkdnZrb", "lNiM6G1VkMzjPhI0VWbHd", "xoZoqEy9j11lJxTnOEXOmkmQN9dBXrj3", "0lNV7cA9G3CxYQK", "ZSiJ5Be21P36sCEypxWEkyax05PjjigP", "3dFveWP5h629GmfNhsyVO5v38YfKmNKK"};
    public static final ThreadLocal<C0356Vy> A02 = new ThreadLocal<>();
    public final C0339Vh A00 = new C0339Vh();

    public static C0339Vh A00() {
        return A02().A00;
    }

    public static C0339Vh A01(C0355Vx c0355Vx) {
        C0339Vh currentStackTraces = new C0339Vh(A00());
        currentStackTraces.add(c0355Vx);
        return currentStackTraces;
    }

    public static C0356Vy A02() {
        C0356Vy c0356Vy = A02.get();
        if (c0356Vy == null) {
            C0356Vy c0356Vy2 = new C0356Vy();
            A02.set(c0356Vy2);
            return c0356Vy2;
        }
        return c0356Vy;
    }

    public static void A03(AbstractRunnableC0351Vt abstractRunnableC0351Vt) {
        C0339Vh c0339VhA06 = abstractRunnableC0351Vt.A06();
        if (c0339VhA06 != null) {
            C0339Vh createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.addAll(c0339VhA06);
        }
    }

    public static void A04(AbstractRunnableC0351Vt abstractRunnableC0351Vt) {
        C0339Vh c0339VhA06 = abstractRunnableC0351Vt.A06();
        if (c0339VhA06 != null) {
            C0339Vh c0339Vh = A02().A00;
            String[] strArr = A01;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[0] = "6tfOksRsBjIBNQljvPHCCYkD1Hr87lb7";
            c0339Vh.removeAll(c0339VhA06);
        }
    }
}
