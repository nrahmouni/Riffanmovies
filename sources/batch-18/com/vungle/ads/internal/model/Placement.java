package com.vungle.ads.internal.model;

import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import io.bidmachine.media3.common.TrackSelectionParameters;
import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@f
public final class Placement {
    public static final Companion Companion = new Companion(null);
    private final boolean headerBidding;
    private final String referenceId;
    private final String type;
    private Long wakeupTime;

    /* JADX INFO: compiled from: ConfigPayload.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<Placement> serializer() {
            return Placement$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Placement(int i, String str, boolean z, String str2, u1 u1Var) {
        if (1 != (i & 1)) {
            k1.a(i, 1, Placement$$serializer.INSTANCE.getDescriptor());
        }
        this.referenceId = str;
        if ((i & 2) == 0) {
            this.headerBidding = false;
        } else {
            this.headerBidding = z;
        }
        if ((i & 4) == 0) {
            this.type = null;
        } else {
            this.type = str2;
        }
        this.wakeupTime = null;
    }

    public static /* synthetic */ Placement copy$default(Placement placement, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = placement.referenceId;
        }
        if ((i & 2) != 0) {
            z = placement.headerBidding;
        }
        if ((i & 4) != 0) {
            str2 = placement.type;
        }
        return placement.copy(str, z, str2);
    }

    public static /* synthetic */ void getHeaderBidding$annotations() {
    }

    public static /* synthetic */ void getReferenceId$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void getWakeupTime$annotations() {
    }

    public final String component1() {
        return this.referenceId;
    }

    public final boolean component2() {
        return this.headerBidding;
    }

    public final String component3() {
        return this.type;
    }

    public final Placement copy(String str, boolean z, String str2) {
        p.g(str, "referenceId");
        return new Placement(str, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Placement)) {
            return false;
        }
        Placement placement = (Placement) obj;
        return p.b(this.referenceId, placement.referenceId) && this.headerBidding == placement.headerBidding && p.b(this.type, placement.type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.referenceId.hashCode() * 31;
        boolean z = this.headerBidding;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        String str = this.type;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Placement(referenceId=" + this.referenceId + ", headerBidding=" + this.headerBidding + ", type=" + this.type + ')';
    }

    public Placement(String str, boolean z, String str2) {
        p.g(str, "referenceId");
        this.referenceId = str;
        this.headerBidding = z;
        this.type = str2;
    }

    public static final void write$Self(Placement placement, d dVar, ti.f fVar) {
        p.g(placement, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        dVar.E(fVar, 0, placement.referenceId);
        if (dVar.h(fVar, 1) || placement.headerBidding) {
            dVar.F(fVar, 1, placement.headerBidding);
        }
        if (dVar.h(fVar, 2) || placement.type != null) {
            dVar.G(fVar, 2, z1.a, placement.type);
        }
    }

    public final boolean getHeaderBidding() {
        return this.headerBidding;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getType() {
        return this.type;
    }

    public final Long getWakeupTime() {
        return this.wakeupTime;
    }

    public final boolean isAppOpen() {
        return p.b(this.type, "appopen");
    }

    public final boolean isBanner() {
        return p.b(this.type, "banner");
    }

    public final boolean isInline() {
        return p.b(this.type, "in_line");
    }

    public final boolean isInterstitial() {
        return p.b(this.type, "interstitial");
    }

    public final boolean isMREC() {
        return p.b(this.type, "mrec");
    }

    public final boolean isNative() {
        return p.b(this.type, CreativeInfo.aF);
    }

    public final boolean isRewardedVideo() {
        return p.b(this.type, "rewarded");
    }

    public final void setWakeupTime(Long l) {
        this.wakeupTime = l;
    }

    public final void snooze(long j) {
        this.wakeupTime = Long.valueOf(System.currentTimeMillis() + (j * ((long) TrackSelectionParameters.FIELD_CUSTOM_ID_BASE)));
    }

    public /* synthetic */ Placement(String str, boolean z, String str2, int i, i iVar) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2);
    }
}
