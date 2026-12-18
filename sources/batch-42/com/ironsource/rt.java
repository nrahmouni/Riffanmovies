package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class rt implements jf, jf.a {
    private final p9 a;
    private final ii b;
    private final Map<String, ot> c;

    public static final class a {
        private int a;
        private long b;
        private Long c;

        public a(int i, long j, Long l) {
            this.a = i;
            this.b = j;
            this.c = l;
        }

        public static /* synthetic */ a a(a aVar, int i, long j, Long l, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = aVar.a;
            }
            if ((i2 & 2) != 0) {
                j = aVar.b;
            }
            if ((i2 & 4) != 0) {
                l = aVar.c;
            }
            return aVar.a(i, j, l);
        }

        public final int a() {
            return this.a;
        }

        public final a a(int i, long j, Long l) {
            return new a(i, j, l);
        }

        public final void a(int i) {
            this.a = i;
        }

        public final void a(long j) {
            this.b = j;
        }

        public final void a(Long l) {
            this.c = l;
        }

        public final long b() {
            return this.b;
        }

        public final Long c() {
            return this.c;
        }

        public final int d() {
            return this.a;
        }

        public final long e() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && wh.p.b(this.c, aVar.c);
        }

        public final Long f() {
            return this.c;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.a) * 31) + Long.hashCode(this.b)) * 31;
            Long l = this.c;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            return "ShowCountCappingInfo(currentNumberOfShows=" + this.a + ", currentTime=" + this.b + ", currentTimeThreshold=" + this.c + ')';
        }
    }

    public rt(p9 p9Var, ii iiVar) {
        wh.p.g(p9Var, "currentTimeProvider");
        wh.p.g(iiVar, "serviceDataRepository");
        this.a = p9Var;
        this.b = iiVar;
        this.c = new LinkedHashMap();
    }

    private final boolean a(ot otVar, String str) {
        a aVarC = c(str);
        Long lF = aVarC.f();
        if (lF != null) {
            return aVarC.d() >= otVar.a() && this.a.a() < lF.longValue();
        }
        return false;
    }

    private final a c(String str) {
        return new a(this.b.a(str), this.a.a(), this.b.b(str));
    }

    @Override // com.ironsource.jf
    public k8 a(String str) {
        wh.p.g(str, "identifier");
        ot otVar = this.c.get(str);
        if (otVar != null && a(otVar, str)) {
            return new k8(true, m8.ShowCount);
        }
        return new k8(false, null, 2, null);
    }

    @Override // com.ironsource.jf.a
    public Object a(String str, m8 m8Var, hf hfVar) {
        Object objA;
        wh.p.g(str, "identifier");
        wh.p.g(m8Var, "cappingType");
        wh.p.g(hfVar, "cappingConfig");
        Object objC = hfVar.c();
        if (!Result.isSuccess-impl(objC)) {
            Throwable th = Result.exceptionOrNull-impl(objC);
            if (th != null) {
                objA = kotlin.c.a(th);
            }
            return Result.constructor-impl(objA);
        }
        ot otVar = (ot) objC;
        if (otVar != null) {
            this.c.put(str, otVar);
        }
        objA = ih.s.a;
        return Result.constructor-impl(objA);
    }

    public final Map<String, ot> a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030 */
    @Override // com.ironsource.jf.a
    public void b(String str) {
        wh.p.g(str, "identifier");
        ot otVar = this.c.get(str);
        if (otVar == null) {
            return;
        }
        a aVarC = c(str);
        if (aVarC.d() != 0) {
            long jE = aVarC.e();
            Long lF = aVarC.f();
            if (jE >= (lF != null ? lF.longValue() : 0L)) {
                this.b.a(aVarC.e() + l8.a(otVar.b(), null, 1, null), str);
                aVarC.a(0);
            }
        } else {
            this.b.a(aVarC.e() + l8.a(otVar.b(), null, 1, null), str);
            aVarC.a(0);
        }
        aVarC.a(aVarC.d() + 1);
        this.b.a(aVarC.d(), str);
    }
}
