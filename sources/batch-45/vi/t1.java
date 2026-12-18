package vi;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class t1 implements ti.f, n {
    public final ti.f a;
    public final String b;
    public final Set<String> c;

    @Override // ti.f
    public boolean b() {
        return true;
    }

    @Override // ti.f
    public int c(String str) {
        wh.p.g(str, "name");
        return this.a.c(str);
    }

    @Override // ti.f
    public ti.f d(int i) {
        return this.a.d(i);
    }

    @Override // ti.f
    public int e() {
        return this.a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t1) && wh.p.b(this.a, ((t1) obj).a);
    }

    @Override // ti.f
    public String f(int i) {
        return this.a.f(i);
    }

    @Override // ti.f
    public List<Annotation> g(int i) {
        return this.a.g(i);
    }

    @Override // ti.f
    public List<Annotation> getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // ti.f
    public ti.h getKind() {
        return this.a.getKind();
    }

    @Override // ti.f
    public boolean i(int i) {
        return this.a.i(i);
    }

    @Override // ti.f
    public boolean isInline() {
        return this.a.isInline();
    }

    public t1(ti.f fVar) {
        wh.p.g(fVar, "original");
        this.a = fVar;
        this.b = fVar.h() + '?';
        this.c = j1.a(fVar);
    }

    public Set<String> a() {
        return this.c;
    }

    @Override // ti.f
    public String h() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final ti.f j() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
