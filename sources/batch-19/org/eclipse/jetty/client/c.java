package org.eclipse.jetty.client;

import ek.d;
import ik.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: SocketConnector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c extends uk.a implements org.eclipse.jetty.client.a.b {
    public static final vk.c k = vk.b.a(c.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.eclipse.jetty.client.a f47j;

    /* JADX INFO: compiled from: SocketConnector.java */
    public class a implements Runnable {
        public final /* synthetic */ ek.a a;
        public final /* synthetic */ HttpDestination b;

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        j jVar = this.a;
                        while (true) {
                            j jVarE = jVar.e();
                            if (jVarE == jVar) {
                                break;
                            } else {
                                jVar = jVarE;
                            }
                        }
                        this.b.s(this.a, true);
                    } catch (IOException e) {
                        c.k.a(e);
                    }
                } catch (IOException e2) {
                    if (e2 instanceof InterruptedIOException) {
                        c.k.h(e2);
                    } else {
                        c.k.a(e2);
                        this.b.p(e2);
                    }
                    this.b.s(this.a, true);
                }
            } catch (Throwable th) {
                try {
                    this.b.s(this.a, true);
                } catch (IOException e3) {
                    c.k.a(e3);
                }
                throw th;
            }
        }

        public a(ek.a aVar, HttpDestination httpDestination) {
            this.a = aVar;
            this.b = httpDestination;
        }
    }

    public c(org.eclipse.jetty.client.a aVar) {
        this.f47j = aVar;
    }

    @Override // org.eclipse.jetty.client.a.b
    public void J(HttpDestination httpDestination) throws IOException {
        Socket socketCreateSocket;
        ek.b bVarF;
        if (httpDestination.n()) {
            socketCreateSocket = httpDestination.l().z0();
        } else {
            socketCreateSocket = SocketFactory.getDefault().createSocket();
        }
        socketCreateSocket.setSoTimeout(0);
        socketCreateSocket.setTcpNoDelay(true);
        if (httpDestination.m()) {
            bVarF = httpDestination.j();
        } else {
            bVarF = httpDestination.f();
        }
        socketCreateSocket.connect(bVarF.c(), this.f47j.A0());
        d dVar = new d(this.f47j.N(), this.f47j.X(), new jk.a(socketCreateSocket));
        dVar.s(httpDestination);
        httpDestination.q(dVar);
        this.f47j.J0().a0(new a(dVar, httpDestination));
    }
}
