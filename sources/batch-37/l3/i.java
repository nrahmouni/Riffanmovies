package l3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ com.google.android.exoplayer2.audio.a.a a;
    public final /* synthetic */ Format b;

    public /* synthetic */ i(com.google.android.exoplayer2.audio.a.a aVar, Format format) {
        this.a = aVar;
        this.b = format;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.exoplayer2.audio.a.a.a(this.a, this.b);
    }
}
