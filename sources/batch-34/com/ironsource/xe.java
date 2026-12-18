package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface xe {

    public static final class a implements xe {
        private final ue a;

        public a(ue ueVar) {
            wh.p.g(ueVar, "failure");
            this.a = ueVar;
        }

        public static /* synthetic */ a a(a aVar, ue ueVar, int i, Object obj) {
            if ((i & 1) != 0) {
                ueVar = aVar.a;
            }
            return aVar.a(ueVar);
        }

        public final ue a() {
            return this.a;
        }

        public final a a(ue ueVar) {
            wh.p.g(ueVar, "failure");
            return new a(ueVar);
        }

        @Override // com.ironsource.xe
        public void a(ye yeVar) {
            wh.p.g(yeVar, "handler");
            yeVar.a(this.a);
        }

        public final ue b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && wh.p.b(this.a, ((a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Failure(failure=" + this.a + ')';
        }
    }

    default void a(ye yeVar) {
        wh.p.g(yeVar, "handler");
    }
}
