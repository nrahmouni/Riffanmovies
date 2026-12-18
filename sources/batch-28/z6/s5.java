package z6;

import android.os.Handler;
import android.webkit.WebView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class s5 implements Runnable {
    public final /* synthetic */ com.inmobi.media.n2 a;
    public final /* synthetic */ com.inmobi.media.i2 b;
    public final /* synthetic */ Handler c;
    public final /* synthetic */ com.inmobi.media.o2 d;
    public final /* synthetic */ WebView e;

    public /* synthetic */ s5(com.inmobi.media.n2 n2Var, com.inmobi.media.i2 i2Var, Handler handler, com.inmobi.media.o2 o2Var, WebView webView) {
        this.a = n2Var;
        this.b = i2Var;
        this.c = handler;
        this.d = o2Var;
        this.e = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.n2.a(this.a, this.b, this.c, this.d, this.e);
    }
}
