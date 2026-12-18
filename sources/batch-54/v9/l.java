package v9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.EditMineActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l implements Observer {
    public final /* synthetic */ EditMineActivity a;

    public /* synthetic */ l(EditMineActivity editMineActivity) {
        this.a = editMineActivity;
    }

    public final void onChanged(Object obj) {
        EditMineActivity.n(this.a, (Void) obj);
    }
}
