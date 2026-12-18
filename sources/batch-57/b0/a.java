package b0;

import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.communicator.MessagingServiceImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommunicatorMessageImpl f90a;

    public /* synthetic */ a(CommunicatorMessageImpl communicatorMessageImpl) {
        this.f90a = communicatorMessageImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessagingServiceImpl.d(this.f90a);
    }
}
