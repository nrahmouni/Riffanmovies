package z6;

import com.inmobi.media.Kc;
import com.inmobi.media.l9;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class l5 implements Runnable {
    public final /* synthetic */ l9 a;
    public final /* synthetic */ com.inmobi.media.g4 b;
    public final /* synthetic */ com.inmobi.media.f4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;
    public final /* synthetic */ Kc h;
    public final /* synthetic */ boolean i;

    public /* synthetic */ l5(l9 l9Var, com.inmobi.media.g4 g4Var, com.inmobi.media.f4 f4Var, int i, String str, int i2, long j, Kc kc, boolean z) {
        this.a = l9Var;
        this.b = g4Var;
        this.c = f4Var;
        this.d = i;
        this.e = str;
        this.f = i2;
        this.g = j;
        this.h = kc;
        this.i = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.i4.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }
}
