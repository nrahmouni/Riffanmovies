package io.bidmachine.rendering.internal.detector.brokencreative.algorithm;

import android.graphics.Bitmap;
import ci.g;
import ci.i;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import io.bidmachine.util.Utils;
import jh.b0;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class e extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(BrokenCreativeAlgorithmParams brokenCreativeAlgorithmParams) {
        super(brokenCreativeAlgorithmParams);
        p.g(brokenCreativeAlgorithmParams, "algorithmParams");
    }

    @Override // io.bidmachine.rendering.internal.detector.brokencreative.algorithm.a
    public Boolean a(Bitmap bitmap) {
        Boolean boolValueOf;
        p.g(bitmap, "image");
        Float fA = a(bitmap, a().getThreshold());
        if (fA != null) {
            boolValueOf = Boolean.valueOf(fA.floatValue() <= a().getThreshold());
        } else {
            boolValueOf = null;
        }
        a(fA, boolValueOf);
        return boolValueOf;
    }

    private final Float a(Bitmap bitmap, float f) {
        float f2;
        g gVarK = i.k(1, bitmap.getWidth() - 1);
        g gVarK2 = i.k(1, bitmap.getHeight() - 1);
        int iM = b0.M(gVarK) * b0.M(gVarK2);
        if (iM <= 0) {
            return null;
        }
        int[] iArr = new int[bitmap.getWidth()];
        float[] fArr = new float[bitmap.getWidth()];
        float f3 = iM;
        float f4 = f * f3;
        int i = 0;
        int iE = gVarK2.e();
        int iF = gVarK2.f();
        if (iE > iF) {
            f2 = i / f3;
            break;
        }
        int i2 = 0;
        int i3 = iE;
        loop0: while (true) {
            int i4 = i3;
            int i5 = iF;
            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i3, bitmap.getWidth(), 1);
            int iE2 = gVarK.e();
            int iF2 = gVarK.f();
            if (iE2 <= iF2) {
                Float f5 = null;
                while (true) {
                    int iB = b(iArr[iE2]);
                    int iA = a(bitmap, iE2, i4 - 1);
                    int iA2 = a(bitmap, iE2, i4 + 1);
                    float fA = i4 == 1 ? a(iB, iA) : fArr[iE2];
                    float fA2 = a(iB, iA2);
                    fArr[iE2] = fA2;
                    if (fA + fA2 > 0.2d) {
                        i2++;
                    } else {
                        int iA3 = a(bitmap, iE2 - 1, i4);
                        int iA4 = a(bitmap, iE2 + 1, i4);
                        float fFloatValue = f5 != null ? f5.floatValue() : a(iB, iA3);
                        Float fValueOf = Float.valueOf(a(iB, iA4));
                        if (fFloatValue + fValueOf.floatValue() > 0.2d) {
                            f5 = fValueOf;
                            i2++;
                        } else {
                            f5 = fValueOf;
                        }
                    }
                    int i6 = i2;
                    if (i6 <= f4) {
                        if (iE2 == iF2) {
                            i2 = i6;
                            break;
                        }
                        iE2++;
                        i2 = i6;
                    } else {
                        f2 = 1.0f;
                        break loop0;
                    }
                }
            }
            if (i4 == i5) {
                i = i2;
                f2 = i / f3;
                break;
            }
            i3 = i4 + 1;
            iF = i5;
        }
        return Float.valueOf(f2);
    }

    private final float a(int i, int i2) {
        float fRedToRatio = Utils.redToRatio(i) - Utils.redToRatio(i2);
        float fGreenToRatio = Utils.greenToRatio(i) - Utils.greenToRatio(i2);
        float fBlueToRatio = Utils.blueToRatio(i) - Utils.blueToRatio(i2);
        return (float) Math.sqrt((fRedToRatio * fRedToRatio) + (fGreenToRatio * fGreenToRatio) + (fBlueToRatio * fBlueToRatio));
    }
}
