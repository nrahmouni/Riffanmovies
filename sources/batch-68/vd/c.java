package vd;

import io.bidmachine.media3.common.util.NetworkTypeObserver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ NetworkTypeObserver a;
    public final /* synthetic */ NetworkTypeObserver.Listener b;

    public /* synthetic */ c(NetworkTypeObserver networkTypeObserver, NetworkTypeObserver.Listener listener) {
        this.a = networkTypeObserver;
        this.b = listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkTypeObserver.a(this.a, this.b);
    }
}
