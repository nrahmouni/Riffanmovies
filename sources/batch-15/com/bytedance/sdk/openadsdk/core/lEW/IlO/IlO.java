package com.bytedance.sdk.openadsdk.core.lEW.IlO;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class IlO {
    @NonNull
    public static Pair<Float, Float> IlO(Window window, int i) {
        View decorView = window.getDecorView();
        float[] fArrIlO = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArrIlO[0] = BS.EO(window.getContext(), fArrIlO[0]);
        float fEO = BS.EO(window.getContext(), fArrIlO[1]);
        fArrIlO[1] = fEO;
        if (fArrIlO[0] < 10.0f || fEO < 10.0f) {
            fArrIlO = IlO(window.getContext(), BS.EO(window.getContext(), BS.IlO()), i);
        }
        float fMax = Math.max(fArrIlO[0], fArrIlO[1]);
        float fMin = Math.min(fArrIlO[0], fArrIlO[1]);
        if (i == 1) {
            fArrIlO[0] = fMin;
            fArrIlO[1] = fMax;
        } else {
            fArrIlO[0] = fMax;
            fArrIlO[1] = fMin;
        }
        return new Pair<>(Float.valueOf(fArrIlO[0]), Float.valueOf(fArrIlO[1]));
    }

    public static float MY(Context context) {
        return BS.EO(context, BS.rp(context));
    }

    private static float[] IlO(Context context, int i, int i2) {
        float fIlO = IlO(context);
        float fMY = MY(context);
        if ((i2 == 1) != (fIlO > fMY)) {
            float f = fIlO + fMY;
            fMY = f - fMY;
            fIlO = f - fMY;
        }
        if (i2 == 1) {
            fIlO -= i;
        } else {
            fMY -= i;
        }
        return new float[]{fMY, fIlO};
    }

    public static float IlO(Context context) {
        return BS.EO(context, BS.EV(context));
    }
}
