package q8;

/* JADX INFO: compiled from: ClingControlPoint.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a implements e<hl.b> {
    public static a b;
    public hl.b a;

    public static a c() {
        if (b == null) {
            b = new a();
        }
        return b;
    }

    @Override // q8.e
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public hl.b b() {
        return this.a;
    }

    public void d(hl.b bVar) {
        this.a = bVar;
    }
}
