package gd;

import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ a.b a;
    public final /* synthetic */ LoadAdError b;

    public /* synthetic */ b(a.b bVar, LoadAdError loadAdError) {
        this.a = bVar;
        this.b = loadAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.b.b(this.a, this.b);
    }
}
