package z6;

import com.inmobi.media.Mc;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h1 implements Runnable {
    public final /* synthetic */ Mc a;
    public final /* synthetic */ Map b;

    public /* synthetic */ h1(Mc mc, Map map) {
        this.a = mc;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mc.b(this.a, this.b);
    }
}
