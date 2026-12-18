package xl;

import java.util.logging.Logger;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.RouterException;
import ql.k;

/* JADX INFO: compiled from: SendingUnsubscribe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class j extends vl.g<ol.j, org.fourthline.cling.model.message.c> {
    public static final Logger f = Logger.getLogger(j.class.getName());
    public final kl.c e;

    /* JADX INFO: compiled from: SendingUnsubscribe.java */
    public class a implements Runnable {
        public final /* synthetic */ org.fourthline.cling.model.message.c a;

        public a(org.fourthline.cling.model.message.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            org.fourthline.cling.model.message.c cVar = this.a;
            if (cVar == null) {
                j.f.fine("Unsubscribe failed, no response received");
                j.this.e.L(CancelReason.UNSUBSCRIBE_FAILED, null);
                return;
            }
            if (((UpnpResponse) cVar.k()).f()) {
                j.f.fine("Unsubscribe failed, response was: " + this.a);
                j.this.e.L(CancelReason.UNSUBSCRIBE_FAILED, (UpnpResponse) this.a.k());
                return;
            }
            j.f.fine("Unsubscribe successful, response was: " + this.a);
            j.this.e.L(null, (UpnpResponse) this.a.k());
        }
    }

    public j(bl.b bVar, kl.c cVar) {
        super(bVar, new ol.j(cVar, bVar.getConfiguration().g((k) cVar.H())));
        this.e = cVar;
    }

    public org.fourthline.cling.model.message.c d() throws RouterException {
        f.fine("Sending unsubscribe request: " + e());
        try {
            org.fourthline.cling.model.message.c cVarC = c().c().c(e());
            h(cVarC);
            return cVarC;
        } catch (Throwable th) {
            h(null);
            throw th;
        }
    }

    public void h(org.fourthline.cling.model.message.c cVar) {
        c().getRegistry().g(this.e);
        c().getConfiguration().p().execute(new a(cVar));
    }
}
