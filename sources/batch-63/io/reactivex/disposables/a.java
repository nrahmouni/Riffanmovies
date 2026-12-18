package io.reactivex.disposables;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import jg.b;

/* JADX INFO: compiled from: Disposables.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public static b a() {
        return EmptyDisposable.INSTANCE;
    }

    public static b b() {
        return c(Functions.b);
    }

    public static b c(Runnable runnable) {
        ng.a.e(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }
}
