package b7;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.inmobi.unifiedId.InMobiUnifiedIdService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InMobiUnifiedIdInterface f92a;

    public /* synthetic */ c(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        this.f92a = inMobiUnifiedIdInterface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InMobiUnifiedIdService.b(this.f92a);
    }
}
