package io.bidmachine.utils.log;

import androidx.annotation.NonNull;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface LoggerInstance {
    void d(@NonNull LazyValue<String> lazyValue);

    void d(@NonNull Object obj, @NonNull LazyValue<String> lazyValue);

    void d(@NonNull Object obj, @NonNull String str);

    void d(@NonNull String str);

    void e(@NonNull LazyValue<String> lazyValue);

    void e(@NonNull Object obj, @NonNull LazyValue<String> lazyValue);

    void e(@NonNull Object obj, @NonNull String str);

    void e(@NonNull String str);

    void w(@NonNull LazyValue<String> lazyValue);

    void w(@NonNull Object obj, @NonNull LazyValue<String> lazyValue);

    void w(@NonNull Object obj, @NonNull String str);

    void w(@NonNull String str);

    void w(@NonNull Throwable th);
}
