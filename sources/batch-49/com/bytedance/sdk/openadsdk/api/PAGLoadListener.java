package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import com.bytedance.sdk.openadsdk.common.vCE;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface PAGLoadListener<Ad> extends vCE {
    @MainThread
    void onAdLoaded(Ad ad);

    @MainThread
    void onError(int i, String str);
}
