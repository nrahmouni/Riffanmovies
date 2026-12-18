package aa;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.ranklist.RankContentListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class h implements Observer {
    public final /* synthetic */ RankContentListFragment a;

    public /* synthetic */ h(RankContentListFragment rankContentListFragment) {
        this.a = rankContentListFragment;
    }

    public final void onChanged(Object obj) {
        RankContentListFragment.d(this.a, (Void) obj);
    }
}
