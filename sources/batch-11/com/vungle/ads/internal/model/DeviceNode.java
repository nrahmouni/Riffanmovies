package com.vungle.ads.internal.model;

import io.bidmachine.media3.common.C;
import io.bidmachine.media3.datasource.cache.CacheWriter;
import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.p0;
import vi.u1;
import vi.z0;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: DeviceNode.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@f
public final class DeviceNode {
    public static final Companion Companion = new Companion(null);
    private final String carrier;
    private VungleExt ext;
    private int h;
    private String ifa;
    private Integer lmt;
    private final String make;
    private final String model;
    private final String os;
    private final String osv;
    private String ua;
    private int w;

    /* JADX INFO: compiled from: DeviceNode.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<DeviceNode> serializer() {
            return DeviceNode$$serializer.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: DeviceNode.kt */
    @f
    public static final class VungleExt {
        public static final Companion Companion = new Companion(null);
        private String amazonAdvertisingId;
        private String appSetId;
        private Integer appSetIdScope;
        private float batteryLevel;
        private int batterySaverEnabled;
        private String batteryState;
        private String connectionType;
        private String connectionTypeDetail;
        private String gaid;
        private boolean isGooglePlayServicesAvailable;
        private boolean isSideloadEnabled;
        private boolean isTv;
        private String language;
        private String locale;
        private Long obt;
        private Long oit;
        private Long ort;
        private int sdCardAvailable;
        private int soundEnabled;
        private String timeZone;
        private float volumeLevel;

        /* JADX INFO: compiled from: DeviceNode.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<VungleExt> serializer() {
                return DeviceNode$VungleExt$$serializer.INSTANCE;
            }
        }

        public VungleExt() {
            this(false, (String) null, (Integer) null, 0.0f, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, false, 0, false, (String) null, (String) null, (Long) null, (Long) null, (Long) null, 2097151, (i) null);
        }

        public /* synthetic */ VungleExt(int i, boolean z, String str, Integer num, float f2, String str2, int i2, String str3, String str4, String str5, String str6, String str7, float f3, int i3, boolean z2, int i5, boolean z3, String str8, String str9, Long l, Long l2, Long l3, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, DeviceNode$VungleExt$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.isGooglePlayServicesAvailable = false;
            } else {
                this.isGooglePlayServicesAvailable = z;
            }
            if ((i & 2) == 0) {
                this.appSetId = null;
            } else {
                this.appSetId = str;
            }
            if ((i & 4) == 0) {
                this.appSetIdScope = null;
            } else {
                this.appSetIdScope = num;
            }
            if ((i & 8) == 0) {
                this.batteryLevel = 0.0f;
            } else {
                this.batteryLevel = f2;
            }
            if ((i & 16) == 0) {
                this.batteryState = null;
            } else {
                this.batteryState = str2;
            }
            if ((i & 32) == 0) {
                this.batterySaverEnabled = 0;
            } else {
                this.batterySaverEnabled = i2;
            }
            if ((i & 64) == 0) {
                this.connectionType = null;
            } else {
                this.connectionType = str3;
            }
            if ((i & 128) == 0) {
                this.connectionTypeDetail = null;
            } else {
                this.connectionTypeDetail = str4;
            }
            if ((i & 256) == 0) {
                this.locale = null;
            } else {
                this.locale = str5;
            }
            if ((i & 512) == 0) {
                this.language = null;
            } else {
                this.language = str6;
            }
            if ((i & 1024) == 0) {
                this.timeZone = null;
            } else {
                this.timeZone = str7;
            }
            if ((i & 2048) == 0) {
                this.volumeLevel = 0.0f;
            } else {
                this.volumeLevel = f3;
            }
            if ((i & 4096) == 0) {
                this.soundEnabled = 1;
            } else {
                this.soundEnabled = i3;
            }
            if ((i & 8192) == 0) {
                this.isTv = false;
            } else {
                this.isTv = z2;
            }
            if ((i & 16384) == 0) {
                this.sdCardAvailable = 1;
            } else {
                this.sdCardAvailable = i5;
            }
            if ((32768 & i) == 0) {
                this.isSideloadEnabled = false;
            } else {
                this.isSideloadEnabled = z3;
            }
            if ((65536 & i) == 0) {
                this.gaid = null;
            } else {
                this.gaid = str8;
            }
            if ((131072 & i) == 0) {
                this.amazonAdvertisingId = null;
            } else {
                this.amazonAdvertisingId = str9;
            }
            if ((262144 & i) == 0) {
                this.oit = null;
            } else {
                this.oit = l;
            }
            if ((524288 & i) == 0) {
                this.ort = null;
            } else {
                this.ort = l2;
            }
            if ((i & 1048576) == 0) {
                this.obt = null;
            } else {
                this.obt = l3;
            }
        }

        public static /* synthetic */ void getAmazonAdvertisingId$annotations() {
        }

        public static /* synthetic */ void getAppSetId$annotations() {
        }

        public static /* synthetic */ void getAppSetIdScope$annotations() {
        }

        public static /* synthetic */ void getBatteryLevel$annotations() {
        }

        public static /* synthetic */ void getBatterySaverEnabled$annotations() {
        }

        public static /* synthetic */ void getBatteryState$annotations() {
        }

        public static /* synthetic */ void getConnectionType$annotations() {
        }

        public static /* synthetic */ void getConnectionTypeDetail$annotations() {
        }

        public static /* synthetic */ void getGaid$annotations() {
        }

        public static /* synthetic */ void getLanguage$annotations() {
        }

        public static /* synthetic */ void getLocale$annotations() {
        }

        public static /* synthetic */ void getObt$annotations() {
        }

        public static /* synthetic */ void getOit$annotations() {
        }

        public static /* synthetic */ void getOrt$annotations() {
        }

        public static /* synthetic */ void getSdCardAvailable$annotations() {
        }

        public static /* synthetic */ void getSoundEnabled$annotations() {
        }

        public static /* synthetic */ void getTimeZone$annotations() {
        }

        public static /* synthetic */ void getVolumeLevel$annotations() {
        }

        public static /* synthetic */ void isGooglePlayServicesAvailable$annotations() {
        }

        public static /* synthetic */ void isSideloadEnabled$annotations() {
        }

        public static /* synthetic */ void isTv$annotations() {
        }

        public final boolean component1() {
            return this.isGooglePlayServicesAvailable;
        }

        public final String component10() {
            return this.language;
        }

        public final String component11() {
            return this.timeZone;
        }

        public final float component12() {
            return this.volumeLevel;
        }

        public final int component13() {
            return this.soundEnabled;
        }

        public final boolean component14() {
            return this.isTv;
        }

        public final int component15() {
            return this.sdCardAvailable;
        }

        public final boolean component16() {
            return this.isSideloadEnabled;
        }

        public final String component17() {
            return this.gaid;
        }

        public final String component18() {
            return this.amazonAdvertisingId;
        }

        public final Long component19() {
            return this.oit;
        }

        public final String component2() {
            return this.appSetId;
        }

        public final Long component20() {
            return this.ort;
        }

        public final Long component21() {
            return this.obt;
        }

        public final Integer component3() {
            return this.appSetIdScope;
        }

        public final float component4() {
            return this.batteryLevel;
        }

        public final String component5() {
            return this.batteryState;
        }

        public final int component6() {
            return this.batterySaverEnabled;
        }

        public final String component7() {
            return this.connectionType;
        }

        public final String component8() {
            return this.connectionTypeDetail;
        }

        public final String component9() {
            return this.locale;
        }

        public final VungleExt copy(boolean z, String str, Integer num, float f2, String str2, int i, String str3, String str4, String str5, String str6, String str7, float f3, int i2, boolean z2, int i3, boolean z3, String str8, String str9, Long l, Long l2, Long l3) {
            return new VungleExt(z, str, num, f2, str2, i, str3, str4, str5, str6, str7, f3, i2, z2, i3, z3, str8, str9, l, l2, l3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VungleExt)) {
                return false;
            }
            VungleExt vungleExt = (VungleExt) obj;
            return this.isGooglePlayServicesAvailable == vungleExt.isGooglePlayServicesAvailable && p.b(this.appSetId, vungleExt.appSetId) && p.b(this.appSetIdScope, vungleExt.appSetIdScope) && p.b(Float.valueOf(this.batteryLevel), Float.valueOf(vungleExt.batteryLevel)) && p.b(this.batteryState, vungleExt.batteryState) && this.batterySaverEnabled == vungleExt.batterySaverEnabled && p.b(this.connectionType, vungleExt.connectionType) && p.b(this.connectionTypeDetail, vungleExt.connectionTypeDetail) && p.b(this.locale, vungleExt.locale) && p.b(this.language, vungleExt.language) && p.b(this.timeZone, vungleExt.timeZone) && p.b(Float.valueOf(this.volumeLevel), Float.valueOf(vungleExt.volumeLevel)) && this.soundEnabled == vungleExt.soundEnabled && this.isTv == vungleExt.isTv && this.sdCardAvailable == vungleExt.sdCardAvailable && this.isSideloadEnabled == vungleExt.isSideloadEnabled && p.b(this.gaid, vungleExt.gaid) && p.b(this.amazonAdvertisingId, vungleExt.amazonAdvertisingId) && p.b(this.oit, vungleExt.oit) && p.b(this.ort, vungleExt.ort) && p.b(this.obt, vungleExt.obt);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v27, types: [int] */
        /* JADX WARN: Type inference failed for: r0v42 */
        /* JADX WARN: Type inference failed for: r0v43 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r2v33, types: [int] */
        /* JADX WARN: Type inference failed for: r2v37 */
        /* JADX WARN: Type inference failed for: r2v46 */
        public int hashCode() {
            boolean z = this.isGooglePlayServicesAvailable;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            String str = this.appSetId;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.appSetIdScope;
            int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Float.hashCode(this.batteryLevel)) * 31;
            String str2 = this.batteryState;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.batterySaverEnabled)) * 31;
            String str3 = this.connectionType;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.connectionTypeDetail;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.locale;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.language;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.timeZone;
            int iHashCode8 = (((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + Float.hashCode(this.volumeLevel)) * 31) + Integer.hashCode(this.soundEnabled)) * 31;
            boolean z2 = this.isTv;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int iHashCode9 = (((iHashCode8 + r2) * 31) + Integer.hashCode(this.sdCardAvailable)) * 31;
            boolean z3 = this.isSideloadEnabled;
            int i2 = (iHashCode9 + (z3 ? 1 : z3)) * 31;
            String str8 = this.gaid;
            int iHashCode10 = (i2 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.amazonAdvertisingId;
            int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
            Long l = this.oit;
            int iHashCode12 = (iHashCode11 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.ort;
            int iHashCode13 = (iHashCode12 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.obt;
            return iHashCode13 + (l3 != null ? l3.hashCode() : 0);
        }

        public String toString() {
            return "VungleExt(isGooglePlayServicesAvailable=" + this.isGooglePlayServicesAvailable + ", appSetId=" + this.appSetId + ", appSetIdScope=" + this.appSetIdScope + ", batteryLevel=" + this.batteryLevel + ", batteryState=" + this.batteryState + ", batterySaverEnabled=" + this.batterySaverEnabled + ", connectionType=" + this.connectionType + ", connectionTypeDetail=" + this.connectionTypeDetail + ", locale=" + this.locale + ", language=" + this.language + ", timeZone=" + this.timeZone + ", volumeLevel=" + this.volumeLevel + ", soundEnabled=" + this.soundEnabled + ", isTv=" + this.isTv + ", sdCardAvailable=" + this.sdCardAvailable + ", isSideloadEnabled=" + this.isSideloadEnabled + ", gaid=" + this.gaid + ", amazonAdvertisingId=" + this.amazonAdvertisingId + ", oit=" + this.oit + ", ort=" + this.ort + ", obt=" + this.obt + ')';
        }

        public VungleExt(boolean z, String str, Integer num, float f2, String str2, int i, String str3, String str4, String str5, String str6, String str7, float f3, int i2, boolean z2, int i3, boolean z3, String str8, String str9, Long l, Long l2, Long l3) {
            this.isGooglePlayServicesAvailable = z;
            this.appSetId = str;
            this.appSetIdScope = num;
            this.batteryLevel = f2;
            this.batteryState = str2;
            this.batterySaverEnabled = i;
            this.connectionType = str3;
            this.connectionTypeDetail = str4;
            this.locale = str5;
            this.language = str6;
            this.timeZone = str7;
            this.volumeLevel = f3;
            this.soundEnabled = i2;
            this.isTv = z2;
            this.sdCardAvailable = i3;
            this.isSideloadEnabled = z3;
            this.gaid = str8;
            this.amazonAdvertisingId = str9;
            this.oit = l;
            this.ort = l2;
            this.obt = l3;
        }

        public static final void write$Self(VungleExt vungleExt, d dVar, ti.f fVar) {
            p.g(vungleExt, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            if (dVar.h(fVar, 0) || vungleExt.isGooglePlayServicesAvailable) {
                dVar.F(fVar, 0, vungleExt.isGooglePlayServicesAvailable);
            }
            if (dVar.h(fVar, 1) || vungleExt.appSetId != null) {
                dVar.G(fVar, 1, z1.a, vungleExt.appSetId);
            }
            if (dVar.h(fVar, 2) || vungleExt.appSetIdScope != null) {
                dVar.G(fVar, 2, p0.a, vungleExt.appSetIdScope);
            }
            if (dVar.h(fVar, 3) || !p.b(Float.valueOf(vungleExt.batteryLevel), Float.valueOf(0.0f))) {
                dVar.i(fVar, 3, vungleExt.batteryLevel);
            }
            if (dVar.h(fVar, 4) || vungleExt.batteryState != null) {
                dVar.G(fVar, 4, z1.a, vungleExt.batteryState);
            }
            if (dVar.h(fVar, 5) || vungleExt.batterySaverEnabled != 0) {
                dVar.v(fVar, 5, vungleExt.batterySaverEnabled);
            }
            if (dVar.h(fVar, 6) || vungleExt.connectionType != null) {
                dVar.G(fVar, 6, z1.a, vungleExt.connectionType);
            }
            if (dVar.h(fVar, 7) || vungleExt.connectionTypeDetail != null) {
                dVar.G(fVar, 7, z1.a, vungleExt.connectionTypeDetail);
            }
            if (dVar.h(fVar, 8) || vungleExt.locale != null) {
                dVar.G(fVar, 8, z1.a, vungleExt.locale);
            }
            if (dVar.h(fVar, 9) || vungleExt.language != null) {
                dVar.G(fVar, 9, z1.a, vungleExt.language);
            }
            if (dVar.h(fVar, 10) || vungleExt.timeZone != null) {
                dVar.G(fVar, 10, z1.a, vungleExt.timeZone);
            }
            if (dVar.h(fVar, 11) || !p.b(Float.valueOf(vungleExt.volumeLevel), Float.valueOf(0.0f))) {
                dVar.i(fVar, 11, vungleExt.volumeLevel);
            }
            if (dVar.h(fVar, 12) || vungleExt.soundEnabled != 1) {
                dVar.v(fVar, 12, vungleExt.soundEnabled);
            }
            if (dVar.h(fVar, 13) || vungleExt.isTv) {
                dVar.F(fVar, 13, vungleExt.isTv);
            }
            if (dVar.h(fVar, 14) || vungleExt.sdCardAvailable != 1) {
                dVar.v(fVar, 14, vungleExt.sdCardAvailable);
            }
            if (dVar.h(fVar, 15) || vungleExt.isSideloadEnabled) {
                dVar.F(fVar, 15, vungleExt.isSideloadEnabled);
            }
            if (dVar.h(fVar, 16) || vungleExt.gaid != null) {
                dVar.G(fVar, 16, z1.a, vungleExt.gaid);
            }
            if (dVar.h(fVar, 17) || vungleExt.amazonAdvertisingId != null) {
                dVar.G(fVar, 17, z1.a, vungleExt.amazonAdvertisingId);
            }
            if (dVar.h(fVar, 18) || vungleExt.oit != null) {
                dVar.G(fVar, 18, z0.a, vungleExt.oit);
            }
            if (dVar.h(fVar, 19) || vungleExt.ort != null) {
                dVar.G(fVar, 19, z0.a, vungleExt.ort);
            }
            if (dVar.h(fVar, 20) || vungleExt.obt != null) {
                dVar.G(fVar, 20, z0.a, vungleExt.obt);
            }
        }

        public final String getAmazonAdvertisingId() {
            return this.amazonAdvertisingId;
        }

        public final String getAppSetId() {
            return this.appSetId;
        }

        public final Integer getAppSetIdScope() {
            return this.appSetIdScope;
        }

        public final float getBatteryLevel() {
            return this.batteryLevel;
        }

        public final int getBatterySaverEnabled() {
            return this.batterySaverEnabled;
        }

        public final String getBatteryState() {
            return this.batteryState;
        }

        public final String getConnectionType() {
            return this.connectionType;
        }

        public final String getConnectionTypeDetail() {
            return this.connectionTypeDetail;
        }

        public final String getGaid() {
            return this.gaid;
        }

        public final String getLanguage() {
            return this.language;
        }

        public final String getLocale() {
            return this.locale;
        }

        public final Long getObt() {
            return this.obt;
        }

        public final Long getOit() {
            return this.oit;
        }

        public final Long getOrt() {
            return this.ort;
        }

        public final int getSdCardAvailable() {
            return this.sdCardAvailable;
        }

        public final int getSoundEnabled() {
            return this.soundEnabled;
        }

        public final String getTimeZone() {
            return this.timeZone;
        }

        public final float getVolumeLevel() {
            return this.volumeLevel;
        }

        public final boolean isGooglePlayServicesAvailable() {
            return this.isGooglePlayServicesAvailable;
        }

        public final boolean isSideloadEnabled() {
            return this.isSideloadEnabled;
        }

        public final boolean isTv() {
            return this.isTv;
        }

        public final void setAmazonAdvertisingId(String str) {
            this.amazonAdvertisingId = str;
        }

        public final void setAppSetId(String str) {
            this.appSetId = str;
        }

        public final void setAppSetIdScope(Integer num) {
            this.appSetIdScope = num;
        }

        public final void setBatteryLevel(float f2) {
            this.batteryLevel = f2;
        }

        public final void setBatterySaverEnabled(int i) {
            this.batterySaverEnabled = i;
        }

        public final void setBatteryState(String str) {
            this.batteryState = str;
        }

        public final void setConnectionType(String str) {
            this.connectionType = str;
        }

        public final void setConnectionTypeDetail(String str) {
            this.connectionTypeDetail = str;
        }

        public final void setGaid(String str) {
            this.gaid = str;
        }

        public final void setGooglePlayServicesAvailable(boolean z) {
            this.isGooglePlayServicesAvailable = z;
        }

        public final void setLanguage(String str) {
            this.language = str;
        }

        public final void setLocale(String str) {
            this.locale = str;
        }

        public final void setObt(Long l) {
            this.obt = l;
        }

        public final void setOit(Long l) {
            this.oit = l;
        }

        public final void setOrt(Long l) {
            this.ort = l;
        }

        public final void setSdCardAvailable(int i) {
            this.sdCardAvailable = i;
        }

        public final void setSideloadEnabled(boolean z) {
            this.isSideloadEnabled = z;
        }

        public final void setSoundEnabled(int i) {
            this.soundEnabled = i;
        }

        public final void setTimeZone(String str) {
            this.timeZone = str;
        }

        public final void setTv(boolean z) {
            this.isTv = z;
        }

        public final void setVolumeLevel(float f2) {
            this.volumeLevel = f2;
        }

        public /* synthetic */ VungleExt(boolean z, String str, Integer num, float f2, String str2, int i, String str3, String str4, String str5, String str6, String str7, float f3, int i2, boolean z2, int i3, boolean z3, String str8, String str9, Long l, Long l2, Long l3, int i5, i iVar) {
            this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : num, (i5 & 8) != 0 ? 0.0f : f2, (i5 & 16) != 0 ? null : str2, (i5 & 32) != 0 ? 0 : i, (i5 & 64) != 0 ? null : str3, (i5 & 128) != 0 ? null : str4, (i5 & 256) != 0 ? null : str5, (i5 & 512) != 0 ? null : str6, (i5 & 1024) != 0 ? null : str7, (i5 & 2048) == 0 ? f3 : 0.0f, (i5 & 4096) != 0 ? 1 : i2, (i5 & 8192) != 0 ? false : z2, (i5 & 16384) == 0 ? i3 : 1, (32768 & i5) != 0 ? false : z3, (i5 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str8, (i5 & CacheWriter.DEFAULT_BUFFER_SIZE_BYTES) != 0 ? null : str9, (i5 & 262144) != 0 ? null : l, (i5 & 524288) != 0 ? null : l2, (i5 & 1048576) != 0 ? null : l3);
        }
    }

    public /* synthetic */ DeviceNode(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, Integer num, VungleExt vungleExt, u1 u1Var) {
        if (119 != (i & 119)) {
            k1.a(i, 119, DeviceNode$$serializer.INSTANCE.getDescriptor());
        }
        this.make = str;
        this.model = str2;
        this.osv = str3;
        if ((i & 8) == 0) {
            this.carrier = null;
        } else {
            this.carrier = str4;
        }
        this.os = str5;
        this.w = i2;
        this.h = i3;
        if ((i & 128) == 0) {
            this.ua = null;
        } else {
            this.ua = str6;
        }
        if ((i & 256) == 0) {
            this.ifa = null;
        } else {
            this.ifa = str7;
        }
        if ((i & 512) == 0) {
            this.lmt = null;
        } else {
            this.lmt = num;
        }
        if ((i & 1024) == 0) {
            this.ext = null;
        } else {
            this.ext = vungleExt;
        }
    }

    public final String component1() {
        return this.make;
    }

    public final Integer component10() {
        return this.lmt;
    }

    public final VungleExt component11() {
        return this.ext;
    }

    public final String component2() {
        return this.model;
    }

    public final String component3() {
        return this.osv;
    }

    public final String component4() {
        return this.carrier;
    }

    public final String component5() {
        return this.os;
    }

    public final int component6() {
        return this.w;
    }

    public final int component7() {
        return this.h;
    }

    public final String component8() {
        return this.ua;
    }

    public final String component9() {
        return this.ifa;
    }

    public final DeviceNode copy(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, Integer num, VungleExt vungleExt) {
        p.g(str, "make");
        p.g(str2, "model");
        p.g(str3, "osv");
        p.g(str5, "os");
        return new DeviceNode(str, str2, str3, str4, str5, i, i2, str6, str7, num, vungleExt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceNode)) {
            return false;
        }
        DeviceNode deviceNode = (DeviceNode) obj;
        return p.b(this.make, deviceNode.make) && p.b(this.model, deviceNode.model) && p.b(this.osv, deviceNode.osv) && p.b(this.carrier, deviceNode.carrier) && p.b(this.os, deviceNode.os) && this.w == deviceNode.w && this.h == deviceNode.h && p.b(this.ua, deviceNode.ua) && p.b(this.ifa, deviceNode.ifa) && p.b(this.lmt, deviceNode.lmt) && p.b(this.ext, deviceNode.ext);
    }

    public int hashCode() {
        int iHashCode = ((((this.make.hashCode() * 31) + this.model.hashCode()) * 31) + this.osv.hashCode()) * 31;
        String str = this.carrier;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.os.hashCode()) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
        String str2 = this.ua;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ifa;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.lmt;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        VungleExt vungleExt = this.ext;
        return iHashCode5 + (vungleExt != null ? vungleExt.hashCode() : 0);
    }

    public String toString() {
        return "DeviceNode(make=" + this.make + ", model=" + this.model + ", osv=" + this.osv + ", carrier=" + this.carrier + ", os=" + this.os + ", w=" + this.w + ", h=" + this.h + ", ua=" + this.ua + ", ifa=" + this.ifa + ", lmt=" + this.lmt + ", ext=" + this.ext + ')';
    }

    public DeviceNode(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, Integer num, VungleExt vungleExt) {
        p.g(str, "make");
        p.g(str2, "model");
        p.g(str3, "osv");
        p.g(str5, "os");
        this.make = str;
        this.model = str2;
        this.osv = str3;
        this.carrier = str4;
        this.os = str5;
        this.w = i;
        this.h = i2;
        this.ua = str6;
        this.ifa = str7;
        this.lmt = num;
        this.ext = vungleExt;
    }

    public static final void write$Self(DeviceNode deviceNode, d dVar, ti.f fVar) {
        p.g(deviceNode, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        dVar.E(fVar, 0, deviceNode.make);
        dVar.E(fVar, 1, deviceNode.model);
        dVar.E(fVar, 2, deviceNode.osv);
        if (dVar.h(fVar, 3) || deviceNode.carrier != null) {
            dVar.G(fVar, 3, z1.a, deviceNode.carrier);
        }
        dVar.E(fVar, 4, deviceNode.os);
        dVar.v(fVar, 5, deviceNode.w);
        dVar.v(fVar, 6, deviceNode.h);
        if (dVar.h(fVar, 7) || deviceNode.ua != null) {
            dVar.G(fVar, 7, z1.a, deviceNode.ua);
        }
        if (dVar.h(fVar, 8) || deviceNode.ifa != null) {
            dVar.G(fVar, 8, z1.a, deviceNode.ifa);
        }
        if (dVar.h(fVar, 9) || deviceNode.lmt != null) {
            dVar.G(fVar, 9, p0.a, deviceNode.lmt);
        }
        if (dVar.h(fVar, 10) || deviceNode.ext != null) {
            dVar.G(fVar, 10, DeviceNode$VungleExt$$serializer.INSTANCE, deviceNode.ext);
        }
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final VungleExt getExt() {
        return this.ext;
    }

    public final int getH() {
        return this.h;
    }

    public final String getIfa() {
        return this.ifa;
    }

    public final Integer getLmt() {
        return this.lmt;
    }

    public final String getMake() {
        return this.make;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getOsv() {
        return this.osv;
    }

    public final String getUa() {
        return this.ua;
    }

    public final int getW() {
        return this.w;
    }

    public final void setExt(VungleExt vungleExt) {
        this.ext = vungleExt;
    }

    public final void setH(int i) {
        this.h = i;
    }

    public final void setIfa(String str) {
        this.ifa = str;
    }

    public final void setLmt(Integer num) {
        this.lmt = num;
    }

    public final void setUa(String str) {
        this.ua = str;
    }

    public final void setW(int i) {
        this.w = i;
    }

    public /* synthetic */ DeviceNode(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, Integer num, VungleExt vungleExt, int i3, i iVar) {
        this(str, str2, str3, (i3 & 8) != 0 ? null : str4, str5, i, i2, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? null : num, (i3 & 1024) != 0 ? null : vungleExt);
    }
}
