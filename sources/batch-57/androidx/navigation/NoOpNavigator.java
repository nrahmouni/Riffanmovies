package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import wh.p;

/* JADX INFO: compiled from: NoOpNavigator.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Navigator.Name("NoOp")
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class NoOpNavigator extends Navigator<NavDestination> {
    public NavDestination navigate(NavDestination navDestination, Bundle bundle, NavOptions navOptions, Navigator.Extras extras) {
        p.g(navDestination, "destination");
        return navDestination;
    }

    public boolean popBackStack() {
        return true;
    }

    public NavDestination createDestination() {
        return new NavDestination(this);
    }
}
