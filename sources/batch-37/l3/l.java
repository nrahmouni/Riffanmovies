package l3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ com.google.android.exoplayer2.audio.a.a a;
    public final /* synthetic */ int b;

    public /* synthetic */ l(com.google.android.exoplayer2.audio.a.a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.exoplayer2.audio.a.a.c(this.a, this.b);
    }
}
