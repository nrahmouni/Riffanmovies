package hi;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c0 {
    public final Object a;
    public final vh.l<Throwable, ih.s> b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return wh.p.b(this.a, c0Var.a) && wh.p.b(this.b, c0Var.b);
    }

    public int hashCode() {
        Object obj = this.a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c0(Object obj, vh.l<? super Throwable, ih.s> lVar) {
        this.a = obj;
        this.b = lVar;
    }
}
