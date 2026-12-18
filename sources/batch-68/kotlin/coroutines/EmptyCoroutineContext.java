package kotlin.coroutines;

import io.bidmachine.ads.networks.gam_dynamic.GAMConfig;
import java.io.Serializable;
import vh.p;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class EmptyCoroutineContext implements d, Serializable {
    public static final EmptyCoroutineContext INSTANCE = new EmptyCoroutineContext();
    private static final long serialVersionUID = 0;

    private EmptyCoroutineContext() {
    }

    public <R> R fold(R r, p<? super R, ? super d.b, ? extends R> pVar) {
        wh.p.g(pVar, "operation");
        return r;
    }

    public <E extends d.b> E get(d.c<E> cVar) {
        wh.p.g(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public d minusKey(d.c<?> cVar) {
        wh.p.g(cVar, "key");
        return this;
    }

    public d plus(d dVar) {
        wh.p.g(dVar, GAMConfig.KEY_CONTEXT);
        return dVar;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    private final Object readResolve() {
        return INSTANCE;
    }
}
