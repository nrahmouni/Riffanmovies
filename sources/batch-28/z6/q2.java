package z6;

import android.view.ViewGroup;
import com.inmobi.media.H7;
import com.inmobi.media.Q7;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class q2 implements Runnable {
    public final /* synthetic */ Q7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ H7 e;

    public /* synthetic */ q2(Q7 q7, int i, ViewGroup viewGroup, ViewGroup viewGroup2, H7 h7) {
        this.a = q7;
        this.b = i;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.e = h7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q7.a(this.a, this.b, this.c, this.d, this.e);
    }
}
