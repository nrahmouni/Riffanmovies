package com.bytedance.adsdk.MY;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class zPa implements Interpolator {
    private final float[] IlO;
    private final float[] MY;

    public zPa(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = ((int) (length / 0.002f)) + 1;
        this.IlO = new float[i];
        this.MY = new float[i];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < i; i2++) {
            pathMeasure.getPosTan((i2 * length) / (i - 1), fArr, null);
            this.IlO[i2] = fArr[0];
            this.MY[i2] = fArr[1];
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.IlO.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.IlO[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.IlO;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.MY[i];
        }
        float[] fArr2 = this.MY;
        float f5 = fArr2[i];
        return f5 + (((f - f3) / f4) * (fArr2[length] - f5));
    }

    private static Path IlO(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }

    public zPa(float f, float f2, float f3, float f4) {
        this(IlO(f, f2, f3, f4));
    }
}
