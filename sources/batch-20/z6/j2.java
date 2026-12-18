package z6;

import com.inmobi.media.Q5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j2 implements Runnable {
    public final /* synthetic */ Q5 a;
    public final /* synthetic */ int b;

    public /* synthetic */ j2(Q5 q5, int i) {
        this.a = q5;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q5.a(this.a, this.b);
    }
}
