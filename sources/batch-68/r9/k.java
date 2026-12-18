package r9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.homecontent.videosearch.SearchContentVideoActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class k implements Observer {
    public final /* synthetic */ SearchContentVideoActivity a;

    public /* synthetic */ k(SearchContentVideoActivity searchContentVideoActivity) {
        this.a = searchContentVideoActivity;
    }

    public final void onChanged(Object obj) {
        SearchContentVideoActivity.n(this.a, (String) obj);
    }
}
