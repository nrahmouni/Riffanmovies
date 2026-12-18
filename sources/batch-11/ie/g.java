package ie;

import io.bidmachine.media3.exoplayer.offline.DownloadHelper;
import java.io.IOException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ DownloadHelper a;
    public final /* synthetic */ IOException b;

    public /* synthetic */ g(DownloadHelper downloadHelper, IOException iOException) {
        this.a = downloadHelper;
        this.b = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadHelper.f(this.a, this.b);
    }
}
