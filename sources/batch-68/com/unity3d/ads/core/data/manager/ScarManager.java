package com.unity3d.ads.core.data.manager;

import android.content.Context;
import com.unity3d.ads.core.domain.scar.GmaEventData;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import ih.s;
import java.util.List;
import mh.c;

/* JADX INFO: compiled from: ScarManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface ScarManager {
    Object getSignals(List<? extends InitializationResponseOuterClass.AdFormat> list, c<? super BiddingSignals> cVar);

    Object getVersion(c<? super String> cVar);

    Object loadAd(String str, String str2, String str3, String str4, String str5, int i, c<? super s> cVar);

    ki.b<GmaEventData> loadBannerAd(Context context, BannerView bannerView, yb.c cVar, UnityBannerSize unityBannerSize, String str);

    ki.b<GmaEventData> show(String str, String str2);
}
