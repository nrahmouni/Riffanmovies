package m9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.channelcontent.lookcategory.LookChannelFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class g implements Observer {
    public final /* synthetic */ LookChannelFragment a;

    public /* synthetic */ g(LookChannelFragment lookChannelFragment) {
        this.a = lookChannelFragment;
    }

    public final void onChanged(Object obj) {
        LookChannelFragment.g(this.a, (Void) obj);
    }
}
