package rl;

import java.net.InetAddress;

/* JADX INFO: compiled from: RemoteClientInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends a {
    public final ll.a b;
    public final ll.c c;

    public c() {
        this(null);
    }

    public c(org.fourthline.cling.model.message.b bVar) {
        this(bVar != null ? bVar.u() : null, bVar != null ? bVar.j() : new ll.c());
    }

    public ll.a c() {
        return this.b;
    }

    public ll.c d() {
        return this.c;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") Remote Address: " + e();
    }

    public InetAddress e() {
        return c().a();
    }

    public c(ll.a aVar, ll.c cVar) {
        super(cVar);
        this.c = new ll.c();
        this.b = aVar;
    }
}
