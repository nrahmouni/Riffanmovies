package androidx.savedstate;

import android.view.View;
import wh.p;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ViewKt {
    public static final /* synthetic */ SavedStateRegistryOwner findViewTreeSavedStateRegistryOwner(View view) {
        p.g(view, "<this>");
        return ViewTreeSavedStateRegistryOwner.get(view);
    }
}
