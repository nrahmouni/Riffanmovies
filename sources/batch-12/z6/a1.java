package z6;

import com.inmobi.media.Mc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a1 implements Runnable {
    public final /* synthetic */ Mc a;
    public final /* synthetic */ String b;

    public /* synthetic */ a1(Mc mc, String str) {
        this.a = mc;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mc.a(this.a, this.b);
    }
}
