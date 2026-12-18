package ki;

import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends li.c<SharedFlowImpl<?>> {
    public long a = -1L;
    public mh.c<? super ih.s> b;

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public boolean a(SharedFlowImpl<?> sharedFlowImpl) {
        if (this.a >= 0) {
            return false;
        }
        this.a = sharedFlowImpl.X();
        return true;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public mh.c<ih.s>[] b(SharedFlowImpl<?> sharedFlowImpl) {
        long j2 = this.a;
        this.a = -1L;
        this.b = null;
        return sharedFlowImpl.W(j2);
    }
}
