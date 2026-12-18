package wh;

import fi.b0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jh.k0;
import kotlin.Pair;

/* JADX INFO: compiled from: ClassReference.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g implements di.c<Object>, f {
    public static final a b = new a(null);
    public static final Map<Class<? extends ih.e<?>>, Integer> c;
    public static final HashMap<String, String> d;
    public static final HashMap<String, String> e;
    public static final HashMap<String, String> f;
    public static final Map<String, String> g;
    public final Class<?> a;

    /* JADX INFO: compiled from: ClassReference.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final String a(Class<?> cls) {
            String str;
            p.g(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (!cls.isArray()) {
                String str3 = (String) g.f.get(cls.getName());
                return str3 == null ? cls.getCanonicalName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) g.f.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            return str2 == null ? "kotlin.Array" : str2;
        }

        public final String b(Class<?> cls) {
            String str;
            p.g(cls, "jClass");
            String str2 = null;
            if (!cls.isAnonymousClass()) {
                if (cls.isLocalClass()) {
                    String simpleName = cls.getSimpleName();
                    Method enclosingMethod = cls.getEnclosingMethod();
                    if (enclosingMethod != null) {
                        p.d(simpleName);
                        String strT0 = b0.T0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                        if (strT0 != null) {
                            return strT0;
                        }
                    }
                    Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                    if (enclosingConstructor == null) {
                        p.d(simpleName);
                        return b0.S0(simpleName, '$', null, 2, null);
                    }
                    p.d(simpleName);
                    return b0.T0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
                }
                if (!cls.isArray()) {
                    String str3 = (String) g.g.get(cls.getName());
                    return str3 == null ? cls.getSimpleName() : str3;
                }
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) g.g.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                if (str2 == null) {
                    return "Array";
                }
            }
            return str2;
        }

        public final boolean c(Object obj, Class<?> cls) {
            p.g(cls, "jClass");
            Map map = g.c;
            p.e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(cls);
            if (num != null) {
                return w.i(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = uh.a.b(uh.a.c(cls));
            }
            return cls.isInstance(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 0;
        List listK = jh.s.k(new Class[]{vh.a.class, vh.l.class, vh.p.class, vh.q.class, vh.r.class, vh.s.class, vh.t.class, vh.u.class, vh.v.class, vh.w.class, vh.b.class, vh.c.class, vh.d.class, vh.e.class, vh.f.class, vh.g.class, vh.h.class, vh.i.class, vh.j.class, vh.k.class, vh.m.class, vh.n.class, vh.o.class});
        ArrayList arrayList = new ArrayList(jh.t.r(listK, 10));
        for (Object obj : listK) {
            int i2 = i + 1;
            if (i < 0) {
                jh.s.q();
            }
            arrayList.add(ih.i.a((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        c = kotlin.collections.a.v(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        d = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        e = map2;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        p.f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            p.d(str);
            sb.append(b0.W0(str, '.', null, 2, null));
            sb.append("CompanionObject");
            Pair pairA = ih.i.a(sb.toString(), str + ".Companion");
            map3.put(pairA.getFirst(), pairA.getSecond());
        }
        for (Map.Entry<Class<? extends ih.e<?>>, Integer> entry : c.entrySet()) {
            map3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(k0.e(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            p.d(str2);
            linkedHashMap.put(key, b0.W0(str2, '.', null, 2, null));
        }
        g = linkedHashMap;
    }

    public g(Class<?> cls) {
        p.g(cls, "jClass");
        this.a = cls;
    }

    public Class<?> a() {
        return this.a;
    }

    public String b() {
        return b.a(a());
    }

    public boolean e(Object obj) {
        return b.c(obj, a());
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && p.b(uh.a.b(this), uh.a.b((di.c) obj));
    }

    public String f() {
        return b.b(a());
    }

    public String toString() {
        return a() + " (Kotlin reflection is not available)";
    }

    public int hashCode() {
        return uh.a.b(this).hashCode();
    }
}
