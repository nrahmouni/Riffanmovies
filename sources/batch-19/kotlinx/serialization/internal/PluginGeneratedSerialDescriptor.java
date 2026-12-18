package kotlinx.serialization.internal;

import ih.h;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jh.b0;
import jh.s;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlin.collections.a;
import ti.f;
import ti.i;
import vh.l;
import vi.g0;
import vi.j1;
import vi.l1;
import vi.m1;
import vi.n;
import wh.p;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class PluginGeneratedSerialDescriptor implements f, n {
    public final String a;
    public final g0<?> b;
    public final int c;
    public int d;
    public final String[] e;
    public final List<Annotation>[] f;
    public List<Annotation> g;
    public final boolean[] h;
    public Map<String, Integer> i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f36j;
    public final h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f37l;

    public PluginGeneratedSerialDescriptor(String str, g0<?> g0Var, int i) {
        p.g(str, "serialName");
        this.a = str;
        this.b = g0Var;
        this.c = i;
        this.d = -1;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.h = new boolean[i3];
        this.i = a.h();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f36j = b.a(lazyThreadSafetyMode, new vh.a<ri.b<?>[]>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$childSerializers$2
            {
                super(0);
            }

            public final ri.b<?>[] invoke() {
                ri.b<?>[] bVarArrChildSerializers;
                g0 g0Var2 = this.this$0.b;
                return (g0Var2 == null || (bVarArrChildSerializers = g0Var2.childSerializers()) == null) ? m1.a : bVarArrChildSerializers;
            }
        });
        this.k = b.a(lazyThreadSafetyMode, new vh.a<f[]>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$typeParameterDescriptors$2
            {
                super(0);
            }

            public final f[] invoke() {
                ArrayList arrayList;
                ri.b[] bVarArrTypeParametersSerializers;
                g0 g0Var2 = this.this$0.b;
                if (g0Var2 == null || (bVarArrTypeParametersSerializers = g0Var2.typeParametersSerializers()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(bVarArrTypeParametersSerializers.length);
                    for (ri.b bVar : bVarArrTypeParametersSerializers) {
                        arrayList.add(bVar.getDescriptor());
                    }
                }
                return j1.b(arrayList);
            }
        });
        this.f37l = b.a(lazyThreadSafetyMode, new vh.a<Integer>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$_hashCode$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final Integer m465invoke() {
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.this$0;
                return Integer.valueOf(l1.a(pluginGeneratedSerialDescriptor, pluginGeneratedSerialDescriptor.o()));
            }
        });
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PluginGeneratedSerialDescriptor) {
            f fVar = (f) obj;
            if (p.b(h(), fVar.h()) && Arrays.equals(o(), ((PluginGeneratedSerialDescriptor) obj).o()) && e() == fVar.e()) {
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

    public static /* synthetic */ void l(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        pluginGeneratedSerialDescriptor.k(str, z);
    }

    public Set<String> a() {
        return this.i.keySet();
    }

    public int c(String str) {
        p.g(str, "name");
        Integer num = this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final int e() {
        return this.c;
    }

    public String f(int i) {
        return this.e[i];
    }

    public List<Annotation> g(int i) {
        List<Annotation> list = this.f[i];
        return list == null ? s.h() : list;
    }

    public List<Annotation> getAnnotations() {
        List<Annotation> list = this.g;
        return list == null ? s.h() : list;
    }

    public ti.h getKind() {
        return i.a.a;
    }

    public String h() {
        return this.a;
    }

    public boolean i(int i) {
        return this.h[i];
    }

    public final void k(String str, boolean z) {
        p.g(str, "name");
        String[] strArr = this.e;
        int i = this.d + 1;
        this.d = i;
        strArr[i] = str;
        this.h[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            this.i = m();
        }
    }

    public final Map<String, Integer> m() {
        HashMap map = new HashMap();
        int length = this.e.length;
        for (int i = 0; i < length; i++) {
            map.put(this.e[i], Integer.valueOf(i));
        }
        return map;
    }

    public final ri.b<?>[] n() {
        return (ri.b[]) this.f36j.getValue();
    }

    public final f[] o() {
        return (f[]) this.k.getValue();
    }

    public final int p() {
        return ((Number) this.f37l.getValue()).intValue();
    }

    public String toString() {
        return b0.f0(ci.i.k(0, this.c), ", ", h() + '(', ")", 0, null, new l<Integer, CharSequence>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.toString.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final CharSequence invoke(int i) {
                return PluginGeneratedSerialDescriptor.this.f(i) + ": " + PluginGeneratedSerialDescriptor.this.d(i).h();
            }
        }, 24, null);
    }

    public boolean b() {
        return f.a.c(this);
    }

    public f d(int i) {
        return n()[i].getDescriptor();
    }

    public int hashCode() {
        return p();
    }

    public boolean isInline() {
        return f.a.b(this);
    }

    public /* synthetic */ PluginGeneratedSerialDescriptor(String str, g0 g0Var, int i, int i2, wh.i iVar) {
        this(str, (i2 & 2) != 0 ? null : g0Var, i);
    }
}
