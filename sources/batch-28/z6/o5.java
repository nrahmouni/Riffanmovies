package z6;

import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class o5 implements Runnable {
    public final /* synthetic */ Map a;
    public final /* synthetic */ com.inmobi.media.h6 b;

    public /* synthetic */ o5(Map map, com.inmobi.media.h6 h6Var) {
        this.a = map;
        this.b = h6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.l6.a(this.a, this.b);
    }
}
