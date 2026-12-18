package v9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.ui.mine.HistoryActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class p implements Observer {
    public final /* synthetic */ HistoryActivity a;

    public /* synthetic */ p(HistoryActivity historyActivity) {
        this.a = historyActivity;
    }

    public final void onChanged(Object obj) {
        HistoryActivity.k(this.a, (VideoLookHistoryEntry) obj);
    }
}
