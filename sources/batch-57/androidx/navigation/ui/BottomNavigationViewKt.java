package androidx.navigation.ui;

import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationBarView;
import wh.p;

/* JADX INFO: compiled from: BottomNavigationView.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class BottomNavigationViewKt {
    public static final void setupWithNavController(NavigationBarView navigationBarView, NavController navController) {
        p.g(navigationBarView, "<this>");
        p.g(navController, "navController");
        NavigationUI.setupWithNavController(navigationBarView, navController);
    }
}
