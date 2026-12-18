package com.mgs.carparking.libutils.statusbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import g9.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class StatusBarHeightView extends View {
    public int a;
    public boolean b;

    public StatusBarHeightView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StatusBarHeightView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = true;
        this.a = a.b(getContext());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int defaultSize = View.getDefaultSize(getSuggestedMinimumWidth(), i);
        if (this.b) {
            i3 = this.a;
        } else {
            i3 = 0;
        }
        setMeasuredDimension(defaultSize, i3);
    }
}
