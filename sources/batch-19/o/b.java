package o;

import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ NavController a;
    public final /* synthetic */ AppBarConfiguration b;

    public /* synthetic */ b(NavController navController, AppBarConfiguration appBarConfiguration) {
        this.a = navController;
        this.b = appBarConfiguration;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NavigationUI.f(this.a, this.b, view);
    }
}
