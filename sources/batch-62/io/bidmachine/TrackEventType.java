package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.signals.SignalKey;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum TrackEventType {
    GetBidToken(513),
    InitLoading(506),
    AuctionRequest(507),
    AuctionRequestCancel(508),
    AuctionRequestExpired(509),
    AuctionRequestDestroy(510),
    BrokenCreativeDetector(515),
    Load(SignalKey.TEMPLATE_SIGNAL),
    FillAd(512),
    Impression(502),
    Show(501),
    Click(503),
    Close(504),
    Expired(511),
    Destroy(505),
    Error(1000),
    TrackingError(1001),
    HeaderBiddingNetworksPrepare(703),
    HeaderBiddingNetworkInitialize(701),
    HeaderBiddingNetworkPrepare(702),
    MediationWin(806),
    MediationLoss(805),
    WaterfallLoadStart(901),
    WaterfallLoadFinish(904),
    AdUnitLoadStart(902),
    AdUnitLoadFinish(903),
    AdUnitExpired(905),
    AdUnitCheapestDequeued(906),
    AdUnitShown(907),
    AdUnitWin(908),
    AdUnitLoss(909),
    AdUnitPaidEvent(910),
    ImpressionOpportunity(514);

    private final int actionValue;

    public int getActionValue() {
        return this.actionValue;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return name() + " (" + this.actionValue + ")";
    }

    TrackEventType(int i2) {
        this.actionValue = i2;
    }

    @Nullable
    public static TrackEventType fromNumber(int i2) {
        for (TrackEventType trackEventType : values()) {
            if (trackEventType.actionValue == i2) {
                return trackEventType;
            }
        }
        return null;
    }
}
