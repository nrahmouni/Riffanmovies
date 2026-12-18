package io.bidmachine.tracking;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bg.a;
import bg.b;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import io.bidmachine.AdsType;
import io.bidmachine.ApiRequest;
import io.bidmachine.TrackEventType;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.analytics.events.SDKEvent;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EventTrackerImpl implements EventTracker {

    @Nullable
    private AdExtension.EventConfiguration defaultEventConfiguration;

    public EventTrackerImpl() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$trySendEvent$0(int i) {
        return String.format("Sending event to server - %s", Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$trySendEvent$1(int i, BMError bMError) {
        return String.format("Sending error event to server - %s, error - %s", Integer.valueOf(i), bMError);
    }

    private static boolean trySendEvent(@Nullable AdExtension.EventConfiguration eventConfiguration, int i, long j2, long j5, @Nullable AdsType adsType, @Nullable String str, @Nullable Double d, @Nullable Struct struct, @Nullable BMError bMError) {
        if (eventConfiguration != null) {
            try {
                if (eventConfiguration.getActionsList().contains(Integer.valueOf(i))) {
                    String url = eventConfiguration.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return false;
                    }
                    if (bMError == null) {
                        Logger.d(new a(i));
                    } else {
                        Logger.d(new b(i, bMError));
                    }
                    SDKEvent.Builder finishTime = SDKEvent.newBuilder().setAction(i).setContext(eventConfiguration.getContext()).setStartTime(ProtoUtils.msToProtobufTimestamp(j2)).setFinishTime(ProtoUtils.msToProtobufTimestamp(j5));
                    if (adsType != null) {
                        finishTime.setAdType(StringValue.newBuilder().setValue(adsType.getName()).build());
                    }
                    if (!TextUtils.isEmpty(str)) {
                        finishTime.setNetwork(StringValue.newBuilder().setValue(str).build());
                    }
                    if (d != null) {
                        finishTime.setPrice(d.doubleValue());
                    }
                    if (struct != null) {
                        finishTime.setCustomParams(struct);
                    }
                    if (bMError != null) {
                        Error.Builder error = Error.newBuilder().setError(toErrorData(bMError));
                        BMError errorExtension = bMError.getErrorExtension();
                        if (errorExtension != null) {
                            error.setReason(toErrorData(errorExtension));
                        }
                        finishTime.setError(error);
                    }
                    new ApiRequest.Builder().url(url).setMethod(NetworkRequest.Method.Post).setDataBinder(new ApiRequest.ApiEventDataBinder()).setRequestData(finishTime.build()).request();
                    return true;
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
        return false;
    }

    public EventTrackerImpl(@Nullable AdExtension.EventConfiguration eventConfiguration) {
        setDefaultEventConfiguration(eventConfiguration);
    }

    public void setDefaultEventConfiguration(@Nullable AdExtension.EventConfiguration eventConfiguration) {
        if (eventConfiguration != null && eventConfiguration.equals(AdExtension.EventConfiguration.getDefaultInstance())) {
            eventConfiguration = null;
        }
        this.defaultEventConfiguration = eventConfiguration;
    }

    @Override // io.bidmachine.tracking.EventTracker
    public void trackEvent(@NonNull TrackingObject trackingObject, @NonNull TrackEventType trackEventType, @Nullable TrackEventInfo trackEventInfo, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable EventData eventData) {
        long jCurrentTimeMillis;
        long finishTimeMs;
        String networkName;
        Double price;
        Struct customParams;
        if (bMError == null || bMError.isTrackError()) {
            if (trackEventInfo != null) {
                jCurrentTimeMillis = trackEventInfo.getStartTimeMs();
                finishTimeMs = trackEventInfo.getFinishTimeMs();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                finishTimeMs = jCurrentTimeMillis;
            }
            if (eventData != null) {
                networkName = eventData.getNetworkName();
                price = eventData.getPrice();
                customParams = eventData.getCustomParams();
            } else {
                networkName = null;
                price = null;
                customParams = null;
            }
            int actionValue = trackEventType.getActionValue();
            if (trySendEvent(trackingObject.getEventConfiguration(), actionValue, jCurrentTimeMillis, finishTimeMs, adsType, networkName, price, customParams, bMError)) {
                return;
            }
            trySendEvent(this.defaultEventConfiguration, actionValue, jCurrentTimeMillis, finishTimeMs, adsType, networkName, price, customParams, bMError);
        }
    }

    @NonNull
    private static Error.Data toErrorData(@NonNull BMError bMError) {
        return Error.Data.newBuilder().setCode(bMError.getCode()).setDescription(bMError.getMessage()).build();
    }
}
