package l9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class h implements Observer {
    public final /* synthetic */ SpecialDetailNewActivity a;

    public /* synthetic */ h(SpecialDetailNewActivity specialDetailNewActivity) {
        this.a = specialDetailNewActivity;
    }

    public final void onChanged(Object obj) {
        SpecialDetailNewActivity.n(this.a, (Integer) obj);
    }
}
