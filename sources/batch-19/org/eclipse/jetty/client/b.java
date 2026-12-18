package org.eclipse.jetty.client;

import al.e;
import ik.d;
import ik.i;
import ik.j;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.nio.channels.UnresolvedAddressException;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLEngine;
import kk.f;
import org.eclipse.jetty.io.nio.SelectChannelEndPoint;

/* JADX INFO: compiled from: SelectConnector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b extends uk.b implements org.eclipse.jetty.client.a.b {
    public static final vk.c p = vk.b.a(b.class);
    public final org.eclipse.jetty.client.a m;
    public final C0015b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Map<SocketChannel, e.a> f46o;

    /* JADX INFO: compiled from: SelectConnector.java */
    public class a extends e.a {
        public final SocketChannel g;
        public final HttpDestination h;

        public a(SocketChannel socketChannel, HttpDestination httpDestination) {
            this.g = socketChannel;
            this.h = httpDestination;
        }

        public void f() {
            if (this.g.isConnectionPending()) {
                b.p.i("Channel {} timed out while connecting, closing it", new Object[]{this.g});
                i();
                b.this.f46o.remove(this.g);
                this.h.o(new SocketTimeoutException());
            }
        }

        public final void i() {
            try {
                this.g.close();
            } catch (IOException e) {
                b.p.h(e);
            }
        }
    }

    /* JADX INFO: renamed from: org.eclipse.jetty.client.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SelectConnector.java */
    public class C0015b extends org.eclipse.jetty.io.nio.b {
        public vk.c w = b.p;

        public final synchronized SSLEngine E0(yk.b bVar, SocketChannel socketChannel) throws IOException {
            SSLEngine sSLEngineY0;
            try {
                sSLEngineY0 = socketChannel != null ? bVar.y0(socketChannel.socket().getInetAddress().getHostAddress(), socketChannel.socket().getPort()) : bVar.x0();
                sSLEngineY0.setUseClientMode(true);
                sSLEngineY0.beginHandshake();
            } catch (Throwable th) {
                throw th;
            }
            return sSLEngineY0;
        }

        public void v0(SelectChannelEndPoint selectChannelEndPoint) {
        }

        public void w0(SelectChannelEndPoint selectChannelEndPoint) {
        }

        public void x0(i iVar, j jVar) {
        }

        public C0015b() {
        }

        public kk.a B0(SocketChannel socketChannel, ik.c cVar, Object obj) {
            return new ek.c(b.this.m.N(), b.this.m.X(), cVar);
        }

        public SelectChannelEndPoint C0(SocketChannel socketChannel, org.eclipse.jetty.io.nio.b.d dVar, SelectionKey selectionKey) throws IOException {
            ik.c cVar;
            e.a aVar = (e.a) b.this.f46o.remove(socketChannel);
            if (aVar != null) {
                aVar.d();
            }
            if (this.w.f()) {
                this.w.i("Channels with connection pending: {}", new Object[]{Integer.valueOf(b.this.f46o.size())});
            }
            HttpDestination httpDestination = (HttpDestination) selectionKey.attachment();
            SelectChannelEndPoint selectChannelEndPoint = new SelectChannelEndPoint(socketChannel, dVar, selectionKey, (int) b.this.m.D0());
            if (httpDestination.n()) {
                this.w.i("secure to {}, proxied={}", new Object[]{socketChannel, Boolean.valueOf(httpDestination.m())});
                cVar = new c(selectChannelEndPoint, E0(httpDestination.l(), socketChannel));
            } else {
                cVar = selectChannelEndPoint;
            }
            j jVarB0 = dVar.j().B0(socketChannel, cVar, selectionKey.attachment());
            cVar.n(jVarB0);
            ek.a aVar2 = (ek.a) jVarB0;
            aVar2.s(httpDestination);
            if (httpDestination.n() && !httpDestination.m()) {
                ((c) cVar).b();
            }
            httpDestination.q(aVar2);
            return selectChannelEndPoint;
        }

        public boolean a0(Runnable runnable) {
            return b.this.m.t.a0(runnable);
        }

        public void u0(SocketChannel socketChannel, Throwable th, Object obj) {
            e.a aVar = (e.a) b.this.f46o.remove(socketChannel);
            if (aVar != null) {
                aVar.d();
            }
            if (obj instanceof HttpDestination) {
                ((HttpDestination) obj).o(th);
            } else {
                super.u0(socketChannel, th, obj);
            }
        }
    }

    /* JADX INFO: compiled from: SelectConnector.java */
    public static class c implements ik.c {
        public ik.c a;
        public SSLEngine b;

        public int A(d dVar, d dVar2, d dVar3) throws IOException {
            return this.a.A(dVar, dVar2, dVar3);
        }

        public void a() {
            this.a.y();
        }

        public void b() {
            ek.c cVar = (ek.c) this.a.getConnection();
            f fVar = new f(this.b, this.a);
            this.a.n(fVar);
            this.a = fVar.E();
            fVar.E().n(cVar);
            b.p.i("upgrade {} to {} for {}", new Object[]{this, fVar, cVar});
        }

        public int c() {
            return this.a.c();
        }

        public void close() throws IOException {
            this.a.close();
        }

        public void d(e.a aVar, long j2) {
            this.a.d(aVar, j2);
        }

        public int e() {
            return this.a.e();
        }

        public String f() {
            return this.a.f();
        }

        public void flush() throws IOException {
            this.a.flush();
        }

        public boolean g() {
            return this.a.g();
        }

        public j getConnection() {
            return this.a.getConnection();
        }

        public String h() {
            return this.a.h();
        }

        public boolean i(long j2) throws IOException {
            return this.a.i(j2);
        }

        public boolean isOpen() {
            return this.a.isOpen();
        }

        public void l() throws IOException {
            this.a.l();
        }

        public boolean m(long j2) throws IOException {
            return this.a.m(j2);
        }

        public void n(j jVar) {
            this.a.n(jVar);
        }

        public void o() throws IOException {
            this.a.o();
        }

        public boolean p() {
            return this.a.p();
        }

        public int q() {
            return this.a.q();
        }

        public void r(int i) throws IOException {
            this.a.r(i);
        }

        public String s() {
            return this.a.s();
        }

        public String toString() {
            return "Upgradable:" + this.a.toString();
        }

        public int u(d dVar) throws IOException {
            return this.a.u(dVar);
        }

        public int v(d dVar) throws IOException {
            return this.a.v(dVar);
        }

        public boolean w() {
            return this.a.w();
        }

        public void x(e.a aVar) {
            this.a.x(aVar);
        }

        public void y() {
            this.a.y();
        }

        public boolean z() {
            return this.a.z();
        }

        public c(ik.c cVar, SSLEngine sSLEngine) throws IOException {
            this.b = sSLEngine;
            this.a = cVar;
        }
    }

    @Override // org.eclipse.jetty.client.a.b
    public void J(HttpDestination httpDestination) throws IOException {
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        try {
            SocketChannel socketChannelOpen = SocketChannel.open();
            ek.b bVarJ = httpDestination.m() ? httpDestination.j() : httpDestination.f();
            socketChannelOpen.socket().setTcpNoDelay(true);
            if (this.m.M0()) {
                socketChannelOpen.socket().connect(bVarJ.c(), this.m.A0());
                socketChannelOpen.configureBlocking(false);
                this.n.D0(socketChannelOpen, httpDestination);
                return;
            }
            socketChannelOpen.configureBlocking(false);
            socketChannelOpen.connect(bVarJ.c());
            this.n.D0(socketChannelOpen, httpDestination);
            a aVar = new a(socketChannelOpen, httpDestination);
            org.eclipse.jetty.client.a aVar2 = this.m;
            aVar2.R0(aVar, aVar2.A0());
            this.f46o.put(socketChannelOpen, aVar);
        } catch (IOException e) {
            if (0 != 0) {
                abstractInterruptibleChannel.close();
            }
            httpDestination.o(e);
        } catch (UnresolvedAddressException e2) {
            if (0 != 0) {
                abstractInterruptibleChannel.close();
            }
            httpDestination.o(e2);
        }
    }

    public b(org.eclipse.jetty.client.a aVar) {
        C0015b c0015b = new C0015b();
        this.n = c0015b;
        this.f46o = new ConcurrentHashMap();
        this.m = aVar;
        n0(aVar, false);
        n0(c0015b, true);
    }
}
