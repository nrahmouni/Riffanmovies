package km;

import ek.f;
import ik.h;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import lm.j;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.transport.spi.InitializationException;
import pl.d;

/* JADX INFO: compiled from: StreamClientImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends lm.a<km.b, C0019c> {
    public static final Logger d = Logger.getLogger(j.class.getName());
    public final km.b b;
    public final org.eclipse.jetty.client.a c;

    /* JADX INFO: compiled from: StreamClientImpl.java */
    public class a extends al.a {
        public void e0() throws Exception {
        }

        public a(ExecutorService executorService) {
            super(executorService);
        }
    }

    /* JADX INFO: compiled from: StreamClientImpl.java */
    public class b implements Callable<org.fourthline.cling.model.message.c> {
        public final /* synthetic */ org.fourthline.cling.model.message.b a;
        public final /* synthetic */ C0019c b;

        public b(org.fourthline.cling.model.message.b bVar, C0019c c0019c) {
            this.a = bVar;
            this.b = c0019c;
        }

        @Override // java.util.concurrent.Callable
        public org.fourthline.cling.model.message.c call() throws Exception {
            if (c.d.isLoggable(Level.FINE)) {
                c.d.fine("Sending HTTP request: " + this.a);
            }
            c.this.c.T0(this.b);
            int iD0 = this.b.d0();
            if (iD0 == 7) {
                try {
                    return this.b.l0();
                } catch (Throwable th) {
                    c.d.log(Level.WARNING, "Error reading response: " + this.a, om.a.a(th));
                    return null;
                }
            }
            if (iD0 == 11 || iD0 == 9) {
                return null;
            }
            c.d.warning("Unhandled HTTP exchange status: " + iD0);
            return null;
        }
    }

    /* JADX INFO: renamed from: km.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StreamClientImpl.java */
    public static class C0019c extends f {
        public final km.b E;
        public final org.eclipse.jetty.client.a F;
        public final org.fourthline.cling.model.message.b G;

        public C0019c(km.b bVar, org.eclipse.jetty.client.a aVar, org.fourthline.cling.model.message.b bVar2) {
            super(true);
            this.E = bVar;
            this.F = aVar;
            this.G = bVar2;
            k0();
            j0();
            i0();
        }

        public org.fourthline.cling.model.message.c l0() {
            UpnpResponse upnpResponse = new UpnpResponse(f0(), UpnpResponse.Status.getByStatusCode(f0()).getStatusMsg());
            if (c.d.isLoggable(Level.FINE)) {
                c.d.fine("Received response: " + upnpResponse);
            }
            org.fourthline.cling.model.message.c cVar = new org.fourthline.cling.model.message.c(upnpResponse);
            ll.c cVar2 = new ll.c();
            org.eclipse.jetty.http.a aVarE0 = e0();
            for (String str : aVarE0.u()) {
                Iterator it = aVarE0.A(str).iterator();
                while (it.hasNext()) {
                    cVar2.a(str, (String) it.next());
                }
            }
            cVar.t(cVar2);
            byte[] bArrH0 = h0();
            if (bArrH0 != null && bArrH0.length > 0 && cVar.p()) {
                if (c.d.isLoggable(Level.FINE)) {
                    c.d.fine("Response contains textual entity body, converting then setting string on message");
                }
                try {
                    cVar.s(bArrH0);
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException("Unsupported character encoding: " + e, e);
                }
            } else if (bArrH0 != null && bArrH0.length > 0) {
                if (c.d.isLoggable(Level.FINE)) {
                    c.d.fine("Response contains binary entity body, setting bytes on message");
                }
                cVar.r(UpnpMessage.BodyType.BYTES, bArrH0);
            } else if (c.d.isLoggable(Level.FINE)) {
                c.d.fine("Response did not contain entity body");
            }
            if (c.d.isLoggable(Level.FINE)) {
                c.d.fine("Response message complete: " + cVar);
            }
            return cVar;
        }

        public km.b m0() {
            return this.E;
        }

        public org.fourthline.cling.model.message.b n0() {
            return this.G;
        }

        public void i0() {
            om.c cVar;
            String strH;
            if (n0().n()) {
                if (n0().g() == UpnpMessage.BodyType.STRING) {
                    if (c.d.isLoggable(Level.FINE)) {
                        c.d.fine("Writing textual request body: " + n0());
                    }
                    if (n0().i() != null) {
                        cVar = (om.c) n0().i().b();
                    } else {
                        cVar = d.d;
                    }
                    if (n0().h() != null) {
                        strH = n0().h();
                    } else {
                        strH = "UTF-8";
                    }
                    R(cVar.toString());
                    try {
                        h hVar = new h(n0().d(), strH);
                        T("Content-Length", String.valueOf(hVar.length()));
                        P(hVar);
                        return;
                    } catch (UnsupportedEncodingException e) {
                        throw new RuntimeException("Unsupported character encoding: " + strH, e);
                    }
                }
                if (c.d.isLoggable(Level.FINE)) {
                    c.d.fine("Writing binary request body: " + n0());
                }
                if (n0().i() != null) {
                    R(((om.c) n0().i().b()).toString());
                    h hVar2 = new h(n0().f());
                    T("Content-Length", String.valueOf(hVar2.length()));
                    P(hVar2);
                    return;
                }
                throw new RuntimeException("Missing content type header in request message: " + this.G);
            }
        }

        public void j0() {
            ll.c cVarJ = n0().j();
            if (c.d.isLoggable(Level.FINE)) {
                c.d.fine("Writing headers on HttpContentExchange: " + cVarJ.size());
            }
            UpnpHeader.Type type = UpnpHeader.Type.USER_AGENT;
            if (!cVarJ.o(type)) {
                T(type.getHttpName(), m0().d(n0().l(), n0().m()));
            }
            for (Map.Entry entry : cVarJ.entrySet()) {
                for (String str : (List) entry.getValue()) {
                    String str2 = (String) entry.getKey();
                    if (c.d.isLoggable(Level.FINE)) {
                        c.d.fine("Setting header '" + str2 + "': " + str);
                    }
                    c(str2, str);
                }
            }
        }

        public void k0() {
            UpnpRequest upnpRequest = (UpnpRequest) n0().k();
            if (c.d.isLoggable(Level.FINE)) {
                c.d.fine("Preparing HTTP request message with method '" + upnpRequest.c() + "': " + n0());
            }
            b0(upnpRequest.e().toString());
            O(upnpRequest.c());
        }

        @Override // ek.i
        public void y(Throwable th) {
            c.d.log(Level.WARNING, "HTTP connection failed: " + this.G, om.a.a(th));
        }

        @Override // ek.i
        public void z(Throwable th) {
            c.d.log(Level.WARNING, "HTTP request failed: " + this.G, om.a.a(th));
        }
    }

    public boolean e(Throwable th) {
        return false;
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public Callable<org.fourthline.cling.model.message.c> c(org.fourthline.cling.model.message.b bVar, C0019c c0019c) {
        return new b(bVar, c0019c);
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public C0019c d(org.fourthline.cling.model.message.b bVar) {
        return new C0019c(getConfiguration(), this.c, bVar);
    }

    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public km.b getConfiguration() {
        return this.b;
    }

    public void stop() {
        try {
            this.c.stop();
        } catch (Exception e) {
            d.info("Error stopping HTTP client: " + e);
        }
    }

    public c(km.b bVar) throws InitializationException {
        this.b = bVar;
        d.info("Starting Jetty HttpClient...");
        org.eclipse.jetty.client.a aVar = new org.eclipse.jetty.client.a();
        this.c = aVar;
        aVar.X0(new a(getConfiguration().c()));
        aVar.Y0((bVar.a() + 5) * 1000);
        aVar.V0((bVar.a() + 5) * 1000);
        aVar.W0(bVar.e());
        try {
            aVar.start();
        } catch (Exception e) {
            throw new InitializationException("Could not start Jetty HTTP client: " + e, e);
        }
    }

    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public void b(C0019c c0019c) {
        c0019c.e();
    }
}
