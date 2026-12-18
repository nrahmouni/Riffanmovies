package xl;

import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: ReceivingSubscribe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends vl.d<org.fourthline.cling.model.message.b, ol.i> {
    public static final Logger h = Logger.getLogger(d.class.getName());
    public kl.b g;

    /* JADX INFO: compiled from: ReceivingSubscribe.java */
    public class a extends kl.b {
        public void M(CancelReason cancelReason) {
        }

        public void b() {
        }

        public a(ql.f fVar, Integer num, List list) {
            super(fVar, num, list);
        }

        public void j() {
            d.this.d().getConfiguration().j().execute(d.this.d().a().c(this));
        }
    }

    @Override // vl.d
    public void i(Throwable th2) {
        if (this.g == null) {
            return;
        }
        h.fine("Response could not be send to subscriber, removing local GENA subscription: " + this.g);
        d().getRegistry().f(this.g);
    }

    @Override // vl.d
    public void l(org.fourthline.cling.model.message.c cVar) {
        if (this.g == null) {
            return;
        }
        if (cVar != null && !((UpnpResponse) cVar.k()).f() && this.g.t().c().longValue() == 0) {
            Logger logger = h;
            logger.fine("Establishing subscription");
            this.g.R();
            this.g.N();
            logger.fine("Response to subscription sent successfully, now sending initial event asynchronously");
            d().getConfiguration().h().execute(d().a().c(this.g));
            return;
        }
        if (this.g.t().c().longValue() == 0) {
            Logger logger2 = h;
            logger2.fine("Subscription request's response aborted, not sending initial event");
            if (cVar == null) {
                logger2.fine("Reason: No response at all from subscriber");
            } else {
                logger2.fine("Reason: " + cVar.k());
            }
            logger2.fine("Removing subscription from registry: " + this.g);
            d().getRegistry().f(this.g);
        }
    }

    public d(bl.b bVar, org.fourthline.cling.model.message.b bVar2) {
        super(bVar, bVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vl.d
    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public ol.i f() throws RouterException {
        sl.g gVar = (sl.g) d().getRegistry().C(sl.g.class, ((org.fourthline.cling.model.message.b) c()).v());
        if (gVar == null) {
            h.fine("No local resource found: " + c());
            return null;
        }
        Logger logger = h;
        logger.fine("Found local event subscription matching relative request URI: " + ((org.fourthline.cling.model.message.b) c()).v());
        ol.b bVar = new ol.b((org.fourthline.cling.model.message.b) c(), (ql.f) gVar.a());
        if (bVar.A() != null && (bVar.B() || bVar.y() != null)) {
            logger.fine("Subscription ID and NT or Callback in subscribe request: " + c());
            return new ol.i(UpnpResponse.Status.BAD_REQUEST);
        }
        if (bVar.A() != null) {
            return o((ql.f) gVar.a(), bVar);
        }
        if (bVar.B() && bVar.y() != null) {
            return n((ql.f) gVar.a(), bVar);
        }
        logger.fine("No subscription ID, no NT or Callback, neither subscription or renewal: " + c());
        return new ol.i(UpnpResponse.Status.PRECONDITION_FAILED);
    }

    public ol.i n(ql.f fVar, ol.b bVar) {
        Integer numZ;
        List listY = bVar.y();
        if (listY != null && listY.size() != 0) {
            if (!bVar.B()) {
                h.fine("Missing or invalid NT header in subscribe request: " + c());
                return new ol.i(UpnpResponse.Status.PRECONDITION_FAILED);
            }
            if (d().getConfiguration().u()) {
                numZ = null;
            } else {
                numZ = bVar.z();
            }
            try {
                this.g = new a(fVar, numZ, listY);
                Logger logger = h;
                logger.fine("Adding subscription to registry: " + this.g);
                d().getRegistry().B(this.g);
                logger.fine("Returning subscription response, waiting to send initial event");
                return new ol.i(this.g);
            } catch (Exception e) {
                h.warning("Couldn't create local subscription to service: " + om.a.a(e));
                return new ol.i(UpnpResponse.Status.INTERNAL_SERVER_ERROR);
            }
        }
        h.fine("Missing or invalid Callback URLs in subscribe request: " + c());
        return new ol.i(UpnpResponse.Status.PRECONDITION_FAILED);
    }

    public ol.i o(ql.f fVar, ol.b bVar) {
        kl.b bVarA = d().getRegistry().a(bVar.A());
        this.g = bVarA;
        if (bVarA == null) {
            h.fine("Invalid subscription ID for renewal request: " + c());
            return new ol.i(UpnpResponse.Status.PRECONDITION_FAILED);
        }
        Logger logger = h;
        logger.fine("Renewing subscription: " + this.g);
        this.g.S(bVar.z());
        if (d().getRegistry().r(this.g)) {
            return new ol.i(this.g);
        }
        logger.fine("Subscription went away before it could be renewed: " + c());
        return new ol.i(UpnpResponse.Status.PRECONDITION_FAILED);
    }
}
