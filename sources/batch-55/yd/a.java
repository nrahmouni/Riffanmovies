package yd;

import io.bidmachine.media3.exoplayer.AudioFocusManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ AudioFocusManager.a a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(AudioFocusManager.a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioFocusManager.a.a(this.a, this.b);
    }
}
