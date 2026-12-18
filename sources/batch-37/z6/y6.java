package z6;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.v8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class y6 implements Runnable {
    public final /* synthetic */ v8 a;
    public final /* synthetic */ AdMetaInfo b;

    public /* synthetic */ y6(v8 v8Var, AdMetaInfo adMetaInfo) {
        this.a = v8Var;
        this.b = adMetaInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v8.y(this.a, this.b);
    }
}
