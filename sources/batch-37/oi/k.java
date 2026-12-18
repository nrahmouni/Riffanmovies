package oi;

import java.util.concurrent.TimeUnit;
import mi.e0;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k {
    public static final String a = e0.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
    public static final long b = e0.h("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
    public static final int c = e0.g("kotlinx.coroutines.scheduler.core.pool.size", ci.i.b(e0.a(), 2), 1, 0, 8, null);
    public static final int d = e0.g("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long e = TimeUnit.SECONDS.toNanos(e0.h("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null));
    public static f f = d.a;
    public static final h g = new i(0);
    public static final h h = new i(1);
}
