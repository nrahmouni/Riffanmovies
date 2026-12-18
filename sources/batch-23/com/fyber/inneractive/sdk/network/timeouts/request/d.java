package com.fyber.inneractive.sdk.network.timeouts.request;

import com.fyber.inneractive.sdk.config.global.features.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d extends a {
    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int a(k kVar, String str) {
        return kVar.c(str, this.l);
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int a(k kVar) {
        String str = this.l;
        kVar.getClass();
        String strA = k.a(new String[]{"timeout", "threshold", k.e(str)});
        Integer numA = kVar.a(k.a(new String[]{"timeout", "threshold", "all_mediators"}));
        int iIntValue = numA != null ? numA.intValue() : 300;
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int b(k kVar, String str) {
        String str2 = this.l;
        kVar.getClass();
        String strA = k.a(new String[]{str, "min", "rat", k.e(str2)});
        "read".equalsIgnoreCase(str);
        Integer numA = kVar.a(k.a(new String[]{str, "min", "rat", "all_mediators"}));
        int iIntValue = numA != null ? numA.intValue() : 5000;
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int c(k kVar, String str) {
        String str2 = this.l;
        kVar.getClass();
        String strA = k.a(new String[]{str, "rat", "perc", k.e(str2)});
        String strA2 = k.a(new String[]{str, "rat", "perc", "all_mediators"});
        int iIntValue = "read".equalsIgnoreCase(str) ? 15 : 10;
        Integer numA = kVar.a(strA2);
        if (numA != null) {
            iIntValue = numA.intValue();
        }
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    public d(String str, k kVar, String str2) {
        super(str, kVar, str2);
    }
}
