package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@FunctionalInterface
public interface Function<I, O> {
    @Nullable
    O apply(@NonNull I i);
}
