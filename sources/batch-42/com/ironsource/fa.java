package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceAES;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class fa implements ps<String> {
    private final String a;
    private final String b;

    public fa(String str, String str2) {
        wh.p.g(str, "encryptedResponse");
        wh.p.g(str2, "descriptionKey");
        this.a = str;
        this.b = str2;
    }

    @Override // com.ironsource.ps
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public String a() {
        String strDecode = IronSourceAES.decode(this.b, this.a);
        if (strDecode == null || strDecode.length() == 0) {
            throw new IllegalArgumentException("Decryption failed");
        }
        wh.p.f(strDecode, "value");
        return strDecode;
    }
}
