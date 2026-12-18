package xl;

import java.util.logging.Logger;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.RouterException;
import ql.k;

/* JADX INFO: compiled from: SendingRenewal.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class h extends vl.g<ol.g, ol.c> {
    public static final Logger f = Logger.getLogger(h.class.getName());
    public final kl.c e;

    /* JADX INFO: compiled from: SendingRenewal.java */
    public class a implements Runnable {
        public final /* synthetic */ ol.c a;

        public a(ol.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.e.L(CancelReason.RENEWAL_FAILED, (UpnpResponse) this.a.k());
        }
    }

    /* JADX INFO: compiled from: SendingRenewal.java */
    public class b implements Runnable {
        public final /* synthetic */ ol.c a;

        public b(ol.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.e.L(CancelReason.RENEWAL_FAILED, (UpnpResponse) this.a.k());
        }
    }

    /* JADX INFO: compiled from: SendingRenewal.java */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.e.L(CancelReason.RENEWAL_FAILED, null);
        }
    }

    public h(bl.b bVar, kl.c cVar) {
        super(bVar, new ol.g(cVar, bVar.getConfiguration().g((k) cVar.H())));
        this.e = cVar;
    }

    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public ol.c d() throws RouterException {
        Logger logger = f;
        logger.fine("Sending subscription renewal request: " + e());
        try {
            org.fourthline.cling.model.message.c cVarC = c().c().c(e());
            if (cVarC == null) {
                h();
                return null;
            }
            ol.c cVar = new ol.c(cVarC);
            if (((UpnpResponse) cVarC.k()).f()) {
                logger.fine("Subscription renewal failed, response was: " + cVarC);
                c().getRegistry().g(this.e);
                c().getConfiguration().p().execute(new a(cVar));
            } else if (cVar.w()) {
                logger.fine("Subscription renewed, updating in registry, response was: " + cVarC);
                this.e.J(cVar.u());
                c().getRegistry().t(this.e);
            } else {
                logger.severe("Subscription renewal failed, invalid or missing (SID, Timeout) response headers");
                c().getConfiguration().p().execute(new b(cVar));
            }
            return cVar;
        } catch (RouterException e) {
            h();
            throw e;
        }
    }

    public void h() {
        f.fine("Subscription renewal failed, removing subscription from registry");
        c().getRegistry().g(this.e);
        c().getConfiguration().p().execute(new c());
    }
}
