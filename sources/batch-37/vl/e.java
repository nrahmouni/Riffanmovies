package vl;

import il.k;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.registry.RegistrationException;
import org.fourthline.cling.transport.RouterException;
import ql.i;
import ql.j;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: RetrieveRemoteDescriptors.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e implements Runnable {
    public static final Logger d = Logger.getLogger(e.class.getName());
    public static final Set<URL> e = new CopyOnWriteArraySet();
    public final bl.b a;
    public i b;
    public List<z> c = new ArrayList();

    public void c(String str) throws RouterException {
        RegistrationException e2;
        i iVar;
        ValidationException e3;
        DescriptorBindingException e4;
        i iVar2 = null;
        try {
            iVar = (i) g().getConfiguration().l().b(this.b, str);
            try {
                Logger logger = d;
                logger.fine("Remote device described (without services) notifying listeners: " + iVar);
                boolean zB = g().getRegistry().b(iVar);
                logger.fine("Hydrating described device's services: " + iVar);
                i iVarE = e(iVar);
                if (iVarE != null) {
                    logger.fine("Adding fully hydrated remote device to registry: " + iVarE);
                    g().getRegistry().D(iVarE);
                    return;
                }
                if (!this.c.contains(((j) this.b.r()).b())) {
                    this.c.add(((j) this.b.r()).b());
                    logger.warning("Device service description failed: " + this.b);
                }
                if (zB) {
                    g().getRegistry().s(iVar, new DescriptorBindingException("Device service description failed: " + this.b));
                }
            } catch (DescriptorBindingException e5) {
                e4 = e5;
                Logger logger2 = d;
                logger2.warning("Could not hydrate device or its services from descriptor: " + this.b);
                logger2.warning("Cause was: " + om.a.a(e4));
                if (iVar == null || 0 == 0) {
                    return;
                }
                g().getRegistry().s(iVar, e4);
            } catch (ValidationException e6) {
                e3 = e6;
                iVar2 = iVar;
                if (this.c.contains(((j) this.b.r()).b())) {
                    return;
                }
                this.c.add(((j) this.b.r()).b());
                d.warning("Could not validate device model: " + this.b);
                Iterator it = e3.getErrors().iterator();
                while (it.hasNext()) {
                    d.warning(((k) it.next()).toString());
                }
                if (iVar2 == null || 0 == 0) {
                    return;
                }
                g().getRegistry().s(iVar2, e3);
            } catch (RegistrationException e7) {
                e2 = e7;
                Logger logger3 = d;
                logger3.warning("Adding hydrated device to registry failed: " + this.b);
                logger3.warning("Cause was: " + e2.toString());
                if (iVar == 0 || 0 == 0) {
                    return;
                }
                g().getRegistry().s(iVar, e2);
            }
        } catch (DescriptorBindingException e8) {
            e4 = e8;
            iVar = null;
        } catch (ValidationException e9) {
            e3 = e9;
        } catch (RegistrationException e10) {
            e2 = e10;
            iVar = null;
        }
    }

    public ql.k d(ql.k kVar) throws RouterException, ValidationException, DescriptorBindingException {
        try {
            URL urlO = ((i) kVar.d()).O(kVar.o());
            org.fourthline.cling.model.message.b bVar = new org.fourthline.cling.model.message.b(UpnpRequest.Method.GET, urlO);
            ll.c cVarF = g().getConfiguration().f((j) ((i) kVar.d()).r());
            if (cVarF != null) {
                bVar.j().putAll(cVarF);
            }
            Logger logger = d;
            logger.fine("Sending service descriptor retrieval message: " + bVar);
            org.fourthline.cling.model.message.c cVarC = g().c().c(bVar);
            if (cVarC == null) {
                logger.warning("Could not retrieve service descriptor, no response: " + kVar);
                return null;
            }
            if (((UpnpResponse) cVarC.k()).f()) {
                logger.warning("Service descriptor retrieval failed: " + urlO + ", " + ((UpnpResponse) cVarC.k()).c());
                return null;
            }
            if (!cVarC.q()) {
                logger.fine("Received service descriptor without or with invalid Content-Type: " + urlO);
            }
            String strD = cVarC.d();
            if (strD == null || strD.length() == 0) {
                logger.warning("Received empty service descriptor:" + urlO);
                return null;
            }
            logger.fine("Received service descriptor, hydrating service model: " + cVarC);
            return (ql.k) g().getConfiguration().d().a(kVar, strD);
        } catch (IllegalArgumentException unused) {
            d.warning("Could not normalize service descriptor URL: " + kVar.o());
            return null;
        }
    }

    public void a() throws RouterException {
        if (g().c() == null) {
            d.warning("Router not yet initialized");
            return;
        }
        try {
            org.fourthline.cling.model.message.b bVar = new org.fourthline.cling.model.message.b(UpnpRequest.Method.GET, ((j) this.b.r()).d());
            ll.c cVarF = g().getConfiguration().f((j) this.b.r());
            if (cVarF != null) {
                bVar.j().putAll(cVarF);
            }
            Logger logger = d;
            logger.fine("Sending device descriptor retrieval message: " + bVar);
            org.fourthline.cling.model.message.c cVarC = g().c().c(bVar);
            if (cVarC == null) {
                logger.warning("Device descriptor retrieval failed, no response: " + ((j) this.b.r()).d());
                return;
            }
            if (((UpnpResponse) cVarC.k()).f()) {
                logger.warning("Device descriptor retrieval failed: " + ((j) this.b.r()).d() + ", " + ((UpnpResponse) cVarC.k()).c());
                return;
            }
            if (!cVarC.q()) {
                logger.fine("Received device descriptor without or with invalid Content-Type: " + ((j) this.b.r()).d());
            }
            String strD = cVarC.d();
            if (strD == null || strD.length() == 0) {
                logger.warning("Received empty device descriptor:" + ((j) this.b.r()).d());
                return;
            }
            logger.fine("Received root device descriptor: " + cVarC);
            c(strD);
        } catch (IllegalArgumentException e2) {
            d.warning("Device descriptor retrieval failed: " + ((j) this.b.r()).d() + ", possibly invalid URL: " + e2);
        }
    }

    public i e(i iVar) throws RouterException, ValidationException, DescriptorBindingException {
        i iVarE;
        ArrayList arrayList = new ArrayList();
        if (iVar.y()) {
            for (ql.k kVar : f(iVar.K())) {
                ql.k kVarD = d(kVar);
                if (kVarD != null) {
                    arrayList.add(kVarD);
                } else {
                    d.warning("Skipping invalid service '" + kVar + "' of: " + iVar);
                }
            }
        }
        List arrayList2 = new ArrayList();
        if (iVar.w()) {
            for (i iVar2 : iVar.I()) {
                if (iVar2 != null && (iVarE = e(iVar2)) != null) {
                    arrayList2.add(iVarE);
                }
            }
        }
        ql.d[] dVarArr = new ql.d[iVar.q().length];
        for (int i = 0; i < iVar.q().length; i++) {
            dVarArr[i] = iVar.q()[i].a();
        }
        return iVar.L(((j) iVar.r()).b(), iVar.v(), iVar.getType(), iVar.m(), dVarArr, iVar.Q(arrayList), arrayList2);
    }

    public bl.b g() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        URL urlD = ((j) this.b.r()).d();
        Set<URL> set = e;
        if (set.contains(urlD)) {
            d.finer("Exiting early, active retrieval for URL already in progress: " + urlD);
            return;
        }
        try {
            if (g().getRegistry().h(((j) this.b.r()).b(), true) != null) {
                d.finer("Exiting early, already discovered: " + urlD);
                return;
            }
            try {
                set.add(urlD);
                a();
            } catch (RouterException e2) {
                d.log(Level.WARNING, "Descriptor retrieval failed: " + urlD, (Throwable) e2);
                set = e;
            }
            set.remove(urlD);
        } catch (Throwable th2) {
            e.remove(urlD);
            throw th2;
        }
    }

    public e(bl.b bVar, i iVar) {
        this.a = bVar;
        this.b = iVar;
    }

    public List<ql.k> f(ql.k[] kVarArr) {
        s[] sVarArrQ = g().getConfiguration().q();
        if (sVarArrQ != null && sVarArrQ.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (ql.k kVar : kVarArr) {
                for (s sVar : sVarArrQ) {
                    if (kVar.g().c(sVar)) {
                        d.fine("Including exclusive service: " + kVar);
                        arrayList.add(kVar);
                    } else {
                        d.fine("Excluding unwanted service: " + sVar);
                    }
                }
            }
            return arrayList;
        }
        return Arrays.asList(kVarArr);
    }
}
