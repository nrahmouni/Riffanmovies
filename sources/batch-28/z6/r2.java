package z6;

import com.inmobi.media.Q7;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class r2 implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Q7 b;

    public /* synthetic */ r2(Object obj, Q7 q7) {
        this.a = obj;
        this.b = q7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q7.a(this.a, this.b);
    }
}
