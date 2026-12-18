package vi;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class q1 implements ti.f {
    public final String a;
    public final ti.e b;

    public int e() {
        return 0;
    }

    public q1(String str, ti.e eVar) {
        wh.p.g(str, "serialName");
        wh.p.g(eVar, "kind");
        this.a = str;
        this.b = eVar;
    }

    public final Void a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public int c(String str) {
        wh.p.g(str, "name");
        a();
        throw new KotlinNothingValueException();
    }

    public String h() {
        return this.a;
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public ti.e getKind() {
        return this.b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + h() + ')';
    }

    public boolean b() {
        return ti.f.a.c(this);
    }

    public ti.f d(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    public String f(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    public List<Annotation> g(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    public List<Annotation> getAnnotations() {
        return ti.f.a.a(this);
    }

    public boolean i(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    public boolean isInline() {
        return ti.f.a.b(this);
    }
}
