package com.mgs.carparking.widgets.viewpager;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import wa.a;
import wa.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class SuperViewPager extends ViewPager {
    public b a;

    public void setCurrentItem(int i2) {
        setCurrentItem(i2, true);
    }

    public void setCurrentItem(int i2, boolean z) {
        a aVarA = this.a.a();
        if (Math.abs(getCurrentItem() - i2) <= 1) {
            aVarA.a(false);
            super.setCurrentItem(i2, z);
        } else {
            aVarA.a(true);
            super.setCurrentItem(i2, z);
            aVarA.a(false);
        }
    }

    public SuperViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new b(this);
    }
}
