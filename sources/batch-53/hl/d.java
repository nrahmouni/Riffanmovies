package hl;

import io.bidmachine.ads.networks.gam.BuildConfig;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.protocol.ProtocolCreationException;
import ql.f;
import ql.k;
import ql.l;

/* JADX INFO: compiled from: SubscriptionCallback.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class d implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Logger f143e = Logger.getLogger(d.class.getName());
    public final l a;
    public final Integer b;
    public hl.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kl.a f144d;

    /* JADX INFO: compiled from: SubscriptionCallback.java */
    public class a extends kl.b {
        public a(f fVar, Integer num, List list) {
            super(fVar, num, list);
        }

        public void M(CancelReason cancelReason) {
            synchronized (d.this) {
                d.this.q(null);
                d.this.c(this, cancelReason, null);
            }
        }

        public void b() {
            synchronized (d.this) {
                d.this.q(this);
                d.this.f(this);
            }
        }

        public void j() {
            synchronized (d.this) {
                d.f143e.fine("Local service state updated, notifying callback, sequence is: " + t());
                d.this.g(this);
                P();
            }
        }
    }

    /* JADX INFO: compiled from: SubscriptionCallback.java */
    public class b extends kl.c {
        public b(k kVar, int i) {
            super(kVar, i);
        }

        public void M(CancelReason cancelReason, UpnpResponse upnpResponse) {
            synchronized (d.this) {
                d.this.q(null);
                d.this.c(this, cancelReason, upnpResponse);
            }
        }

        public void O(int i) {
            synchronized (d.this) {
                d.this.h(this, i);
            }
        }

        public void Q(UpnpResponse upnpResponse) {
            synchronized (d.this) {
                d.this.q(null);
                d.this.i(this, upnpResponse, null);
            }
        }

        public void T(UnsupportedDataException unsupportedDataException) {
            synchronized (d.this) {
                d.this.o(this, unsupportedDataException);
            }
        }

        public void b() {
            synchronized (d.this) {
                d.this.q(this);
                d.this.f(this);
            }
        }

        public void j() {
            synchronized (d.this) {
                d.this.g(this);
            }
        }
    }

    public abstract void c(kl.a aVar, CancelReason cancelReason, UpnpResponse upnpResponse);

    public abstract void f(kl.a aVar);

    public abstract void g(kl.a aVar);

    public abstract void h(kl.a aVar, int i);

    public abstract void l(kl.a aVar, UpnpResponse upnpResponse, Exception exc, String str);

    public synchronized hl.b m() {
        return this.c;
    }

    public synchronized void p(hl.b bVar) {
        this.c = bVar;
    }

    public synchronized void q(kl.a aVar) {
        this.f144d = aVar;
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        if (m() == null) {
            throw new IllegalStateException("Callback must be executed through ControlPoint");
        }
        if (n() instanceof f) {
            d((f) this.a);
        } else if (n() instanceof k) {
            e((k) this.a);
        }
    }

    public static String a(UpnpResponse upnpResponse, Exception exc) {
        if (upnpResponse != null) {
            return "Subscription failed:  HTTP response was: " + upnpResponse.c();
        }
        if (exc == null) {
            return "Subscription failed:  No response received.";
        }
        return "Subscription failed:  Exception occured: " + exc;
    }

    public final void e(k kVar) {
        try {
            m().a().f(new b(kVar, this.b.intValue())).run();
        } catch (ProtocolCreationException e2) {
            i(this.f144d, null, e2);
        }
    }

    public l n() {
        return this.a;
    }

    public void o(kl.c cVar, UnsupportedDataException unsupportedDataException) {
        f143e.info("Invalid event message received, causing: " + unsupportedDataException);
        if (f143e.isLoggable(Level.FINE)) {
            f143e.fine("------------------------------------------------------------------------------");
            f143e.fine(unsupportedDataException.getData() != null ? unsupportedDataException.getData().toString() : BuildConfig.ADAPTER_SDK_VERSION_NAME);
            f143e.fine("------------------------------------------------------------------------------");
        }
    }

    public String toString() {
        return "(SubscriptionCallback) " + n();
    }

    public d(l lVar, int i) {
        this.a = lVar;
        this.b = Integer.valueOf(i);
    }

    public final void d(f fVar) {
        Exception e2;
        kl.b aVar;
        if (m().getRegistry().z(fVar.d().r().b(), false) == null) {
            f143e.fine("Local device service is currently not registered, failing subscription immediately");
            i(null, null, new IllegalStateException("Local device is not registered"));
            return;
        }
        try {
            aVar = new a(fVar, Integer.MAX_VALUE, Collections.EMPTY_LIST);
            try {
                f143e.fine("Local device service is currently registered, also registering subscription");
                m().getRegistry().B(aVar);
                f143e.fine("Notifying subscription callback of local subscription availablity");
                aVar.N();
                f143e.fine("Simulating first initial event for local subscription callback, sequence: " + aVar.t());
                g(aVar);
                aVar.P();
                f143e.fine("Starting to monitor state changes of local service");
                aVar.R();
            } catch (Exception e4) {
                e2 = e4;
                f143e.fine("Local callback creation failed: " + e2.toString());
                f143e.log(Level.FINE, "Exception root cause: ", om.a.a(e2));
                if (aVar != null) {
                    m().getRegistry().f(aVar);
                }
                i(aVar, null, e2);
            }
        } catch (Exception e6) {
            e2 = e6;
            aVar = null;
        }
    }

    public void i(kl.a aVar, UpnpResponse upnpResponse, Exception exc) {
        l(aVar, upnpResponse, exc, a(upnpResponse, exc));
    }
}
