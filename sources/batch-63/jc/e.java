package jc;

import com.vungle.ads.internal.load.DefaultAdLoader;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ DefaultAdLoader a;
    public final /* synthetic */ Throwable b;

    public /* synthetic */ e(DefaultAdLoader defaultAdLoader, Throwable th) {
        this.a = defaultAdLoader;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultAdLoader.fetchAdMetadata.1.a(this.a, this.b);
    }
}
