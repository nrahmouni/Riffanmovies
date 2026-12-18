package o;

import android.view.MenuItem;
import androidx.navigation.NavController;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.navigation.NavigationBarView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class f implements NavigationBarView.OnItemSelectedListener {
    public final /* synthetic */ NavController a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ f(NavController navController, boolean z) {
        this.a = navController;
        this.b = z;
    }

    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        return NavigationUI.d(this.a, this.b, menuItem);
    }
}
