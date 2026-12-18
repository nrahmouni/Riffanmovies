package aa;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.ranklist.RankNumberNewFragment;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class o implements Observer {
    public final /* synthetic */ RankNumberNewFragment a;

    public /* synthetic */ o(RankNumberNewFragment rankNumberNewFragment) {
        this.a = rankNumberNewFragment;
    }

    public final void onChanged(Object obj) {
        RankNumberNewFragment.d(this.a, (List) obj);
    }
}
