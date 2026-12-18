package com.applovin.mediation;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.applovin.sdk.AppLovinAdSize;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class AppLovinUtils {
    private static final String DEFAULT_ZONE = "";
    public static final String ERROR_MSG_CHILD_USER = "MobileAds.getRequestConfiguration() indicates the user is a child. AppLovin SDK 13.0.0 or higher does not support child users.";

    @VisibleForTesting
    public static final String ERROR_MSG_REASON_PREFIX = "AppLovin SDK returned a load failure callback with reason: ";

    public static boolean isMultiAdsEnabled() {
        return true;
    }

    public static class ServerParameterKeys {
        public static final String SDK_KEY = "sdkKey";
        public static final String ZONE_ID = "zone_id";

        private ServerParameterKeys() {
        }
    }

    @Nullable
    public static AppLovinAdSize appLovinAdSizeFromAdMobAdSize(@NonNull Context context, @NonNull AdSize adSize) {
        ArrayList arrayList = new ArrayList();
        AdSize adSize2 = AdSize.BANNER;
        arrayList.add(adSize2);
        AdSize adSize3 = AdSize.LEADERBOARD;
        arrayList.add(adSize3);
        AdSize adSize4 = AdSize.MEDIUM_RECTANGLE;
        arrayList.add(adSize4);
        AdSize adSizeFindClosestSize = MediationUtils.findClosestSize(context, adSize, arrayList);
        if (adSize2.equals(adSizeFindClosestSize)) {
            return AppLovinAdSize.BANNER;
        }
        if (adSize4.equals(adSizeFindClosestSize)) {
            return AppLovinAdSize.MREC;
        }
        if (adSize3.equals(adSizeFindClosestSize)) {
            return AppLovinAdSize.LEADER;
        }
        return null;
    }

    public static AdError getAdError(int i) {
        String str = "AppLovin error code " + i;
        if (i == -8) {
            str = "INVALID_AD_TOKEN";
        } else if (i == -7) {
            str = "INVALID_ZONE";
        } else if (i != -6) {
            switch (i) {
                case -1009:
                    str = "NO_NETWORK";
                    break;
                case -1001:
                    str = "FETCH_AD_TIMEOUT";
                    break;
                case -900:
                    str = "INVALID_URL";
                    break;
                case -800:
                    str = "INVALID_RESPONSE";
                    break;
                case -600:
                    str = "INCENTIVIZED_USER_CLOSED_VIDEO";
                    break;
                case -500:
                    str = "INCENTIVIZED_SERVER_TIMEOUT";
                    break;
                case -400:
                    str = "INCENTIVIZED_UNKNOWN_SERVER_ERROR";
                    break;
                case -300:
                    str = "INCENTIVIZED_NO_AD_PRELOADED";
                    break;
                case -22:
                    str = "SDK_DISABLED";
                    break;
                case -1:
                    str = "UNSPECIFIED_ERROR";
                    break;
                case 204:
                    str = "NO_FILL";
                    break;
                default:
                    switch (i) {
                        case -202:
                            str = "UNABLE_TO_PRECACHE_VIDEO_RESOURCES";
                            break;
                        case -201:
                            str = "UNABLE_TO_PRECACHE_IMAGE_RESOURCES";
                            break;
                        case -200:
                            str = "UNABLE_TO_PRECACHE_RESOURCES";
                            break;
                    }
                    break;
            }
        } else {
            str = "UNABLE_TO_RENDER_AD";
        }
        return new AdError(i, ERROR_MSG_REASON_PREFIX + str, "com.applovin.sdk");
    }

    public static AdError getChildUserError() {
        return new AdError(112, ERROR_MSG_CHILD_USER, "com.google.ads.mediation.applovin");
    }

    public static boolean shouldMuteAudio(Bundle bundle) {
        return bundle != null && bundle.getBoolean("mute_audio");
    }

    public static boolean isChildUser() {
        RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration();
        if (requestConfiguration.getTagForChildDirectedTreatment() == 1 || requestConfiguration.getTagForUnderAgeOfConsent() == 1) {
            return true;
        }
        return false;
    }

    public static String retrieveZoneId(Bundle bundle) {
        if (bundle.containsKey(ServerParameterKeys.ZONE_ID)) {
            return bundle.getString(ServerParameterKeys.ZONE_ID);
        }
        return DEFAULT_ZONE;
    }
}
