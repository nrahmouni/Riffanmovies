package com.ironsource;

import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e8 implements if {
    private final Boolean a;
    private final Integer b;
    private final l8 c;

    public e8(Boolean bool, Integer num, l8 l8Var) {
        this.a = bool;
        this.b = num;
        this.c = l8Var;
    }

    public Object a() {
        Exception exc;
        Object objA;
        Boolean bool = this.a;
        if (bool != null) {
            if (bool.booleanValue()) {
                Integer num = this.b;
                if (num == null || num.intValue() <= 0) {
                    Result.a aVar = Result.Companion;
                    exc = new Exception("limit flag is not provided or invalid");
                } else if (this.c == null) {
                    Result.a aVar2 = Result.Companion;
                    exc = new Exception("unit flag is not provided or invalid");
                } else {
                    Result.a aVar3 = Result.Companion;
                    objA = Boolean.TRUE;
                }
            } else {
                Result.a aVar4 = Result.Companion;
                objA = Boolean.FALSE;
            }
            return Result.constructor-impl(objA);
        }
        Result.a aVar5 = Result.Companion;
        exc = new Exception("enabled flag is not provided or invalid");
        objA = kotlin.c.a(exc);
        return Result.constructor-impl(objA);
    }
}
