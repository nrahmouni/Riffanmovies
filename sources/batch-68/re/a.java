package re;

import io.bidmachine.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ BandwidthMeter.EventListener.EventDispatcher.a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ a(BandwidthMeter.EventListener.EventDispatcher.a aVar, int i, long j2, long j3) {
        this.a = aVar;
        this.b = i;
        this.c = j2;
        this.d = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BandwidthMeter.EventListener.EventDispatcher.a(this.a, this.b, this.c, this.d);
    }
}
