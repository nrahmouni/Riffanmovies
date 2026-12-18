package xl;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.action.ActionCancelledException;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: ReceivingAction.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends vl.d<org.fourthline.cling.model.message.b, org.fourthline.cling.model.message.c> {
    public static final Logger g = Logger.getLogger(a.class.getName());

    public a(bl.b bVar, org.fourthline.cling.model.message.b bVar2) {
        super(bVar, bVar2);
    }

    public org.fourthline.cling.model.message.c f() throws RouterException {
        jl.g gVar;
        ml.g gVar2;
        ActionException actionException;
        pl.d dVar = (pl.d) ((org.fourthline.cling.model.message.b) c()).j().r(UpnpHeader.Type.CONTENT_TYPE, pl.d.class);
        if (dVar != null && !dVar.g()) {
            g.warning("Received invalid Content-Type '" + dVar + "': " + c());
            return new org.fourthline.cling.model.message.c(new UpnpResponse(UpnpResponse.Status.UNSUPPORTED_MEDIA_TYPE));
        }
        if (dVar == null) {
            g.warning("Received without Content-Type: " + c());
        }
        sl.d dVar2 = (sl.d) d().getRegistry().C(sl.d.class, ((org.fourthline.cling.model.message.b) c()).v());
        if (dVar2 == null) {
            g.fine("No local resource found: " + c());
            return null;
        }
        Logger logger = g;
        logger.fine("Found local action resource matching relative request URI: " + ((org.fourthline.cling.model.message.b) c()).v());
        try {
            ml.d dVar3 = new ml.d((org.fourthline.cling.model.message.b) c(), (ql.f) dVar2.a());
            logger.finer("Created incoming action request message: " + dVar3);
            gVar = new jl.g(dVar3.y(), h());
            logger.fine("Reading body of request message");
            d().getConfiguration().k().d(dVar3, gVar);
            logger.fine("Executing on local service: " + gVar);
            ((ql.f) dVar2.a()).p(gVar.a()).a(gVar);
            if (gVar.c() == null) {
                gVar2 = new ml.g(gVar.a());
            } else {
                if (gVar.c() instanceof ActionCancelledException) {
                    logger.fine("Action execution was cancelled, returning 404 to client");
                    return null;
                }
                gVar2 = new ml.g(UpnpResponse.Status.INTERNAL_SERVER_ERROR, gVar.a());
            }
        } catch (UnsupportedDataException e) {
            g.log(Level.WARNING, "Error reading action request XML body: " + e.toString(), om.a.a(e));
            if (om.a.a(e) instanceof ActionException) {
                actionException = (ActionException) om.a.a(e);
            } else {
                actionException = new ActionException(ErrorCode.ACTION_FAILED, e.getMessage());
            }
            gVar = new jl.g(actionException, h());
            gVar2 = new ml.g(UpnpResponse.Status.INTERNAL_SERVER_ERROR);
        } catch (ActionException e2) {
            g.finer("Error executing local action: " + e2);
            gVar = new jl.g(e2, h());
            gVar2 = new ml.g(UpnpResponse.Status.INTERNAL_SERVER_ERROR);
        }
        try {
            Logger logger2 = g;
            logger2.fine("Writing body of response message");
            d().getConfiguration().k().c(gVar2, gVar);
            logger2.fine("Returning finished response message: " + gVar2);
            return gVar2;
        } catch (UnsupportedDataException e3) {
            Logger logger3 = g;
            logger3.warning("Failure writing body of response message, sending '500 Internal Server Error' without body");
            logger3.log(Level.WARNING, "Exception root cause: ", om.a.a(e3));
            return new org.fourthline.cling.model.message.c(UpnpResponse.Status.INTERNAL_SERVER_ERROR);
        }
    }
}
