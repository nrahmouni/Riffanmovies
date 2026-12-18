package jm;

import io.bidmachine.media3.database.VersionTable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLStreamHandlerFactory;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.transport.spi.InitializationException;
import org.seamless.util.URIUtil;

/* JADX INFO: compiled from: StreamClientImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class q implements lm.j {
    public static final Logger b = Logger.getLogger(lm.j.class.getName());
    public final p a;

    public void d(HttpURLConnection httpURLConnection, org.fourthline.cling.model.message.b bVar) {
        httpURLConnection.setInstanceFollowRedirects(false);
        ll.c cVarJ = bVar.j();
        UpnpHeader.Type type = UpnpHeader.Type.USER_AGENT;
        if (!cVarJ.o(type)) {
            httpURLConnection.setRequestProperty(type.getHttpName(), f().d(bVar.l(), bVar.m()));
        }
        b(httpURLConnection, bVar.j());
    }

    public void stop() {
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0171 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [jm.q] */
    public org.fourthline.cling.model.message.c a(org.fourthline.cling.model.message.b bVar) throws Throwable {
        Throwable th;
        Exception e;
        IOException e2;
        ProtocolException e3;
        UpnpRequest upnpRequest = (UpnpRequest) bVar.k();
        Logger logger = b;
        logger.fine("Preparing HTTP request message with method '" + upnpRequest.c() + "': " + bVar);
        ?? E = URIUtil.e(upnpRequest.e());
        ?? r4 = 0;
        try {
            try {
                E = (HttpURLConnection) E.openConnection();
                try {
                    E.setRequestMethod(upnpRequest.c());
                    E.setReadTimeout(this.a.a() * VersionTable.FEATURE_EXTERNAL);
                    E.setConnectTimeout(this.a.a() * VersionTable.FEATURE_EXTERNAL);
                    d(E, bVar);
                    c(E, bVar);
                    logger.fine("Sending HTTP request: " + bVar);
                    org.fourthline.cling.model.message.c cVarE = e(E, E.getInputStream());
                    E.disconnect();
                    return cVarE;
                } catch (ProtocolException e4) {
                    e3 = e4;
                    b.log(Level.WARNING, "HTTP request failed: " + bVar, om.a.a(e3));
                    if (E != 0) {
                        E.disconnect();
                    }
                    return null;
                } catch (IOException e5) {
                    e2 = e5;
                    if (E == 0) {
                        b.log(Level.WARNING, "HTTP request failed: " + bVar, om.a.a(e2));
                        if (E != 0) {
                            E.disconnect();
                        }
                        return null;
                    }
                    if (e2 instanceof SocketTimeoutException) {
                        b.info("Timeout of " + f().a() + " seconds while waiting for HTTP request to complete, aborting: " + bVar);
                        E.disconnect();
                        return null;
                    }
                    Logger logger2 = b;
                    if (logger2.isLoggable(Level.FINE)) {
                        logger2.fine("Exception occurred, trying to read the error stream: " + om.a.a(e2));
                    }
                    try {
                        org.fourthline.cling.model.message.c cVarE2 = e(E, E.getErrorStream());
                        E.disconnect();
                        return cVarE2;
                    } catch (Exception e6) {
                        Logger logger3 = b;
                        if (logger3.isLoggable(Level.FINE)) {
                            logger3.fine("Could not read error stream: " + e6);
                        }
                        E.disconnect();
                        return null;
                    }
                } catch (Exception e7) {
                    e = e7;
                    b.log(Level.WARNING, "HTTP request failed: " + bVar, om.a.a(e));
                    if (E != 0) {
                        E.disconnect();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r4 = E;
                if (r4 != 0) {
                    r4.disconnect();
                }
                throw th;
            }
        } catch (ProtocolException e8) {
            e3 = e8;
            E = 0;
        } catch (IOException e9) {
            e2 = e9;
            E = 0;
        } catch (Exception e10) {
            e = e10;
            E = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r4 != 0) {
                r4.disconnect();
            }
            throw th;
        }
    }

    public void b(HttpURLConnection httpURLConnection, nm.a aVar) {
        b.fine("Writing headers on HttpURLConnection: " + aVar.size());
        for (Map.Entry entry : aVar.entrySet()) {
            for (String str : (List) entry.getValue()) {
                String str2 = (String) entry.getKey();
                b.fine("Setting header '" + str2 + "': " + str);
                httpURLConnection.setRequestProperty(str2, str);
            }
        }
    }

    public p f() {
        return this.a;
    }

    public q(p pVar) throws InitializationException {
        this.a = pVar;
        if (!il.f.b && !il.f.a) {
            Logger logger = b;
            logger.fine("Using persistent HTTP stream client connections: " + pVar.e());
            System.setProperty("http.keepAlive", Boolean.toString(pVar.e()));
            if (System.getProperty("hackStreamHandlerProperty") == null) {
                logger.fine("Setting custom static URLStreamHandlerFactory to work around bad JDK defaults");
                try {
                    URL.setURLStreamHandlerFactory((URLStreamHandlerFactory) Class.forName("jm.f").newInstance());
                    System.setProperty("hackStreamHandlerProperty", "alreadyWorkedAroundTheEvilJDK");
                    return;
                } catch (Throwable unused) {
                    throw new InitializationException("Failed to set modified URLStreamHandlerFactory in this environment. Can't use bundled default client based on HTTPURLConnection, see manual.");
                }
            }
            return;
        }
        throw new InitializationException("This client does not work on Android. The design of HttpURLConnection is broken, we can not add additional 'permitted' HTTP methods. Read the Cling manual.");
    }

    public void c(HttpURLConnection httpURLConnection, org.fourthline.cling.model.message.b bVar) throws IOException {
        if (bVar.n()) {
            httpURLConnection.setDoOutput(true);
            if (bVar.g().equals(UpnpMessage.BodyType.STRING)) {
                pm.c.i(httpURLConnection.getOutputStream(), bVar.d());
            } else if (bVar.g().equals(UpnpMessage.BodyType.BYTES)) {
                pm.c.h(httpURLConnection.getOutputStream(), bVar.f());
            }
            httpURLConnection.getOutputStream().flush();
            return;
        }
        httpURLConnection.setDoOutput(false);
    }

    public org.fourthline.cling.model.message.c e(HttpURLConnection httpURLConnection, InputStream inputStream) throws Exception {
        byte[] bArrC = null;
        if (httpURLConnection.getResponseCode() == -1) {
            Logger logger = b;
            logger.warning("Received an invalid HTTP response: " + httpURLConnection.getURL());
            logger.warning("Is your Cling-based server sending connection heartbeats with RemoteClientInfo#isRequestCancelled? This client can't handle heartbeats, read the manual.");
            return null;
        }
        UpnpResponse upnpResponse = new UpnpResponse(httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage());
        Logger logger2 = b;
        logger2.fine("Received response: " + upnpResponse);
        org.fourthline.cling.model.message.c cVar = new org.fourthline.cling.model.message.c(upnpResponse);
        cVar.t(new ll.c(httpURLConnection.getHeaderFields()));
        if (inputStream != null) {
            try {
                bArrC = pm.c.c(inputStream);
            } catch (Throwable th) {
                inputStream.close();
                throw th;
            }
        }
        if (inputStream != null) {
            inputStream.close();
        }
        if (bArrC != null && bArrC.length > 0 && cVar.p()) {
            logger2.fine("Response contains textual entity body, converting then setting string on message");
            cVar.s(bArrC);
        } else if (bArrC != null && bArrC.length > 0) {
            logger2.fine("Response contains binary entity body, setting bytes on message");
            cVar.r(UpnpMessage.BodyType.BYTES, bArrC);
        } else {
            logger2.fine("Response did not contain entity body");
        }
        logger2.fine("Response message complete: " + cVar);
        return cVar;
    }
}
