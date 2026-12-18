package dm;

import org.fourthline.cling.support.lastchange.LastChangeParser;

/* JADX INFO: compiled from: LastChange.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class k {
    public final a a;
    public final LastChangeParser b;

    public k(LastChangeParser lastChangeParser, a aVar) {
        this.b = lastChangeParser;
        this.a = aVar;
    }

    public synchronized void a(org.fourthline.cling.model.types.b bVar, b... bVarArr) {
        for (b bVar2 : bVarArr) {
            if (bVar2 != null) {
                this.a.c(bVar, bVar2);
            }
        }
    }

    public synchronized String toString() {
        if (!this.a.b()) {
            return "";
        }
        try {
            return this.b.j(this.a);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public k(LastChangeParser lastChangeParser) {
        this(lastChangeParser, new a());
    }
}
