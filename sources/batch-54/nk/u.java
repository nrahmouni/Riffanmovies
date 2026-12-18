package nk;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;

/* JADX INFO: compiled from: ShutdownMonitor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class u {
    public boolean a;
    public int b;
    public String c;
    public boolean d;
    public ServerSocket e;
    public c f;

    /* JADX INFO: compiled from: ShutdownMonitor.java */
    public static class b {
        public static u a = new u();
    }

    /* JADX INFO: compiled from: ShutdownMonitor.java */
    public class c extends Thread {
        public c() {
            setDaemon(true);
            setName("ShutdownMonitor");
        }

        public final void a() {
            if (u.this.b < 0) {
                if (u.this.a) {
                    System.err.println("ShutdownMonitor not in use (port < 0): " + u.this.b);
                    return;
                }
                return;
            }
            try {
                try {
                    u.this.e = new ServerSocket(u.this.b, 1, InetAddress.getByName("127.0.0.1"));
                    if (u.this.b == 0) {
                        u uVar = u.this;
                        uVar.b = uVar.e.getLocalPort();
                        System.out.printf("STOP.PORT=%d%n", Integer.valueOf(u.this.b));
                    }
                    if (u.this.c == null) {
                        u.this.c = Long.toString((long) ((Math.random() * 9.223372036854776E18d) + ((double) hashCode()) + System.currentTimeMillis()), 36);
                        System.out.printf("STOP.KEY=%s%n", u.this.c);
                    }
                    u uVar2 = u.this;
                    uVar2.o("STOP.PORT=%d", Integer.valueOf(uVar2.b));
                    u uVar3 = u.this;
                    uVar3.o("STOP.KEY=%s", uVar3.c);
                    u uVar4 = u.this;
                    uVar4.o("%s", uVar4.e);
                } catch (Exception e) {
                    u.this.p(e);
                    System.err.println("Error binding monitor port " + u.this.b + ": " + e.toString());
                    u.this.e = null;
                    u uVar5 = u.this;
                    uVar5.o("STOP.PORT=%d", Integer.valueOf(uVar5.b));
                    u uVar6 = u.this;
                    uVar6.o("STOP.KEY=%s", uVar6.c);
                    u uVar7 = u.this;
                    uVar7.o("%s", uVar7.e);
                }
            } catch (Throwable th) {
                u uVar8 = u.this;
                uVar8.o("STOP.PORT=%d", Integer.valueOf(uVar8.b));
                u uVar9 = u.this;
                uVar9.o("STOP.KEY=%s", uVar9.c);
                u uVar10 = u.this;
                uVar10.o("%s", uVar10.e);
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13, types: [nk.u] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.net.Socket] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            Socket socketAccept;
            Throwable th;
            Exception e;
            if (u.this.e == null) {
                return;
            }
            while (u.this.e != null) {
                Socket socket = null;
                socket = null;
                try {
                    try {
                        socketAccept = u.this.e.accept();
                        try {
                            LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(socketAccept.getInputStream()));
                            if (u.this.c.equals(lineNumberReader.readLine())) {
                                OutputStream outputStream = socketAccept.getOutputStream();
                                String line = lineNumberReader.readLine();
                                u.this.o("command=%s", line);
                                if ("stop".equals(line)) {
                                    u.this.o("Issuing graceful shutdown..", new Object[0]);
                                    al.c.c().run();
                                    u.this.o("Informing client that we are stopped.", new Object[0]);
                                    outputStream.write("Stopped\r\n".getBytes("UTF-8"));
                                    outputStream.flush();
                                    u.this.o("Shutting down monitor", new Object[0]);
                                    u.this.n(socketAccept);
                                    u uVar = u.this;
                                    uVar.m(uVar.e);
                                    u.this.e = null;
                                    if (u.this.d) {
                                        u.this.o("Killing JVM", new Object[0]);
                                        System.exit(0);
                                    }
                                } else {
                                    if ("status".equals(line)) {
                                        outputStream.write("OK\r\n".getBytes("UTF-8"));
                                        outputStream.flush();
                                    }
                                    socket = socketAccept;
                                }
                                socketAccept = u.this;
                                socketAccept.n(socket);
                            } else {
                                System.err.println("Ignoring command with incorrect key");
                                socketAccept = socketAccept;
                                u.this.n(socketAccept);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            u.this.p(e);
                            System.err.println(e.toString());
                            socketAccept = socketAccept;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        u.this.n(socketAccept);
                        throw th;
                    }
                } catch (Exception e3) {
                    socketAccept = 0;
                    e = e3;
                } catch (Throwable th3) {
                    socketAccept = 0;
                    th = th3;
                    u.this.n(socketAccept);
                    throw th;
                }
            }
        }

        @Override // java.lang.Thread
        public void start() {
            if (isAlive()) {
                System.err.printf("ShutdownMonitorThread already started", new Object[0]);
                return;
            }
            a();
            if (u.this.e == null) {
                return;
            }
            if (u.this.a) {
                System.err.println("Starting ShutdownMonitorThread");
            }
            super.start();
        }
    }

    public void r() throws Exception {
        synchronized (this) {
            c cVar = this.f;
            if (cVar != null && cVar.isAlive()) {
                System.err.printf("ShutdownMonitorThread already started", new Object[0]);
                return;
            }
            c cVar2 = new c();
            this.f = cVar2;
            cVar2.start();
        }
    }

    public String toString() {
        return String.format("%s[port=%d]", getClass().getName(), Integer.valueOf(this.b));
    }

    public u() {
        Properties properties = System.getProperties();
        this.a = properties.containsKey("DEBUG");
        this.b = Integer.parseInt(properties.getProperty("STOP.PORT", "-1"));
        this.c = properties.getProperty("STOP.KEY", null);
        this.d = true;
    }

    public static u q() {
        return b.a;
    }

    public final void m(ServerSocket serverSocket) {
        if (serverSocket == null) {
            return;
        }
        try {
            serverSocket.close();
        } catch (IOException unused) {
        }
    }

    public final void n(Socket socket) {
        if (socket == null) {
            return;
        }
        try {
            socket.close();
        } catch (IOException unused) {
        }
    }

    public final void o(String str, Object... objArr) {
        if (this.a) {
            System.err.printf("[ShutdownMonitor] " + str + "%n", objArr);
        }
    }

    public final void p(Throwable th) {
        if (this.a) {
            th.printStackTrace(System.err);
        }
    }
}
