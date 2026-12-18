package com.unity3d.ads.adplayer;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements View.OnTouchListener {
    public final /* synthetic */ AndroidWebViewContainer a;

    public /* synthetic */ a(AndroidWebViewContainer androidWebViewContainer) {
        this.a = androidWebViewContainer;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return AndroidWebViewContainer.a(this.a, view, motionEvent);
    }
}
