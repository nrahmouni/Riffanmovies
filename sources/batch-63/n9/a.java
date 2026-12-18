package n9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.homecontent.HomeContentListFragment;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Observer {
    public final /* synthetic */ HomeContentListFragment a;

    public /* synthetic */ a(HomeContentListFragment homeContentListFragment) {
        this.a = homeContentListFragment;
    }

    public final void onChanged(Object obj) {
        HomeContentListFragment.c(this.a, (List) obj);
    }
}
