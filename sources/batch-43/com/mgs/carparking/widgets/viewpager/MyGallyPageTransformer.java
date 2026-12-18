package com.mgs.carparking.widgets.viewpager;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MyGallyPageTransformer implements ViewPager.PageTransformer {
    public void transformPage(View view, float f) {
        float fMax = Math.max(0.85f, 1.0f - Math.abs(f));
        if (f < -1.0f) {
            view.setScaleX(fMax);
            view.setScaleY(fMax);
            return;
        }
        if (f < 0.0f) {
            view.setScaleX(fMax);
            view.setScaleY(fMax);
        } else if (f >= 0.0f && f < 1.0f) {
            view.setScaleX(fMax);
            view.setScaleY(fMax);
        } else if (f >= 1.0f) {
            view.setScaleX(fMax);
            view.setScaleY(fMax);
        }
    }
}
