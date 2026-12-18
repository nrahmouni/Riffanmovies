package xl;

import java.net.URL;
import java.util.Iterator;
import java.util.logging.Logger;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: SendingEvent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g extends vl.g<ol.e, org.fourthline.cling.model.message.c> {
    public static final Logger h = Logger.getLogger(g.class.getName());
    public final String e;
    public final ol.e[] f;
    public final org.fourthline.cling.model.types.b g;

    public g(bl.b bVar, kl.b bVar2) {
        super(bVar, null);
        this.e = bVar2.I();
        this.f = new ol.e[bVar2.O().size()];
        Iterator it = bVar2.O().iterator();
        int i = 0;
        while (it.hasNext()) {
            this.f[i] = new ol.e(bVar2, (URL) it.next());
            c().getConfiguration().r().a(this.f[i]);
            i++;
        }
        this.g = bVar2.t();
        bVar2.P();
    }

    public org.fourthline.cling.model.message.c d() throws RouterException {
        h.fine("Sending event for subscription: " + this.e);
        org.fourthline.cling.model.message.c cVarC = null;
        for (ol.e eVar : this.f) {
            if (this.g.c().longValue() == 0) {
                h.fine("Sending initial event message to callback URL: " + eVar.v());
            } else {
                h.fine("Sending event message '" + this.g + "' to callback URL: " + eVar.v());
            }
            cVarC = c().c().c(eVar);
            h.fine("Received event callback response: " + cVarC);
        }
        return cVarC;
    }
}
