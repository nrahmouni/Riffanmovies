package wl;

import il.k;
import java.util.Iterator;
import java.util.logging.Logger;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.transport.RouterException;
import ql.i;
import ql.j;
import ul.z;

/* JADX INFO: compiled from: ReceivingNotification.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends vl.c<nl.a> {
    public static final Logger d = Logger.getLogger(a.class.getName());

    public a(bl.b bVar, ll.b<UpnpRequest> bVar2) {
        super(bVar, new nl.a(bVar2));
    }

    public void a() throws RouterException {
        z zVarA = ((nl.a) c()).A();
        if (zVarA == null) {
            d.fine("Ignoring notification message without UDN: " + c());
            return;
        }
        j jVar = new j((nl.a) c());
        Logger logger = d;
        logger.fine("Received device notification: " + jVar);
        try {
            i iVar = new i(jVar);
            if (((nl.a) c()).B()) {
                logger.fine("Received device ALIVE advertisement, descriptor location is: " + jVar.d());
                if (jVar.d() == null) {
                    logger.finer("Ignoring message without location URL header: " + c());
                    return;
                }
                if (jVar.a() == null) {
                    logger.finer("Ignoring message without max-age header: " + c());
                    return;
                }
                if (d().getRegistry().update(jVar)) {
                    logger.finer("Remote device was already known: " + zVarA);
                    return;
                }
                d().getConfiguration().h().execute(new vl.e(d(), iVar));
                return;
            }
            if (((nl.a) c()).C()) {
                logger.fine("Received device BYEBYE advertisement");
                if (d().getRegistry().j(iVar)) {
                    logger.fine("Removed remote device from registry: " + iVar);
                    return;
                }
                return;
            }
            logger.finer("Ignoring unknown notification message: " + c());
        } catch (ValidationException e) {
            d.warning("Validation errors of device during discovery: " + jVar);
            Iterator it = e.getErrors().iterator();
            while (it.hasNext()) {
                d.warning(((k) it.next()).toString());
            }
        }
    }
}
