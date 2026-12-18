package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q8 extends D7 {
    public final p8 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(String str, String str2, E7 e7, p8 p8Var) {
        super(str, str2, "TIMER", e7, 16);
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(e7, "assetStyle");
        wh.p.g(p8Var, "timer");
        this.x = p8Var;
    }

    public final void a(boolean z) {
        this.y = z;
    }
}
