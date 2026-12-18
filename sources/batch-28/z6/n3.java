package z6;

import com.inmobi.media.X5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class n3 implements Runnable {
    public final /* synthetic */ X5 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ n3(X5 x5, String str, String str2) {
        this.a = x5;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X5.d(this.a, this.b, this.c);
    }
}
