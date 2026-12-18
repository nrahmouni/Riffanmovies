package n9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m implements Observer {
    public final /* synthetic */ HomeContentMultipleListFragment a;

    public /* synthetic */ m(HomeContentMultipleListFragment homeContentMultipleListFragment) {
        this.a = homeContentMultipleListFragment;
    }

    public final void onChanged(Object obj) {
        HomeContentMultipleListFragment.f(this.a, (Void) obj);
    }
}
