package wl;

import il.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import nl.j;
import nl.k;
import nl.l;
import nl.m;
import nl.n;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.transport.RouterException;
import pl.c0;
import pl.t;
import pl.v;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: ReceivingSearch.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b extends vl.c<nl.b> {
    public static final Logger e;
    public static final boolean f;
    public final Random d;

    public void l(j jVar) {
    }

    static {
        Logger logger = Logger.getLogger(b.class.getName());
        e = logger;
        f = logger.isLoggable(Level.FINE);
    }

    public b(bl.b bVar, ll.b<UpnpRequest> bVar2) {
        super(bVar, new nl.b(bVar2));
        this.d = new Random();
    }

    public List<j> f(ql.e eVar, h hVar) {
        ArrayList arrayList = new ArrayList();
        if (eVar.A()) {
            arrayList.add(new l((ll.b) c(), h(hVar, eVar), eVar));
        }
        arrayList.add(new n((ll.b) c(), h(hVar, eVar), eVar));
        arrayList.add(new k((ll.b) c(), h(hVar, eVar), eVar));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l((j) it.next());
        }
        return arrayList;
    }

    public List<j> g(ql.e eVar, h hVar) {
        ArrayList arrayList = new ArrayList();
        for (s sVar : eVar.k()) {
            m mVar = new m((ll.b) c(), h(hVar, eVar), eVar, sVar);
            l(mVar);
            arrayList.add(mVar);
        }
        return arrayList;
    }

    public il.e h(h hVar, ql.e eVar) {
        return new il.e(hVar, d().getConfiguration().getNamespace().f(eVar));
    }

    public void m(UpnpHeader upnpHeader, h hVar) throws RouterException {
        if (upnpHeader instanceof t) {
            n(hVar);
            return;
        }
        if (upnpHeader instanceof pl.s) {
            p(hVar);
            return;
        }
        if (upnpHeader instanceof c0) {
            r((z) upnpHeader.b(), hVar);
            return;
        }
        if (upnpHeader instanceof pl.e) {
            o((ul.j) upnpHeader.b(), hVar);
            return;
        }
        if (upnpHeader instanceof v) {
            q((s) upnpHeader.b(), hVar);
            return;
        }
        e.warning("Non-implemented search request target: " + upnpHeader.getClass());
    }

    public void n(h hVar) throws RouterException {
        if (f) {
            e.fine("Responding to 'all' search with advertisement messages for all local devices");
        }
        for (ql.e eVar : d().getRegistry().w()) {
            if (!i(eVar)) {
                if (f) {
                    e.finer("Sending root device messages: " + eVar);
                }
                Iterator<j> it = f(eVar, hVar).iterator();
                while (it.hasNext()) {
                    d().c().b(it.next());
                }
                if (eVar.w()) {
                    for (ql.e eVar2 : (ql.e[]) eVar.i()) {
                        if (f) {
                            e.finer("Sending embedded device messages: " + eVar2);
                        }
                        Iterator<j> it2 = f(eVar2, hVar).iterator();
                        while (it2.hasNext()) {
                            d().c().b(it2.next());
                        }
                    }
                }
                List<j> listG = g(eVar, hVar);
                if (listG.size() > 0) {
                    if (f) {
                        e.finer("Sending service type messages");
                    }
                    Iterator<j> it3 = listG.iterator();
                    while (it3.hasNext()) {
                        d().c().b(it3.next());
                    }
                }
            }
        }
    }

    public void o(ul.j jVar, h hVar) throws RouterException {
        e.fine("Responding to device type search: " + jVar);
        for (ql.a aVar : d().getRegistry().v(jVar)) {
            if (aVar instanceof ql.e) {
                ql.e eVar = (ql.e) aVar;
                if (!i(eVar)) {
                    e.finer("Sending matching device type search result for: " + aVar);
                    k kVar = new k((ll.b) c(), h(hVar, eVar), eVar);
                    l(kVar);
                    d().c().b(kVar);
                }
            }
        }
    }

    public void p(h hVar) throws RouterException {
        e.fine("Responding to root device search with advertisement messages for all local root devices");
        for (ql.e eVar : d().getRegistry().w()) {
            if (!i(eVar)) {
                l lVar = new l((ll.b) c(), h(hVar, eVar), eVar);
                l(lVar);
                d().c().b(lVar);
            }
        }
    }

    public void q(s sVar, h hVar) throws RouterException {
        e.fine("Responding to service type search: " + sVar);
        for (ql.a aVar : d().getRegistry().o(sVar)) {
            if (aVar instanceof ql.e) {
                ql.e eVar = (ql.e) aVar;
                if (!i(eVar)) {
                    e.finer("Sending matching service type search result: " + aVar);
                    m mVar = new m((ll.b) c(), h(hVar, eVar), eVar, sVar);
                    l(mVar);
                    d().c().b(mVar);
                }
            }
        }
    }

    public void a() throws RouterException {
        if (d().c() == null) {
            e.fine("Router hasn't completed initialization, ignoring received search message");
            return;
        }
        if (!((nl.b) c()).z()) {
            e.fine("Invalid search request, no or invalid MAN ssdp:discover header: " + c());
            return;
        }
        UpnpHeader upnpHeaderY = ((nl.b) c()).y();
        if (upnpHeaderY == null) {
            e.fine("Invalid search request, did not contain ST header: " + c());
            return;
        }
        List listD = d().c().d(((nl.b) c()).u());
        if (listD.size() == 0) {
            e.fine("Aborting search response, no active stream servers found (network disabled?)");
            return;
        }
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            m(upnpHeaderY, (h) it.next());
        }
    }

    public boolean e() throws InterruptedException {
        Integer numX = ((nl.b) c()).x();
        if (numX == null) {
            e.fine("Invalid search request, did not contain MX header: " + c());
            return false;
        }
        if (numX.intValue() > 120 || numX.intValue() <= 0) {
            numX = pl.m.c;
        }
        if (d().getRegistry().w().size() > 0) {
            int iNextInt = this.d.nextInt(numX.intValue() * 1000);
            e.fine("Sleeping " + iNextInt + " milliseconds to avoid flooding with search responses");
            Thread.sleep((long) iNextInt);
            return true;
        }
        return true;
    }

    public boolean i(ql.e eVar) {
        il.c cVarN = d().getRegistry().n(eVar.r().b());
        if (cVarN != null && !cVarN.a()) {
            return true;
        }
        return false;
    }

    public void r(z zVar, h hVar) throws RouterException {
        ql.a aVarA = d().getRegistry().A(zVar, false);
        if (aVarA != null && (aVarA instanceof ql.e)) {
            ql.e eVar = (ql.e) aVarA;
            if (i(eVar)) {
                return;
            }
            e.fine("Responding to UDN device search: " + zVar);
            n nVar = new n((ll.b) c(), h(hVar, eVar), eVar);
            l(nVar);
            d().c().b(nVar);
        }
    }
}
