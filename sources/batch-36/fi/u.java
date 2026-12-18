package fi;

/* JADX INFO: compiled from: StringBuilderJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class u extends t {
    private static final StringBuilder insert(StringBuilder sb, int i, byte b) {
        wh.p.g(sb, "<this>");
        StringBuilder sbInsert = sb.insert(i, (int) b);
        wh.p.f(sbInsert, "insert(...)");
        return sbInsert;
    }

    private static final StringBuilder insert(StringBuilder sb, int i, short s) {
        wh.p.g(sb, "<this>");
        StringBuilder sbInsert = sb.insert(i, (int) s);
        wh.p.f(sbInsert, "insert(...)");
        return sbInsert;
    }

    public static final StringBuilder m(StringBuilder sb) {
        wh.p.g(sb, "<this>");
        sb.setLength(0);
        return sb;
    }
}
