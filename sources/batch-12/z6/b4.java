package z6;

import com.inmobi.media.Ya;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b4 implements Runnable {
    public final /* synthetic */ Ya a;
    public final /* synthetic */ String b;

    public /* synthetic */ b4(Ya ya, String str) {
        this.a = ya;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Ya.a(this.a, this.b);
    }
}
