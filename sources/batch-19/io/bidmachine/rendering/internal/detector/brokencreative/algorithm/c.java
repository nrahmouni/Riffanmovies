package io.bidmachine.rendering.internal.detector.brokencreative.algorithm;

import android.graphics.Bitmap;
import ci.g;
import ci.i;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import jh.b0;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(BrokenCreativeAlgorithmParams brokenCreativeAlgorithmParams) {
        super(brokenCreativeAlgorithmParams);
        p.g(brokenCreativeAlgorithmParams, "algorithmParams");
    }

    private final float c(Bitmap bitmap) {
        float f;
        float f2;
        g gVarK = i.k(0, bitmap.getWidth());
        g gVarK2 = i.k(0, bitmap.getHeight());
        int iM = b0.M(gVarK) * b0.M(gVarK2);
        int[] iArr = new int[bitmap.getWidth()];
        int iE = gVarK2.e();
        int iF = gVarK2.f();
        if (iE <= iF) {
            int i = iE;
            f = 0.0f;
            f2 = 0.0f;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i, bitmap.getWidth(), 1);
                int iE2 = gVarK.e();
                int iF2 = gVarK.f();
                if (iE2 <= iF2) {
                    while (true) {
                        float fA = a(iArr[iE2]);
                        f += fA;
                        f2 += fA * fA;
                        if (iE2 == iF2) {
                            break;
                        }
                        iE2++;
                    }
                }
                if (i == iF) {
                    break;
                }
                i++;
            }
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        float f3 = iM;
        float f4 = f / f3;
        float f5 = (f2 / f3) - (f4 * f4);
        if (f5 < 0.0f) {
            return 0.0f;
        }
        return (float) Math.sqrt(f5);
    }

    @Override // io.bidmachine.rendering.internal.detector.brokencreative.algorithm.a
    public Boolean a(Bitmap bitmap) {
        p.g(bitmap, "image");
        float fC = c(bitmap);
        boolean z = fC <= a().getThreshold();
        a(Float.valueOf(fC), Boolean.valueOf(z));
        return Boolean.valueOf(z);
    }
}
