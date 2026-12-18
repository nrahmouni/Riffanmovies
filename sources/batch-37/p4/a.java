package p4;

import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ SsMediaSource a;

    public /* synthetic */ a(SsMediaSource ssMediaSource) {
        this.a = ssMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SsMediaSource.v(this.a);
    }
}
