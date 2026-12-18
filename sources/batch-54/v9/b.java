package v9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.DownloadActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class b implements Observer {
    public final /* synthetic */ DownloadActivity a;

    public /* synthetic */ b(DownloadActivity downloadActivity) {
        this.a = downloadActivity;
    }

    public final void onChanged(Object obj) {
        DownloadActivity.k(this.a, (Void) obj);
    }
}
