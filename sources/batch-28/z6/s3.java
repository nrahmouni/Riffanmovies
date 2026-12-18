package z6;

import com.inmobi.media.X5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class s3 implements Runnable {
    public final /* synthetic */ X5 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ s3(X5 x5, boolean z, String str) {
        this.a = x5;
        this.b = z;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X5.b(this.a, this.b, this.c);
    }
}
