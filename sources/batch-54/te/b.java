package te;

import io.bidmachine.media3.exoplayer.video.CompositingVideoSinkProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ CompositingVideoSinkProvider a;

    public /* synthetic */ b(CompositingVideoSinkProvider compositingVideoSinkProvider) {
        this.a = compositingVideoSinkProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CompositingVideoSinkProvider.b(this.a);
    }
}
