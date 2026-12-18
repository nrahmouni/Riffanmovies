package q1;

import com.facebook.GraphRequest;
import com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ GraphRequest a;

    public /* synthetic */ c(GraphRequest graphRequest) {
        this.a = graphRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppEventsConversionsAPITransformerWebRequests.a(this.a);
    }
}
