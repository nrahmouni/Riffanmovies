package wl;

import java.util.logging.Logger;
import nl.i;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: SendingSearch.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g extends vl.f {
    public static final Logger e = Logger.getLogger(g.class.getName());
    public final UpnpHeader c;
    public final int d;

    public int d() {
        return 500;
    }

    public int e() {
        return 5;
    }

    public void g(i iVar) {
    }

    public void a() throws RouterException {
        e.fine("Executing search for target: " + this.c.a() + " with MX seconds: " + f());
        i iVar = new i(this.c, f());
        g(iVar);
        for (int i = 0; i < e(); i++) {
            try {
                c().c().b(iVar);
                e.finer("Sleeping " + d() + " milliseconds");
                Thread.sleep((long) d());
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public int f() {
        return this.d;
    }

    public g(bl.b bVar, UpnpHeader upnpHeader, int i) {
        super(bVar);
        if (UpnpHeader.Type.ST.isValidHeaderType(upnpHeader.getClass())) {
            this.c = upnpHeader;
            this.d = i;
        } else {
            throw new IllegalArgumentException("Given search target instance is not a valid header class for type ST: " + upnpHeader.getClass());
        }
    }
}
