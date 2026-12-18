package l4;

import com.google.android.exoplayer2.source.dash.DashMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ DashMediaSource a;

    public /* synthetic */ a(DashMediaSource dashMediaSource) {
        this.a = dashMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DashMediaSource.v(this.a);
    }
}
