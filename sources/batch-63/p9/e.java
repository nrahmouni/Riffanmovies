package p9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Observer {
    public final /* synthetic */ HomeRecommendMultipleListFragment a;

    public /* synthetic */ e(HomeRecommendMultipleListFragment homeRecommendMultipleListFragment) {
        this.a = homeRecommendMultipleListFragment;
    }

    public final void onChanged(Object obj) {
        HomeRecommendMultipleListFragment.e(this.a, (Void) obj);
    }
}
