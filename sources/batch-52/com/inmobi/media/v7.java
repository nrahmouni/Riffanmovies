package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v7 extends u7 {
    public final NativeAdEventListener a;

    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        wh.p.g(inMobiNative, "ad");
        wh.p.g(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiNative, adMetaInfo);
    }

    public v7(NativeAdEventListener nativeAdEventListener) {
        wh.p.g(nativeAdEventListener, "adEventListener");
        this.a = nativeAdEventListener;
    }

    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        wh.p.g(inMobiNative, "ad");
        wh.p.g(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiNative, adMetaInfo);
    }

    public final void a(Object obj) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        wh.p.g(inMobiNative, "ad");
        this.a.onAdImpression(inMobiNative);
    }

    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        wh.p.g(inMobiNative, "ad");
        wh.p.g(inMobiAdRequestStatus, VideoDownloadEntity.STATUS);
        this.a.onAdLoadFailed(inMobiNative, inMobiAdRequestStatus);
    }

    public final void a(Object obj, String str) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        wh.p.g(inMobiNative, "ad");
        wh.p.g(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", NativeAdEventListener.class, InMobiNative.class, String.class);
            wh.p.f(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.a, inMobiNative, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
