package com.unity3d.ads.core.data.model;

import com.unity3d.ads.UnityAds;
import wh.p;

/* JADX INFO: compiled from: Listeners.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface Listeners {

    /* JADX INFO: compiled from: Listeners.kt */
    public static final class DefaultImpls {
        public static void onClick(Listeners listeners, String str) {
            p.g(str, "placementId");
        }

        public static void onComplete(Listeners listeners, String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
            p.g(str, "placementId");
            p.g(unityAdsShowCompletionState, "state");
        }

        public static void onError(Listeners listeners, String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            p.g(str, "placementId");
            p.g(unityAdsShowError, "error");
            p.g(str2, "message");
        }

        public static void onLeftApplication(Listeners listeners, String str) {
            p.g(str, "placementId");
        }

        public static void onStart(Listeners listeners, String str) {
            p.g(str, "placementId");
        }
    }

    void onClick(String str);

    void onComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState);

    void onError(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2);

    void onLeftApplication(String str);

    void onStart(String str);
}
