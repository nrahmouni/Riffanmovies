package ti;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.lang.annotation.Annotation;
import java.util.List;
import wh.p;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class c implements f {
    public final f a;
    public final di.c<?> b;
    public final String c;

    public boolean b() {
        return this.a.b();
    }

    public int c(String str) {
        p.g(str, RewardPlus.NAME);
        return this.a.c(str);
    }

    public f d(int i) {
        return this.a.d(i);
    }

    public int e() {
        return this.a.e();
    }

    public String f(int i) {
        return this.a.f(i);
    }

    public List<Annotation> g(int i) {
        return this.a.g(i);
    }

    public List<Annotation> getAnnotations() {
        return this.a.getAnnotations();
    }

    public h getKind() {
        return this.a.getKind();
    }

    public boolean i(int i) {
        return this.a.i(i);
    }

    public boolean isInline() {
        return this.a.isInline();
    }

    public c(f fVar, di.c<?> cVar) {
        p.g(fVar, "original");
        p.g(cVar, "kClass");
        this.a = fVar;
        this.b = cVar;
        this.c = fVar.h() + '<' + cVar.f() + '>';
    }

    public boolean equals(Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return cVar != null && p.b(this.a, cVar.a) && p.b(cVar.b, this.b);
    }

    public String h() {
        return this.c;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + h().hashCode();
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
