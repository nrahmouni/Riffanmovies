package androidx.tracing;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.os.f;
import androidx.core.os.h;
import androidx.core.os.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RequiresApi(29)
final class TraceApi29Impl {
    public static void setCounter(@NonNull String str, int i) {
        f.a(str, i);
    }

    private TraceApi29Impl() {
    }

    public static void beginAsyncSection(@NonNull String str, int i) {
        h.a(str, i);
    }

    public static void endAsyncSection(@NonNull String str, int i) {
        i.a(str, i);
    }
}
