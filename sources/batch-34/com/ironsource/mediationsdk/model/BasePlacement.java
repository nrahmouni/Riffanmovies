package com.ironsource.mediationsdk.model;

import com.ironsource.pp;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class BasePlacement {
    private final int a;
    private final String b;
    private final boolean c;
    private final pp d;

    public BasePlacement(int i, String str, boolean z, pp ppVar) {
        p.g(str, "placementName");
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = ppVar;
    }

    public /* synthetic */ BasePlacement(int i, String str, boolean z, pp ppVar, int i2, i iVar) {
        this((i2 & 1) != 0 ? 0 : i, str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : ppVar);
    }

    public final pp getPlacementAvailabilitySettings() {
        return this.d;
    }

    public final int getPlacementId() {
        return this.a;
    }

    public final String getPlacementName() {
        return this.b;
    }

    public final boolean isDefault() {
        return this.c;
    }

    public final boolean isPlacementId(int i) {
        return this.a == i;
    }

    public String toString() {
        return "placement name: " + this.b;
    }
}
