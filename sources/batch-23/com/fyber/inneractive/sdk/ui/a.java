package com.fyber.inneractive.sdk.ui;

import android.view.View;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a implements View.OnClickListener {
    public final /* synthetic */ InneractiveFullscreenAdActivity a;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/ui/a;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked("com.inneractive", view);
        safedk_a_onClick_e3a461d0915ef321f0fff58038c48fd8(view);
    }

    public a(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        this.a = inneractiveFullscreenAdActivity;
    }

    public void safedk_a_onClick_e3a461d0915ef321f0fff58038c48fd8(View p0) {
        this.a.dismissAd(true);
    }
}
