package z6;

import com.inmobi.media.ic;
import com.inmobi.media.mc;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class m5 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ mc c;

    public /* synthetic */ m5(String str, Map map, mc mcVar) {
        this.a = str;
        this.b = map;
        this.c = mcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ic.c(this.a, this.b, this.c);
    }
}
