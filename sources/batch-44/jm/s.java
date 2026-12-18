package jm;

import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.logging.Logger;
import org.fourthline.cling.transport.spi.InitializationException;

/* JADX INFO: compiled from: StreamServerImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class s implements lm.l<r> {
    public static Logger c = Logger.getLogger(lm.l.class.getName());
    public final r a;
    public HttpServer b;

    /* JADX INFO: compiled from: StreamServerImpl.java */
    public class a implements HttpHandler {
        public final im.a a;

        public a(im.a aVar) {
            this.a = aVar;
        }
    }

    public synchronized void C(InetAddress inetAddress, im.a aVar) throws InitializationException {
        try {
            HttpServer httpServerCreate = HttpServer.create(new InetSocketAddress(inetAddress, this.a.a()), this.a.b());
            this.b = httpServerCreate;
            httpServerCreate.createContext("/", new a(aVar));
            c.info("Created server (for receiving TCP streams) on: " + this.b.getAddress());
        } catch (Exception e) {
            throw new InitializationException("Could not initialize " + getClass().getSimpleName() + ": " + e.toString(), e);
        }
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        c.fine("Starting StreamServer...");
        this.b.start();
    }

    public synchronized void stop() {
        c.fine("Stopping StreamServer...");
        HttpServer httpServer = this.b;
        if (httpServer != null) {
            httpServer.stop(1);
        }
    }

    public synchronized int t() {
        return this.b.getAddress().getPort();
    }

    public s(r rVar) {
        this.a = rVar;
    }
}
