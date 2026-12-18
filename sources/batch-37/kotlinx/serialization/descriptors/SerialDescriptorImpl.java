package kotlinx.serialization.descriptors;

import ih.i;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jh.b0;
import jh.d0;
import jh.t;
import kotlin.b;
import ti.a;
import ti.f;
import ti.h;
import vh.l;
import vi.j1;
import vi.l1;
import vi.n;
import wh.p;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class SerialDescriptorImpl implements f, n {
    public final String a;
    public final h b;
    public final int c;
    public final List<Annotation> d;
    public final Set<String> e;
    public final String[] f;
    public final f[] g;
    public final List<Annotation>[] h;
    public final boolean[] i;
    public final Map<String, Integer> j;
    public final f[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ih.h f0l;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SerialDescriptorImpl) {
            f fVar = (f) obj;
            if (p.b(h(), fVar.h()) && Arrays.equals(this.k, ((SerialDescriptorImpl) obj).k) && e() == fVar.e()) {
                int iE = e();
                int i = 0;
                while (true) {
                    if (i >= iE) {
                        return true;
                    }
                    if (!p.b(d(i).h(), fVar.d(i).h()) || !p.b(d(i).getKind(), fVar.d(i).getKind())) {
                        break;
                    }
                    i++;
                }
            }
        }
        return false;
    }

    public SerialDescriptorImpl(String str, h hVar, int i, List<? extends f> list, a aVar) {
        p.g(str, "serialName");
        p.g(hVar, "kind");
        p.g(list, "typeParameters");
        p.g(aVar, "builder");
        this.a = str;
        this.b = hVar;
        this.c = i;
        this.d = aVar.c();
        this.e = b0.z0(aVar.f());
        Object[] array = aVar.f().toArray(new String[0]);
        p.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        this.f = strArr;
        this.g = j1.b(aVar.e());
        Object[] array2 = aVar.d().toArray(new List[0]);
        p.e(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.h = (List[]) array2;
        this.i = b0.x0(aVar.g());
        Iterable<d0> iterableB0 = jh.n.b0(strArr);
        ArrayList arrayList = new ArrayList(t.r(iterableB0, 10));
        for (d0 d0Var : iterableB0) {
            arrayList.add(i.a(d0Var.b(), Integer.valueOf(d0Var.a())));
        }
        this.j = kotlin.collections.a.v(arrayList);
        this.k = j1.b(list);
        this.f0l = b.b(new vh.a<Integer>() { // from class: kotlinx.serialization.descriptors.SerialDescriptorImpl$_hashCode$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final Integer m1invoke() {
                SerialDescriptorImpl serialDescriptorImpl = this.this$0;
                return Integer.valueOf(l1.a(serialDescriptorImpl, serialDescriptorImpl.k));
            }
        });
    }

    public Set<String> a() {
        return this.e;
    }

    public int c(String str) {
        p.g(str, "name");
        Integer num = this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public f d(int i) {
        return this.g[i];
    }

    public int e() {
        return this.c;
    }

    public String f(int i) {
        return this.f[i];
    }

    public List<Annotation> g(int i) {
        return this.h[i];
    }

    public List<Annotation> getAnnotations() {
        return this.d;
    }

    public h getKind() {
        return this.b;
    }

    public String h() {
        return this.a;
    }

    public boolean i(int i) {
        return this.i[i];
    }

    public final int k() {
        return ((Number) this.f0l.getValue()).intValue();
    }

    public boolean b() {
        return f.a.c(this);
    }

    public int hashCode() {
        return k();
    }

    public boolean isInline() {
        return f.a.b(this);
    }

    public String toString() {
        return b0.f0(ci.i.k(0, e()), ", ", h() + '(', ")", 0, null, new l<Integer, CharSequence>() { // from class: kotlinx.serialization.descriptors.SerialDescriptorImpl.toString.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final CharSequence invoke(int i) {
                return SerialDescriptorImpl.this.f(i) + ": " + SerialDescriptorImpl.this.d(i).h();
            }
        }, 24, null);
    }
}
