package io.bidmachine.analytics.internal;

import io.bidmachine.analytics.ReaderConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface h {

    public static final class a {
        private final ReaderConfig.Rule a;
        private final String b;
        private final q0 c;

        public a(ReaderConfig.Rule rule, String str, q0 q0Var) {
            this.a = rule;
            this.b = str;
            this.c = q0Var;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return wh.p.b(this.a, aVar.a) && wh.p.b(this.b, aVar.b) && wh.p.b(this.c, aVar.c);
        }

        public /* synthetic */ a(ReaderConfig.Rule rule, String str, q0 q0Var, int i2, wh.i iVar) {
            this(rule, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : q0Var);
        }

        public final String a() {
            return this.b;
        }

        public final q0 b() {
            return this.c;
        }

        public final ReaderConfig.Rule c() {
            return this.a;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            q0 q0Var = this.c;
            return iHashCode2 + (q0Var != null ? q0Var.hashCode() : 0);
        }

        public String toString() {
            return "Data(rule=" + this.a + ", dataHash=" + this.b + ", error=" + this.c + ')';
        }
    }

    void a(List<a> list);
}
