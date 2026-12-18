package ae;

import io.bidmachine.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f11a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ k(AudioRendererEventListener.EventDispatcher eventDispatcher, boolean z) {
        this.f11a = eventDispatcher;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher.b(this.f11a, this.b);
    }
}
