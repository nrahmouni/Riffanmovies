package z6;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.P1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class u1 implements Runnable {
    public final /* synthetic */ P1 a;
    public final /* synthetic */ AdMetaInfo b;

    public /* synthetic */ u1(P1 p1, AdMetaInfo adMetaInfo) {
        this.a = p1;
        this.b = adMetaInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P1.z(this.a, this.b);
    }
}
