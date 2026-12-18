package io.bidmachine.tracking;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.utils.BMError;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class TrackingObjectImpl implements TrackingObject {

    @NonNull
    private final Object trackingKey;

    public TrackingObjectImpl() {
        this(UUID.randomUUID());
    }

    public abstract /* synthetic */ void clear();

    public abstract /* synthetic */ void clearEvent(@NonNull TrackEventType trackEventType);

    public abstract /* synthetic */ void eventFinish(@NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable EventData eventData, @Nullable BMError bMError);

    public /* bridge */ /* synthetic */ void eventStart(@NonNull TrackEventType trackEventType) {
        super.eventStart(trackEventType);
    }

    public abstract /* synthetic */ void eventStart(@NonNull TrackEventType trackEventType, @Nullable TrackEventInfo trackEventInfo);

    @Nullable
    public AdExtension.EventConfiguration getEventConfiguration() {
        return null;
    }

    @Nullable
    public List<String> getTrackingUrls(@NonNull TrackEventType trackEventType) {
        return null;
    }

    public TrackingObjectImpl(@NonNull Object obj) {
        this.trackingKey = obj;
    }

    @NonNull
    public Object getTrackingKey() {
        return this.trackingKey;
    }
}
