package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j4 extends Lambda implements vh.a {
    public static final j4 a = new j4();

    public j4() {
        super(0);
    }

    public final Object invoke() {
        int i = m4.a;
        return new ScheduledThreadPoolExecutor(5, new p5("ExecutorProvider.high"));
    }
}
