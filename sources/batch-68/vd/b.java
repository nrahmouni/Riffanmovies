package vd;

import android.os.Handler;
import android.os.Message;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class b implements Handler.Callback {
    public final /* synthetic */ ListenerSet a;

    public /* synthetic */ b(ListenerSet listenerSet) {
        this.a = listenerSet;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return ListenerSet.a(this.a, message);
    }
}
