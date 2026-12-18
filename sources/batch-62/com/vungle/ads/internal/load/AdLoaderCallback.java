package com.vungle.ads.internal.load;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.AdPayload;

/* JADX INFO: compiled from: AdLoaderCallback.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface AdLoaderCallback {
    void onFailure(VungleError vungleError);

    void onSuccess(AdPayload adPayload);
}
