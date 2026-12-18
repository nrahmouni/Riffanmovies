package z6;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.Mc;
import com.inmobi.media.Q0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class l1 implements Runnable {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ Mc b;
    public final /* synthetic */ InMobiAdRequestStatus c;

    public /* synthetic */ l1(Q0 q0, Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        this.a = q0;
        this.b = mc;
        this.c = inMobiAdRequestStatus;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mc.a(this.a, this.b, this.c);
    }
}
