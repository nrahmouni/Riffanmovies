package ra;

import android.content.Context;
import android.util.TypedValue;
import wh.p;

/* JADX INFO: compiled from: BannerUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public static final a a = new a();

    public final int a(Context context, int i) {
        p.g(context, "context");
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public final int b(Context context, float f) {
        p.g(context, "context");
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public final int c(Context context, float f) {
        p.g(context, "context");
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
