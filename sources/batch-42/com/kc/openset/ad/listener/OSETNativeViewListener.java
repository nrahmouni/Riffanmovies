package com.kc.openset.ad.listener;

import android.view.View;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@a
public interface OSETNativeViewListener extends OSETBaseListener {
    void onClick(View view);

    void onClose(View view);

    void onLoad(View view);

    void onShow(View view);
}
