package com.fyber.inneractive.sdk.web;

import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ViewOnTouchListenerC0046n implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/web/n;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        CreativeInfoManager.onViewTouched("com.inneractive", view, motionEvent);
        return safedk_n_onTouch_3d559b545db00b2b44ecd25d1ef89cb7(view, motionEvent);
    }

    public boolean safedk_n_onTouch_3d559b545db00b2b44ecd25d1ef89cb7(View p0, MotionEvent p1) {
        return true;
    }
}
