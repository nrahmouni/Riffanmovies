package yd;

import io.bidmachine.media3.exoplayer.StreamVolumeManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class j2 implements Runnable {
    public final /* synthetic */ StreamVolumeManager a;

    public /* synthetic */ j2(StreamVolumeManager streamVolumeManager) {
        this.a = streamVolumeManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StreamVolumeManager.b.a(this.a);
    }
}
