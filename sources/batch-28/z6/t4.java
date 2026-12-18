package z6;

import android.view.ViewGroup;
import com.inmobi.media.d8;
import com.inmobi.media.j8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class t4 implements Runnable {
    public final /* synthetic */ d8 a;
    public final /* synthetic */ j8 b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ t4(d8 d8Var, j8 j8Var, ViewGroup viewGroup) {
        this.a = d8Var;
        this.b = j8Var;
        this.c = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d8.a(this.a, this.b, this.c);
    }
}
