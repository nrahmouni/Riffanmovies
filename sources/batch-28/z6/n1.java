package z6;

import android.content.Context;
import com.inmobi.media.N3;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class n1 implements Runnable {
    public final /* synthetic */ Map a;
    public final /* synthetic */ Context b;

    public /* synthetic */ n1(Map map, Context context) {
        this.a = map;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N3.a(this.a, this.b);
    }
}
