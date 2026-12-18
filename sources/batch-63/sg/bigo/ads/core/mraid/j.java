package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class j {

    @NonNull
    public final Rect a = new Rect();

    @NonNull
    public final Rect b = new Rect();

    @NonNull
    public final Rect c = new Rect();

    @NonNull
    public final Rect d = new Rect();

    @NonNull
    public final Rect e = new Rect();

    @NonNull
    public final Rect f = new Rect();

    @NonNull
    public final Rect g = new Rect();

    @NonNull
    public final Rect h = new Rect();

    @NonNull
    private final Context i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f95j;

    public j(Context context, float f) {
        this.i = context.getApplicationContext();
        this.f95j = f;
    }

    public final void a(Rect rect, Rect rect2) {
        rect2.set(sg.bigo.ads.common.utils.e.a(this.i, rect.left), sg.bigo.ads.common.utils.e.a(this.i, rect.top), sg.bigo.ads.common.utils.e.a(this.i, rect.right), sg.bigo.ads.common.utils.e.a(this.i, rect.bottom));
    }
}
