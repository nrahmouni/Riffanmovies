package v9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.EditMineActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class k implements Observer {
    public final /* synthetic */ EditMineActivity a;

    public /* synthetic */ k(EditMineActivity editMineActivity) {
        this.a = editMineActivity;
    }

    public final void onChanged(Object obj) {
        EditMineActivity.o(this.a, (Void) obj);
    }
}
