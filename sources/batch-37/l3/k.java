package l3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ com.google.android.exoplayer2.audio.a.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ k(com.google.android.exoplayer2.audio.a.a aVar, String str, long j, long j2) {
        this.a = aVar;
        this.b = str;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.exoplayer2.audio.a.a.d(this.a, this.b, this.c, this.d);
    }
}
