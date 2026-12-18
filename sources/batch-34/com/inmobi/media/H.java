package com.inmobi.media;

import android.graphics.Point;
import android.graphics.RectF;
import android.view.RoundedCorner;
import android.view.WindowInsets;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class H extends Md {
    public final /* synthetic */ I a;

    public H(I i) {
        this.a = i;
    }

    public final void a(WindowInsets windowInsets) {
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        wh.p.g(windowInsets, "insets");
        if (E3.a.A()) {
            RoundedCorner roundedCornerA = z6.d0.a(windowInsets, 0);
            int radius = roundedCornerA != null ? roundedCornerA.getRadius() : 0;
            RoundedCorner roundedCornerA2 = z6.d0.a(windowInsets, 1);
            int radius2 = roundedCornerA2 != null ? roundedCornerA2.getRadius() : 0;
            RoundedCorner roundedCornerA3 = z6.d0.a(windowInsets, 2);
            int radius3 = roundedCornerA3 != null ? roundedCornerA3.getRadius() : 0;
            RoundedCorner roundedCornerA4 = z6.d0.a(windowInsets, 3);
            int radius4 = roundedCornerA4 != null ? roundedCornerA4.getRadius() : 0;
            RoundedCorner roundedCornerA5 = z6.d0.a(windowInsets, 0);
            RectF rectF4 = null;
            Point center = roundedCornerA5 != null ? roundedCornerA5.getCenter() : null;
            RoundedCorner roundedCornerA6 = z6.d0.a(windowInsets, 1);
            Point center2 = roundedCornerA6 != null ? roundedCornerA6.getCenter() : null;
            RoundedCorner roundedCornerA7 = z6.d0.a(windowInsets, 2);
            Point center3 = roundedCornerA7 != null ? roundedCornerA7.getCenter() : null;
            RoundedCorner roundedCornerA8 = z6.d0.a(windowInsets, 3);
            Point center4 = roundedCornerA8 != null ? roundedCornerA8.getCenter() : null;
            if (radius <= 0 || center == null) {
                rectF = null;
            } else {
                int i = center.x;
                int i2 = center.y;
                rectF = new RectF(i - radius, i2 - radius, i, i2);
            }
            if (radius2 <= 0 || center2 == null) {
                rectF2 = null;
            } else {
                int i3 = center2.x;
                int i4 = center2.y;
                rectF2 = new RectF(i3, i4 - radius, i3 + radius2, i4);
            }
            if (radius4 <= 0 || center4 == null) {
                rectF3 = null;
            } else {
                int i5 = center4.x;
                int i6 = center4.y;
                rectF3 = new RectF(i5 - radius4, i6, i5, i6 + radius4);
            }
            if (radius3 > 0 && center3 != null) {
                int i7 = center3.x;
                int i9 = center3.y;
                rectF4 = new RectF(i7, i9, i7 + radius3, i9 + radius3);
            }
            this.a.f = new B(rectF, rectF2, rectF3, rectF4);
        }
    }
}
