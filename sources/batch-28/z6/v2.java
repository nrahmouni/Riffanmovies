package z6;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.S5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class v2 implements Runnable {
    public final /* synthetic */ S5 a;
    public final /* synthetic */ AdMetaInfo b;

    public /* synthetic */ v2(S5 s5, AdMetaInfo adMetaInfo) {
        this.a = s5;
        this.b = adMetaInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S5.A(this.a, this.b);
    }
}
