package com.ironsource;

import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ma implements Cif {
    private final Boolean a;

    public ma(Boolean bool) {
        this.a = bool;
    }

    @Override // com.ironsource.Cif
    public Object a() {
        Boolean bool = this.a;
        if (bool != null) {
            return Result.constructor-impl(bool);
        }
        Result.a aVar = Result.Companion;
        return Result.constructor-impl(kotlin.c.a(new Exception("enabled flag is not provided or invalid")));
    }
}
