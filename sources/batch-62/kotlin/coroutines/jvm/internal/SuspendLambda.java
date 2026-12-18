package kotlin.coroutines.jvm.internal;

import mh.c;
import wh.m;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class SuspendLambda extends ContinuationImpl implements m<Object> {
    private final int arity;

    public SuspendLambda(int i2, c<Object> cVar) {
        super(cVar);
        this.arity = i2;
    }

    @Override // wh.m
    public int getArity() {
        return this.arity;
    }

    public SuspendLambda(int i2) {
        this(i2, null);
    }

    public String toString() {
        if (getCompletion() == null) {
            String strJ = s.j(this);
            p.f(strJ, "renderLambdaToString(...)");
            return strJ;
        }
        return super.toString();
    }
}
