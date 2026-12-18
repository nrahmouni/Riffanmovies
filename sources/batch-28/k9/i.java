package k9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.MainActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class i implements Observer {
    public final /* synthetic */ MainActivity a;

    public /* synthetic */ i(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public final void onChanged(Object obj) {
        MainActivity.p(this.a, (RecommandVideosEntity) obj);
    }
}
