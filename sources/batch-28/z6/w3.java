package z6;

import com.inmobi.media.X5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class w3 implements Runnable {
    public final /* synthetic */ X5 a;
    public final /* synthetic */ int b;

    public /* synthetic */ w3(X5 x5, int i) {
        this.a = x5;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X5.a(this.a, this.b);
    }
}
