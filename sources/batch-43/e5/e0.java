package e5;

import android.annotation.TargetApi;
import android.os.Trace;

/* JADX INFO: compiled from: TraceUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e0 {
    public static void a(String str) {
        if (h0.a >= 18) {
            b(str);
        }
    }

    public static void c() {
        if (h0.a >= 18) {
            d();
        }
    }

    @TargetApi(18)
    public static void b(String str) {
        Trace.beginSection(str);
    }

    @TargetApi(18)
    public static void d() {
        Trace.endSection();
    }
}
