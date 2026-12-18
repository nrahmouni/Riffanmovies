package wl;

import il.k;
import java.util.Iterator;
import java.util.logging.Logger;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.RouterException;
import ql.i;
import ql.j;
import ul.z;

/* JADX INFO: compiled from: ReceivingSearchResponse.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c extends vl.c<nl.c> {
    public static final Logger d = Logger.getLogger(c.class.getName());

    public c(bl.b bVar, ll.b<UpnpResponse> bVar2) {
        super(bVar, new nl.c(bVar2));
    }

    public void a() throws RouterException {
        if (!((nl.c) c()).B()) {
            d.fine("Ignoring invalid search response message: " + c());
            return;
        }
        z zVarA = ((nl.c) c()).A();
        if (zVarA == null) {
            d.fine("Ignoring search response message without UDN: " + c());
            return;
        }
        j jVar = new j((nl.c) c());
        Logger logger = d;
        logger.fine("Received device search response: " + jVar);
        if (d().getRegistry().update(jVar)) {
            logger.fine("Remote device was already known: " + zVarA);
            return;
        }
        try {
            i iVar = new i(jVar);
            if (jVar.d() == null) {
                logger.finer("Ignoring message without location URL header: " + c());
                return;
            }
            if (jVar.a() == null) {
                logger.finer("Ignoring message without max-age header: " + c());
                return;
            }
            d().getConfiguration().h().execute(new vl.e(d(), iVar));
        } catch (ValidationException e) {
            d.warning("Validation errors of device during discovery: " + jVar);
            Iterator it = e.getErrors().iterator();
            while (it.hasNext()) {
                d.warning(((k) it.next()).toString());
            }
        }
    }
}
