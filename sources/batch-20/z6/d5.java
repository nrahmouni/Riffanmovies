package z6;

import com.inmobi.media.Kc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d5 implements Runnable {
    public final /* synthetic */ com.inmobi.media.g4 a;
    public final /* synthetic */ Kc b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ d5(com.inmobi.media.g4 g4Var, Kc kc, boolean z) {
        this.a = g4Var;
        this.b = kc;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.g4.a(this.a, this.b, this.c);
    }
}
