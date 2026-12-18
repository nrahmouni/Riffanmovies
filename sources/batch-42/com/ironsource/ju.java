package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ju {
    private final String a;
    private final String b;
    private final boolean c;
    private final Boolean d;

    public ju(String str, boolean z, Boolean bool, String str2) {
        this.a = str2;
        this.b = str;
        this.c = z;
        this.d = bool;
    }

    public /* synthetic */ ju(String str, boolean z, Boolean bool, String str2, int i, wh.i iVar) {
        this(str, z, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? null : str2);
    }

    public final String a() {
        return this.a;
    }

    public final boolean a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        wh.p.g(networkSettings, "networkSettings");
        wh.p.g(ad_unit, com.ironsource.mediationsdk.d.w);
        String str = this.b;
        if (str == null || str.length() == 0) {
            return true;
        }
        qu quVar = qu.a;
        return wh.p.b(quVar.a(networkSettings), this.b) && quVar.a(networkSettings, ad_unit) == this.c;
    }

    public final boolean b() {
        return wh.p.b(this.d, Boolean.TRUE);
    }
}
