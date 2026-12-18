package z6;

import com.inmobi.media.X1;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class r6 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ com.inmobi.media.f5 d;
    public final /* synthetic */ X1 e;

    public /* synthetic */ r6(String str, Map map, boolean z, com.inmobi.media.f5 f5Var, X1 x1) {
        this.a = str;
        this.b = map;
        this.c = z;
        this.d = f5Var;
        this.e = x1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.u2.a(this.a, this.b, this.c, this.d, this.e);
    }
}
