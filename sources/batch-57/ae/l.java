package ae;

import io.bidmachine.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f12a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ l(AudioRendererEventListener.EventDispatcher eventDispatcher, int i, long j, long j2) {
        this.f12a = eventDispatcher;
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher.l(this.f12a, this.b, this.c, this.d);
    }
}
