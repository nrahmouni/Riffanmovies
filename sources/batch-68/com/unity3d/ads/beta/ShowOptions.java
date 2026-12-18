package com.unity3d.ads.beta;

import java.util.Map;
import kotlin.collections.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ShowOptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ShowOptions {
    private final Map<String, String> extras;

    public ShowOptions() {
        this(null, 1, null);
    }

    public ShowOptions(Map<String, String> map) {
        p.g(map, "extras");
        this.extras = map;
    }

    public /* synthetic */ ShowOptions(Map map, int i, i iVar) {
        this((i & 1) != 0 ? a.h() : map);
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }
}
