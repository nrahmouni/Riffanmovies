package io.bidmachine.rendering.model;

import java.util.Map;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class MeasurerParams {
    private final String a;
    private final Map b;

    public MeasurerParams(String str, Map<String, String> map) {
        p.g(str, "name");
        this.a = str;
        this.b = map;
    }

    public final String getName() {
        return this.a;
    }

    public final Map<String, String> getParameters() {
        return this.b;
    }

    public /* synthetic */ MeasurerParams(String str, Map map, int i, i iVar) {
        this(str, (i & 2) != 0 ? null : map);
    }
}
