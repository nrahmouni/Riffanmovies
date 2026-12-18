package z6;

import com.inmobi.media.pb;
import com.inmobi.media.qb;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class v5 implements Runnable {
    public final /* synthetic */ pb a;
    public final /* synthetic */ qb b;

    public /* synthetic */ v5(pb pbVar, qb qbVar) {
        this.a = pbVar;
        this.b = qbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pb.a(this.a, this.b);
    }
}
