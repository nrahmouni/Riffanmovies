package com.kc.openset.ad.listener;

import com.kc.openset.ad.d;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public interface AdLoadCacheListener {
    void onFail(String str, String str2);

    void onFail(String str, String str2, d dVar);

    void onSuccess(d dVar);

    void onTimeOut(d dVar);
}
