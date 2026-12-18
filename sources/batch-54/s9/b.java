package s9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.login.LoginActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class b implements Observer {
    public final /* synthetic */ LoginActivity a;

    public /* synthetic */ b(LoginActivity loginActivity) {
        this.a = loginActivity;
    }

    public final void onChanged(Object obj) {
        LoginActivity.l(this.a, (Void) obj);
    }
}
