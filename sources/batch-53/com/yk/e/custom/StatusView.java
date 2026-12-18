package com.yk.e.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class StatusView extends View {
    public Context IL1Iii;

    public StatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IL1Iii = context;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(ScreenUtil.getScreenWidth(this.IL1Iii), ScreenUtil.getStatusBarHeight(this.IL1Iii));
    }
}
