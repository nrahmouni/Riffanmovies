package ae;

import io.bidmachine.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f13a;
    public final /* synthetic */ String b;

    public /* synthetic */ m(AudioRendererEventListener.EventDispatcher eventDispatcher, String str) {
        this.f13a = eventDispatcher;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher.j(this.f13a, this.b);
    }
}
