package xl;

import java.util.logging.Logger;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: ReceivingUnsubscribe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e extends vl.d<org.fourthline.cling.model.message.b, org.fourthline.cling.model.message.c> {
    public static final Logger g = Logger.getLogger(e.class.getName());

    public e(bl.b bVar, org.fourthline.cling.model.message.b bVar2) {
        super(bVar, bVar2);
    }

    public org.fourthline.cling.model.message.c f() throws RouterException {
        sl.g gVar = (sl.g) d().getRegistry().C(sl.g.class, ((org.fourthline.cling.model.message.b) c()).v());
        if (gVar == null) {
            g.fine("No local resource found: " + c());
            return null;
        }
        Logger logger = g;
        logger.fine("Found local event subscription matching relative request URI: " + ((org.fourthline.cling.model.message.b) c()).v());
        ol.d dVar = new ol.d((org.fourthline.cling.model.message.b) c(), (ql.f) gVar.a());
        if (dVar.y() != null && (dVar.A() || dVar.z())) {
            logger.fine("Subscription ID and NT or Callback in unsubcribe request: " + c());
            return new org.fourthline.cling.model.message.c(UpnpResponse.Status.BAD_REQUEST);
        }
        kl.b bVarA = d().getRegistry().a(dVar.y());
        if (bVarA == null) {
            logger.fine("Invalid subscription ID for unsubscribe request: " + c());
            return new org.fourthline.cling.model.message.c(UpnpResponse.Status.PRECONDITION_FAILED);
        }
        logger.fine("Unregistering subscription: " + bVarA);
        if (d().getRegistry().f(bVarA)) {
            bVarA.L(null);
        } else {
            logger.fine("Subscription was already removed from registry");
        }
        return new org.fourthline.cling.model.message.c(UpnpResponse.Status.OK);
    }
}
