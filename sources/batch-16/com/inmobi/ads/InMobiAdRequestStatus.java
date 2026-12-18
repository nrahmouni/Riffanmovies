package com.inmobi.ads;

import com.inmobi.media.U4;
import java.util.Objects;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class InMobiAdRequestStatus {
    public static final String AD_ACTIVE_MESSAGE = "The Ad Request could not be submitted as the user is viewing another Ad.";
    public static final U4 Companion = new U4();
    public static final String DEVICE_AUDIO_LEVEL_LOW = "The Ad Request could not be processed as the device volume level is below threshold.";
    public static final String FEATURE_DISABLED = "The Ad Request could not be submitted as the Feature is disabled";
    public static final String REQUEST_INVALID_MESSAGE = "An invalid ad request was sent and was rejected by the Ad Network. Please validate the ad request and try again";
    public final StatusCode a;
    public String b;

    public enum StatusCode {
        NO_ERROR,
        NETWORK_UNREACHABLE,
        NO_FILL,
        REQUEST_INVALID,
        REQUEST_PENDING,
        REQUEST_TIMED_OUT,
        INTERNAL_ERROR,
        SERVER_ERROR,
        AD_ACTIVE,
        EARLY_REFRESH_REQUEST,
        AD_NO_LONGER_AVAILABLE,
        MISSING_REQUIRED_DEPENDENCIES,
        REPETITIVE_LOAD,
        GDPR_COMPLIANCE_ENFORCED,
        GET_SIGNALS_CALLED_WHILE_LOADING,
        LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING,
        INVALID_RESPONSE_IN_LOAD,
        MONETIZATION_DISABLED,
        CALLED_FROM_WRONG_THREAD,
        CONFIGURATION_ERROR,
        LOW_MEMORY,
        FEATURE_DISABLED,
        DEVICE_AUDIO_LEVEL_LOW;

        private static final /* synthetic */ ph.a $ENTRIES = kotlin.enums.a.a(values());

        public static ph.a<StatusCode> getEntries() {
            return $ENTRIES;
        }
    }

    public InMobiAdRequestStatus(StatusCode statusCode) {
        p.g(statusCode, "statusCode");
        this.a = statusCode;
        switch (c.a[statusCode.ordinal()]) {
            case 1:
                this.b = "The InMobi SDK encountered an internal error.";
                break;
            case 2:
                this.b = "The Internet is unreachable. Please check your Internet connection.";
                break;
            case 3:
                this.b = REQUEST_INVALID_MESSAGE;
                break;
            case 4:
                this.b = "The SDK is pending response to a previous ad request. Please wait for the previous ad request to complete before requesting for another ad.";
                break;
            case 5:
                this.b = "The Ad Request timed out waiting for a response from the network. This can be caused due to a bad network connection. Please try again after a few minutes.";
                break;
            case 6:
                this.b = "The Ad Server encountered an error when processing the ad request. This may be a transient issue. Please try again in a few minutes";
                break;
            case 7:
                this.b = "Ad request successful but no ad served.";
                break;
            case 8:
                this.b = AD_ACTIVE_MESSAGE;
                break;
            case 9:
                this.b = "The Ad Request cannot be done so frequently. Please wait for some time before loading another ad.";
                break;
            case 10:
                this.b = "An ad is no longer available. Please call load() to fetch a fresh ad.";
                break;
            case 11:
                this.b = "The SDK rejected the ad request as one or more required dependencies could not be found. Please ensure you have included the required dependencies.";
                break;
            case 12:
                this.b = "The SDK rejected the ad load request. Multiple load() call on the same object is not allowed if the previous ad request was successful.";
                break;
            case 13:
                this.b = "Network Request dropped as current request is not GDPR compliant.";
                break;
            case 14:
                this.b = "An ad load is already in progress, getSignals() call in this state is not allowed.";
                break;
            case 15:
                this.b = "An ad load is already in progress, load(response) call in this state is not allowed.";
                break;
            case 16:
                this.b = "Null or empty response as parameter is not allowed in load(response).";
                break;
            case 17:
                this.b = "The Ad Request is terminated because monetization is disabled.";
                break;
            case 18:
                this.b = "An API call is made from non-ui thread.";
                break;
            case 19:
                this.b = "InMobi Ad Object is not configured properly Please check if setBannerSize(int widthInDp, int heightInDp) or setLayoutParams(<Layout_Params>) have been configured correctly";
                break;
            case 20:
                this.b = "The app is running low on memory, hence resulting in failure";
                break;
            case 21:
                this.b = FEATURE_DISABLED;
                break;
            case 22:
                this.b = DEVICE_AUDIO_LEVEL_LOW;
                break;
            default:
                p.f("InMobiAdRequestStatus", "TAG");
                Objects.toString(statusCode);
                break;
        }
    }

    public final String getMessage() {
        return this.b;
    }

    public final StatusCode getStatusCode() {
        return this.a;
    }

    public final InMobiAdRequestStatus setCustomMessage(String str) {
        if (str != null) {
            this.b = str;
        }
        return this;
    }
}
