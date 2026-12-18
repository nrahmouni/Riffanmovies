package ae;

import io.bidmachine.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f4a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ d(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc) {
        this.f4a = eventDispatcher;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher.a(this.f4a, this.b);
    }
}
