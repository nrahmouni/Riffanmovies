package com.fyber.inneractive.sdk.player.ui;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class s implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GestureDetector f212a;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/player/ui/s;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        CreativeInfoManager.onViewTouched("com.inneractive", view, motionEvent);
        return safedk_s_onTouch_8ccb7ce8eee45542a7950453b63c2d81(view, motionEvent);
    }

    public s(GestureDetector gestureDetector) {
        this.f212a = gestureDetector;
    }

    public boolean safedk_s_onTouch_8ccb7ce8eee45542a7950453b63c2d81(View p0, MotionEvent p1) {
        return this.f212a.onTouchEvent(p1);
    }
}
