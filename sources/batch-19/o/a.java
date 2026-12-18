package o;

import android.view.MenuItem;
import androidx.navigation.NavController;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class a implements NavigationView.OnNavigationItemSelectedListener {
    public final /* synthetic */ NavController a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ NavigationView c;

    public /* synthetic */ a(NavController navController, boolean z, NavigationView navigationView) {
        this.a = navController;
        this.b = z;
        this.c = navigationView;
    }

    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        return NavigationUI.e(this.a, this.b, this.c, menuItem);
    }
}
