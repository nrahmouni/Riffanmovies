package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.d;
import mh.c;
import oh.b;
import wh.p;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final d _context;
    private transient c<Object> intercepted;

    public ContinuationImpl(c<Object> cVar, d dVar) {
        super(cVar);
        this._context = dVar;
    }

    public d getContext() {
        d dVar = this._context;
        p.d(dVar);
        return dVar;
    }

    public final c<Object> intercepted() {
        c cVarInterceptContinuation = this.intercepted;
        if (cVarInterceptContinuation == null) {
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) getContext().get(kotlin.coroutines.c.Z7);
            if (cVar == null || (cVarInterceptContinuation = cVar.interceptContinuation(this)) == null) {
                cVarInterceptContinuation = this;
            }
            this.intercepted = cVarInterceptContinuation;
        }
        return cVarInterceptContinuation;
    }

    public void releaseIntercepted() {
        c<Object> cVar = this.intercepted;
        if (cVar != null && cVar != this) {
            d.b bVar = getContext().get(kotlin.coroutines.c.Z7);
            p.d(bVar);
            ((kotlin.coroutines.c) bVar).releaseInterceptedContinuation(cVar);
        }
        this.intercepted = b.a;
    }

    public ContinuationImpl(c<Object> cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }
}
