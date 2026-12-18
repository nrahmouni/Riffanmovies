package com.unity3d.ads.core.data.manager;

import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import ih.s;
import mh.c;

/* JADX INFO: compiled from: OfferwallManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface OfferwallManager {
    Object getVersion(c<? super String> cVar);

    Object isAdReady(String str, c<? super Boolean> cVar);

    Object isConnected(c<? super Boolean> cVar);

    Object loadAd(String str, c<? super s> cVar);

    ki.b<OfferwallEventData> showAd(String str);
}
