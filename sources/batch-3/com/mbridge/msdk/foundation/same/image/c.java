package com.mbridge.msdk.foundation.same.image;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: CommonImageLoaderListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface c {
    void onFailedLoad(String str, String str2);

    void onSuccessLoad(Bitmap bitmap, String str);
}
