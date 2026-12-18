package sg.bigo.ads.common.p;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e {
    public static void a(Context context, @NonNull String str, boolean z, g gVar) {
        a(context, null, str, z, gVar);
    }

    public static void a(final Context context, @NonNull final List<String> list, final boolean z, final g gVar) {
        if (list.size() == 0) {
            gVar.a(0, "urlList all download Failed", kf.b.ANONYMOUS_REGION_ID);
        } else {
            a(context, list.remove(0), z, new g() { // from class: sg.bigo.ads.common.p.e.1
                @Override // sg.bigo.ads.common.p.g
                public final void a(int i, @NonNull String str, String str2) {
                    e.a(context, (List<String>) list, z, gVar);
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(@NonNull Bitmap bitmap, @NonNull f fVar) {
                    g gVar2 = gVar;
                    if (gVar2 != null) {
                        gVar2.a(bitmap, fVar);
                    }
                }
            });
        }
    }

    public static void a(Context context, @Nullable Executor executor, @NonNull String str, boolean z, g gVar) {
        c(context, executor, str, z, gVar);
    }

    public static boolean a(Context context, String str) {
        return h.a.a().d(context, str);
    }

    public static void b(Context context, @Nullable Executor executor, @NonNull String str, boolean z, g gVar) {
        d.a.a().a(context, executor, str, z, gVar);
    }

    private static void c(Context context, @Nullable Executor executor, @NonNull String str, boolean z, g gVar) {
        h.a.a().a(context, executor, str, z, gVar);
    }
}
