package androidx.lifecycle;

import android.view.View;
import wh.p;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ViewKt {
    public static final /* synthetic */ LifecycleOwner findViewTreeLifecycleOwner(View view) {
        p.g(view, "<this>");
        return ViewTreeLifecycleOwner.get(view);
    }
}
