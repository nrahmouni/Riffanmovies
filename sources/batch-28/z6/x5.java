package z6;

import com.inmobi.media.pa;
import com.inmobi.media.qa;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class x5 implements Runnable {
    public final /* synthetic */ vh.l a;
    public final /* synthetic */ pa b;

    public /* synthetic */ x5(vh.l lVar, pa paVar) {
        this.a = lVar;
        this.b = paVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qa.a(this.a, this.b);
    }
}
