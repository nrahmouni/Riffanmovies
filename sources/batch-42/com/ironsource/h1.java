package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface h1 {

    public static final class a implements h1 {
        public static final C0005a c = new C0005a(null);
        private final String a;
        private final boolean b;

        /* JADX INFO: renamed from: com.ironsource.h1$a$a, reason: collision with other inner class name */
        public static final class C0005a {
            private C0005a() {
            }

            public /* synthetic */ C0005a(wh.i iVar) {
                this();
            }

            public final a a(String str) {
                return new a(str);
            }
        }

        public a() {
            this(null, 1, null);
        }

        public a(String str) {
            this.a = str;
        }

        public /* synthetic */ a(String str, int i, wh.i iVar) {
            this((i & 1) != 0 ? null : str);
        }

        public static /* synthetic */ a a(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            return aVar.a(str);
        }

        public final a a(String str) {
            return new a(str);
        }

        @Override // com.ironsource.h1
        public boolean a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }

        public final String c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && wh.p.b(this.a, ((a) obj).a);
        }

        public int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "NotReady(reason=" + this.a + ')';
        }
    }

    public static final class b implements h1 {
        public static final b a = new b();
        private static final boolean b = true;

        private b() {
        }

        @Override // com.ironsource.h1
        public boolean a() {
            return b;
        }
    }

    boolean a();
}
