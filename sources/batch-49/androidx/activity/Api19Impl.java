package androidx.activity;

import android.view.View;
import androidx.annotation.RequiresApi;
import wh.p;

/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@RequiresApi(19)
public final class Api19Impl {
    public static final Api19Impl INSTANCE = new Api19Impl();

    private Api19Impl() {
    }

    public final boolean isAttachedToWindow(View view) {
        p.g(view, "view");
        return view.isAttachedToWindow();
    }
}
