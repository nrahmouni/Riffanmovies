package gd;

import com.google.android.gms.ads.AdValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ j.c a;
    public final /* synthetic */ AdValue b;

    public /* synthetic */ m(j.c cVar, AdValue adValue) {
        this.a = cVar;
        this.b = adValue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.c.a(this.a, this.b);
    }
}
