package za;

import android.graphics.BitmapFactory;
import ih.i;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: BitmapSampleSizeCalculator.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public static final a a = new a();

    public final int a(BitmapFactory.Options options, int i, int i2) {
        p.h(options, "options");
        Pair pairA = i.a(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int iIntValue = ((Number) pairA.component1()).intValue();
        int iIntValue2 = ((Number) pairA.component2()).intValue();
        int i3 = 1;
        if (i2 > 0 && i > 0 && (iIntValue > i2 || iIntValue2 > i)) {
            int i4 = iIntValue / 2;
            int i5 = iIntValue2 / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i) {
                i3 *= 2;
            }
        }
        return i3;
    }
}
