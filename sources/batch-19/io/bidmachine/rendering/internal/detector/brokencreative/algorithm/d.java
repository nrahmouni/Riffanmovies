package io.bidmachine.rendering.internal.detector.brokencreative.algorithm;

import android.graphics.Bitmap;
import ci.g;
import ci.i;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import java.util.HashMap;
import jh.b0;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class d extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BrokenCreativeAlgorithmParams brokenCreativeAlgorithmParams) {
        super(brokenCreativeAlgorithmParams);
        p.g(brokenCreativeAlgorithmParams, "algorithmParams");
    }

    private final float c(Bitmap bitmap) {
        g gVarK = i.k(0, bitmap.getWidth());
        g gVarK2 = i.k(0, bitmap.getHeight());
        int iM = b0.M(gVarK) * b0.M(gVarK2);
        int[] iArr = new int[bitmap.getWidth()];
        HashMap map = new HashMap();
        int iE = gVarK2.e();
        int iF = gVarK2.f();
        if (iE <= iF) {
            int i = iE;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i, bitmap.getWidth(), 1);
                int iE2 = gVarK.e();
                int iF2 = gVarK.f();
                if (iE2 <= iF2) {
                    while (true) {
                        int i2 = iArr[iE2];
                        Integer numValueOf = Integer.valueOf(i2);
                        Integer num = (Integer) map.get(Integer.valueOf(i2));
                        map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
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
        }
        Integer num2 = (Integer) b0.j0(map.values());
        return (num2 != null ? num2.intValue() : 0) / iM;
    }

    @Override // io.bidmachine.rendering.internal.detector.brokencreative.algorithm.a
    public Boolean a(Bitmap bitmap) {
        p.g(bitmap, "image");
        float threshold = a().getThreshold();
        float fA = threshold > 0.5f ? a(bitmap, threshold) : c(bitmap);
        boolean z = fA >= threshold;
        a(Float.valueOf(fA), Boolean.valueOf(z));
        return Boolean.valueOf(z);
    }

    private final float a(Bitmap bitmap, float f) {
        int i;
        int i2;
        int i3 = 0;
        g gVarK = i.k(0, bitmap.getWidth());
        g gVarK2 = i.k(0, bitmap.getHeight());
        int iM = b0.M(gVarK) * b0.M(gVarK2);
        int[] iArr = new int[bitmap.getWidth()];
        int iE = gVarK2.e();
        int iF = gVarK2.f();
        if (iE <= iF) {
            int i4 = 0;
            int i5 = 0;
            int i6 = iE;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i6, bitmap.getWidth(), 1);
                int iE2 = gVarK.e();
                int iF2 = gVarK.f();
                if (iE2 <= iF2) {
                    int i7 = i5;
                    while (true) {
                        int i8 = iArr[iE2];
                        if (i4 == 0) {
                            i7 = i8;
                            i4 = 1;
                        } else {
                            i4 = i8 == i7 ? i4 + 1 : i4 - 1;
                        }
                        if (iE2 == iF2) {
                            break;
                        }
                        iE2++;
                    }
                    i5 = i7;
                }
                if (i6 == iF) {
                    break;
                }
                i6++;
            }
            i = i4;
            i2 = i5;
        } else {
            i = 0;
            i2 = 0;
        }
        float f2 = iM;
        if (i < ((2 * f) - 1) * f2) {
            return 0.0f;
        }
        int iE3 = gVarK2.e();
        int iF3 = gVarK2.f();
        if (iE3 <= iF3) {
            int i9 = iE3;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i9, bitmap.getWidth(), 1);
                int iE4 = gVarK.e();
                int iF4 = gVarK.f();
                if (iE4 <= iF4) {
                    while (true) {
                        if (iArr[iE4] == i2) {
                            i3++;
                        }
                        if (iE4 == iF4) {
                            break;
                        }
                        iE4++;
                    }
                }
                if (i9 == iF3) {
                    break;
                }
                i9++;
            }
        }
        return i3 / f2;
    }
}
