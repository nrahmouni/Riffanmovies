package com.vungle.ads.internal.network;

import java.util.Map;
import ri.f;
import ui.d;
import vi.k1;
import vi.t0;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: TpatSender.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@f
public final class FailedTpat {
    public static final Companion Companion = new Companion(null);
    private final String body;
    private final Map<String, String> headers;
    private final HttpMethod method;
    private int retryAttempt;
    private int retryCount;
    private String tpatKey;

    /* JADX INFO: compiled from: TpatSender.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ri.b<FailedTpat> serializer() {
            return FailedTpat$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FailedTpat(int i, HttpMethod httpMethod, Map map, String str, int i2, int i3, String str2, u1 u1Var) {
        if (16 != (i & 16)) {
            k1.a(i, 16, FailedTpat$$serializer.INSTANCE.getDescriptor());
        }
        this.method = (i & 1) == 0 ? HttpMethod.GET : httpMethod;
        if ((i & 2) == 0) {
            this.headers = null;
        } else {
            this.headers = map;
        }
        if ((i & 4) == 0) {
            this.body = null;
        } else {
            this.body = str;
        }
        if ((i & 8) == 0) {
            this.retryAttempt = 0;
        } else {
            this.retryAttempt = i2;
        }
        this.retryCount = i3;
        if ((i & 32) == 0) {
            this.tpatKey = null;
        } else {
            this.tpatKey = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FailedTpat copy$default(FailedTpat failedTpat, HttpMethod httpMethod, Map map, String str, int i, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            httpMethod = failedTpat.method;
        }
        if ((i3 & 2) != 0) {
            map = failedTpat.headers;
        }
        Map map2 = map;
        if ((i3 & 4) != 0) {
            str = failedTpat.body;
        }
        String str3 = str;
        if ((i3 & 8) != 0) {
            i = failedTpat.retryAttempt;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = failedTpat.retryCount;
        }
        int i5 = i2;
        if ((i3 & 32) != 0) {
            str2 = failedTpat.tpatKey;
        }
        return failedTpat.copy(httpMethod, map2, str3, i4, i5, str2);
    }

    public final HttpMethod component1() {
        return this.method;
    }

    public final Map<String, String> component2() {
        return this.headers;
    }

    public final String component3() {
        return this.body;
    }

    public final int component4() {
        return this.retryAttempt;
    }

    public final int component5() {
        return this.retryCount;
    }

    public final String component6() {
        return this.tpatKey;
    }

    public final FailedTpat copy(HttpMethod httpMethod, Map<String, String> map, String str, int i, int i2, String str2) {
        p.g(httpMethod, "method");
        return new FailedTpat(httpMethod, map, str, i, i2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FailedTpat)) {
            return false;
        }
        FailedTpat failedTpat = (FailedTpat) obj;
        return this.method == failedTpat.method && p.b(this.headers, failedTpat.headers) && p.b(this.body, failedTpat.body) && this.retryAttempt == failedTpat.retryAttempt && this.retryCount == failedTpat.retryCount && p.b(this.tpatKey, failedTpat.tpatKey);
    }

    public int hashCode() {
        int iHashCode = this.method.hashCode() * 31;
        Map<String, String> map = this.headers;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.body;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.retryAttempt)) * 31) + Integer.hashCode(this.retryCount)) * 31;
        String str2 = this.tpatKey;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FailedTpat(method=" + this.method + ", headers=" + this.headers + ", body=" + this.body + ", retryAttempt=" + this.retryAttempt + ", retryCount=" + this.retryCount + ", tpatKey=" + this.tpatKey + ')';
    }

    public static final void write$Self(FailedTpat failedTpat, d dVar, ti.f fVar) {
        p.g(failedTpat, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || failedTpat.method != HttpMethod.GET) {
            dVar.y(fVar, 0, HttpMethod$.serializer.INSTANCE, failedTpat.method);
        }
        if (dVar.h(fVar, 1) || failedTpat.headers != null) {
            z1 z1Var = z1.a;
            dVar.G(fVar, 1, new t0(z1Var, z1Var), failedTpat.headers);
        }
        if (dVar.h(fVar, 2) || failedTpat.body != null) {
            dVar.G(fVar, 2, z1.a, failedTpat.body);
        }
        if (dVar.h(fVar, 3) || failedTpat.retryAttempt != 0) {
            dVar.v(fVar, 3, failedTpat.retryAttempt);
        }
        dVar.v(fVar, 4, failedTpat.retryCount);
        if (dVar.h(fVar, 5) || failedTpat.tpatKey != null) {
            dVar.G(fVar, 5, z1.a, failedTpat.tpatKey);
        }
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final HttpMethod getMethod() {
        return this.method;
    }

    public final int getRetryAttempt() {
        return this.retryAttempt;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    public final String getTpatKey() {
        return this.tpatKey;
    }

    public final void setRetryAttempt(int i) {
        this.retryAttempt = i;
    }

    public final void setRetryCount(int i) {
        this.retryCount = i;
    }

    public final void setTpatKey(String str) {
        this.tpatKey = str;
    }

    public FailedTpat(HttpMethod httpMethod, Map<String, String> map, String str, int i, int i2, String str2) {
        p.g(httpMethod, "method");
        this.method = httpMethod;
        this.headers = map;
        this.body = str;
        this.retryAttempt = i;
        this.retryCount = i2;
        this.tpatKey = str2;
    }

    public /* synthetic */ FailedTpat(HttpMethod httpMethod, Map map, String str, int i, int i2, String str2, int i3, i iVar) {
        this((i3 & 1) != 0 ? HttpMethod.GET : httpMethod, (i3 & 2) != 0 ? null : map, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? 0 : i, i2, (i3 & 32) != 0 ? null : str2);
    }
}
