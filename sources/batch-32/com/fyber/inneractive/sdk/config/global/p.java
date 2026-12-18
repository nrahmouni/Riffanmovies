package com.fyber.inneractive.sdk.config.global;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class p implements n {
    public n a;

    @Override // com.fyber.inneractive.sdk.config.global.n
    public Integer a(String str) {
        n nVar = this.a;
        if (nVar == null || nVar.b() == null || this.a.b().size() <= 0) {
            return null;
        }
        return this.a.a(str);
    }

    @Override // com.fyber.inneractive.sdk.config.global.n
    public String b(String str) {
        n nVar = this.a;
        if (nVar == null || nVar.b() == null || this.a.b().size() <= 0) {
            return null;
        }
        return this.a.b(str);
    }

    @Override // com.fyber.inneractive.sdk.config.global.n
    public Boolean c(String str) {
        n nVar = this.a;
        if (nVar == null || nVar.b() == null || this.a.b().size() <= 0) {
            return null;
        }
        return this.a.c(str);
    }

    @Override // com.fyber.inneractive.sdk.config.global.n
    public String a(String str, String str2) {
        n nVar = this.a;
        return nVar != null ? nVar.a(str, str2) : str2;
    }

    @Override // com.fyber.inneractive.sdk.config.global.n
    public final Map b() {
        n nVar = this.a;
        if (nVar != null) {
            return nVar.b();
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.config.global.n
    public Double a() {
        n nVar = this.a;
        if (nVar == null || nVar.b() == null || this.a.b().size() <= 0) {
            return null;
        }
        return this.a.a();
    }
}
