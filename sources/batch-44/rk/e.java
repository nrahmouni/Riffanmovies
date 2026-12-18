package rk;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import tk.j;

/* JADX INFO: compiled from: HashSessionManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends rk.c {
    public static final vk.c Y = g.t;
    public static int Z;
    public Timer N;
    public TimerTask P;
    public TimerTask T;
    public File U;
    public final ConcurrentMap<String, f> M = new ConcurrentHashMap();
    public boolean O = false;
    public long Q = 30000L;
    public long R = 0L;
    public long S = 0L;
    public boolean V = false;
    public volatile boolean W = false;
    public boolean X = false;

    /* JADX INFO: compiled from: HashSessionManager.java */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                e.this.I0(true);
            } catch (Exception e) {
                e.Y.e(e);
            }
        }
    }

    /* JADX INFO: compiled from: HashSessionManager.java */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            e.this.J0();
        }
    }

    /* JADX INFO: compiled from: HashSessionManager.java */
    public class c extends ObjectInputStream {
        public c(InputStream inputStream) throws IOException {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            try {
                return Class.forName(objectStreamClass.getName(), false, Thread.currentThread().getContextClassLoader());
            } catch (ClassNotFoundException unused) {
                return super.resolveClass(objectStreamClass);
            }
        }
    }

    public synchronized f G0(String str) {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        File file = new File(this.U, str);
        FileInputStream fileInputStream2 = null;
        try {
            if (!file.exists()) {
                file.delete();
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                f fVarF0 = F0(fileInputStream, null);
                n0(fVarF0, false);
                fVarF0.i();
                j.a(fileInputStream);
                file.delete();
                return fVarF0;
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    j.a(fileInputStream2);
                }
                file.delete();
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
        if (fileInputStream != null) {
            j.a(fileInputStream);
        }
        if (D0() && file.exists() && file.getParentFile().equals(this.U)) {
            file.delete();
            Y.c("Deleting file for unrestorable session " + str, e);
        } else {
            Y.c("Problem restoring session " + str, e);
        }
        return null;
    }

    public void H0() throws Exception {
        this.W = true;
        File file = this.U;
        if (file == null || !file.exists()) {
            return;
        }
        if (this.U.canRead()) {
            String[] list = this.U.list();
            for (int i = 0; list != null && i < list.length; i++) {
                G0(list[i]);
            }
            return;
        }
        Y.g("Unable to restore Sessions: Cannot read from Session storage directory " + this.U.getAbsolutePath(), new Object[0]);
    }

    public void K0(int i) {
        long j2 = ((long) i) * 1000;
        if (j2 < 0) {
            j2 = 0;
        }
        this.R = j2;
        if (this.N != null) {
            synchronized (this) {
                TimerTask timerTask = this.T;
                if (timerTask != null) {
                    timerTask.cancel();
                }
                if (this.R > 0 && this.U != null) {
                    a aVar = new a();
                    this.T = aVar;
                    Timer timer = this.N;
                    long j5 = this.R;
                    timer.schedule(aVar, j5, j5);
                }
            }
        }
    }

    @Override // uk.a
    public void e0() throws Exception {
        synchronized (this) {
            TimerTask timerTask = this.T;
            if (timerTask != null) {
                timerTask.cancel();
            }
            this.T = null;
            TimerTask timerTask2 = this.P;
            if (timerTask2 != null) {
                timerTask2.cancel();
            }
            this.P = null;
            Timer timer = this.N;
            if (timer != null && this.O) {
                timer.cancel();
            }
            this.N = null;
        }
        super.e0();
        this.M.clear();
    }

    public int B0() {
        long j2 = this.R;
        if (j2 <= 0) {
            return 0;
        }
        return (int) (j2 / 1000);
    }

    public int C0() {
        return (int) (this.Q / 1000);
    }

    public boolean D0() {
        return this.X;
    }

    public rk.a E0(long j2, long j5, String str) {
        return new f(this, j2, j5, str);
    }

    public f F0(InputStream inputStream, f fVar) throws Exception {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            String utf = dataInputStream.readUTF();
            dataInputStream.readUTF();
            long j2 = dataInputStream.readLong();
            long j5 = dataInputStream.readLong();
            int i = dataInputStream.readInt();
            if (fVar == null) {
                fVar = (f) E0(j2, j5, utf);
            }
            fVar.y(i);
            int i2 = dataInputStream.readInt();
            if (i2 > 0) {
                c cVar = new c(dataInputStream);
                for (int i3 = 0; i3 < i2; i3++) {
                    try {
                        fVar.a(cVar.readUTF(), cVar.readObject());
                    } catch (Throwable th) {
                        j.a(cVar);
                        throw th;
                    }
                }
                j.a(cVar);
            }
            j.a(dataInputStream);
            return fVar;
        } catch (Throwable th2) {
            j.a(dataInputStream);
            throw th2;
        }
    }

    public void I0(boolean z) throws Exception {
        File file = this.U;
        if (file == null || !file.exists()) {
            return;
        }
        if (this.U.canWrite()) {
            Iterator<f> it = this.M.values().iterator();
            while (it.hasNext()) {
                it.next().G(true);
            }
        } else {
            Y.g("Unable to save Sessions: Session persistence storage directory " + this.U.getAbsolutePath() + " is not writeable", new Object[0]);
        }
    }

    public void L0(int i) {
        if (i == 0) {
            i = 60;
        }
        long j2 = this.Q;
        long j5 = ((long) i) * 1000;
        if (j5 > 60000) {
            j5 = 60000;
        }
        long j6 = j5 >= 1000 ? j5 : 1000L;
        this.Q = j6;
        if (this.N != null) {
            if (j6 != j2 || this.P == null) {
                synchronized (this) {
                    TimerTask timerTask = this.P;
                    if (timerTask != null) {
                        timerTask.cancel();
                    }
                    b bVar = new b();
                    this.P = bVar;
                    Timer timer = this.N;
                    long j9 = this.Q;
                    timer.schedule(bVar, j9, j9);
                }
            }
        }
    }

    public rk.a q0(String str) {
        if (this.V && !this.W) {
            try {
                H0();
            } catch (Exception e) {
                Y.e(e);
            }
        }
        ConcurrentMap<String, f> concurrentMap = this.M;
        if (concurrentMap == null) {
            return null;
        }
        f fVarG0 = concurrentMap.get(str);
        if (fVarG0 == null && this.V) {
            fVarG0 = G0(str);
        }
        if (fVarG0 == null) {
            return null;
        }
        if (this.S != 0) {
            fVarG0.C();
        }
        return fVarG0;
    }

    public void t0() throws Exception {
        File file;
        ArrayList<f> arrayList = new ArrayList(this.M.values());
        int i = 100;
        while (arrayList.size() > 0) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            if (q() && (file = this.U) != null && file.exists() && this.U.canWrite()) {
                for (f fVar : arrayList) {
                    fVar.G(false);
                    w0(fVar, false);
                }
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).invalidate();
                }
            }
            arrayList = new ArrayList(this.M.values());
            i = i2;
        }
    }

    public rk.a v0(hh.a aVar) {
        return new f(this, aVar);
    }

    public boolean x0(String str) {
        return this.M.remove(str) != null;
    }

    public void J0() {
        if (!q() && !isStopped()) {
            Thread threadCurrentThread = Thread.currentThread();
            ClassLoader contextClassLoader = threadCurrentThread.getContextClassLoader();
            try {
                ClassLoader classLoader = ((rk.c) this).t;
                if (classLoader != null) {
                    threadCurrentThread.setContextClassLoader(classLoader);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (f fVar : this.M.values()) {
                    long jR = ((long) fVar.r()) * 1000;
                    if (jR > 0 && fVar.m() + jR < jCurrentTimeMillis) {
                        try {
                            fVar.z();
                        } catch (Exception e) {
                            Y.c("Problem scavenging sessions", e);
                        }
                    } else if (this.S > 0 && fVar.m() + this.S < jCurrentTimeMillis) {
                        try {
                            fVar.D();
                        } catch (Exception e2) {
                            Y.c("Problem idling session " + fVar.getId(), e2);
                        }
                    }
                }
                threadCurrentThread.setContextClassLoader(contextClassLoader);
            } catch (Throwable th) {
                threadCurrentThread.setContextClassLoader(contextClassLoader);
                throw th;
            }
        }
    }

    @Override // uk.a
    public void d0() throws Exception {
        super.d0();
        this.O = false;
        pk.c.d dVarV0 = pk.c.V0();
        if (dVarV0 != null) {
            this.N = (Timer) dVarV0.getAttribute("org.eclipse.jetty.server.session.timer");
        }
        if (this.N == null) {
            this.O = true;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("HashSessionScavenger-");
            int i = Z;
            Z = i + 1;
            sb2.append(i);
            this.N = new Timer(sb2.toString(), true);
        }
        L0(C0());
        File file = this.U;
        if (file != null) {
            if (!file.exists()) {
                this.U.mkdirs();
            }
            if (!this.V) {
                H0();
            }
        }
        K0(B0());
    }

    public void m0(rk.a aVar) {
        if (isRunning()) {
            this.M.put(aVar.o(), (f) aVar);
        }
    }
}
