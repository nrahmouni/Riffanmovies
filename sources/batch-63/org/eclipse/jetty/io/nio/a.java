package org.eclipse.jetty.io.nio;

import ik.d;
import ik.k;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SocketChannel;
import kk.e;
import vk.c;

/* JADX INFO: compiled from: ChannelEndPoint.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a implements k {
    public static final c i = vk.b.a(a.class);
    public final ByteChannel a;
    public final ByteBuffer[] b = new ByteBuffer[2];
    public final Socket c;
    public final InetSocketAddress d;
    public final InetSocketAddress e;
    public volatile int f;
    public volatile boolean g;
    public volatile boolean h;

    public int A(d dVar, d dVar2, d dVar3) throws IOException {
        d dVarBuffer = dVar == null ? null : dVar.buffer();
        d dVarBuffer2 = dVar2 != null ? dVar2.buffer() : null;
        if ((this.a instanceof GatheringByteChannel) && dVar != null && dVar.length() != 0 && (dVarBuffer instanceof kk.d) && dVar2 != null && dVar2.length() != 0 && (dVarBuffer2 instanceof kk.d)) {
            return b(dVar, ((kk.d) dVarBuffer).W(), dVar2, ((kk.d) dVarBuffer2).W());
        }
        int iU = (dVar == null || dVar.length() <= 0) ? 0 : u(dVar);
        if ((dVar == null || dVar.length() == 0) && dVar2 != null && dVar2.length() > 0) {
            iU += u(dVar2);
        }
        return ((dVar == null || dVar.length() == 0) && (dVar2 == null || dVar2.length() == 0) && dVar3 != null && dVar3.length() > 0) ? u(dVar3) + iU : iU;
    }

    public int b(d dVar, ByteBuffer byteBuffer, d dVar2, ByteBuffer byteBuffer2) throws IOException {
        int iWrite;
        synchronized (this) {
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            byteBufferAsReadOnlyBuffer.position(dVar.getIndex());
            byteBufferAsReadOnlyBuffer.limit(dVar.P());
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBuffer2.asReadOnlyBuffer();
            byteBufferAsReadOnlyBuffer2.position(dVar2.getIndex());
            byteBufferAsReadOnlyBuffer2.limit(dVar2.P());
            ByteBuffer[] byteBufferArr = this.b;
            byteBufferArr[0] = byteBufferAsReadOnlyBuffer;
            byteBufferArr[1] = byteBufferAsReadOnlyBuffer2;
            iWrite = (int) ((GatheringByteChannel) this.a).write(byteBufferArr);
            int length = dVar.length();
            if (iWrite > length) {
                dVar.clear();
                dVar2.skip(iWrite - length);
            } else if (iWrite > 0) {
                dVar.skip(iWrite);
            }
        }
        return iWrite;
    }

    public void flush() throws IOException {
    }

    public boolean i(long j2) throws IOException {
        return true;
    }

    public boolean m(long j2) throws IOException {
        return true;
    }

    public int c() {
        if (this.c == null) {
            return 0;
        }
        InetSocketAddress inetSocketAddress = this.d;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    public void close() throws IOException {
        i.i("close {}", new Object[]{this});
        this.a.close();
    }

    public int e() {
        return this.f;
    }

    public String f() {
        InetSocketAddress inetSocketAddress;
        if (this.c == null || (inetSocketAddress = this.e) == null) {
            return null;
        }
        return inetSocketAddress.getAddress().getHostAddress();
    }

    public boolean g() {
        Closeable closeable = this.a;
        return !(closeable instanceof SelectableChannel) || ((SelectableChannel) closeable).isBlocking();
    }

    public String h() {
        if (this.c == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this.d;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.d.getAddress().isAnyLocalAddress()) ? "0.0.0.0" : this.d.getAddress().getHostAddress();
    }

    public boolean isOpen() {
        return this.a.isOpen();
    }

    public ByteChannel j() {
        return this.a;
    }

    public final void k() throws IOException {
        i.i("ishut {}", new Object[]{this});
        this.g = true;
        if (!this.a.isOpen()) {
            return;
        }
        Socket socket = this.c;
        try {
            if (socket != null) {
                if (!socket.isInputShutdown()) {
                    this.c.shutdownInput();
                }
            }
        } catch (SocketException e) {
            c cVar = i;
            cVar.i(e.toString(), new Object[0]);
            cVar.h(e);
        } finally {
            if (this.h) {
                close();
            }
        }
    }

    public int q() {
        if (this.c == null) {
            return 0;
        }
        InetSocketAddress inetSocketAddress = this.e;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    public void r(int i2) throws IOException {
        if (this.c != null && i2 != this.f) {
            this.c.setSoTimeout(i2 > 0 ? i2 : 0);
        }
        this.f = i2;
    }

    public String s() {
        if (this.c == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this.d;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.d.getAddress().isAnyLocalAddress()) ? "0.0.0.0" : this.d.getAddress().getCanonicalHostName();
    }

    public final void t() throws IOException {
        i.i("oshut {}", new Object[]{this});
        this.h = true;
        if (!this.a.isOpen()) {
            return;
        }
        Socket socket = this.c;
        try {
            if (socket != null) {
                if (!socket.isOutputShutdown()) {
                    this.c.shutdownOutput();
                }
            }
        } catch (SocketException e) {
            c cVar = i;
            cVar.i(e.toString(), new Object[0]);
            cVar.h(e);
        } finally {
            if (this.g) {
                close();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r3 >= 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (isOpen() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (z() != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (w() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        r5.a.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        org.eclipse.jetty.io.nio.a.i.d("Exception while filling", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0070, code lost:
    
        if (r5.a.isOpen() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0072, code lost:
    
        r5.a.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        org.eclipse.jetty.io.nio.a.i.h(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007e, code lost:
    
        if (r2 <= 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0080, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0081, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int v(ik.d r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r5.g
            r1 = -1
            if (r0 == 0) goto L6
            return r1
        L6:
            ik.d r0 = r6.buffer()
            boolean r2 = r0 instanceof kk.d
            if (r2 == 0) goto L82
            kk.d r0 = (kk.d) r0
            java.nio.ByteBuffer r0 = r0.W()
            r2 = 0
            monitor-enter(r0)     // Catch: java.io.IOException -> L62
            int r3 = r6.P()     // Catch: java.lang.Throwable -> L53
            r0.position(r3)     // Catch: java.lang.Throwable -> L53
            java.nio.channels.ByteChannel r3 = r5.a     // Catch: java.lang.Throwable -> L53
            int r3 = r3.read(r0)     // Catch: java.lang.Throwable -> L53
            int r4 = r0.position()     // Catch: java.lang.Throwable -> L50
            r6.T(r4)     // Catch: java.lang.Throwable -> L50
            r0.position(r2)     // Catch: java.lang.Throwable -> L50
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L50
            if (r3 >= 0) goto L4e
            boolean r6 = r5.isOpen()     // Catch: java.io.IOException -> L4b
            if (r6 == 0) goto L4e
            boolean r6 = r5.z()     // Catch: java.io.IOException -> L4b
            if (r6 != 0) goto L3f
            r5.l()     // Catch: java.io.IOException -> L4b
        L3f:
            boolean r6 = r5.w()     // Catch: java.io.IOException -> L4b
            if (r6 == 0) goto L4e
            java.nio.channels.ByteChannel r6 = r5.a     // Catch: java.io.IOException -> L4b
            r6.close()     // Catch: java.io.IOException -> L4b
            goto L4e
        L4b:
            r6 = move-exception
            r2 = r3
            goto L63
        L4e:
            r1 = r3
            goto L80
        L50:
            r6 = move-exception
            r2 = r3
            goto L60
        L53:
            r3 = move-exception
            int r4 = r0.position()     // Catch: java.lang.Throwable -> L5f
            r6.T(r4)     // Catch: java.lang.Throwable -> L5f
            r0.position(r2)     // Catch: java.lang.Throwable -> L5f
            throw r3     // Catch: java.lang.Throwable -> L5f
        L5f:
            r6 = move-exception
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r6     // Catch: java.io.IOException -> L62
        L62:
            r6 = move-exception
        L63:
            vk.c r0 = org.eclipse.jetty.io.nio.a.i
            java.lang.String r3 = "Exception while filling"
            r0.d(r3, r6)
            java.nio.channels.ByteChannel r0 = r5.a     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.isOpen()     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L7e
            java.nio.channels.ByteChannel r0 = r5.a     // Catch: java.lang.Exception -> L78
            r0.close()     // Catch: java.lang.Exception -> L78
            goto L7e
        L78:
            r0 = move-exception
            vk.c r3 = org.eclipse.jetty.io.nio.a.i
            r3.h(r0)
        L7e:
            if (r2 > 0) goto L81
        L80:
            return r1
        L81:
            throw r6
        L82:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r0 = "Not Implemented"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.io.nio.a.v(ik.d):int");
    }

    public boolean w() {
        Socket socket;
        return this.h || !this.a.isOpen() || ((socket = this.c) != null && socket.isOutputShutdown());
    }

    public boolean z() {
        Socket socket;
        return this.g || !this.a.isOpen() || ((socket = this.c) != null && socket.isInputShutdown());
    }

    public a(ByteChannel byteChannel, int i2) throws IOException {
        Socket socket;
        this.a = byteChannel;
        this.f = i2;
        if (byteChannel instanceof SocketChannel) {
            socket = ((SocketChannel) byteChannel).socket();
        } else {
            socket = null;
        }
        this.c = socket;
        if (socket != null) {
            this.d = (InetSocketAddress) socket.getLocalSocketAddress();
            this.e = (InetSocketAddress) socket.getRemoteSocketAddress();
            socket.setSoTimeout(this.f);
        } else {
            this.e = null;
            this.d = null;
        }
    }

    public void l() throws IOException {
        k();
    }

    public void o() throws IOException {
        t();
    }

    public int u(d dVar) throws IOException {
        int iWrite;
        d dVarBuffer = dVar.buffer();
        if (dVarBuffer instanceof kk.d) {
            ByteBuffer byteBufferAsReadOnlyBuffer = ((kk.d) dVarBuffer).W().asReadOnlyBuffer();
            byteBufferAsReadOnlyBuffer.position(dVar.getIndex());
            byteBufferAsReadOnlyBuffer.limit(dVar.P());
            iWrite = this.a.write(byteBufferAsReadOnlyBuffer);
            if (iWrite > 0) {
                dVar.skip(iWrite);
            }
        } else if (dVarBuffer instanceof e) {
            iWrite = ((e) dVarBuffer).d(this.a, dVar.getIndex(), dVar.length());
            if (iWrite > 0) {
                dVar.skip(iWrite);
            }
        } else if (dVar.S() != null) {
            iWrite = this.a.write(ByteBuffer.wrap(dVar.S(), dVar.getIndex(), dVar.length()));
            if (iWrite > 0) {
                dVar.skip(iWrite);
            }
        } else {
            throw new IOException("Not Implemented");
        }
        return iWrite;
    }
}
