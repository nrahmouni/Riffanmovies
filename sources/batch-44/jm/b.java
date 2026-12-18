package jm;

import gh.t;
import io.bidmachine.protobuf.ActionType;
import java.io.IOException;
import java.net.URI;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;

/* JADX INFO: compiled from: AsyncServletUpnpStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class b extends lm.m implements gh.c {
    public static final Logger g = Logger.getLogger(lm.m.class.getName());
    public final gh.a d;
    public final hh.a e;
    public org.fourthline.cling.model.message.c f;

    public abstract ll.a L();

    public void w(gh.b bVar) throws IOException {
    }

    public void K() {
        try {
            this.d.complete();
        } catch (IllegalStateException e) {
            g.info("Error calling servlet container's AsyncContext#complete() method: " + e);
        }
    }

    public hh.a M() {
        return this.e;
    }

    public hh.c N() {
        t response = this.d.getResponse();
        if (response != null) {
            return (hh.c) response;
        }
        throw new IllegalStateException("Couldn't get response from asynchronous context, already timed out");
    }

    public void P(org.fourthline.cling.model.message.c cVar) throws IOException {
        Logger logger = g;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Sending HTTP response status: " + ((UpnpResponse) cVar.k()).d());
        }
        N().k(((UpnpResponse) cVar.k()).d());
        for (Map.Entry entry : cVar.j().entrySet()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                N().c((String) entry.getKey(), (String) it.next());
            }
        }
        N().d("Date", System.currentTimeMillis());
        byte[] bArrF = cVar.n() ? cVar.f() : null;
        int length = bArrF != null ? bArrF.length : -1;
        if (length > 0) {
            N().p(length);
            g.finer("Response message has body, writing bytes to stream...");
            pm.c.h(N().e(), bArrF);
        }
    }

    public void d(gh.b bVar) throws IOException {
        Logger logger = g;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Asynchronous processing of HTTP request error: " + bVar.c());
        }
        I(bVar.c());
    }

    public void n(gh.b bVar) throws IOException {
        Logger logger = g;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Completed asynchronous processing of HTTP request: " + bVar.a());
        }
        J(this.f);
    }

    public void x(gh.b bVar) throws IOException {
        Logger logger = g;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Asynchronous processing of HTTP request timed out: " + bVar.a());
        }
        I(new Exception("Asynchronous request timed out"));
    }

    public b(vl.a aVar, gh.a aVar2, hh.a aVar3) {
        super(aVar);
        this.d = aVar2;
        this.e = aVar3;
        aVar2.b(this);
    }

    public org.fourthline.cling.model.message.b O() throws IOException {
        String method = M().getMethod();
        String strV = M().v();
        Logger logger = g;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Processing HTTP request: " + method + " " + strV);
        }
        try {
            org.fourthline.cling.model.message.b bVar = new org.fourthline.cling.model.message.b(UpnpRequest.Method.getByHttpName(method), URI.create(strV));
            if (!((UpnpRequest) bVar.k()).d().equals(UpnpRequest.Method.UNKNOWN)) {
                bVar.w(L());
                ll.c cVar = new ll.c();
                Enumeration enumerationK = M().k();
                while (enumerationK.hasMoreElements()) {
                    String str = (String) enumerationK.nextElement();
                    Enumeration enumerationO = M().o(str);
                    while (enumerationO.hasMoreElements()) {
                        cVar.a(str, (String) enumerationO.nextElement());
                    }
                }
                bVar.t(cVar);
                gh.m mVarB = null;
                try {
                    mVarB = M().b();
                    byte[] bArrC = pm.c.c(mVarB);
                    if (mVarB != null) {
                        mVarB.close();
                    }
                    Logger logger2 = g;
                    Level level = Level.FINER;
                    if (logger2.isLoggable(level)) {
                        logger2.finer("Reading request body bytes: " + bArrC.length);
                    }
                    if (bArrC.length > 0 && bVar.p()) {
                        if (logger2.isLoggable(level)) {
                            logger2.finer("Request contains textual entity body, converting then setting string on message");
                        }
                        bVar.s(bArrC);
                    } else if (bArrC.length > 0) {
                        if (logger2.isLoggable(level)) {
                            logger2.finer("Request contains binary entity body, setting bytes on message");
                        }
                        bVar.r(UpnpMessage.BodyType.BYTES, bArrC);
                    } else if (logger2.isLoggable(level)) {
                        logger2.finer("Request did not contain entity body");
                    }
                    return bVar;
                } catch (Throwable th) {
                    if (mVarB != null) {
                        mVarB.close();
                    }
                    throw th;
                }
            }
            throw new RuntimeException("Method not supported: " + method);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid request URI: " + strV, e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            org.fourthline.cling.model.message.b bVarO = O();
            Logger logger = g;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                logger.finer("Processing new request message: " + bVarO);
            }
            org.fourthline.cling.model.message.c cVarH = H(bVarO);
            this.f = cVarH;
            if (cVarH != null) {
                if (logger.isLoggable(level)) {
                    logger.finer("Preparing HTTP response message: " + this.f);
                }
                P(this.f);
            } else {
                if (logger.isLoggable(level)) {
                    logger.finer("Sending HTTP response status: 404");
                }
                N().k(404);
            }
        } catch (Throwable th) {
            try {
                Logger logger2 = g;
                logger2.info("Exception occurred during UPnP stream processing: " + th);
                Level level2 = Level.FINER;
                if (logger2.isLoggable(level2)) {
                    logger2.log(level2, "Cause: " + om.a.a(th), om.a.a(th));
                }
                if (!N().a()) {
                    logger2.finer("Response hasn't been committed, returning INTERNAL SERVER ERROR to client");
                    N().k(ActionType.ACTION_TYPE_AD_LOADING_VALUE);
                } else {
                    logger2.info("Could not return INTERNAL SERVER ERROR to client, response was already committed");
                }
                I(th);
            } finally {
                K();
            }
        }
    }
}
