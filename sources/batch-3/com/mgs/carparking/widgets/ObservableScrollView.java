package com.mgs.carparking.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import ia.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ObservableScrollView extends ScrollView {
    public d a;

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = null;
    }

    public void setScrollViewListener(d dVar) {
        this.a = dVar;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = null;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(this, i, i2, i3, i4);
        }
    }
}
