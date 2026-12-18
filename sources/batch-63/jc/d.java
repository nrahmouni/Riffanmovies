package jc;

import com.vungle.ads.internal.load.DefaultAdLoader;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.Response;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ DefaultAdLoader a;
    public final /* synthetic */ Placement b;
    public final /* synthetic */ Response c;

    public /* synthetic */ d(DefaultAdLoader defaultAdLoader, Placement placement, Response response) {
        this.a = defaultAdLoader;
        this.b = placement;
        this.c = response;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultAdLoader.fetchAdMetadata.1.b(this.a, this.b, this.c);
    }
}
