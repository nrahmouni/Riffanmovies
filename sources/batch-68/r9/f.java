package r9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videosearch.HomeContentSearchListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f implements Observer {
    public final /* synthetic */ HomeContentSearchListFragment a;

    public /* synthetic */ f(HomeContentSearchListFragment homeContentSearchListFragment) {
        this.a = homeContentSearchListFragment;
    }

    public final void onChanged(Object obj) {
        HomeContentSearchListFragment.f(this.a, (RecommandVideosEntity) obj);
    }
}
