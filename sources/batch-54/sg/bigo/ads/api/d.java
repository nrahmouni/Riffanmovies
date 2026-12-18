package sg.bigo.ads.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class d implements AdInteractionListener {
    public abstract void a(@NonNull NativeAd nativeAd);

    public abstract void a(@NonNull NativeAd nativeAd, @NonNull AdError adError);

    public abstract void b(@NonNull NativeAd nativeAd);

    public abstract void c(@NonNull NativeAd nativeAd);

    public abstract void d(@NonNull NativeAd nativeAd);

    @Deprecated
    public final void onAdClicked() {
    }

    @Deprecated
    public final void onAdClosed() {
    }

    @Deprecated
    public final void onAdError(@NonNull AdError adError) {
    }

    @Deprecated
    public final void onAdImpression() {
    }

    @Deprecated
    public final void onAdOpened() {
    }
}
