package com.fyber.inneractive.sdk.player.controller;

import android.view.View;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f130a;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/player/controller/C;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked("com.inneractive", view);
        safedk_C_onClick_ad059ba5e60d791cfc950753b95a8f00(view);
    }

    public C(E e) {
        this.f130a = e;
    }

    public void safedk_C_onClick_ad059ba5e60d791cfc950753b95a8f00(View p0) {
        this.f130a.b.dismiss();
        v vVar = this.f130a.f132a;
        vVar.b.d(vVar.f147a);
    }
}
