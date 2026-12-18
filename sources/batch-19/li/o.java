package li;

import ki.q;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class o extends SharedFlowImpl<Integer> implements q<Integer> {
    /* JADX INFO: renamed from: Y, reason: from bridge method before code generation */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) L()).intValue());
        }
        return numValueOf;
    }

    public final boolean Z(int i) {
        boolean zC;
        synchronized (this) {
            zC = c(Integer.valueOf(((Number) L()).intValue() + i));
        }
        return zC;
    }

    public o(int i) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        c(Integer.valueOf(i));
    }
}
