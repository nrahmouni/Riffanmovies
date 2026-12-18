package com.inmobi.media;

import android.graphics.Insets;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class hb {
    public static final ih.h a = kotlin.b.b(gb.a);

    public static final Nd a(WindowInsets windowInsets) {
        wh.p.g(windowInsets, "<this>");
        return a(e(windowInsets), c(windowInsets), d(windowInsets), (Nd) a.getValue());
    }

    public static final Nd b(WindowInsets windowInsets) {
        wh.p.g(windowInsets, "<this>");
        Nd ndE = e(windowInsets);
        Nd ndC = c(windowInsets);
        Nd ndD = d(windowInsets);
        wh.p.g(windowInsets, "<this>");
        Insets insetsA = androidx.core.view.x1.a(windowInsets, WindowInsetsCompat.Type.navigationBars());
        wh.p.f(insetsA, "getInsets(...)");
        return a(ndE, ndC, ndD, new Nd(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom));
    }

    public static final Nd c(WindowInsets windowInsets) {
        wh.p.g(windowInsets, "<this>");
        E3 e3 = E3.a;
        if (e3.z()) {
            Insets insetsA = androidx.core.view.x1.a(windowInsets, WindowInsetsCompat.Type.displayCutout());
            wh.p.f(insetsA, "getInsets(...)");
            return new Nd(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
        }
        if (!e3.x()) {
            return (Nd) a.getValue();
        }
        DisplayCutout displayCutoutA = androidx.core.view.p1.a(windowInsets);
        int safeInsetLeft = displayCutoutA != null ? displayCutoutA.getSafeInsetLeft() : 0;
        DisplayCutout displayCutoutA2 = androidx.core.view.p1.a(windowInsets);
        int safeInsetTop = displayCutoutA2 != null ? displayCutoutA2.getSafeInsetTop() : 0;
        DisplayCutout displayCutoutA3 = androidx.core.view.p1.a(windowInsets);
        int safeInsetRight = displayCutoutA3 != null ? displayCutoutA3.getSafeInsetRight() : 0;
        DisplayCutout displayCutoutA4 = androidx.core.view.p1.a(windowInsets);
        return new Nd(safeInsetLeft, safeInsetTop, safeInsetRight, displayCutoutA4 != null ? displayCutoutA4.getSafeInsetBottom() : 0);
    }

    public static final Nd d(WindowInsets windowInsets) {
        int iSin;
        int iSin2;
        int iSin3;
        wh.p.g(windowInsets, "<this>");
        if (!E3.a.A()) {
            return (Nd) a.getValue();
        }
        RoundedCorner roundedCornerA = z6.d0.a(windowInsets, 3);
        int iSin4 = 0;
        RoundedCorner roundedCornerA2 = z6.d0.a(windowInsets, 0);
        RoundedCorner roundedCornerA3 = z6.d0.a(windowInsets, 1);
        RoundedCorner roundedCornerA4 = z6.d0.a(windowInsets, 2);
        if (roundedCornerA != null) {
            iSin = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCornerA.getRadius()));
        } else {
            iSin = 0;
        }
        if (roundedCornerA2 != null) {
            iSin2 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCornerA2.getRadius()));
        } else {
            iSin2 = 0;
        }
        if (roundedCornerA3 != null) {
            iSin3 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCornerA3.getRadius()));
        } else {
            iSin3 = 0;
        }
        if (roundedCornerA4 != null) {
            iSin4 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCornerA4.getRadius()));
        }
        return new Nd(Math.max(iSin, iSin2), Math.max(iSin2, iSin3), Math.max(iSin4, iSin3), Math.max(iSin, iSin4));
    }

    public static final Nd e(WindowInsets windowInsets) {
        wh.p.g(windowInsets, "<this>");
        E3 e3 = E3.a;
        if (!e3.z()) {
            return e3.y() ? new Nd(androidx.core.view.r1.a(windowInsets).left, androidx.core.view.r1.a(windowInsets).top, androidx.core.view.r1.a(windowInsets).right, androidx.core.view.r1.a(windowInsets).bottom) : (Nd) a.getValue();
        }
        Insets insetsA = androidx.core.view.x1.a(windowInsets, WindowInsetsCompat.Type.systemGestures());
        wh.p.f(insetsA, "getInsets(...)");
        return new Nd(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
    }

    public static final Nd a(Nd nd, Nd nd2, Nd nd3, Nd nd4) {
        wh.p.g(nd, "area");
        wh.p.g(nd2, "display");
        wh.p.g(nd3, "roundedCorner");
        wh.p.g(nd4, "navigationBar");
        return new Nd(lh.b.c(nd.a, new int[]{nd2.a, nd3.a, nd4.a}), lh.b.c(nd.b, new int[]{nd2.b, nd3.b, nd4.b}), lh.b.c(nd.c, new int[]{nd2.c, nd3.c, nd4.c}), lh.b.c(nd.d, new int[]{nd2.d, nd3.d, nd4.d}));
    }
}
