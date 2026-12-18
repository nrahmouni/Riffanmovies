package m6;

/* JADX INFO: compiled from: AI01320xDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b extends f {
    @Override // m6.i
    public int i(int i) {
        return i < 10000 ? i : i - 10000;
    }

    @Override // m6.i
    public void h(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }

    public b(a6.a aVar) {
        super(aVar);
    }
}
