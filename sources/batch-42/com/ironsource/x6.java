package com.ironsource;

import com.ironsource.mediationsdk.ISBannerSize;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x6 extends up {
    private final m1 b;
    private final ISBannerSize c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(m1 m1Var, ISBannerSize iSBannerSize, String str) {
        super(str);
        wh.p.g(m1Var, "adTools");
        wh.p.g(iSBannerSize, sh.f);
        wh.p.g(str, "placement");
        this.b = m1Var;
        this.c = iSBannerSize;
    }

    @Override // com.ironsource.up
    public Map<String, Object> a(z1 z1Var) {
        Map<String, Object> mapZ = kotlin.collections.a.z(super.a(z1Var));
        this.b.a(mapZ, this.c);
        return mapZ;
    }
}
