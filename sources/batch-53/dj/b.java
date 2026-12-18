package dj;

import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* JADX INFO: compiled from: DanmakuFilters.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b {
    public final Exception a = new Exception("not suuport this filter tag");
    public final Map<String, e<?>> b = Collections.synchronizedSortedMap(new TreeMap());
    public final Map<String, e<?>> c = Collections.synchronizedSortedMap(new TreeMap());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e<?>[] f75d = new e[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e<?>[] f76e = new e[0];

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static abstract class a<T> implements e<T> {
        @Override // dj.b.e
        public void clear() {
        }
    }

    /* JADX INFO: renamed from: dj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class C0003b extends a<Void> {
        public final ej.k a = new fj.e(4);
        public final LinkedHashMap<String, ej.c> b = new LinkedHashMap<>();
        public final ej.k c = new fj.e(4);

        /* JADX INFO: renamed from: dj.b$b$a */
        /* JADX INFO: compiled from: DanmakuFilters.java */
        public class a extends ej.k.c<ej.c> {
            public long a = kj.b.b();
            public final /* synthetic */ long b;

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                try {
                    if (kj.b.b() - this.a <= this.b && cVar.v()) {
                        return 2;
                    }
                    return 1;
                } catch (Exception unused) {
                }
            }

            public a(long j) {
                this.b = j;
            }
        }

        public synchronized boolean c(ej.c cVar, int i, int i2, ej.e eVar, boolean z) {
            d(this.a, 2L);
            d(this.c, 2L);
            e(this.b, 3);
            if (this.a.d(cVar) && !cVar.r()) {
                return true;
            }
            if (this.c.d(cVar)) {
                return false;
            }
            if (!this.b.containsKey(cVar.c)) {
                this.b.put(String.valueOf(cVar.c), cVar);
                this.c.a(cVar);
                return false;
            }
            this.b.put(String.valueOf(cVar.c), cVar);
            this.a.f(cVar);
            this.a.a(cVar);
            return true;
        }

        public synchronized void f() {
            this.c.clear();
            this.a.clear();
            this.b.clear();
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public void a(Void r1) {
        }

        public final void d(ej.k kVar, long j) {
            kVar.c(new a(j));
        }

        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean zC = c(cVar, i, i2, eVar, z);
            if (zC) {
                cVar.F |= TsExtractor.TS_STREAM_TYPE_DC2_H262;
            }
            return zC;
        }

        @Override // dj.b.a, dj.b.e
        public void clear() {
            f();
        }

        public final void e(LinkedHashMap<String, ej.c> linkedHashMap, int i) {
            Iterator<Map.Entry<String, ej.c>> it = linkedHashMap.entrySet().iterator();
            long jB = kj.b.b();
            while (it.hasNext()) {
                try {
                    if (it.next().getValue().v()) {
                        it.remove();
                        if (kj.b.b() - jB > i) {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class d extends a<Boolean> {
        public Boolean a = Boolean.FALSE;

        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = this.a.booleanValue() && cVar.C;
            if (z2) {
                cVar.F |= 64;
            }
            return z2;
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void a(Boolean bool) {
            this.a = bool;
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public interface e<T> {
        void a(T t);

        boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext);

        void clear();
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class f extends a<Map<Integer, Integer>> {
        public Map<Integer, Integer> a;

        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Integer> map = this.a;
            boolean z2 = false;
            if (map != null) {
                Integer num = map.get(Integer.valueOf(cVar.getType()));
                if (num != null && i >= num.intValue()) {
                    z2 = true;
                }
                if (z2) {
                    cVar.F |= 256;
                }
            }
            return z2;
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void a(Map<Integer, Integer> map) {
            this.a = map;
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class g extends a<Map<Integer, Boolean>> {
        public Map<Integer, Boolean> a;

        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Boolean> map = this.a;
            boolean z2 = false;
            if (map != null) {
                Boolean bool = map.get(Integer.valueOf(cVar.getType()));
                if (bool != null && bool.booleanValue() && z) {
                    z2 = true;
                }
                if (z2) {
                    cVar.F |= 512;
                }
            }
            return z2;
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void a(Map<Integer, Boolean> map) {
            this.a = map;
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class h extends a<Integer> {
        public int a = -1;
        public ej.c b = null;
        public float c = 1.0f;

        @Override // dj.b.e
        public synchronized boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean zC;
            zC = c(cVar, i, i2, eVar, z, danmakuContext);
            if (zC) {
                cVar.F |= 2;
            }
            return zC;
        }

        public synchronized void d() {
            this.b = null;
        }

        public final boolean c(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            if (this.a > 0 && cVar.getType() == 1) {
                ej.c cVar2 = this.b;
                if (cVar2 != null && !cVar2.v()) {
                    long jB = cVar.b() - this.b.b();
                    ej.f fVar = danmakuContext.y.g;
                    if ((jB >= 0 && fVar != null && jB < fVar.c * this.c) || i > this.a) {
                        return true;
                    }
                    this.b = cVar;
                    return false;
                }
                this.b = cVar;
            }
            return false;
        }

        @Override // dj.b.a, dj.b.e
        public void clear() {
            d();
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public void a(Integer num) {
            d();
            if (num != null && num.intValue() != this.a) {
                int iIntValue = num.intValue() + (num.intValue() / 5);
                this.a = iIntValue;
                this.c = 1.0f / iIntValue;
            }
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class i extends a<List<Integer>> {
        public List<Integer> a = new ArrayList();

        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = (cVar == null || this.a.contains(Integer.valueOf(cVar.f))) ? false : true;
            if (z2) {
                cVar.F |= 8;
            }
            return z2;
        }

        public final void c(Integer num) {
            if (this.a.contains(num)) {
                return;
            }
            this.a.add(num);
        }

        public void d() {
            this.a.clear();
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public void a(List<Integer> list) {
            d();
            if (list != null) {
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    c(it.next());
                }
            }
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class j extends a<List<Integer>> {
        public final List<Integer> a = Collections.synchronizedList(new ArrayList());

        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = cVar != null && this.a.contains(Integer.valueOf(cVar.getType()));
            if (z2) {
                cVar.F = 1 | cVar.F;
            }
            return z2;
        }

        public void c(Integer num) {
            if (this.a.contains(num)) {
                return;
            }
            this.a.add(num);
        }

        public void d() {
            this.a.clear();
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public void a(List<Integer> list) {
            d();
            if (list != null) {
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    c(it.next());
                }
            }
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static abstract class k<T> extends a<List<T>> {
        public List<T> a = new ArrayList();

        public final void c(T t) {
            if (this.a.contains(t)) {
                return;
            }
            this.a.add(t);
        }

        public void d() {
            this.a.clear();
        }

        @Override // dj.b.e
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public void a(List<T> list) {
            d();
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c(it.next());
                }
            }
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class l extends k<String> {
        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = cVar != null && this.a.contains(cVar.B);
            if (z2) {
                cVar.F |= 32;
            }
            return z2;
        }
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class m extends k<Integer> {
        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = cVar != null && this.a.contains(Integer.valueOf(cVar.A));
            if (z2) {
                cVar.F |= 16;
            }
            return z2;
        }
    }

    public void b(ej.c cVar, int i2, int i3, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
        for (e<?> eVar2 : this.f75d) {
            if (eVar2 != null) {
                boolean zB = eVar2.b(cVar, i2, i3, eVar, z, danmakuContext);
                cVar.G = danmakuContext.w.c;
                if (zB) {
                    return;
                }
            }
        }
    }

    public boolean c(ej.c cVar, int i2, int i3, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
        for (e<?> eVar2 : this.f76e) {
            if (eVar2 != null) {
                boolean zB = eVar2.b(cVar, i2, i3, eVar, z, danmakuContext);
                cVar.G = danmakuContext.w.c;
                if (zB) {
                    return true;
                }
            }
        }
        return false;
    }

    public e<?> e(String str) {
        return f(str, true);
    }

    public e<?> f(String str, boolean z) {
        if (str == null) {
            g();
            return null;
        }
        e<?> gVar = this.b.get(str);
        if (gVar == null) {
            if ("1010_Filter".equals(str)) {
                gVar = new j();
            } else if ("1011_Filter".equals(str)) {
                gVar = new h();
            } else if ("1012_Filter".equals(str)) {
                gVar = new c();
            } else if ("1013_Filter".equals(str)) {
                gVar = new i();
            } else if ("1014_Filter".equals(str)) {
                gVar = new m();
            } else if ("1015_Filter".equals(str)) {
                gVar = new l();
            } else if ("1016_Filter".equals(str)) {
                gVar = new d();
            } else if ("1017_Filter".equals(str)) {
                gVar = new C0003b();
            } else if ("1018_Filter".equals(str)) {
                gVar = new f();
            } else if ("1019_Filter".equals(str)) {
                gVar = new g();
            }
        }
        if (gVar == null) {
            g();
            return null;
        }
        gVar.a(null);
        if (z) {
            this.b.put(str, gVar);
            this.f75d = (e[]) this.b.values().toArray(this.f75d);
        } else {
            this.c.put(str, gVar);
            this.f76e = (e[]) this.c.values().toArray(this.f76e);
        }
        return gVar;
    }

    public void h(String str) {
        i(str, true);
    }

    /* JADX INFO: compiled from: DanmakuFilters.java */
    public static class c extends a<Object> {
        public long a = 20L;

        public final synchronized boolean c(ej.c cVar, int i, int i2, ej.e eVar, boolean z) {
            if (eVar != null) {
                if (cVar.r()) {
                    return kj.b.b() - eVar.a >= this.a;
                }
            }
            return false;
        }

        public synchronized void d() {
        }

        @Override // dj.b.e
        public void a(Object obj) {
            d();
        }

        @Override // dj.b.e
        public boolean b(ej.c cVar, int i, int i2, ej.e eVar, boolean z, DanmakuContext danmakuContext) {
            boolean zC = c(cVar, i, i2, eVar, z);
            if (zC) {
                cVar.F |= 4;
            }
            return zC;
        }

        @Override // dj.b.a, dj.b.e
        public void clear() {
            d();
        }
    }

    public void a() {
        for (e<?> eVar : this.f75d) {
            if (eVar != null) {
                eVar.clear();
            }
        }
        for (e<?> eVar2 : this.f76e) {
            if (eVar2 != null) {
                eVar2.clear();
            }
        }
    }

    public e<?> d(String str, boolean z) {
        e<?> eVar = (z ? this.b : this.c).get(str);
        return eVar == null ? f(str, z) : eVar;
    }

    public final void g() {
        try {
            throw this.a;
        } catch (Exception unused) {
        }
    }

    public void i(String str, boolean z) {
        e<?> eVarRemove = (z ? this.b : this.c).remove(str);
        if (eVarRemove != null) {
            eVarRemove.clear();
            if (z) {
                this.f75d = (e[]) this.b.values().toArray(this.f75d);
            } else {
                this.f76e = (e[]) this.c.values().toArray(this.f76e);
            }
        }
    }
}
