package xl;

import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.RouterException;
import ql.k;

/* JADX INFO: compiled from: SendingSubscribe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class i extends vl.g<ol.h, ol.c> {
    public static final Logger f = Logger.getLogger(i.class.getName());
    public final kl.c e;

    /* JADX INFO: compiled from: SendingSubscribe.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.e.P(null);
        }
    }

    /* JADX INFO: compiled from: SendingSubscribe.java */
    public class b implements Runnable {
        public final /* synthetic */ ol.c a;

        public b(ol.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.e.P((UpnpResponse) this.a.k());
        }
    }

    /* JADX INFO: compiled from: SendingSubscribe.java */
    public class c implements Runnable {
        public final /* synthetic */ ol.c a;

        public c(ol.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.e.P((UpnpResponse) this.a.k());
        }
    }

    /* JADX INFO: compiled from: SendingSubscribe.java */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.e.N();
        }
    }

    /* JADX INFO: compiled from: SendingSubscribe.java */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.e.P(null);
        }
    }

    public i(bl.b bVar, kl.c cVar, List<il.h> list) {
        super(bVar, new ol.h(cVar, cVar.R(list, bVar.getConfiguration().getNamespace()), bVar.getConfiguration().g((k) cVar.H())));
        this.e = cVar;
    }

    public void h() {
        f.fine("Subscription failed");
        c().getConfiguration().p().execute(new e());
    }

    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public ol.c d() throws RouterException {
        if (!((ol.h) e()).y()) {
            f.fine("Subscription failed, no active local callback URLs available (network disabled?)");
            c().getConfiguration().p().execute(new a());
            return null;
        }
        Logger logger = f;
        logger.fine("Sending subscription request: " + e());
        try {
            c().getRegistry().e(this.e);
            try {
                org.fourthline.cling.model.message.c cVarC = c().c().c(e());
                if (cVarC == null) {
                    h();
                    c().getRegistry().i(this.e);
                    return null;
                }
                ol.c cVar = new ol.c(cVarC);
                if (((UpnpResponse) cVarC.k()).f()) {
                    logger.fine("Subscription failed, response was: " + cVar);
                    c().getConfiguration().p().execute(new b(cVar));
                } else if (!cVar.w()) {
                    logger.severe("Subscription failed, invalid or missing (SID, Timeout) response headers");
                    c().getConfiguration().p().execute(new c(cVar));
                } else {
                    logger.fine("Subscription established, adding to registry, response was: " + cVarC);
                    this.e.K(cVar.v());
                    this.e.J(cVar.u());
                    c().getRegistry().y(this.e);
                    c().getConfiguration().p().execute(new d());
                }
                c().getRegistry().i(this.e);
                return cVar;
            } catch (RouterException unused) {
                h();
                c().getRegistry().i(this.e);
                return null;
            }
        } catch (Throwable th) {
            c().getRegistry().i(this.e);
            throw th;
        }
    }
}
