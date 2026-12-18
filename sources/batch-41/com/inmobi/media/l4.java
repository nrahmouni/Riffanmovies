package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l4 extends Lambda implements vh.a {
    public static final l4 a = new l4();

    public l4() {
        super(0);
    }

    public final Object invoke() {
        return new ScheduledThreadPoolExecutor(m4.a, new p5("ExecutorProvider.normal"));
    }
}
