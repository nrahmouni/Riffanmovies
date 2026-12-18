package kotlin.jvm.internal;

import java.io.Serializable;
import wh.m;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: Lambda.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class Lambda<R> implements m<R>, Serializable {
    private final int arity;

    public int getArity() {
        return this.arity;
    }

    public Lambda(int i) {
        this.arity = i;
    }

    public String toString() {
        String strI = s.i(this);
        p.f(strI, "renderLambdaToString(...)");
        return strI;
    }
}
