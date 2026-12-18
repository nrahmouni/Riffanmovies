package com.kc.openset.ad.base;

import android.view.View;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class a$$ExternalSyntheticLambda1 implements ThreadUtils.UICallBack {
    public final /* synthetic */ a f$0;
    public final /* synthetic */ View f$1;

    static {
        OSETSDKProtected.interface11(74);
    }

    public /* synthetic */ a$$ExternalSyntheticLambda1(a aVar, View view) {
        this.f$0 = aVar;
        this.f$1 = view;
    }

    public final native void onUIThread();
}
