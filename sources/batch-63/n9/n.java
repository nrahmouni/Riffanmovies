package n9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class n implements Observer {
    public final /* synthetic */ HomeContentMultipleListFragment a;

    public /* synthetic */ n(HomeContentMultipleListFragment homeContentMultipleListFragment) {
        this.a = homeContentMultipleListFragment;
    }

    public final void onChanged(Object obj) {
        HomeContentMultipleListFragment.d(this.a, (RecommandVideosEntity) obj);
    }
}
