package s9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.login.RegisterActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class e implements Observer {
    public final /* synthetic */ RegisterActivity a;

    public /* synthetic */ e(RegisterActivity registerActivity) {
        this.a = registerActivity;
    }

    public final void onChanged(Object obj) {
        RegisterActivity.k(this.a, (Void) obj);
    }
}
