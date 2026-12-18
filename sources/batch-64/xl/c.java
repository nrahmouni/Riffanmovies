package xl;

import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.transport.RouterException;
import pl.u;

/* JADX INFO: compiled from: ReceivingRetrieval.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c extends vl.d<org.fourthline.cling.model.message.b, org.fourthline.cling.model.message.c> {
    public static final Logger g = Logger.getLogger(c.class.getName());

    public sl.c n(URI uri) {
        return null;
    }

    public org.fourthline.cling.model.message.c m(URI uri, sl.c cVar) {
        org.fourthline.cling.model.message.c cVar2;
        try {
            if (sl.a.class.isAssignableFrom(cVar.getClass())) {
                g.fine("Found local device matching relative request URI: " + uri);
                cVar2 = new org.fourthline.cling.model.message.c(d().getConfiguration().l().a((ql.e) cVar.a(), h(), d().getConfiguration().getNamespace()), new pl.d(pl.d.c));
            } else if (sl.e.class.isAssignableFrom(cVar.getClass())) {
                g.fine("Found local service matching relative request URI: " + uri);
                cVar2 = new org.fourthline.cling.model.message.c(d().getConfiguration().d().b((ql.f) cVar.a()), new pl.d(pl.d.c));
            } else {
                if (!sl.b.class.isAssignableFrom(cVar.getClass())) {
                    g.fine("Ignoring GET for found local resource: " + cVar);
                    return null;
                }
                g.fine("Found local icon matching relative request URI: " + uri);
                ql.d dVar = (ql.d) cVar.a();
                cVar2 = new org.fourthline.cling.model.message.c(dVar.b(), dVar.f());
            }
        } catch (DescriptorBindingException e) {
            Logger logger = g;
            logger.warning("Error generating requested device/service descriptor: " + e.toString());
            logger.log(Level.WARNING, "Exception root cause: ", om.a.a(e));
            cVar2 = new org.fourthline.cling.model.message.c(UpnpResponse.Status.INTERNAL_SERVER_ERROR);
        }
        cVar2.j().m(UpnpHeader.Type.SERVER, new u());
        return cVar2;
    }

    public c(bl.b bVar, org.fourthline.cling.model.message.b bVar2) {
        super(bVar, bVar2);
    }

    public org.fourthline.cling.model.message.c f() throws RouterException {
        if (!((org.fourthline.cling.model.message.b) c()).o()) {
            g.fine("Ignoring message, missing HOST header: " + c());
            return new org.fourthline.cling.model.message.c(new UpnpResponse(UpnpResponse.Status.PRECONDITION_FAILED));
        }
        URI uriE = ((UpnpRequest) ((org.fourthline.cling.model.message.b) c()).k()).e();
        sl.c cVarD = d().getRegistry().d(uriE);
        if (cVarD == null && (cVarD = n(uriE)) == null) {
            g.fine("No local resource found: " + c());
            return null;
        }
        return m(uriE, cVarD);
    }
}
