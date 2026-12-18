package d0;

import java.io.File;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c {
    public final File a;
    public final e0.c b;
    public final e0.a c;
    public final g0.b d;
    public final f0.b e;

    public File a(String str) {
        return new File(this.a, this.b.a(str));
    }

    public c(File file, e0.c cVar, e0.a aVar, g0.b bVar, f0.b bVar2) {
        this.a = file;
        this.b = cVar;
        this.c = aVar;
        this.d = bVar;
        this.e = bVar2;
    }
}
