package android.webkit;

import android.annotation.NonNull;
import android.annotation.Nullable;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public /* synthetic */ class TracingController {
    static {
        throw new NoClassDefFoundError();
    }

    @NonNull
    public static native /* synthetic */ TracingController getInstance();

    public abstract /* synthetic */ boolean isTracing();

    public abstract /* synthetic */ void start(@NonNull TracingConfig tracingConfig);

    public abstract /* synthetic */ boolean stop(@Nullable OutputStream outputStream, @NonNull Executor executor);
}
