package z6;

import com.inmobi.media.A8;
import com.inmobi.media.C8;
import com.inmobi.media.L8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ C8 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ A8 c;
    public final /* synthetic */ L8 d;

    public /* synthetic */ b(C8 c8, boolean z, A8 a8, L8 l8) {
        this.a = c8;
        this.b = z;
        this.c = a8;
        this.d = l8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A8.a(this.a, this.b, this.c, this.d);
    }
}
