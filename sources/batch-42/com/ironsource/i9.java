package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface i9 {

    public static final class a implements i9 {
        private final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // com.ironsource.i9
        public void a() {
            ph.a(ir.x, new kh().a("generalmessage", Boolean.valueOf(this.a)).a());
        }
    }

    public static final class b implements i9 {
        private final boolean a;
        private final long b;
        private final p9 c;

        public b(boolean z, long j, p9 p9Var) {
            wh.p.g(p9Var, "currentTimeProvider");
            this.a = z;
            this.b = j;
            this.c = p9Var;
        }

        @Override // com.ironsource.i9
        public void a() {
            kh khVarA = new kh().a("generalmessage", Boolean.valueOf(this.a));
            if (this.b > 0) {
                khVarA.a("timingvalue", Long.valueOf(this.c.a() - this.b));
            }
            ph.a(ir.w, khVarA.a());
        }

        public final p9 b() {
            return this.c;
        }
    }

    void a();
}
