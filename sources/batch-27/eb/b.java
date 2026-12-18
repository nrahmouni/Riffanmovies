package eb;

import android.graphics.Path;

/* JADX INFO: compiled from: ClipPathManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class b {
    public final Path a = new Path();
    public a b = null;

    /* JADX INFO: compiled from: ClipPathManager.java */
    public interface a {
        Path a(int i, int i2);
    }

    public Path a() {
        return this.a;
    }

    public void b(a aVar) {
        this.b = aVar;
    }

    public void c(int i, int i2) {
        this.a.reset();
        a aVar = this.b;
        Path pathA = aVar != null ? aVar.a(i, i2) : null;
        if (pathA != null) {
            this.a.set(pathA);
        }
    }
}
