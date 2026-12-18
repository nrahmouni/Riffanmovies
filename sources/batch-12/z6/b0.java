package z6;

import android.content.Context;
import com.inmobi.media.G6;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ G6 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ com.inmobi.media.z6 d;

    public /* synthetic */ b0(G6 g6, Context context, String str, com.inmobi.media.z6 z6Var) {
        this.a = g6;
        this.b = context;
        this.c = str;
        this.d = z6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G6.a(this.a, this.b, this.c, this.d);
    }
}
