package ie;

import android.os.Handler;
import android.os.Message;
import io.bidmachine.media3.exoplayer.offline.DownloadHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class h implements Handler.Callback {
    public final /* synthetic */ DownloadHelper.e a;

    public /* synthetic */ h(DownloadHelper.e eVar) {
        this.a = eVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return DownloadHelper.e.a(this.a, message);
    }
}
