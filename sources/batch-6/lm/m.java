package lm;

import java.util.logging.Logger;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.protocol.ProtocolCreationException;

/* JADX INFO: compiled from: UpnpStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m implements Runnable {
    public static Logger c = Logger.getLogger(m.class.getName());
    public final vl.a a;
    public vl.d b;

    public vl.a G() {
        return this.a;
    }

    public org.fourthline.cling.model.message.c H(org.fourthline.cling.model.message.b bVar) {
        c.fine("Processing stream request message: " + bVar);
        try {
            this.b = G().j(bVar);
            c.fine("Running protocol for synchronous message processing: " + this.b);
            this.b.run();
            org.fourthline.cling.model.message.c cVarG = this.b.g();
            if (cVarG == null) {
                c.finer("Protocol did not return any response message");
                return null;
            }
            c.finer("Protocol returned response: " + cVarG);
            return cVarG;
        } catch (ProtocolCreationException e) {
            c.warning("Processing stream request failed - " + om.a.a(e).toString());
            return new org.fourthline.cling.model.message.c(UpnpResponse.Status.NOT_IMPLEMENTED);
        }
    }

    public void I(Throwable th2) {
        vl.d dVar = this.b;
        if (dVar != null) {
            dVar.i(th2);
        }
    }

    public void J(org.fourthline.cling.model.message.c cVar) {
        vl.d dVar = this.b;
        if (dVar != null) {
            dVar.l(cVar);
        }
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }

    public m(vl.a aVar) {
        this.a = aVar;
    }
}
