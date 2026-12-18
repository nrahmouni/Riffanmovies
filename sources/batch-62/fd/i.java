package fd;

import com.google.android.gms.ads.AdValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ f.c a;
    public final /* synthetic */ AdValue b;

    public /* synthetic */ i(f.c cVar, AdValue adValue) {
        this.a = cVar;
        this.b = adValue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.c.a(this.a, this.b);
    }
}
