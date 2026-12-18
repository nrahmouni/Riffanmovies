package com.vungle.ads.internal.model;

import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: RtbToken.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@f
public final class RtbRequest {
    public static final Companion Companion = new Companion(null);
    private final String sdkUserAgent;

    /* JADX INFO: compiled from: RtbToken.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<RtbRequest> serializer() {
            return RtbRequest$$serializer.INSTANCE;
        }
    }

    public RtbRequest() {
        this((String) null, 1, (i) null);
    }

    public /* synthetic */ RtbRequest(int i, String str, u1 u1Var) {
        if ((i & 0) != 0) {
            k1.a(i, 0, RtbRequest$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.sdkUserAgent = null;
        } else {
            this.sdkUserAgent = str;
        }
    }

    public static /* synthetic */ RtbRequest copy$default(RtbRequest rtbRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rtbRequest.sdkUserAgent;
        }
        return rtbRequest.copy(str);
    }

    public static /* synthetic */ void getSdkUserAgent$annotations() {
    }

    public final String component1() {
        return this.sdkUserAgent;
    }

    public final RtbRequest copy(String str) {
        return new RtbRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RtbRequest) && p.b(this.sdkUserAgent, ((RtbRequest) obj).sdkUserAgent);
    }

    public int hashCode() {
        String str = this.sdkUserAgent;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "RtbRequest(sdkUserAgent=" + this.sdkUserAgent + ')';
    }

    public RtbRequest(String str) {
        this.sdkUserAgent = str;
    }

    public static final void write$Self(RtbRequest rtbRequest, d dVar, ti.f fVar) {
        p.g(rtbRequest, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        boolean z = true;
        if (!dVar.h(fVar, 0) && rtbRequest.sdkUserAgent == null) {
            z = false;
        }
        if (z) {
            dVar.G(fVar, 0, z1.a, rtbRequest.sdkUserAgent);
        }
    }

    public final String getSdkUserAgent() {
        return this.sdkUserAgent;
    }

    public /* synthetic */ RtbRequest(String str, int i, i iVar) {
        this((i & 1) != 0 ? null : str);
    }
}
