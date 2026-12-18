package z6;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.Mc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j1 implements Runnable {
    public final /* synthetic */ Mc a;
    public final /* synthetic */ AdMetaInfo b;

    public /* synthetic */ j1(Mc mc, AdMetaInfo adMetaInfo) {
        this.a = mc;
        this.b = adMetaInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mc.a(this.a, this.b);
    }
}
