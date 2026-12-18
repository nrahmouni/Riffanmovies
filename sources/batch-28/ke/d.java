package ke;

import android.os.Handler;
import android.os.Message;
import io.bidmachine.media3.exoplayer.source.ConcatenatingMediaSource2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class d implements Handler.Callback {
    public final /* synthetic */ ConcatenatingMediaSource2 a;

    public /* synthetic */ d(ConcatenatingMediaSource2 concatenatingMediaSource2) {
        this.a = concatenatingMediaSource2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return ConcatenatingMediaSource2.b(this.a, message);
    }
}
