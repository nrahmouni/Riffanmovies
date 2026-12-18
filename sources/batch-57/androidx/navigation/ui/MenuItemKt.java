package androidx.navigation.ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import wh.p;

/* JADX INFO: compiled from: MenuItem.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class MenuItemKt {
    public static final boolean onNavDestinationSelected(MenuItem menuItem, NavController navController) {
        p.g(menuItem, "<this>");
        p.g(navController, "navController");
        return NavigationUI.onNavDestinationSelected(menuItem, navController);
    }
}
