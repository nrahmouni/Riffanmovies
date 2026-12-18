package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.I;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t extends AbstractC0008f {
    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0008f
    public final boolean b() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0008f
    public final void a() {
        Map map = this.b;
        this.c.setOrientationProperties((map != null && map.containsKey("allowOrientationChange") && "false".equals(this.b.get("allowOrientationChange"))) ? false : true, (String) this.b.get("forceOrientation"));
    }

    public t(LinkedHashMap linkedHashMap, I i, g0 g0Var) {
        super(linkedHashMap, i, g0Var);
    }
}
