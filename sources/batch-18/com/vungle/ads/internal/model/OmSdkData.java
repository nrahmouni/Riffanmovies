package com.vungle.ads.internal.model;

import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: OmSdkData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@f
public final class OmSdkData {
    public static final Companion Companion = new Companion(null);
    private final String params;
    private final String vendorKey;
    private final String vendorURL;

    /* JADX INFO: compiled from: OmSdkData.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<OmSdkData> serializer() {
            return OmSdkData$$serializer.INSTANCE;
        }
    }

    public OmSdkData() {
        this((String) null, (String) null, (String) null, 7, (i) null);
    }

    public /* synthetic */ OmSdkData(int i, String str, String str2, String str3, u1 u1Var) {
        if ((i & 0) != 0) {
            k1.a(i, 0, OmSdkData$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.params = null;
        } else {
            this.params = str;
        }
        if ((i & 2) == 0) {
            this.vendorKey = null;
        } else {
            this.vendorKey = str2;
        }
        if ((i & 4) == 0) {
            this.vendorURL = null;
        } else {
            this.vendorURL = str3;
        }
    }

    public static /* synthetic */ OmSdkData copy$default(OmSdkData omSdkData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = omSdkData.params;
        }
        if ((i & 2) != 0) {
            str2 = omSdkData.vendorKey;
        }
        if ((i & 4) != 0) {
            str3 = omSdkData.vendorURL;
        }
        return omSdkData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.params;
    }

    public final String component2() {
        return this.vendorKey;
    }

    public final String component3() {
        return this.vendorURL;
    }

    public final OmSdkData copy(String str, String str2, String str3) {
        return new OmSdkData(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OmSdkData)) {
            return false;
        }
        OmSdkData omSdkData = (OmSdkData) obj;
        return p.b(this.params, omSdkData.params) && p.b(this.vendorKey, omSdkData.vendorKey) && p.b(this.vendorURL, omSdkData.vendorURL);
    }

    public int hashCode() {
        String str = this.params;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vendorKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vendorURL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "OmSdkData(params=" + this.params + ", vendorKey=" + this.vendorKey + ", vendorURL=" + this.vendorURL + ')';
    }

    public OmSdkData(String str, String str2, String str3) {
        this.params = str;
        this.vendorKey = str2;
        this.vendorURL = str3;
    }

    public static final void write$Self(OmSdkData omSdkData, d dVar, ti.f fVar) {
        p.g(omSdkData, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || omSdkData.params != null) {
            dVar.G(fVar, 0, z1.a, omSdkData.params);
        }
        if (dVar.h(fVar, 1) || omSdkData.vendorKey != null) {
            dVar.G(fVar, 1, z1.a, omSdkData.vendorKey);
        }
        if (dVar.h(fVar, 2) || omSdkData.vendorURL != null) {
            dVar.G(fVar, 2, z1.a, omSdkData.vendorURL);
        }
    }

    public final String getParams() {
        return this.params;
    }

    public final String getVendorKey() {
        return this.vendorKey;
    }

    public final String getVendorURL() {
        return this.vendorURL;
    }

    public /* synthetic */ OmSdkData(String str, String str2, String str3, int i, i iVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
