package z6;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.C1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ C1 a;
    public final /* synthetic */ AdMetaInfo b;

    public /* synthetic */ f(C1 c1, AdMetaInfo adMetaInfo) {
        this.a = c1;
        this.b = adMetaInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1.b(this.a, this.b);
    }
}
