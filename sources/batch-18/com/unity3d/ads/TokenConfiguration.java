package com.unity3d.ads;

import java.util.Map;
import kotlin.collections.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: TokenConfiguration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class TokenConfiguration {
    private final AdFormat adFormat;
    private final Map<String, String> extras;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TokenConfiguration(AdFormat adFormat) {
        this(adFormat, null, 2, null);
        p.g(adFormat, "adFormat");
    }

    public TokenConfiguration(AdFormat adFormat, Map<String, String> map) {
        p.g(adFormat, "adFormat");
        p.g(map, "extras");
        this.adFormat = adFormat;
        this.extras = map;
    }

    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public /* synthetic */ TokenConfiguration(AdFormat adFormat, Map map, int i, i iVar) {
        this(adFormat, (i & 2) != 0 ? a.h() : map);
    }
}
