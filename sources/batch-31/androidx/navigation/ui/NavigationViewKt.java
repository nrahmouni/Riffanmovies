package androidx.navigation.ui;

import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationView;
import wh.p;

/* JADX INFO: compiled from: NavigationView.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class NavigationViewKt {
    public static final void setupWithNavController(NavigationView navigationView, NavController navController) {
        p.g(navigationView, "<this>");
        p.g(navController, "navController");
        NavigationUI.setupWithNavController(navigationView, navController);
    }
}
