package com.vungle.ads.internal.util;

import io.bidmachine.media3.common.Format;
import java.util.concurrent.TimeUnit;
import wh.i;

/* JADX INFO: compiled from: ConcurrencyTimeoutProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ConcurrencyTimeoutProvider {
    public static final Companion Companion = new Companion(null);
    private static final long OPERATION_TIMEOUT = TimeUnit.SECONDS.toMillis(4L);

    /* JADX INFO: compiled from: ConcurrencyTimeoutProvider.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public final long getTimeout() {
        return ThreadUtil.INSTANCE.isMainThread() ? OPERATION_TIMEOUT : Format.OFFSET_SAMPLE_RELATIVE;
    }
}
