package sg.bigo.ads.core.player.a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d {
    public ServerSocket b;
    public int c;
    private Thread f;
    private h g;
    private final Object d = new Object();
    public final sg.bigo.ads.common.n.e a = new sg.bigo.ads.common.n.e("Play", 3, 0);
    private final Map<String, e> e = new ConcurrentHashMap();

    public final class a implements Runnable {
        private final Socket b;

        public a(Socket socket) {
            this.b = socket;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 20, insn: 0x022e: MOVE (r1 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:92:0x022e */
        /* JADX WARN: Not initialized variable reg: 20, insn: 0x0235: MOVE (r1 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:96:0x0235 */
        /* JADX WARN: Not initialized variable reg: 20, insn: 0x0238: MOVE (r1 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:97:0x0238 */
        /* JADX WARN: Type inference failed for: r1v0, types: [sg.bigo.ads.core.player.a.d$a] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v19 */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            Throwable th;
            Object e;
            String str;
            String str2;
            Object obj;
            String str3;
            String str4;
            Throwable th2;
            String str5;
            String strA;
            String str6 = this;
            String str7 = "Opened connections: ";
            d dVar = d.this;
            Socket socket = str6.b;
            try {
                try {
                    try {
                        sg.bigo.ads.core.player.a.b bVarA = sg.bigo.ads.core.player.a.b.a(socket.getInputStream());
                        if (bVarA == null) {
                            d.a(socket);
                            sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar.b());
                            return;
                        }
                        sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Request to cache proxy:request=".concat(String.valueOf(bVarA)));
                        String strF = q.f(bVarA.a);
                        if ("ping".equals(strF)) {
                            try {
                                OutputStream outputStream = socket.getOutputStream();
                                outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
                                outputStream.write("ping ok".getBytes());
                            } catch (IOException e2) {
                                sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Pinger#responseToPing, error message is : " + e2.toString());
                            }
                            str7 = "Opened connections: ";
                            dVar = dVar;
                        } else if (TextUtils.isEmpty(strF)) {
                            str7 = "Opened connections: ";
                            dVar = dVar;
                        } else {
                            try {
                                e eVarA = dVar.a(strF);
                                try {
                                    if (eVarA.a()) {
                                        try {
                                            if (SystemClock.elapsedRealtime() - eVarA.e > 300000) {
                                                int andSet = eVarA.f.getAndSet(0);
                                                eVarA.e = SystemClock.elapsedRealtime();
                                                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "reset resetRetryCount=".concat(String.valueOf(andSet)));
                                            }
                                            eVarA.a.incrementAndGet();
                                            if (eVarA.c != null) {
                                                if (!(eVarA.c.j == 1) && !eVarA.c.b() && SystemClock.elapsedRealtime() - eVarA.d > 15000 && eVarA.f.getAndIncrement() < 3) {
                                                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "keepDownloadTaskAlive retryCount=" + eVarA.f.get());
                                                    eVarA.d = SystemClock.elapsedRealtime();
                                                    sg.bigo.ads.common.n.d.a(1, new e.1(eVarA));
                                                }
                                            }
                                            c cVar = eVarA.b;
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
                                            String strF2 = q.f(bVarA.a);
                                            MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(strF2);
                                            String mimeTypeFromExtension = TextUtils.isEmpty(fileExtensionFromUrl) ? null : singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
                                            boolean z = !TextUtils.isEmpty(mimeTypeFromExtension);
                                            long jA = cVar.a.c() ? cVar.a.a() : cVar.a.b.i;
                                            boolean z2 = jA >= 0;
                                            boolean z3 = bVarA.c;
                                            try {
                                                long j = z3 ? jA - bVarA.b : jA;
                                                boolean z4 = z2 && z3;
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(bVarA.c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
                                                sb.append("Accept-Ranges: bytes\n");
                                                try {
                                                    if (z2) {
                                                        str5 = "";
                                                        strA = c.a("Content-Length: %d\n", new Object[]{Long.valueOf(j)});
                                                    } else {
                                                        str5 = "";
                                                        strA = str5;
                                                    }
                                                    sb.append(strA);
                                                    sb.append(z4 ? c.a("Content-Range: bytes %d-%d/%d\n", new Object[]{Long.valueOf(bVarA.b), Long.valueOf(jA - 1), Long.valueOf(jA)}) : str5);
                                                    sb.append(z ? c.a("Content-Type: %s\n", new Object[]{mimeTypeFromExtension}) : str5);
                                                    sb.append("\n");
                                                    String string = sb.toString();
                                                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "newResponseHeaders =".concat(String.valueOf(string)));
                                                    bufferedOutputStream.write(string.getBytes("UTF-8"));
                                                    cVar.a(bufferedOutputStream, bVarA.b);
                                                    eVarA.b();
                                                } catch (Throwable th3) {
                                                    th2 = th3;
                                                    eVarA.b();
                                                    throw th2;
                                                }
                                            } catch (Throwable th4) {
                                                th2 = th4;
                                            }
                                        } catch (Throwable th5) {
                                            th2 = th5;
                                            eVarA = eVarA;
                                        }
                                    } else {
                                        sg.bigo.ads.common.t.a.a(0, "ProxyCache", "startProcessRequest failed");
                                        eVarA.b();
                                        str7 = "Opened connections: ";
                                        dVar = dVar;
                                    }
                                } catch (SocketException unused) {
                                    str2 = str4;
                                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Closing socket… Socket is closed by client.");
                                    d.a(socket);
                                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str2 + dVar.b());
                                    return;
                                } catch (IOException e3) {
                                    e = e3;
                                    str = str3;
                                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                                    d.a(socket);
                                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str + dVar.b());
                                } catch (j e4) {
                                    e = e4;
                                    str = str3;
                                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                                    d.a(socket);
                                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str + dVar.b());
                                } catch (Throwable th6) {
                                    th = th6;
                                    str6 = obj;
                                    d.a(socket);
                                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str6 + dVar.b());
                                    throw th;
                                }
                            } catch (SocketException unused2) {
                                str2 = "Opened connections: ";
                            } catch (IOException e5) {
                                e = e5;
                                str = "Opened connections: ";
                                sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                                d.a(socket);
                                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str + dVar.b());
                            } catch (j e6) {
                                e = e6;
                                str = "Opened connections: ";
                                sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                                d.a(socket);
                                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str + dVar.b());
                            } catch (Throwable th7) {
                                th = th7;
                                str6 = "Opened connections: ";
                            }
                        }
                        d.a(socket);
                        sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str7 + dVar.b());
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (SocketException unused3) {
                    str2 = "Opened connections: ";
                } catch (IOException e7) {
                    e = e7;
                    str = "Opened connections: ";
                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                    d.a(socket);
                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str + dVar.b());
                }
            } catch (j e8) {
                e = e8;
                str = "Opened connections: ";
                sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                d.a(socket);
                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", str + dVar.b());
            } catch (Throwable th9) {
                th = th9;
                str6 = "Opened connections: ";
            }
        }
    }

    public final class b implements Runnable {
        private final CountDownLatch b;

        public b(CountDownLatch countDownLatch) {
            this.b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.countDown();
            d dVar = d.this;
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Socket socketAccept = dVar.b.accept();
                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Accept new socket socket=".concat(String.valueOf(socketAccept)));
                    dVar.a.submit(dVar.new a(socketAccept));
                } catch (Throwable th) {
                    sg.bigo.ads.core.d.b.a(3005, 10111, th.toString());
                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error during waiting connection, error message is : " + th.toString());
                    return;
                }
            }
        }
    }

    public d() {
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.b = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.c = localPort;
            f.a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new b(countDownLatch));
            this.f = thread;
            thread.setName("BGAd-Conn");
            this.f.start();
            countDownLatch.await();
            this.g = new h("127.0.0.1", this.c);
            sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Proxy cache server started. Is it alive? " + a());
        } catch (IOException | InterruptedException e) {
            this.a.shutdown();
            sg.bigo.ads.core.d.b.a(3005, 10110, "Error starting local proxy server, error message is : " + e.toString());
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error starting local proxy server, error message is : " + e.toString());
        }
    }

    public static void a(Socket socket) {
        String str;
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException unused) {
            str = "Releasing input stream… Socket is closed by client.";
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", str);
        } catch (IOException e) {
            str = "Error closing socket input stream, error message is " + e.getMessage();
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", str);
        }
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e2) {
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Failed to close socket on proxy side: {}. It seems client have already closed connection." + e2.getMessage());
        }
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e3) {
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error closing socket" + e3.getMessage());
        }
    }

    public final e a(String str) {
        e eVar;
        synchronized (this.d) {
            eVar = this.e.get(str);
            if (eVar == null) {
                eVar = new e(str);
                this.e.put(str, eVar);
            }
        }
        return eVar;
    }

    public final boolean a() {
        h hVar = this.g;
        return hVar != null && hVar.a();
    }

    public final int b() {
        int i;
        synchronized (this.d) {
            i = 0;
            Iterator<e> it = this.e.values().iterator();
            while (it.hasNext()) {
                i += it.next().a.get();
            }
        }
        return i;
    }
}
