package z6;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.B9;
import com.inmobi.media.l9;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ AdConfig.OmidConfig a;
    public final /* synthetic */ int b;
    public final /* synthetic */ l9 c;
    public final /* synthetic */ int d;

    public /* synthetic */ c(AdConfig.OmidConfig omidConfig, int i, l9 l9Var, int i2) {
        this.a = omidConfig;
        this.b = i;
        this.c = l9Var;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B9.a(this.a, this.b, this.c, this.d);
    }
}
