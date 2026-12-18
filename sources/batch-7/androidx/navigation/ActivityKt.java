package androidx.navigation;

import android.app.Activity;
import androidx.annotation.IdRes;
import wh.p;

/* JADX INFO: compiled from: Activity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ActivityKt {
    public static final NavController findNavController(Activity activity, @IdRes int i) {
        p.g(activity, "<this>");
        return Navigation.findNavController(activity, i);
    }
}
