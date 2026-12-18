package z6;

import com.inmobi.media.Ic;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g0 implements Runnable {
    public final /* synthetic */ Ic a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g0(Ic ic, Object obj) {
        this.a = ic;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Ic.a(this.a, this.b);
    }
}
