package j1;

/* JADX INFO: compiled from: PrinterSet.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c implements b {
    public b[] a;

    @Override // j1.b
    public void a(int i, String str, String str2) {
        for (b bVar : this.a) {
            bVar.a(i, str, str2);
        }
    }

    public c(b... bVarArr) {
        this.a = bVarArr;
    }
}
