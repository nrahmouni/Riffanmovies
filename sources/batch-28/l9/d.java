package l9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.channelcontent.ChannelFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class d implements Observer {
    public final /* synthetic */ ChannelFragment a;

    public /* synthetic */ d(ChannelFragment channelFragment) {
        this.a = channelFragment;
    }

    public final void onChanged(Object obj) {
        ChannelFragment.k(this.a, (Void) obj);
    }
}
