package z6;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.Mc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g1 implements Runnable {
    public final /* synthetic */ Mc a;
    public final /* synthetic */ InMobiAdRequestStatus b;

    public /* synthetic */ g1(Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        this.a = mc;
        this.b = inMobiAdRequestStatus;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mc.a(this.a, this.b);
    }
}
