package z6;

import com.inmobi.media.E5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ E5 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    public /* synthetic */ r(E5 e5, long j, String str, int i, String str2) {
        this.a = e5;
        this.b = j;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        E5.a(this.a, this.b, this.c, this.d, this.e);
    }
}
