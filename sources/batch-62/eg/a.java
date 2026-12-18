package eg;

import io.bidmachine.util.network.NetworkRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ NetworkRequest a;

    public /* synthetic */ a(NetworkRequest networkRequest) {
        this.a = networkRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkRequest.a(this.a);
    }
}
