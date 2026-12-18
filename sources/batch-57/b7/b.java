package b7;

import com.inmobi.unifiedId.InMobiUnifiedIdService;
import com.inmobi.unifiedId.InMobiUserDataModel;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InMobiUserDataModel f91a;

    public /* synthetic */ b(InMobiUserDataModel inMobiUserDataModel) {
        this.f91a = inMobiUserDataModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InMobiUnifiedIdService.a(this.f91a);
    }
}
