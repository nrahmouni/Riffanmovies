package com.inmobi.media;

import android.graphics.Point;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class Yc {
    public static final ad a(C8 c8, D7 d7) {
        double d;
        double d2;
        double d3;
        wh.p.g(c8, "videoAsset");
        wh.p.g(d7, "asset");
        kd kdVarD = c8.d();
        Point point = d7.d.a;
        ad adVar = null;
        ArrayList arrayList = kdVarD != null ? ((jd) kdVarD).i : null;
        float f = N3.d().c;
        double d4 = point.y / f;
        double d5 = point.x / f;
        double d6 = d5 / d4;
        double d8 = d5 * d4;
        double d9 = -1.0d;
        double d10 = 0.0d;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ad adVar2 = (ad) it.next();
                int i = adVar2.b;
                double d11 = adVar2.a;
                ad adVar3 = adVar;
                double d12 = i;
                if (d6 > d11 / d12) {
                    d2 = (d4 / d12) * d11;
                    d = d4;
                } else {
                    d = (d5 / d11) * d12;
                    d2 = d5;
                }
                if (d12 >= d * 0.33d && d11 >= 0.33d * d2) {
                    double d13 = d2 * d;
                    if (d13 > 0.5d * d8) {
                        if (d13 > d9) {
                            d10 = d12 / d;
                            adVar = adVar2;
                            d9 = d13;
                        } else if (d13 == d9) {
                            float f2 = N3.d().c;
                            double d14 = d12 / d;
                            d3 = d4;
                            if (d14 <= d10 || d10 >= f2) {
                                double d15 = f2;
                                if (d10 <= d15 || d14 >= d10 || d14 <= d15) {
                                    adVar = adVar3;
                                    d4 = d3;
                                }
                            }
                            d10 = d14;
                            d4 = d3;
                            adVar = adVar2;
                        }
                    }
                }
                d3 = d4;
                adVar = adVar3;
                d4 = d3;
            }
        }
        return adVar;
    }
}
