package xl;

import java.util.logging.Logger;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.RouterException;
import ql.k;

/* JADX INFO: compiled from: ReceivingEvent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b extends vl.d<org.fourthline.cling.model.message.b, ol.f> {
    public static final Logger g = Logger.getLogger(b.class.getName());

    /* JADX INFO: compiled from: ReceivingEvent.java */
    public class a implements Runnable {
        public final /* synthetic */ kl.c a;
        public final /* synthetic */ UnsupportedDataException b;

        public a(kl.c cVar, UnsupportedDataException unsupportedDataException) {
            this.a = cVar;
            this.b = unsupportedDataException;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.T(this.b);
        }
    }

    /* JADX INFO: renamed from: xl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReceivingEvent.java */
    public class RunnableC0002b implements Runnable {
        public final /* synthetic */ kl.c a;
        public final /* synthetic */ ol.a b;

        public RunnableC0002b(kl.c cVar, ol.a aVar) {
            this.a = cVar;
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.g.fine("Calling active subscription with event state variable values");
            this.a.U(this.b.y(), this.b.A());
        }
    }

    public b(bl.b bVar, org.fourthline.cling.model.message.b bVar2) {
        super(bVar, bVar2);
    }

    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public ol.f f() throws RouterException {
        if (!((org.fourthline.cling.model.message.b) c()).q()) {
            g.warning("Received without or with invalid Content-Type: " + c());
        }
        sl.f fVar = (sl.f) d().getRegistry().C(sl.f.class, ((org.fourthline.cling.model.message.b) c()).v());
        if (fVar == null) {
            g.fine("No local resource found: " + c());
            return new ol.f(new UpnpResponse(UpnpResponse.Status.NOT_FOUND));
        }
        ol.a aVar = new ol.a((org.fourthline.cling.model.message.b) c(), (k) fVar.a());
        if (aVar.B() == null) {
            g.fine("Subscription ID missing in event request: " + c());
            return new ol.f(new UpnpResponse(UpnpResponse.Status.PRECONDITION_FAILED));
        }
        if (!aVar.C()) {
            g.fine("Missing NT and/or NTS headers in event request: " + c());
            return new ol.f(new UpnpResponse(UpnpResponse.Status.BAD_REQUEST));
        }
        if (!aVar.C()) {
            g.fine("Invalid NT and/or NTS headers in event request: " + c());
            return new ol.f(new UpnpResponse(UpnpResponse.Status.PRECONDITION_FAILED));
        }
        if (aVar.y() == null) {
            g.fine("Sequence missing in event request: " + c());
            return new ol.f(new UpnpResponse(UpnpResponse.Status.PRECONDITION_FAILED));
        }
        try {
            d().getConfiguration().r().b(aVar);
            kl.c cVarL = d().getRegistry().l(aVar.B());
            if (cVarL == null) {
                g.severe("Invalid subscription ID, no active subscription: " + aVar);
                return new ol.f(new UpnpResponse(UpnpResponse.Status.PRECONDITION_FAILED));
            }
            d().getConfiguration().p().execute(new RunnableC0002b(cVarL, aVar));
            return new ol.f();
        } catch (UnsupportedDataException e) {
            g.fine("Can't read event message request body, " + e);
            kl.c cVarP = d().getRegistry().p(aVar.B());
            if (cVarP != null) {
                d().getConfiguration().p().execute(new a(cVarP, e));
            }
            return new ol.f(new UpnpResponse(UpnpResponse.Status.INTERNAL_SERVER_ERROR));
        }
    }
}
