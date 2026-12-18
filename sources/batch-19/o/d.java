package o;

import android.view.MenuItem;
import androidx.navigation.NavController;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d implements NavigationView.OnNavigationItemSelectedListener {
    public final /* synthetic */ NavController a;
    public final /* synthetic */ NavigationView b;

    public /* synthetic */ d(NavController navController, NavigationView navigationView) {
        this.a = navController;
        this.b = navigationView;
    }

    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        return NavigationUI.b(this.a, this.b, menuItem);
    }
}
