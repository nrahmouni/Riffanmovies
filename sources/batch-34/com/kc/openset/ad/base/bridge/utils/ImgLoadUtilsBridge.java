package com.kc.openset.ad.base.bridge.utils;

import android.content.Context;
import android.widget.ImageView;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.util.LoadDrawableListener;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@a
public class ImgLoadUtilsBridge {
    static {
        OSETSDKProtected.interface11(IronSourceConstants.REWARDED_VIDEO_FETCH_AVAILABILITY_FALSE);
    }

    public static native void getBitmapGlide(Context context, String str, LoadDrawableListener loadDrawableListener);

    public static native void loadImage(Context context, String str, ImageView imageView);
}
