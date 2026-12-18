package n9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.homecontent.HomePageFragment;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class p implements Observer {
    public final /* synthetic */ HomePageFragment a;

    public /* synthetic */ p(HomePageFragment homePageFragment) {
        this.a = homePageFragment;
    }

    public final void onChanged(Object obj) {
        HomePageFragment.e(this.a, (List) obj);
    }
}
