package z6;

import com.inmobi.media.A6;
import com.inmobi.media.L6;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class r0 implements Runnable {
    public final /* synthetic */ A6 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;

    public /* synthetic */ r0(A6 a6, long j, int i) {
        this.a = a6;
        this.b = j;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        L6.b(this.a, this.b, this.c);
    }
}
