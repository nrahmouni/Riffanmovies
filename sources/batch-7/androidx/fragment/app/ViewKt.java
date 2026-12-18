package androidx.fragment.app;

import android.view.View;
import wh.p;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ViewKt {
    public static final <F extends Fragment> F findFragment(View view) {
        p.g(view, "<this>");
        F f = (F) FragmentManager.findFragment(view);
        p.f(f, "findFragment(this)");
        return f;
    }
}
