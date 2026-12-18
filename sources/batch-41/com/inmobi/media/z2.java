package com.inmobi.media;

import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class z2 {
    public static final Object a(vh.a aVar) {
        wh.p.g(aVar, "block");
        try {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(aVar.invoke());
        } catch (Error e) {
            Result.a aVar3 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(e));
        } catch (Exception e2) {
            Result.a aVar4 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(e2));
        }
    }
}
