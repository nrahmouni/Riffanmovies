package ae;

import io.bidmachine.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f3a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ c(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc) {
        this.f3a = eventDispatcher;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher.e(this.f3a, this.b);
    }
}
