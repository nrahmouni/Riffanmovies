package z6;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.hd;
import com.inmobi.media.id;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class k5 implements Runnable {
    public final /* synthetic */ com.inmobi.media.h a;
    public final /* synthetic */ AdConfig b;
    public final /* synthetic */ id c;
    public final /* synthetic */ com.inmobi.media.f5 d;

    public /* synthetic */ k5(com.inmobi.media.h hVar, AdConfig adConfig, id idVar, com.inmobi.media.f5 f5Var) {
        this.a = hVar;
        this.b = adConfig;
        this.c = idVar;
        this.d = f5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hd.b(this.a, this.b, this.c, this.d);
    }
}
