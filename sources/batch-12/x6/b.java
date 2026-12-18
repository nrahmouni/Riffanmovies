package x6;

import com.inmobi.ads.InMobiBanner;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ InMobiBanner a;
    public final /* synthetic */ vh.a b;

    public /* synthetic */ b(InMobiBanner inMobiBanner, vh.a aVar) {
        this.a = inMobiBanner;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InMobiBanner.a(this.a, this.b);
    }
}
