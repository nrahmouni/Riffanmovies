package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface TaskExecutor {
    boolean execute(@NonNull Runnable runnable);

    boolean execute(@NonNull Runnable runnable, long j);
}
