package androidx.navigation.fragment;

import android.view.View;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: FragmentNavigatorExtras.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class FragmentNavigatorExtrasKt {
    public static final FragmentNavigator.Extras FragmentNavigatorExtras(Pair<? extends View, String>... pairArr) {
        p.g(pairArr, "sharedElements");
        FragmentNavigator.Extras.Builder builder = new FragmentNavigator.Extras.Builder();
        for (Pair<? extends View, String> pair : pairArr) {
            builder.addSharedElement((View) pair.component1(), (String) pair.component2());
        }
        return builder.build();
    }
}
