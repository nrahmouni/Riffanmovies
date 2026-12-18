package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.n;
import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: TypeAdapters.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class m {
    public static final r<com.bykv.vk.openvk.preload.a.i> A;
    public static final s B;
    public static final s C;
    private static r<Class> D;
    private static r<BitSet> E;
    private static r<Boolean> F;
    private static r<Number> G;
    private static r<Number> H;
    private static r<Number> I;
    private static r<AtomicInteger> J;
    private static r<AtomicBoolean> K;
    private static r<AtomicIntegerArray> L;
    private static r<Number> M;
    private static r<Character> N;
    private static r<String> O;
    private static r<StringBuilder> P;
    private static r<StringBuffer> Q;
    private static r<URL> R;
    private static r<URI> S;
    private static r<InetAddress> T;
    private static r<UUID> U;
    private static r<Currency> V;
    private static r<Calendar> W;
    private static r<Locale> X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f227a;
    public static final s b;
    public static final r<Boolean> c;
    public static final s d;
    public static final s e;
    public static final s f;
    public static final s g;
    public static final s h;
    public static final s i;
    public static final s j;
    public static final r<Number> k;
    public static final s l;
    public static final s m;
    public static final r<BigDecimal> n;
    public static final r<BigInteger> o;
    public static final s p;
    public static final s q;
    public static final s r;
    public static final s s;
    public static final s t;
    public static final s u;
    public static final s v;
    public static final s w;
    public static final s x;
    public static final s y;
    public static final s z;

    public static <TT> s a(final com.bykv.vk.openvk.preload.a.c.a<TT> aVar, final r<TT> rVar) {
        return new s() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.25
            public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar2) {
                if (aVar2.equals(aVar)) {
                    return rVar;
                }
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.m$30, reason: invalid class name */
    /* JADX INFO: compiled from: TypeAdapters.java */
    public static /* synthetic */ class AnonymousClass30 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f235a;

        static {
            int[] iArr = new int[com.bykv.vk.openvk.preload.a.d.b.values().length];
            f235a = iArr;
            try {
                iArr[com.bykv.vk.openvk.preload.a.d.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f235a[com.bykv.vk.openvk.preload.a.d.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    public static final class a<T extends Enum<T>> extends r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, T> f236a = new HashMap();
        private final Map<T, String> b = new HashMap();

        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
            Enum r3 = (Enum) obj;
            cVar.b(r3 == null ? null : this.b.get(r3));
        }

        public a(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) cls.getField(strName).getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
                    if (bVar != null) {
                        strName = bVar.a();
                        for (String str : bVar.b()) {
                            this.f236a.put(str, t);
                        }
                    }
                    this.f236a.put(strName, t);
                    this.b.put(t, strName);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            return this.f236a.get(aVar.h());
        }
    }

    static {
        r<Class> rVarA = new r<Class>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.1
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
        }.a();
        D = rVarA;
        f227a = a(Class.class, rVarA);
        r<BitSet> rVarA2 = new r<BitSet>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.12
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x002e */
            private static BitSet b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                BitSet bitSet = new BitSet();
                aVar.a();
                com.bykv.vk.openvk.preload.a.d.b bVarF = aVar.f();
                int i2 = 0;
                while (bVarF != com.bykv.vk.openvk.preload.a.d.b.END_ARRAY) {
                    int i3 = AnonymousClass30.f235a[bVarF.ordinal()];
                    boolean zI = true;
                    if (i3 != 1) {
                        if (i3 == 2) {
                            zI = aVar.i();
                        } else {
                            if (i3 != 3) {
                                throw new p("Invalid bitset value type: ".concat(String.valueOf(bVarF)));
                            }
                            String strH = aVar.h();
                            try {
                                if (Integer.parseInt(strH) == 0) {
                                    zI = false;
                                }
                            } catch (NumberFormatException unused) {
                                throw new p("Error: Expecting: bitset number value (1, 0), Found: ".concat(String.valueOf(strH)));
                            }
                        }
                    } else if (aVar.m() == 0) {
                        zI = false;
                    }
                    if (zI) {
                        bitSet.set(i2);
                    }
                    i2++;
                    bVarF = aVar.f();
                }
                aVar.b();
                return bitSet;
            }

            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                BitSet bitSet = (BitSet) obj;
                cVar.d();
                int length = bitSet.length();
                for (int i2 = 0; i2 < length; i2++) {
                    cVar.a(bitSet.get(i2) ? 1L : 0L);
                }
                cVar.e();
            }
        }.a();
        E = rVarA2;
        b = a(BitSet.class, rVarA2);
        F = new r<Boolean>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.23
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Boolean) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                com.bykv.vk.openvk.preload.a.d.b bVarF = aVar.f();
                if (bVarF == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                if (bVarF == com.bykv.vk.openvk.preload.a.d.b.STRING) {
                    return Boolean.valueOf(Boolean.parseBoolean(aVar.h()));
                }
                return Boolean.valueOf(aVar.i());
            }
        };
        c = new r<Boolean>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.31
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                Boolean bool = (Boolean) obj;
                cVar.b(bool == null ? "null" : bool.toString());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Boolean.valueOf(aVar.h());
            }
        };
        d = a(Boolean.TYPE, Boolean.class, F);
        r<Number> rVar = new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.32
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) aVar.m());
                } catch (NumberFormatException e2) {
                    throw new p(e2);
                }
            }
        };
        G = rVar;
        e = a(Byte.TYPE, Byte.class, rVar);
        r<Number> rVar2 = new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.33
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Short.valueOf((short) aVar.m());
                } catch (NumberFormatException e2) {
                    throw new p(e2);
                }
            }
        };
        H = rVar2;
        f = a(Short.TYPE, Short.class, rVar2);
        r<Number> rVar3 = new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.34
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Integer.valueOf(aVar.m());
                } catch (NumberFormatException e2) {
                    throw new p(e2);
                }
            }
        };
        I = rVar3;
        g = a(Integer.TYPE, Integer.class, rVar3);
        r<AtomicInteger> rVarA3 = new r<AtomicInteger>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.35
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            private static AtomicInteger b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                try {
                    return new AtomicInteger(aVar.m());
                } catch (NumberFormatException e2) {
                    throw new p(e2);
                }
            }

            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a(((AtomicInteger) obj).get());
            }
        }.a();
        J = rVarA3;
        h = a(AtomicInteger.class, rVarA3);
        r<AtomicBoolean> rVarA4 = new r<AtomicBoolean>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.36
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.d(((AtomicBoolean) obj).get());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return new AtomicBoolean(aVar.i());
            }
        }.a();
        K = rVarA4;
        i = a(AtomicBoolean.class, rVarA4);
        r<AtomicIntegerArray> rVarA5 = new r<AtomicIntegerArray>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.2
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            private static AtomicIntegerArray b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    try {
                        arrayList.add(Integer.valueOf(aVar.m()));
                    } catch (NumberFormatException e2) {
                        throw new p(e2);
                    }
                }
                aVar.b();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i2 = 0; i2 < size; i2++) {
                    atomicIntegerArray.set(i2, ((Integer) arrayList.get(i2)).intValue());
                }
                return atomicIntegerArray;
            }

            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                cVar.d();
                int length = atomicIntegerArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    cVar.a(atomicIntegerArray.get(i2));
                }
                cVar.e();
            }
        }.a();
        L = rVarA5;
        j = a(AtomicIntegerArray.class, rVarA5);
        k = new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.3
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Long.valueOf(aVar.l());
                } catch (NumberFormatException e2) {
                    throw new p(e2);
                }
            }
        };
        new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.4
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Float.valueOf((float) aVar.k());
            }
        };
        new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.5
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Double.valueOf(aVar.k());
            }
        };
        r<Number> rVar4 = new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.6
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                com.bykv.vk.openvk.preload.a.d.b bVarF = aVar.f();
                int i2 = AnonymousClass30.f235a[bVarF.ordinal()];
                if (i2 == 1 || i2 == 3) {
                    return new com.bykv.vk.openvk.preload.a.b.f(aVar.h());
                }
                if (i2 == 4) {
                    aVar.j();
                    return null;
                }
                throw new p("Expecting number, got: ".concat(String.valueOf(bVarF)));
            }
        };
        M = rVar4;
        l = a(Number.class, rVar4);
        r<Character> rVar5 = new r<Character>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.7
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                Character ch = (Character) obj;
                cVar.b(ch == null ? null : String.valueOf(ch));
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                String strH = aVar.h();
                if (strH.length() == 1) {
                    return Character.valueOf(strH.charAt(0));
                }
                throw new p("Expecting character, got: ".concat(strH));
            }
        };
        N = rVar5;
        m = a(Character.TYPE, Character.class, rVar5);
        O = new r<String>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.8
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.b((String) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                com.bykv.vk.openvk.preload.a.d.b bVarF = aVar.f();
                if (bVarF == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                if (bVarF == com.bykv.vk.openvk.preload.a.d.b.BOOLEAN) {
                    return Boolean.toString(aVar.i());
                }
                return aVar.h();
            }
        };
        n = new r<BigDecimal>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.9
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((BigDecimal) obj);
            }

            private static BigDecimal b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return new BigDecimal(aVar.h());
                } catch (NumberFormatException e2) {
                    throw new p(e2);
                }
            }
        };
        o = new r<BigInteger>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.10
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.a((BigInteger) obj);
            }

            private static BigInteger b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return new BigInteger(aVar.h());
                } catch (NumberFormatException e2) {
                    throw new p(e2);
                }
            }
        };
        p = a(String.class, O);
        r<StringBuilder> rVar6 = new r<StringBuilder>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.11
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                StringBuilder sb = (StringBuilder) obj;
                cVar.b(sb == null ? null : sb.toString());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return new StringBuilder(aVar.h());
            }
        };
        P = rVar6;
        q = a(StringBuilder.class, rVar6);
        r<StringBuffer> rVar7 = new r<StringBuffer>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.13
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                StringBuffer stringBuffer = (StringBuffer) obj;
                cVar.b(stringBuffer == null ? null : stringBuffer.toString());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return new StringBuffer(aVar.h());
            }
        };
        Q = rVar7;
        r = a(StringBuffer.class, rVar7);
        r<URL> rVar8 = new r<URL>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.14
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                URL url = (URL) obj;
                cVar.b(url == null ? null : url.toExternalForm());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                String strH = aVar.h();
                if ("null".equals(strH)) {
                    return null;
                }
                return new URL(strH);
            }
        };
        R = rVar8;
        s = a(URL.class, rVar8);
        r<URI> rVar9 = new r<URI>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.15
            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                URI uri = (URI) obj;
                cVar.b(uri == null ? null : uri.toASCIIString());
            }

            private static URI b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    String strH = aVar.h();
                    if ("null".equals(strH)) {
                        return null;
                    }
                    return new URI(strH);
                } catch (URISyntaxException e2) {
                    throw new com.bykv.vk.openvk.preload.a.j(e2);
                }
            }
        };
        S = rVar9;
        t = a(URI.class, rVar9);
        r<InetAddress> rVar10 = new r<InetAddress>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.16
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                InetAddress inetAddress = (InetAddress) obj;
                cVar.b(inetAddress == null ? null : inetAddress.getHostAddress());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return InetAddress.getByName(aVar.h());
            }
        };
        T = rVar10;
        u = b(InetAddress.class, rVar10);
        r<UUID> rVar11 = new r<UUID>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.17
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                UUID uuid = (UUID) obj;
                cVar.b(uuid == null ? null : uuid.toString());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return UUID.fromString(aVar.h());
            }
        };
        U = rVar11;
        v = a(UUID.class, rVar11);
        r<Currency> rVarA6 = new r<Currency>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.18
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                cVar.b(((Currency) obj).getCurrencyCode());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return Currency.getInstance(aVar.h());
            }
        }.a();
        V = rVarA6;
        w = a(Currency.class, rVarA6);
        x = new s() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.19
            public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                if (aVar.a() != Timestamp.class) {
                    return null;
                }
                final r rVarA7 = dVar.a(Date.class);
                return (r<T>) new r<Timestamp>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.19.1
                    public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                        rVarA7.a(cVar, (Timestamp) obj);
                    }

                    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar2) throws IOException {
                        Date date = (Date) rVarA7.a(aVar2);
                        if (date != null) {
                            return new Timestamp(date.getTime());
                        }
                        return null;
                    }
                };
            }
        };
        final r<Calendar> rVar12 = new r<Calendar>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.20
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    cVar.h();
                    return;
                }
                cVar.f();
                cVar.a("year");
                cVar.a(calendar.get(1));
                cVar.a("month");
                cVar.a(calendar.get(2));
                cVar.a("dayOfMonth");
                cVar.a(calendar.get(5));
                cVar.a("hourOfDay");
                cVar.a(calendar.get(11));
                cVar.a("minute");
                cVar.a(calendar.get(12));
                cVar.a("second");
                cVar.a(calendar.get(13));
                cVar.g();
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                aVar.c();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.END_OBJECT) {
                    String strG = aVar.g();
                    int iM = aVar.m();
                    if ("year".equals(strG)) {
                        i2 = iM;
                    } else if ("month".equals(strG)) {
                        i3 = iM;
                    } else if ("dayOfMonth".equals(strG)) {
                        i4 = iM;
                    } else if ("hourOfDay".equals(strG)) {
                        i5 = iM;
                    } else if ("minute".equals(strG)) {
                        i6 = iM;
                    } else if ("second".equals(strG)) {
                        i7 = iM;
                    }
                }
                aVar.d();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            }
        };
        W = rVar12;
        final Class<Calendar> cls = Calendar.class;
        final Class<GregorianCalendar> cls2 = GregorianCalendar.class;
        y = new s() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.28
            public final String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + rVar12 + "]";
            }

            public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class clsA = aVar.a();
                if (clsA != cls && clsA != cls2) {
                    return null;
                }
                return rVar12;
            }
        };
        r<Locale> rVar13 = new r<Locale>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.21
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
                Locale locale = (Locale) obj;
                cVar.b(locale == null ? null : locale.toString());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(aVar.h(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                if (strNextToken3 == null) {
                    return new Locale(strNextToken, strNextToken2);
                }
                return new Locale(strNextToken, strNextToken2, strNextToken3);
            }
        };
        X = rVar13;
        z = a(Locale.class, rVar13);
        r<com.bykv.vk.openvk.preload.a.i> rVar14 = new r<com.bykv.vk.openvk.preload.a.i>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.22
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.bykv.vk.openvk.preload.a.i a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                switch (AnonymousClass30.f235a[aVar.f().ordinal()]) {
                    case 1:
                        return new n(new com.bykv.vk.openvk.preload.a.b.f(aVar.h()));
                    case 2:
                        return new n(Boolean.valueOf(aVar.i()));
                    case 3:
                        return new n(aVar.h());
                    case 4:
                        aVar.j();
                        return com.bykv.vk.openvk.preload.a.k.a;
                    case 5:
                        com.bykv.vk.openvk.preload.a.g gVar = new com.bykv.vk.openvk.preload.a.g();
                        aVar.a();
                        while (aVar.e()) {
                            gVar.a(a(aVar));
                        }
                        aVar.b();
                        return gVar;
                    case 6:
                        com.bykv.vk.openvk.preload.a.l lVar = new com.bykv.vk.openvk.preload.a.l();
                        aVar.c();
                        while (aVar.e()) {
                            lVar.a(aVar.g(), a(aVar));
                        }
                        aVar.d();
                        return lVar;
                    default:
                        throw new IllegalArgumentException();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(com.bykv.vk.openvk.preload.a.d.c cVar, com.bykv.vk.openvk.preload.a.i iVar) throws IOException {
                if (iVar != null && !(iVar instanceof com.bykv.vk.openvk.preload.a.k)) {
                    boolean z2 = iVar instanceof n;
                    if (z2) {
                        if (z2) {
                            n nVar = (n) iVar;
                            if (nVar.e()) {
                                cVar.a(nVar.a());
                                return;
                            } else if (nVar.d()) {
                                cVar.d(nVar.c());
                                return;
                            } else {
                                cVar.b(nVar.b());
                                return;
                            }
                        }
                        throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(iVar)));
                    }
                    boolean z3 = iVar instanceof com.bykv.vk.openvk.preload.a.g;
                    if (z3) {
                        cVar.d();
                        if (z3) {
                            Iterator it = ((com.bykv.vk.openvk.preload.a.g) iVar).iterator();
                            while (it.hasNext()) {
                                a(cVar, (com.bykv.vk.openvk.preload.a.i) it.next());
                            }
                            cVar.e();
                            return;
                        }
                        throw new IllegalStateException("Not a JSON Array: ".concat(String.valueOf(iVar)));
                    }
                    boolean z4 = iVar instanceof com.bykv.vk.openvk.preload.a.l;
                    if (z4) {
                        cVar.f();
                        if (z4) {
                            for (Map.Entry entry : ((com.bykv.vk.openvk.preload.a.l) iVar).d()) {
                                cVar.a((String) entry.getKey());
                                a(cVar, (com.bykv.vk.openvk.preload.a.i) entry.getValue());
                            }
                            cVar.g();
                            return;
                        }
                        throw new IllegalStateException("Not a JSON Object: ".concat(String.valueOf(iVar)));
                    }
                    throw new IllegalArgumentException("Couldn't write " + iVar.getClass());
                }
                cVar.h();
            }
        };
        A = rVar14;
        B = b(com.bykv.vk.openvk.preload.a.i.class, rVar14);
        C = new s() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.24
            public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class clsA = aVar.a();
                if (!Enum.class.isAssignableFrom(clsA) || clsA == Enum.class) {
                    return null;
                }
                if (!clsA.isEnum()) {
                    clsA = clsA.getSuperclass();
                }
                return new a(clsA);
            }
        };
    }

    public static <TT> s a(final Class<TT> cls, final r<TT> rVar) {
        return new s() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.26
            public final String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + rVar + "]";
            }

            public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                if (aVar.a() == cls) {
                    return rVar;
                }
                return null;
            }
        };
    }

    private static <T1> s b(final Class<T1> cls, final r<T1> rVar) {
        return new s() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.29
            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + rVar + "]";
            }

            public final <T2> r<T2> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T2> aVar) {
                final Class<?> clsA = aVar.a();
                if (!cls.isAssignableFrom(clsA)) {
                    return null;
                }
                return (r<T2>) new r<T1>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.29.1
                    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T1 t1) throws IOException {
                        rVar.a(cVar, t1);
                    }

                    public final T1 a(com.bykv.vk.openvk.preload.a.d.a aVar2) throws IOException {
                        T1 t1 = (T1) rVar.a(aVar2);
                        if (t1 == null || clsA.isInstance(t1)) {
                            return t1;
                        }
                        throw new p("Expected a " + clsA.getName() + " but was " + t1.getClass().getName());
                    }
                };
            }
        };
    }

    public static <TT> s a(final Class<TT> cls, final Class<TT> cls2, final r<? super TT> rVar) {
        return new s() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.27
            public final String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + rVar + "]";
            }

            public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class clsA = aVar.a();
                if (clsA != cls && clsA != cls2) {
                    return null;
                }
                return rVar;
            }
        };
    }
}
