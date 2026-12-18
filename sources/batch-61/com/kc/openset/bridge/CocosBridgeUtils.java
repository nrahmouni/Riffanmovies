package com.kc.openset.bridge;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public class CocosBridgeUtils {
    private static volatile CocosBridgeUtils b;
    private WeakReference<Activity> a;

    static {
        OSETSDKProtected.interface11(264);
    }

    private CocosBridgeUtils() {
    }

    public static native CocosBridgeUtils getInstance();

    public native Activity getActivity();

    public native void init(Activity activity);
}
