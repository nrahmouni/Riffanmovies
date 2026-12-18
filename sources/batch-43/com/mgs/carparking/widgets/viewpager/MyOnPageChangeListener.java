package com.mgs.carparking.widgets.viewpager;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MyOnPageChangeListener implements ViewPager.OnPageChangeListener {
    public ViewPager a;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            viewPager.invalidate();
        }
    }

    public MyOnPageChangeListener(ViewPager viewPager) {
        this.a = viewPager;
    }
}
