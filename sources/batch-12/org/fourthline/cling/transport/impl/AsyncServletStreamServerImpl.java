package org.fourthline.cling.transport.impl;

import gh.c;
import gh.i;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import lm.l;
import org.fourthline.cling.transport.spi.InitializationException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AsyncServletStreamServerImpl implements l<jm.a> {
    public static final Logger e = Logger.getLogger(l.class.getName());
    public final jm.a a;
    public int b;
    public String c;
    public int d = 0;

    public class a implements ll.a {
        public hh.a a;

        public a(hh.a aVar) {
            this.a = aVar;
        }

        public hh.a b() {
            return this.a;
        }

        public InetAddress a() {
            try {
                return InetAddress.getByName(b().f());
            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public synchronized void C(InetAddress inetAddress, im.a aVar) throws InitializationException {
        try {
            Logger logger = e;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                logger.fine("Setting executor service on servlet container adapter");
            }
            e().c().a(aVar.getConfiguration().w());
            if (logger.isLoggable(level)) {
                logger.fine("Adding connector: " + inetAddress + ":" + e().b());
            }
            this.c = inetAddress.getHostAddress();
            this.b = e().c().c(this.c, e().b());
            e().c().b(aVar.getConfiguration().getNamespace().b().getPath(), d(aVar));
        } catch (Exception e2) {
            throw new InitializationException("Could not initialize " + getClass().getSimpleName() + ": " + e2.toString(), e2);
        }
    }

    public synchronized void stop() {
        e().c().d(this.c, this.b);
    }

    public synchronized int t() {
        return this.b;
    }

    public static /* synthetic */ int a(AsyncServletStreamServerImpl asyncServletStreamServerImpl) {
        int i = asyncServletStreamServerImpl.d;
        asyncServletStreamServerImpl.d = i + 1;
        return i;
    }

    public i d(final im.a aVar) {
        return new HttpServlet() { // from class: org.fourthline.cling.transport.impl.AsyncServletStreamServerImpl.1

            /* JADX INFO: renamed from: org.fourthline.cling.transport.impl.AsyncServletStreamServerImpl$1$a */
            public class a implements c {
                public final /* synthetic */ long a;
                public final /* synthetic */ int b;

                public a(long j2, int i) {
                    this.a = j2;
                    this.b = i;
                }

                public void d(gh.b bVar) throws IOException {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                    if (AsyncServletStreamServerImpl.e.isLoggable(Level.FINE)) {
                        AsyncServletStreamServerImpl.e.fine(String.format("AsyncListener.onError(): id: %3d, duration: %,4d, response: %s", Integer.valueOf(this.b), Long.valueOf(jCurrentTimeMillis), bVar.b()));
                    }
                }

                public void n(gh.b bVar) throws IOException {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                    if (AsyncServletStreamServerImpl.e.isLoggable(Level.FINE)) {
                        AsyncServletStreamServerImpl.e.fine(String.format("AsyncListener.onComplete(): id: %3d, duration: %,4d, response: %s", Integer.valueOf(this.b), Long.valueOf(jCurrentTimeMillis), bVar.b()));
                    }
                }

                public void w(gh.b bVar) throws IOException {
                    if (AsyncServletStreamServerImpl.e.isLoggable(Level.FINE)) {
                        AsyncServletStreamServerImpl.e.fine(String.format("AsyncListener.onStartAsync(): id: %3d, request: %s", Integer.valueOf(this.b), bVar.a()));
                    }
                }

                public void x(gh.b bVar) throws IOException {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                    if (AsyncServletStreamServerImpl.e.isLoggable(Level.FINE)) {
                        AsyncServletStreamServerImpl.e.fine(String.format("AsyncListener.onTimeout(): id: %3d, duration: %,4d, request: %s", Integer.valueOf(this.b), Long.valueOf(jCurrentTimeMillis), bVar.a()));
                    }
                }
            }

            /* JADX INFO: renamed from: org.fourthline.cling.transport.impl.AsyncServletStreamServerImpl$1$b */
            public class b extends jm.b {
                public b(vl.a aVar, gh.a aVar2, hh.a aVar3) {
                    super(aVar, aVar2, aVar3);
                }

                public ll.a L() {
                    return AsyncServletStreamServerImpl.this.new a(M());
                }
            }

            public void service(hh.a aVar2, hh.c cVar) throws ServletException, IOException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iA = AsyncServletStreamServerImpl.a(AsyncServletStreamServerImpl.this);
                if (AsyncServletStreamServerImpl.e.isLoggable(Level.FINE)) {
                    AsyncServletStreamServerImpl.e.fine(String.format("HttpServlet.service(): id: %3d, request URI: %s", Integer.valueOf(iA), aVar2.v()));
                }
                gh.a aVarQ = aVar2.q();
                aVarQ.a(AsyncServletStreamServerImpl.this.e().a() * 1000);
                aVarQ.b(new a(jCurrentTimeMillis, iA));
                aVar.e(new b(aVar.a(), aVarQ, aVar2));
            }
        };
    }

    public jm.a e() {
        return this.a;
    }

    public AsyncServletStreamServerImpl(jm.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e().c().e();
    }
}
