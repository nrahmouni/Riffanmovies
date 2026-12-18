package ki;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.StateFlowImpl;
import mi.d0;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r {
    public static final d0 a = new d0("NONE");
    public static final d0 b = new d0("PENDING");

    public static final <T> b<T> d(q<? extends T> qVar, kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        boolean z = false;
        if (i >= 0 && i < 2) {
            z = true;
        }
        return ((z || i == -2) && bufferOverflow == BufferOverflow.DROP_OLDEST) ? qVar : m.e(qVar, dVar, i, bufferOverflow);
    }

    public static final <T> h<T> a(T t) {
        if (t == null) {
            t = (T) li.l.a;
        }
        return new StateFlowImpl(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void update(h<T> hVar, vh.l<? super T, ? extends T> lVar) {
        Object value;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, lVar.invoke(value)));
    }
}
