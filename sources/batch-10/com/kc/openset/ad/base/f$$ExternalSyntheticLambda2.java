package com.kc.openset.ad.base;

import android.view.View;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class f$$ExternalSyntheticLambda2 implements ThreadUtils.UICallBack {
    public final /* synthetic */ f f$0;
    public final /* synthetic */ View f$1;

    static {
        OSETSDKProtected.interface11(120);
    }

    public /* synthetic */ f$$ExternalSyntheticLambda2(f fVar, View view) {
        this.f$0 = fVar;
        this.f$1 = view;
    }

    public final native void onUIThread();
}
