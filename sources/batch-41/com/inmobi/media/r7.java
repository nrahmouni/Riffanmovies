package com.inmobi.media;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r7 implements Aa {
    public final /* synthetic */ t7 a;

    public final boolean d() {
        return true;
    }

    public final long getViewTouchTimestamp() {
        return -1L;
    }

    public r7(t7 t7Var) {
        this.a = t7Var;
    }

    public final void a(String str) {
        wh.p.g(str, "triggerApi");
        HashMap map = new HashMap();
        map.put("creativeId", this.a.getCreativeId());
        map.put("trigger", str);
        map.put("impressionId", this.a.getImpressionId());
        map.put("adType", "native");
        ic icVar = ic.a;
        ic.b("BlockAutoRedirection", map, mc.SDK);
    }
}
