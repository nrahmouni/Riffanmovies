package v9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.MineFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class y implements Observer {
    public final /* synthetic */ MineFragment a;

    public /* synthetic */ y(MineFragment mineFragment) {
        this.a = mineFragment;
    }

    public final void onChanged(Object obj) {
        MineFragment.f(this.a, (Void) obj);
    }
}
