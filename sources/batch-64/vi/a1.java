package vi;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: CollectionDescriptors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a1 implements ti.f {
    public final String a;
    public final ti.f b;
    public final ti.f c;
    public final int d;

    public a1(String str, ti.f fVar, ti.f fVar2) {
        this.a = str;
        this.b = fVar;
        this.c = fVar2;
        this.d = 2;
    }

    public /* synthetic */ a1(String str, ti.f fVar, ti.f fVar2, wh.i iVar) {
        this(str, fVar, fVar2);
    }

    public ti.f d(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 == 0) {
                return this.b;
            }
            if (i2 == 1) {
                return this.c;
            }
            throw new IllegalStateException("Unreached".toString());
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + h() + " expects only non-negative indices").toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return wh.p.b(h(), a1Var.h()) && wh.p.b(this.b, a1Var.b) && wh.p.b(this.c, a1Var.c);
    }

    public boolean i(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + h() + " expects only non-negative indices").toString());
    }

    public int c(String str) {
        wh.p.g(str, "name");
        Integer numQ = fi.x.q(str);
        if (numQ != null) {
            return numQ.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    public int e() {
        return this.d;
    }

    public List<Annotation> g(int i) {
        if (i >= 0) {
            return jh.s.h();
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + h() + " expects only non-negative indices").toString());
    }

    public ti.h getKind() {
        return ti.i.c.a;
    }

    public String h() {
        return this.a;
    }

    public String toString() {
        return h() + '(' + this.b + ", " + this.c + ')';
    }

    public boolean b() {
        return ti.f.a.c(this);
    }

    public String f(int i) {
        return String.valueOf(i);
    }

    public List<Annotation> getAnnotations() {
        return ti.f.a.a(this);
    }

    public int hashCode() {
        return (((h().hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public boolean isInline() {
        return ti.f.a.b(this);
    }
}
