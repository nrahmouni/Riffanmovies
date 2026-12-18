package com.inmobi.media;

import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class W {
    private final String a;
    private long b;
    private Map<String, String> c;
    private String d;
    private String e;
    private final String f;
    private String g;
    private boolean h;
    private String i;
    private String j;

    private static /* synthetic */ void b() {
    }

    private static /* synthetic */ void c() {
    }

    public final W a(long j) {
        this.b = j;
        return this;
    }

    public W(String str) {
        wh.p.g(str, "mAdType");
        this.a = str;
        this.b = Long.MIN_VALUE;
        String string = UUID.randomUUID().toString();
        wh.p.f(string, "toString(...)");
        this.f = string;
        this.g = RootConfig.DEFAULT_URL;
        this.i = "activity";
    }

    public final W a(Y y) {
        wh.p.g(y, IronSourceConstants.EVENTS_PLACEMENT_NAME);
        this.b = y.g();
        this.i = y.j();
        this.c = y.f();
        this.g = y.a();
        return this;
    }

    public final W b(String str) {
        this.j = str;
        return this;
    }

    public final W c(String str) {
        this.d = str;
        return this;
    }

    public final W d(String str) {
        wh.p.g(str, "m10Context");
        this.i = str;
        return this;
    }

    public final W e(String str) {
        this.e = str;
        return this;
    }

    public final W a(String str) {
        wh.p.g(str, com.ironsource.a9.h.O);
        this.g = str;
        return this;
    }

    public final W a(Map<String, String> map) {
        this.c = map;
        return this;
    }

    public final W a(boolean z) {
        this.h = z;
        return this;
    }

    public final Y a() throws IllegalStateException {
        String str;
        long j = this.b;
        if (j != Long.MIN_VALUE) {
            Map<String, String> map = this.c;
            if (map == null || (str = map.get("tp")) == null) {
                str = RootConfig.DEFAULT_URL;
            }
            Y y = new Y(j, str, this.a, this.e, null);
            y.d = this.d;
            y.a(this.c);
            y.a(this.g);
            y.b(this.i);
            y.g = this.f;
            y.j = this.h;
            y.k = this.j;
            return y;
        }
        throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
    }
}
