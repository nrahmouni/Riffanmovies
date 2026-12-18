package n1;

/* JADX INFO: compiled from: ChangelessFileNameGenerator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class a implements b {
    public final String a;

    @Override // n1.b
    public boolean isFileNameChangeable() {
        return false;
    }

    @Override // n1.b
    public String generateFileName(int i, long j2) {
        return this.a;
    }

    public a(String str) {
        this.a = str;
    }
}
