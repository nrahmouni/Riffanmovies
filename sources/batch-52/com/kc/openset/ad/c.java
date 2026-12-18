package com.kc.openset.ad;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.DataType;
import java.util.Queue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class c {
    private DataType a;
    private Queue<f> b;

    static {
        OSETSDKProtected.interface11(142);
    }

    public c(DataType dataType, Queue<f> queue) {
        this.a = dataType;
        this.b = queue;
    }

    public native DataType a();

    public native Queue<f> b();

    public native String toString();
}
