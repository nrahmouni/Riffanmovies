package io.bidmachine.analytics.internal;

import kotlin.text.Regex;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class F {
    public static final a c = new a(null);
    private final Regex a = new Regex("^(\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}\\.\\d{3}) ([A-Z])\\/(\\S+)\\(\\s*(\\d+)\\): (.*)$");
    private final N b = new N();

    public static final class b {
        private final long a;
        private final String b;
        private final String c;
        private final String d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && wh.p.b(this.b, bVar.b) && wh.p.b(this.c, bVar.c) && wh.p.b(this.d, bVar.d);
        }

        public final String a() {
            return this.c;
        }

        public final String b() {
            return this.d;
        }

        public final String c() {
            return this.b;
        }

        public final long d() {
            return this.a;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public b(long j, String str, String str2, String str3) {
            this.a = j;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        public String toString() {
            return super.toString();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public final b a(String str) {
        fi.i iVarFind$default = Regex.find$default(this.a, str, 0, 2, null);
        if (iVarFind$default == null) {
            return null;
        }
        fi.i.b bVarA = iVarFind$default.a();
        String str2 = (String) bVarA.a().b().get(1);
        String str3 = (String) bVarA.a().b().get(2);
        String str4 = (String) bVarA.a().b().get(3);
        String str5 = (String) bVarA.a().b().get(5);
        Long lA = this.b.a(str2);
        return new b(lA != null ? lA.longValue() : 0L, str4, str3, str5);
    }
}
