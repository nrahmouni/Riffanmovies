package com.aliyun.sls.android.producer.utils;

import com.qihoo.SdkProtected.OSETSDK.a;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@a
public class ThreadUtils {
    private static final ExecutorService CACHED_THREAD_POOL = Executors.newCachedThreadPool();

    private ThreadUtils() {
    }

    public static Executor cachedExecutors() {
        return CACHED_THREAD_POOL;
    }

    public static void exec(Runnable runnable) {
        CACHED_THREAD_POOL.execute(runnable);
    }
}
