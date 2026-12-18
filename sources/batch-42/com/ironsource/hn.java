package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.model.Placement;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hn extends e1 {
    public hn() {
        this(pf.a.a(), VersionInfo.MAVEN_GROUP, null, 4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn(UUID uuid, String str, Placement placement) {
        super(IronSource.AD_UNIT.NATIVE_AD, uuid, str, placement, null, null, 48, null);
        wh.p.g(uuid, com.ironsource.sdk.controller.f.b.c);
        wh.p.g(str, "adUnitId");
    }

    public /* synthetic */ hn(UUID uuid, String str, Placement placement, int i, wh.i iVar) {
        this(uuid, str, (i & 4) != 0 ? null : placement);
    }
}
