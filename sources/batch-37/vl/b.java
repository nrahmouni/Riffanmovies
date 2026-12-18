package vl;

import java.net.URI;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.context.ApplicationScoped;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.InvalidValueException;
import org.fourthline.cling.model.types.NotificationSubtype;
import org.fourthline.cling.protocol.ProtocolCreationException;
import org.fourthline.cling.transport.RouterException;
import ql.k;
import ul.p;
import ul.s;
import xl.h;
import xl.i;
import xl.j;

/* JADX INFO: compiled from: ProtocolFactoryImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@ApplicationScoped
public class b implements vl.a {
    public static final Logger b = Logger.getLogger(vl.a.class.getName());
    public final bl.b a;

    /* JADX INFO: compiled from: ProtocolFactoryImpl.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UpnpRequest.Method.values().length];
            a = iArr;
            try {
                iArr[UpnpRequest.Method.NOTIFY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UpnpRequest.Method.MSEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // vl.a
    public wl.f a(ql.e eVar) {
        return new wl.f(s(), eVar);
    }

    @Override // vl.a
    public j b(kl.c cVar) {
        return new j(s(), cVar);
    }

    @Override // vl.a
    public xl.g c(kl.b bVar) {
        return new xl.g(s(), bVar);
    }

    @Override // vl.a
    public wl.e d(ql.e eVar) {
        return new wl.e(s(), eVar);
    }

    @Override // vl.a
    public wl.g e(UpnpHeader upnpHeader, int i) {
        return new wl.g(s(), upnpHeader, i);
    }

    @Override // vl.a
    public h g(kl.c cVar) {
        return new h(s(), cVar);
    }

    @Override // vl.a
    public xl.f h(jl.d dVar, URL url) {
        return new xl.f(s(), dVar, url);
    }

    @Override // vl.a
    public c i(ll.b bVar) throws ProtocolCreationException {
        Logger logger = b;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("Creating protocol for incoming asynchronous: " + bVar);
        }
        if (bVar.k() instanceof UpnpRequest) {
            int i = a.a[((UpnpRequest) bVar.k()).d().ordinal()];
            if (i == 1) {
                if (t(bVar) || u(bVar)) {
                    return m(bVar);
                }
                return null;
            }
            if (i == 2) {
                return o(bVar);
            }
        } else if (bVar.k() instanceof UpnpResponse) {
            if (u(bVar)) {
                return p(bVar);
            }
            return null;
        }
        throw new ProtocolCreationException("Protocol for incoming datagram message not found: " + bVar);
    }

    @Override // vl.a
    public d j(org.fourthline.cling.model.message.b bVar) throws ProtocolCreationException {
        Logger logger = b;
        logger.fine("Creating protocol for incoming synchronous: " + bVar);
        if (((UpnpRequest) bVar.k()).d().equals(UpnpRequest.Method.GET)) {
            return n(bVar);
        }
        if (s().getConfiguration().getNamespace().m(bVar.v())) {
            if (((UpnpRequest) bVar.k()).d().equals(UpnpRequest.Method.POST)) {
                return k(bVar);
            }
        } else if (s().getConfiguration().getNamespace().o(bVar.v())) {
            if (((UpnpRequest) bVar.k()).d().equals(UpnpRequest.Method.SUBSCRIBE)) {
                return q(bVar);
            }
            if (((UpnpRequest) bVar.k()).d().equals(UpnpRequest.Method.UNSUBSCRIBE)) {
                return r(bVar);
            }
        } else if (s().getConfiguration().getNamespace().n(bVar.v())) {
            if (((UpnpRequest) bVar.k()).d().equals(UpnpRequest.Method.NOTIFY)) {
                return l(bVar);
            }
        } else if (bVar.v().getPath().contains("/event/cb")) {
            logger.warning("Fixing trailing garbage in event message path: " + bVar.v().getPath());
            String string = bVar.v().toString();
            bVar.x(URI.create(string.substring(0, string.indexOf("/cb") + 3)));
            if (s().getConfiguration().getNamespace().n(bVar.v()) && ((UpnpRequest) bVar.k()).d().equals(UpnpRequest.Method.NOTIFY)) {
                return l(bVar);
            }
        }
        throw new ProtocolCreationException("Protocol for message type not found: " + bVar);
    }

    public xl.a k(org.fourthline.cling.model.message.b bVar) {
        return new xl.a(s(), bVar);
    }

    public xl.b l(org.fourthline.cling.model.message.b bVar) {
        return new xl.b(s(), bVar);
    }

    public c m(ll.b<UpnpRequest> bVar) {
        return new wl.a(s(), bVar);
    }

    public xl.c n(org.fourthline.cling.model.message.b bVar) {
        return new xl.c(s(), bVar);
    }

    public c o(ll.b<UpnpRequest> bVar) {
        return new wl.b(s(), bVar);
    }

    public c p(ll.b<UpnpResponse> bVar) {
        return new wl.c(s(), bVar);
    }

    public xl.d q(org.fourthline.cling.model.message.b bVar) {
        return new xl.d(s(), bVar);
    }

    public xl.e r(org.fourthline.cling.model.message.b bVar) {
        return new xl.e(s(), bVar);
    }

    public bl.b s() {
        return this.a;
    }

    public b(bl.b bVar) {
        b.fine("Creating ProtocolFactory: " + getClass().getName());
        this.a = bVar;
    }

    @Override // vl.a
    public i f(kl.c cVar) throws ProtocolCreationException {
        try {
            return new i(s(), cVar, s().c().d(((ql.j) ((ql.i) ((k) cVar.H()).d()).r()).e()));
        } catch (RouterException e) {
            throw new ProtocolCreationException("Failed to obtain local stream servers (for event callback URL creation) from router", e);
        }
    }

    public boolean t(ll.b bVar) {
        String strF = bVar.j().f(UpnpHeader.Type.NTS.getHttpName());
        if (strF != null && strF.equals(NotificationSubtype.BYEBYE.getHeaderString())) {
            return true;
        }
        return false;
    }

    public boolean u(ll.b bVar) {
        s[] sVarArrQ = s().getConfiguration().q();
        if (sVarArrQ == null) {
            return false;
        }
        if (sVarArrQ.length == 0) {
            return true;
        }
        String strF = bVar.j().f(UpnpHeader.Type.USN.getHttpName());
        if (strF == null) {
            return false;
        }
        try {
            p pVarC = p.c(strF);
            for (s sVar : sVarArrQ) {
                if (pVarC.a().c(sVar)) {
                    return true;
                }
            }
        } catch (InvalidValueException unused) {
            b.finest("Not a named service type header value: " + strF);
        }
        b.fine("Service advertisement not supported, dropping it: " + strF);
        return false;
    }
}
