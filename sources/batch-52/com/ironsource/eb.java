package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface eb<T> extends to {
    String b();

    void b(rh rhVar);

    uc c();

    default boolean h() {
        return j().exists();
    }

    vh.l<Result<? extends T>, ih.s> i();

    rh j();

    sf k();

    default void l() {
        k().a(this);
        if (j().exists()) {
            IronSourceStorageUtils.deleteFile(j());
        }
        try {
            k().a(j(), c().value(), 5, 5);
        } catch (Exception e) {
            n9.d().a(e);
            vh.l<Result<? extends T>, ih.s> lVarI = i();
            Result.a aVar = Result.Companion;
            lVarI.invoke(Result.box-impl(Result.constructor-impl(kotlin.c.a(e))));
        }
    }
}
