package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class CLString extends CLElement {
    public static CLElement allocate(char[] cArr) {
        return new CLString(cArr);
    }

    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        addIndent(sb, i);
        sb.append("'");
        sb.append(content());
        sb.append("'");
        return sb.toString();
    }

    public String toJSON() {
        return "'" + content() + "'";
    }

    public CLString(char[] cArr) {
        super(cArr);
    }
}
