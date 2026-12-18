package com.vungle.ads.internal.ui.view;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements View.OnTouchListener {
    public final /* synthetic */ MRAIDAdWidget a;

    public /* synthetic */ a(MRAIDAdWidget mRAIDAdWidget) {
        this.a = mRAIDAdWidget;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return MRAIDAdWidget.a(this.a, view, motionEvent);
    }
}
