package z6;

import com.inmobi.media.qa;
import com.inmobi.media.wa;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class w5 implements Runnable {
    public final /* synthetic */ vh.l a;
    public final /* synthetic */ wa b;

    public /* synthetic */ w5(vh.l lVar, wa waVar) {
        this.a = lVar;
        this.b = waVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qa.a(this.a, this.b);
    }
}
