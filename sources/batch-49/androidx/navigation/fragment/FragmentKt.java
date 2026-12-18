package androidx.navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import wh.p;

/* JADX INFO: compiled from: Fragment.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FragmentKt {
    public static final NavController findNavController(Fragment fragment) {
        p.g(fragment, "<this>");
        return NavHostFragment.Companion.findNavController(fragment);
    }
}
