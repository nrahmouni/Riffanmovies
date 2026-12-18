package l9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.channelcontent.ChannelFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class f implements Observer {
    public final /* synthetic */ ChannelFragment a;

    public /* synthetic */ f(ChannelFragment channelFragment) {
        this.a = channelFragment;
    }

    public final void onChanged(Object obj) {
        ChannelFragment.l(this.a, (Integer) obj);
    }
}
