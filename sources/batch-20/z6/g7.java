package z6;

import android.view.ViewGroup;
import com.inmobi.media.Nd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g7 implements Runnable {
    public final /* synthetic */ com.inmobi.media.x2 a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ Nd c;

    public /* synthetic */ g7(com.inmobi.media.x2 x2Var, ViewGroup viewGroup, Nd nd) {
        this.a = x2Var;
        this.b = viewGroup;
        this.c = nd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.x2.a(this.a, this.b, this.c);
    }
}
