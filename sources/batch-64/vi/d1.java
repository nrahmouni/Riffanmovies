package vi;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class d1 extends a2<String> {
    public abstract String a0(String str, String str2);

    public String b0(ti.f fVar, int i) {
        wh.p.g(fVar, "descriptor");
        return fVar.f(i);
    }

    @Override // vi.a2
    /* JADX INFO: renamed from: c0, reason: from bridge method before code generation */
    public final String X(ti.f fVar, int i) {
        wh.p.g(fVar, "<this>");
        return d0(b0(fVar, i));
    }

    public final String d0(String str) {
        wh.p.g(str, "nestedName");
        String strW = W();
        if (strW == null) {
            strW = "";
        }
        return a0(strW, str);
    }
}
