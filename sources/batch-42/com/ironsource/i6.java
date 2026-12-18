package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i6 extends e1 {
    private final LevelPlayAdSize g;
    private final Boolean h;
    private final Long i;

    public i6() {
        this(pf.a.a(), VersionInfo.MAVEN_GROUP, null, null, null, null, null, null, 252, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(UUID uuid, String str, Placement placement, LevelPlayAdSize levelPlayAdSize, Boolean bool, Long l, ju juVar, Double d) {
        super(IronSource.AD_UNIT.BANNER, uuid, str, placement, juVar, d);
        wh.p.g(uuid, com.ironsource.sdk.controller.f.b.c);
        wh.p.g(str, "adUnitId");
        wh.p.g(levelPlayAdSize, "adSize");
        this.g = levelPlayAdSize;
        this.h = bool;
        this.i = l;
    }

    public /* synthetic */ i6(UUID uuid, String str, Placement placement, LevelPlayAdSize levelPlayAdSize, Boolean bool, Long l, ju juVar, Double d, int i, wh.i iVar) {
        this(uuid, str, (i & 4) != 0 ? null : placement, (i & 8) != 0 ? LevelPlayAdSize.BANNER : levelPlayAdSize, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : juVar, (i & 128) != 0 ? null : d);
    }

    public final LevelPlayAdSize h() {
        return this.g;
    }

    public final Boolean i() {
        return this.h;
    }

    public final Long j() {
        return this.i;
    }
}
