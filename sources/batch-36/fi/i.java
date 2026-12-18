package fi;

import java.util.List;

/* JADX INFO: compiled from: MatchResult.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface i {

    /* JADX INFO: compiled from: MatchResult.kt */
    public static final class a {
        public static b a(i iVar) {
            return new b(iVar);
        }
    }

    /* JADX INFO: compiled from: MatchResult.kt */
    public static final class b {
        public final i a;

        public b(i iVar) {
            wh.p.g(iVar, "match");
            this.a = iVar;
        }

        public final i a() {
            return this.a;
        }
    }

    b a();

    List<String> b();

    ci.g c();

    i next();
}
