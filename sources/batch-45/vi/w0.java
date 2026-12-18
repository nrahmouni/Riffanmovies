package vi;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: CollectionDescriptors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class w0 implements ti.f {
    public final ti.f a;
    public final int b;

    public w0(ti.f fVar) {
        this.a = fVar;
        this.b = 1;
    }

    public /* synthetic */ w0(ti.f fVar, wh.i iVar) {
        this(fVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return wh.p.b(this.a, w0Var.a) && wh.p.b(h(), w0Var.h());
    }

    @Override // ti.f
    public boolean i(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + h() + " expects only non-negative indices").toString());
    }

    @Override // ti.f
    public int c(String str) {
        wh.p.g(str, "name");
        Integer numQ = fi.x.q(str);
        if (numQ != null) {
            return numQ.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid list index");
    }

    @Override // ti.f
    public ti.f d(int i) {
        if (i >= 0) {
            return this.a;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + h() + " expects only non-negative indices").toString());
    }

    @Override // ti.f
    public int e() {
        return this.b;
    }

    @Override // ti.f
    public List<Annotation> g(int i) {
        if (i >= 0) {
            return jh.s.h();
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + h() + " expects only non-negative indices").toString());
    }

    @Override // ti.f
    public ti.h getKind() {
        return ti.i.b.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + h().hashCode();
    }

    public String toString() {
        return h() + '(' + this.a + ')';
    }

    @Override // ti.f
    public boolean b() {
        return ti.f.a.c(this);
    }

    @Override // ti.f
    public String f(int i) {
        return String.valueOf(i);
    }

    @Override // ti.f
    public List<Annotation> getAnnotations() {
        return ti.f.a.a(this);
    }

    @Override // ti.f
    public boolean isInline() {
        return ti.f.a.b(this);
    }
}
