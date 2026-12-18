package com.kc.openset.listener;

import com.qihoo.SdkProtected.OSETSDK.a;
import java.io.IOException;
import okhttp3.Call;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@a
public interface OSETRequestCallback {
    void onFailure(Call call, IOException iOException);

    void onResponse(String str);
}
