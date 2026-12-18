package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class tV {
    public static void IlO(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (viewGroup == null || oet == null || TextUtils.isEmpty(oet.kw())) {
            return;
        }
        try {
            int i = zPa.EeJ;
            if (viewGroup.getTag(i) != null) {
                return;
            }
            viewGroup.setTag(i, Integer.valueOf(i));
            Drawable drawableIlO = IlO(viewGroup.getResources(), oet);
            if (drawableIlO == null) {
                return;
            }
            viewGroup.setForeground(drawableIlO);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("add overlay fail", th.getMessage());
        }
    }

    public static class IlO implements View.OnLayoutChangeListener {
        private int EO;
        private final Drawable IlO;
        private int MY;

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i5, int i6, int i7, int i8, int i9) {
            int i10 = i3 - i;
            int i11 = i5 - i2;
            if (i10 == this.MY && i11 == this.EO) {
                return;
            }
            this.MY = i10;
            this.EO = i11;
            this.IlO.setBounds(0, 0, i10, i11);
        }

        public IlO(Drawable drawable) {
            this.IlO = drawable;
        }
    }

    public static void IlO(Activity activity, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (activity == null || oet == null || TextUtils.isEmpty(oet.kw())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = zPa.EeJ;
            if (decorView.getTag(i) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i, Integer.valueOf(i));
            Drawable drawableIlO = IlO(activity.getResources(), oet);
            if (drawableIlO == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(drawableIlO);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("add overlay fail", th.getMessage());
        }
    }

    @Nullable
    private static Drawable IlO(Resources resources, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        try {
            String strKw = oet.kw();
            if (TextUtils.isEmpty(strKw)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strKw, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
