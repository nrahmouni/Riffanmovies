package fd;

import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ f.b a;
    public final /* synthetic */ LoadAdError b;

    public /* synthetic */ h(f.b bVar, LoadAdError loadAdError) {
        this.a = bVar;
        this.b = loadAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b.b(this.a, this.b);
    }
}
