package z6;

import com.inmobi.media.Fc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class y implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;

    public /* synthetic */ y(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Fc.a(this.a, this.b);
    }
}
