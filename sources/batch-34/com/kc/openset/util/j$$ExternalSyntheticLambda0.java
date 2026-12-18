package com.kc.openset.util;

import android.content.Context;
import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class j$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ LoadDrawableListener f$2;

    static {
        OSETSDKProtected.interface11(325);
    }

    public /* synthetic */ j$$ExternalSyntheticLambda0(Context context, String str, LoadDrawableListener loadDrawableListener) {
        this.f$0 = context;
        this.f$1 = str;
        this.f$2 = loadDrawableListener;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
