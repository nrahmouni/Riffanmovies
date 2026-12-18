package im;

import bl.c;
import il.h;
import java.net.BindException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.context.ApplicationScoped;
import lm.f;
import lm.g;
import lm.j;
import lm.l;
import lm.m;
import org.fourthline.cling.protocol.ProtocolCreationException;
import org.fourthline.cling.transport.RouterException;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.NoNetworkException;

/* JADX INFO: compiled from: RouterImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@ApplicationScoped
public class b implements a {
    public static Logger l = Logger.getLogger(a.class.getName());
    public c a;
    public vl.a b;
    public volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ReentrantReadWriteLock f184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Lock f185e;
    public Lock f;
    public g g;
    public j h;
    public final Map<NetworkInterface, f> i;
    public final Map<InetAddress, lm.c> j;
    public final Map<InetAddress, l> k;

    public int h() {
        return 6000;
    }

    @Override // im.a
    public vl.a a() {
        return this.b;
    }

    @Override // im.a
    public void b(org.fourthline.cling.model.message.a aVar) throws RouterException {
        j(this.f185e);
        try {
            if (this.c) {
                Iterator<lm.c> it = this.j.values().iterator();
                while (it.hasNext()) {
                    it.next().b(aVar);
                }
            } else {
                l.fine("Router disabled, not sending datagram: " + aVar);
            }
        } finally {
            n(this.f185e);
        }
    }

    @Override // im.a
    public org.fourthline.cling.model.message.c c(org.fourthline.cling.model.message.b bVar) throws RouterException {
        j(this.f185e);
        try {
            if (!this.c) {
                l.fine("Router disabled, not sending stream request: " + bVar);
            } else {
                if (this.h != null) {
                    l.fine("Sending via TCP unicast stream: " + bVar);
                    try {
                        org.fourthline.cling.model.message.c cVarA = this.h.a(bVar);
                        n(this.f185e);
                        return cVarA;
                    } catch (InterruptedException e2) {
                        throw new RouterException("Sending stream request was interrupted", e2);
                    }
                }
                l.fine("No StreamClient available, not sending: " + bVar);
            }
            n(this.f185e);
            return null;
        } catch (Throwable th) {
            n(this.f185e);
            throw th;
        }
    }

    @Override // im.a
    public List<h> d(InetAddress inetAddress) throws RouterException {
        l lVar;
        j(this.f185e);
        try {
            if (!this.c || this.k.size() <= 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (inetAddress == null || (lVar = this.k.get(inetAddress)) == null) {
                for (Map.Entry<InetAddress, l> entry : this.k.entrySet()) {
                    arrayList.add(new h(entry.getKey(), entry.getValue().t(), this.g.h(entry.getKey())));
                }
            } else {
                arrayList.add(new h(inetAddress, lVar.t(), this.g.h(inetAddress)));
            }
            return arrayList;
        } finally {
            n(this.f185e);
        }
    }

    @Override // im.a
    public void e(m mVar) {
        if (!this.c) {
            l.fine("Router disabled, ignoring incoming: " + mVar);
            return;
        }
        l.fine("Received synchronous stream: " + mVar);
        getConfiguration().j().execute(mVar);
    }

    @Override // im.a
    public boolean enable() throws RouterException {
        boolean z;
        j(this.f);
        try {
            if (this.c) {
                z = false;
            } else {
                try {
                    l.fine("Starting networking services...");
                    g gVarE = getConfiguration().e();
                    this.g = gVarE;
                    m(gVarE.f());
                    l(this.g.a());
                    if (!this.g.c()) {
                        throw new NoNetworkException("No usable network interface and/or addresses available, check the log for errors.");
                    }
                    this.h = getConfiguration().c();
                    z = true;
                    this.c = true;
                } catch (InitializationException e2) {
                    i(e2);
                    z = false;
                }
            }
            n(this.f);
            return z;
        } catch (Throwable th) {
            n(this.f);
            throw th;
        }
    }

    @Override // im.a
    public void f(ll.b bVar) {
        if (!this.c) {
            l.fine("Router disabled, ignoring incoming message: " + bVar);
            return;
        }
        try {
            vl.c cVarI = a().i(bVar);
            if (cVarI == null) {
                if (l.isLoggable(Level.FINEST)) {
                    l.finest("No protocol, ignoring received message: " + bVar);
                    return;
                }
                return;
            }
            if (l.isLoggable(Level.FINE)) {
                l.fine("Received asynchronous message: " + bVar);
            }
            getConfiguration().h().execute(cVarI);
        } catch (ProtocolCreationException e2) {
            l.warning("Handling received datagram failed - " + om.a.a(e2).toString());
        }
    }

    public boolean g() throws RouterException {
        j(this.f);
        try {
            if (!this.c) {
                return false;
            }
            l.fine("Disabling network services...");
            if (this.h != null) {
                l.fine("Stopping stream client connection management/pool");
                this.h.stop();
                this.h = null;
            }
            for (Map.Entry<InetAddress, l> entry : this.k.entrySet()) {
                l.fine("Stopping stream server on address: " + entry.getKey());
                entry.getValue().stop();
            }
            this.k.clear();
            for (Map.Entry<NetworkInterface, f> entry2 : this.i.entrySet()) {
                l.fine("Stopping multicast receiver on interface: " + entry2.getKey().getDisplayName());
                entry2.getValue().stop();
            }
            this.i.clear();
            for (Map.Entry<InetAddress, lm.c> entry3 : this.j.entrySet()) {
                l.fine("Stopping datagram I/O on address: " + entry3.getKey());
                entry3.getValue().stop();
            }
            this.j.clear();
            this.g = null;
            this.c = false;
            return true;
        } finally {
            n(this.f);
        }
    }

    @Override // im.a
    public c getConfiguration() {
        return this.a;
    }

    public void i(InitializationException initializationException) throws InitializationException {
        if (initializationException instanceof NoNetworkException) {
            l.info("Unable to initialize network router, no network found.");
            return;
        }
        l.severe("Unable to initialize network router: " + initializationException);
        l.severe("Cause: " + om.a.a(initializationException));
    }

    public void k(Lock lock, int i) throws RouterException {
        try {
            l.finest("Trying to obtain lock with timeout milliseconds '" + i + "': " + lock.getClass().getSimpleName());
            if (lock.tryLock(i, TimeUnit.MILLISECONDS)) {
                l.finest("Acquired router lock: " + lock.getClass().getSimpleName());
                return;
            }
            throw new RouterException("Router wasn't available exclusively after waiting " + i + "ms, lock failed: " + lock.getClass().getSimpleName());
        } catch (InterruptedException e2) {
            throw new RouterException("Interruption while waiting for exclusive access: " + lock.getClass().getSimpleName(), e2);
        }
    }

    public void n(Lock lock) {
        l.finest("Releasing router lock: " + lock.getClass().getSimpleName());
        lock.unlock();
    }

    public b(c cVar, vl.a aVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);
        this.f184d = reentrantReadWriteLock;
        this.f185e = reentrantReadWriteLock.readLock();
        this.f = this.f184d.writeLock();
        this.i = new HashMap();
        this.j = new HashMap();
        this.k = new HashMap();
        l.info("Creating Router: " + getClass().getName());
        this.a = cVar;
        this.b = aVar;
    }

    public void j(Lock lock) throws RouterException {
        k(lock, h());
    }

    public void l(Iterator<InetAddress> it) throws InitializationException {
        while (it.hasNext()) {
            InetAddress next = it.next();
            l lVarB = getConfiguration().b(this.g);
            if (lVarB == null) {
                l.info("Configuration did not create a StreamServer for: " + next);
            } else {
                try {
                    if (l.isLoggable(Level.FINE)) {
                        l.fine("Init stream server on address: " + next);
                    }
                    lVarB.C(next, this);
                    this.k.put(next, lVarB);
                } catch (InitializationException e2) {
                    Throwable thA = om.a.a(e2);
                    if (thA instanceof BindException) {
                        l.warning("Failed to init StreamServer: " + thA);
                        Logger logger = l;
                        Level level = Level.FINE;
                        if (logger.isLoggable(level)) {
                            l.log(level, "Initialization exception root cause", thA);
                        }
                        l.warning("Removing unusable address: " + next);
                        it.remove();
                    } else {
                        throw e2;
                    }
                }
            }
            lm.c cVarV = getConfiguration().v(this.g);
            if (cVarV == null) {
                l.info("Configuration did not create a StreamServer for: " + next);
            } else {
                try {
                    if (l.isLoggable(Level.FINE)) {
                        l.fine("Init datagram I/O on address: " + next);
                    }
                    cVarV.j(next, this, getConfiguration().o());
                    this.j.put(next, cVarV);
                } catch (InitializationException e4) {
                    throw e4;
                }
            }
        }
        for (Map.Entry<InetAddress, l> entry : this.k.entrySet()) {
            if (l.isLoggable(Level.FINE)) {
                l.fine("Starting stream server on address: " + entry.getKey());
            }
            getConfiguration().w().execute(entry.getValue());
        }
        for (Map.Entry<InetAddress, lm.c> entry2 : this.j.entrySet()) {
            if (l.isLoggable(Level.FINE)) {
                l.fine("Starting datagram I/O on address: " + entry2.getKey());
            }
            getConfiguration().t().execute(entry2.getValue());
        }
    }

    public void m(Iterator<NetworkInterface> it) throws InitializationException {
        while (it.hasNext()) {
            NetworkInterface next = it.next();
            f fVarS = getConfiguration().s(this.g);
            if (fVarS == null) {
                l.info("Configuration did not create a MulticastReceiver for: " + next);
            } else {
                try {
                    if (l.isLoggable(Level.FINE)) {
                        l.fine("Init multicast receiver on interface: " + next.getDisplayName());
                    }
                    fVarS.k(next, this, this.g, getConfiguration().o());
                    this.i.put(next, fVarS);
                } catch (InitializationException e2) {
                    throw e2;
                }
            }
        }
        for (Map.Entry<NetworkInterface, f> entry : this.i.entrySet()) {
            if (l.isLoggable(Level.FINE)) {
                l.fine("Starting multicast receiver on interface: " + entry.getKey().getDisplayName());
            }
            getConfiguration().n().execute(entry.getValue());
        }
    }

    @Override // im.a
    public void shutdown() throws RouterException {
        g();
    }
}
