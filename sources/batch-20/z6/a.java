package z6;

import com.inmobi.media.A;
import com.inmobi.media.E1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ E1 b;

    public /* synthetic */ a(int i, E1 e1) {
        this.a = i;
        this.b = e1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A.b(this.a, this.b);
    }
}
