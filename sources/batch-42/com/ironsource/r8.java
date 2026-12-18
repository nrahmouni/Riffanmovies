package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r8 {
    private final cr a;
    private final qj b;
    private final t6 c;
    private final vm d;
    private final y3 e;
    private final uu f;
    private final com.ironsource.mediationsdk.adquality.a g;

    public static final class a {
        private cr a;
        private qj b;
        private t6 c;
        private vm d;
        private y3 e;
        private uu f;
        private com.ironsource.mediationsdk.adquality.a g;

        public a() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public a(cr crVar, qj qjVar, t6 t6Var, vm vmVar, y3 y3Var, uu uuVar, com.ironsource.mediationsdk.adquality.a aVar) {
            this.a = crVar;
            this.b = qjVar;
            this.c = t6Var;
            this.d = vmVar;
            this.e = y3Var;
            this.f = uuVar;
            this.g = aVar;
        }

        public /* synthetic */ a(cr crVar, qj qjVar, t6 t6Var, vm vmVar, y3 y3Var, uu uuVar, com.ironsource.mediationsdk.adquality.a aVar, int i, wh.i iVar) {
            this((i & 1) != 0 ? null : crVar, (i & 2) != 0 ? null : qjVar, (i & 4) != 0 ? null : t6Var, (i & 8) != 0 ? null : vmVar, (i & 16) != 0 ? null : y3Var, (i & 32) != 0 ? null : uuVar, (i & 64) != 0 ? null : aVar);
        }

        public static /* synthetic */ a a(a aVar, cr crVar, qj qjVar, t6 t6Var, vm vmVar, y3 y3Var, uu uuVar, com.ironsource.mediationsdk.adquality.a aVar2, int i, Object obj) {
            if ((i & 1) != 0) {
                crVar = aVar.a;
            }
            if ((i & 2) != 0) {
                qjVar = aVar.b;
            }
            qj qjVar2 = qjVar;
            if ((i & 4) != 0) {
                t6Var = aVar.c;
            }
            t6 t6Var2 = t6Var;
            if ((i & 8) != 0) {
                vmVar = aVar.d;
            }
            vm vmVar2 = vmVar;
            if ((i & 16) != 0) {
                y3Var = aVar.e;
            }
            y3 y3Var2 = y3Var;
            if ((i & 32) != 0) {
                uuVar = aVar.f;
            }
            uu uuVar2 = uuVar;
            if ((i & 64) != 0) {
                aVar2 = aVar.g;
            }
            return aVar.a(crVar, qjVar2, t6Var2, vmVar2, y3Var2, uuVar2, aVar2);
        }

        public final a a(cr crVar) {
            this.a = crVar;
            return this;
        }

        public final a a(cr crVar, qj qjVar, t6 t6Var, vm vmVar, y3 y3Var, uu uuVar, com.ironsource.mediationsdk.adquality.a aVar) {
            return new a(crVar, qjVar, t6Var, vmVar, y3Var, uuVar, aVar);
        }

        public final a a(com.ironsource.mediationsdk.adquality.a aVar) {
            this.g = aVar;
            return this;
        }

        public final a a(qj qjVar) {
            this.b = qjVar;
            return this;
        }

        public final a a(t6 t6Var) {
            this.c = t6Var;
            return this;
        }

        public final a a(vm vmVar) {
            this.d = vmVar;
            return this;
        }

        public final a a(y3 y3Var) {
            this.e = y3Var;
            return this;
        }

        public final r8 a() {
            return new r8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, null);
        }

        public final void a(uu uuVar) {
            this.f = uuVar;
        }

        public final cr b() {
            return this.a;
        }

        public final a b(uu uuVar) {
            this.f = uuVar;
            return this;
        }

        public final void b(cr crVar) {
            this.a = crVar;
        }

        public final void b(com.ironsource.mediationsdk.adquality.a aVar) {
            this.g = aVar;
        }

        public final void b(qj qjVar) {
            this.b = qjVar;
        }

        public final void b(t6 t6Var) {
            this.c = t6Var;
        }

        public final void b(vm vmVar) {
            this.d = vmVar;
        }

        public final void b(y3 y3Var) {
            this.e = y3Var;
        }

        public final qj c() {
            return this.b;
        }

        public final t6 d() {
            return this.c;
        }

        public final vm e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return wh.p.b(this.a, aVar.a) && wh.p.b(this.b, aVar.b) && wh.p.b(this.c, aVar.c) && wh.p.b(this.d, aVar.d) && wh.p.b(this.e, aVar.e) && wh.p.b(this.f, aVar.f) && wh.p.b(this.g, aVar.g);
        }

        public final y3 f() {
            return this.e;
        }

        public final uu g() {
            return this.f;
        }

        public final com.ironsource.mediationsdk.adquality.a h() {
            return this.g;
        }

        public int hashCode() {
            cr crVar = this.a;
            int iHashCode = (crVar == null ? 0 : crVar.hashCode()) * 31;
            qj qjVar = this.b;
            int iHashCode2 = (iHashCode + (qjVar == null ? 0 : qjVar.hashCode())) * 31;
            t6 t6Var = this.c;
            int iHashCode3 = (iHashCode2 + (t6Var == null ? 0 : t6Var.hashCode())) * 31;
            vm vmVar = this.d;
            int iHashCode4 = (iHashCode3 + (vmVar == null ? 0 : vmVar.hashCode())) * 31;
            y3 y3Var = this.e;
            int iHashCode5 = (iHashCode4 + (y3Var == null ? 0 : y3Var.hashCode())) * 31;
            uu uuVar = this.f;
            int iHashCode6 = (iHashCode5 + (uuVar == null ? 0 : uuVar.hashCode())) * 31;
            com.ironsource.mediationsdk.adquality.a aVar = this.g;
            return iHashCode6 + (aVar != null ? aVar.hashCode() : 0);
        }

        public final com.ironsource.mediationsdk.adquality.a i() {
            return this.g;
        }

        public final y3 j() {
            return this.e;
        }

        public final t6 k() {
            return this.c;
        }

        public final qj l() {
            return this.b;
        }

        public final vm m() {
            return this.d;
        }

        public final cr n() {
            return this.a;
        }

        public final uu o() {
            return this.f;
        }

        public String toString() {
            return "Builder(rewardedVideoConfigurations=" + this.a + ", interstitialConfigurations=" + this.b + ", bannerConfigurations=" + this.c + ", nativeAdConfigurations=" + this.d + ", applicationConfigurations=" + this.e + ", testSuiteSettings=" + this.f + ", adQualityConfigurations=" + this.g + ')';
        }
    }

    private r8(cr crVar, qj qjVar, t6 t6Var, vm vmVar, y3 y3Var, uu uuVar, com.ironsource.mediationsdk.adquality.a aVar) {
        this.a = crVar;
        this.b = qjVar;
        this.c = t6Var;
        this.d = vmVar;
        this.e = y3Var;
        this.f = uuVar;
        this.g = aVar;
    }

    public /* synthetic */ r8(cr crVar, qj qjVar, t6 t6Var, vm vmVar, y3 y3Var, uu uuVar, com.ironsource.mediationsdk.adquality.a aVar, wh.i iVar) {
        this(crVar, qjVar, t6Var, vmVar, y3Var, uuVar, aVar);
    }

    public final com.ironsource.mediationsdk.adquality.a a() {
        return this.g;
    }

    public final y3 b() {
        return this.e;
    }

    public final t6 c() {
        return this.c;
    }

    public final qj d() {
        return this.b;
    }

    public final vm e() {
        return this.d;
    }

    public final cr f() {
        return this.a;
    }

    public final uu g() {
        return this.f;
    }

    public String toString() {
        return "configurations(\n" + this.a + '\n' + this.b + '\n' + this.c + '\n' + this.d + ')';
    }
}
