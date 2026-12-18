package androidx.lifecycle;

import wh.l;
import wh.p;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Transformations$sam$androidx_lifecycle_Observer$0 implements Observer, l {
    private final /* synthetic */ vh.l function;

    public Transformations$sam$androidx_lifecycle_Observer$0(vh.l lVar) {
        p.g(lVar, "function");
        this.function = lVar;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof l)) {
            return p.b(getFunctionDelegate(), ((l) obj).getFunctionDelegate());
        }
        return false;
    }

    public final ih.e<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
