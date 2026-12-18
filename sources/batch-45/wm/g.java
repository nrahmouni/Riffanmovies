package wm;

import android.annotation.SuppressLint;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g {
    public final e<a, Object> a = new e<>();
    public final b b = new b();
    public final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    public final Map<Class<?>, wm.a<?>> d = new HashMap();
    public final int e;
    public int f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    public static final class a implements h {
        public final b a;
        public int b;
        public Class<?> c;

        public void a(int i, Class<?> cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public void offer() {
            this.a.d(this);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }

        public a(b bVar) {
            this.a = bVar;
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    public static final class b extends c<a> {
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public a a() {
            return new a(this);
        }

        public a f(int i, Class<?> cls) {
            a aVar = (a) c();
            aVar.a(i, cls);
            return aVar;
        }
    }

    public synchronized void a() {
        d(0);
    }

    public synchronized <T> T e(int i, Class<T> cls) {
        Integer numCeilingKey;
        numCeilingKey = j(cls).ceilingKey(Integer.valueOf(i));
        return (T) i(m(i, numCeilingKey) ? this.b.f(numCeilingKey.intValue(), cls) : this.b.f(i, cls), cls);
    }

    public synchronized <T> void n(T t) {
        Class<?> cls = t.getClass();
        wm.a<T> aVarG = g(cls);
        int arrayLength = aVarG.getArrayLength(t);
        int elementSizeInBytes = aVarG.getElementSizeInBytes() * arrayLength;
        if (l(elementSizeInBytes)) {
            a aVarF = this.b.f(arrayLength, cls);
            this.a.d(aVarF, t);
            NavigableMap<Integer, Integer> navigableMapJ = j(cls);
            Integer num = navigableMapJ.get(Integer.valueOf(aVarF.b));
            Integer numValueOf = Integer.valueOf(aVarF.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapJ.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += elementSizeInBytes;
            c();
        }
    }

    public final void c() {
        d(this.e);
    }

    @SuppressLint({"RestrictedApi"})
    public final void d(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            wm.a aVarF = f(objF);
            this.f -= aVarF.getArrayLength(objF) * aVarF.getElementSizeInBytes();
            b(aVarF.getArrayLength(objF), objF.getClass());
            if (Log.isLoggable(aVarF.getTag(), 2)) {
                Log.v(aVarF.getTag(), "evicted: " + aVarF.getArrayLength(objF));
            }
        }
    }

    public final <T> wm.a<T> g(Class<T> cls) {
        wm.a<T> dVar = (wm.a) this.d.get(cls);
        if (dVar == null) {
            if (cls.equals(int[].class)) {
                dVar = new f<>();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                dVar = new d<>();
            }
            this.d.put(cls, dVar);
        }
        return dVar;
    }

    public final <T> T h(a aVar) {
        return (T) this.a.a(aVar);
    }

    public final NavigableMap<Integer, Integer> j(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    public final boolean k() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    public final boolean l(int i) {
        return i <= this.e / 2;
    }

    public final boolean m(int i, Integer num) {
        return num != null && (k() || num.intValue() <= i * 8);
    }

    public g(int i) {
        this.e = i;
    }

    public final void b(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapJ = j(cls);
        Integer num = navigableMapJ.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapJ.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapJ.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final <T> wm.a<T> f(T t) {
        return g(t.getClass());
    }

    public final <T> T i(a aVar, Class<T> cls) {
        wm.a aVarG = g(cls);
        T t = (T) h(aVar);
        if (t != null) {
            this.f -= aVarG.getArrayLength(t) * aVarG.getElementSizeInBytes();
            b(aVarG.getArrayLength(t), cls);
        }
        if (t == null) {
            if (Log.isLoggable(aVarG.getTag(), 2)) {
                Log.v(aVarG.getTag(), "Allocated " + aVar.b + " bytes");
            }
            return (T) aVarG.newArray(aVar.b);
        }
        return t;
    }
}
