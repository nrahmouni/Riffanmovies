package al;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import tk.h;

/* JADX INFO: compiled from: QueuedThreadPool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends uk.a implements d, Executor, uk.e {
    public static final vk.c z = vk.b.a(b.class);
    public BlockingQueue<Runnable> o;
    public final AtomicInteger j = new AtomicInteger();
    public final AtomicInteger k = new AtomicInteger();
    public final AtomicLong l = new AtomicLong();
    public final h<Thread> m = new h<>();
    public final Object n = new Object();
    public int q = 60000;
    public int r = 254;
    public int s = 8;
    public int t = -1;
    public int u = 5;
    public boolean v = false;
    public int w = 100;
    public boolean x = false;
    public Runnable y = new c();
    public String p = "qtp" + super.hashCode();

    /* JADX INFO: compiled from: QueuedThreadPool.java */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: al.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QueuedThreadPool.java */
    public class C0005b implements uk.e {
        public final /* synthetic */ Thread a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ StackTraceElement[] c;

        public C0005b(Thread thread, boolean z, StackTraceElement[] stackTraceElementArr) {
            this.a = thread;
            this.b = z;
            this.c = stackTraceElementArr;
        }

        public void z(Appendable appendable, String str) throws IOException {
            appendable.append(String.valueOf(this.a.getId())).append(' ').append(this.a.getName()).append(' ').append(this.a.getState().toString()).append(this.b ? " IDLE" : "").append('\n');
            if (this.b) {
                return;
            }
            uk.b.p0(appendable, str, new Collection[]{Arrays.asList(this.c)});
        }
    }

    /* JADX INFO: compiled from: QueuedThreadPool.java */
    public class c implements Runnable {
        /* JADX WARN: Code duplicated, block: B:67:0x011b */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            boolean z;
            Throwable th;
            boolean z2;
            Exception e;
            InterruptedException e2;
            try {
                try {
                    Runnable runnableZ0 = (Runnable) b.this.o.poll();
                    z2 = false;
                    while (b.this.isRunning()) {
                        try {
                            while (runnableZ0 != null && b.this.isRunning()) {
                                b.this.B0(runnableZ0);
                                runnableZ0 = (Runnable) b.this.o.poll();
                            }
                            try {
                                b.this.k.incrementAndGet();
                                while (b.this.isRunning() && runnableZ0 == null) {
                                    if (b.this.q <= 0) {
                                        runnableZ0 = (Runnable) b.this.o.take();
                                    } else {
                                        int i = b.this.j.get();
                                        if (i > b.this.s) {
                                            long j = b.this.l.get();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            if (j == 0 || jCurrentTimeMillis - j > b.this.q) {
                                                boolean z3 = b.this.l.compareAndSet(j, jCurrentTimeMillis) && b.this.j.compareAndSet(i, i + (-1));
                                                if (z3) {
                                                    try {
                                                        b.this.k.decrementAndGet();
                                                        if (!z3) {
                                                            b.this.j.decrementAndGet();
                                                        }
                                                        b.this.m.remove(Thread.currentThread());
                                                        return;
                                                    } catch (InterruptedException e3) {
                                                        e2 = e3;
                                                        z2 = z3;
                                                        b.z.h(e2);
                                                        if (!z2) {
                                                            b.this.j.decrementAndGet();
                                                        }
                                                        b.this.m.remove(Thread.currentThread());
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z2 = z3;
                                                        b.z.e(e);
                                                        if (!z2) {
                                                            b.this.j.decrementAndGet();
                                                        }
                                                        b.this.m.remove(Thread.currentThread());
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        z = z3;
                                                        if (!z) {
                                                            b.this.j.decrementAndGet();
                                                        }
                                                        b.this.m.remove(Thread.currentThread());
                                                        throw th;
                                                    }
                                                }
                                                z2 = z3;
                                            }
                                        }
                                        runnableZ0 = b.this.z0();
                                    }
                                }
                                b.this.k.decrementAndGet();
                            } catch (Throwable th3) {
                                b.this.k.decrementAndGet();
                                throw th3;
                            }
                        } catch (InterruptedException e5) {
                            e2 = e5;
                        } catch (Exception e6) {
                            e = e6;
                        }
                    }
                    if (!z2) {
                        b.this.j.decrementAndGet();
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (InterruptedException e7) {
                z2 = false;
                e2 = e7;
            } catch (Exception e8) {
                z2 = false;
                e = e8;
            } catch (Throwable th5) {
                z = false;
                th = th5;
            }
            b.this.m.remove(Thread.currentThread());
        }

        public c() {
        }
    }

    public Thread A0(Runnable runnable) {
        return new Thread(runnable);
    }

    public void C0(boolean z2) {
        this.v = z2;
    }

    public void D0(int i) {
        this.r = i;
        if (this.s > i) {
            this.s = i;
        }
    }

    public boolean E() {
        return this.j.get() == this.r && this.o.size() >= this.k.get();
    }

    public final boolean F0(int i) {
        if (!this.j.compareAndSet(i, i + 1)) {
            return false;
        }
        try {
            Thread threadA0 = A0(this.y);
            threadA0.setDaemon(this.v);
            threadA0.setPriority(this.u);
            threadA0.setName(this.p + "-" + threadA0.getId());
            this.m.add(threadA0);
            threadA0.start();
            return true;
        } catch (Throwable th) {
            this.j.decrementAndGet();
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.p);
        sb.append("{");
        sb.append(x0());
        sb.append("<=");
        sb.append(v0());
        sb.append("<=");
        sb.append(y0());
        sb.append("/");
        sb.append(w0());
        sb.append(",");
        BlockingQueue<Runnable> blockingQueue = this.o;
        sb.append(blockingQueue == null ? -1 : blockingQueue.size());
        sb.append("}");
        return sb.toString();
    }

    public int v0() {
        return this.k.get();
    }

    public int w0() {
        return this.r;
    }

    public int x0() {
        return this.s;
    }

    public int y0() {
        return this.j.get();
    }

    public void z(Appendable appendable, String str) throws IOException {
        ArrayList arrayList = new ArrayList(w0());
        Iterator it = this.m.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                uk.b.q0(appendable, this);
                uk.b.p0(appendable, str, new Collection[]{arrayList});
                return;
            }
            Thread thread = (Thread) it.next();
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace == null) {
                z2 = false;
                break;
            }
            int length = stackTrace.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z2 = false;
                    break;
                } else if ("idleJobPoll".equals(stackTrace[i].getMethodName())) {
                    break;
                } else {
                    i++;
                }
            }
            if (this.x) {
                arrayList.add(new C0005b(thread, z2, stackTrace));
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(thread.getId());
                sb.append(" ");
                sb.append(thread.getName());
                sb.append(" ");
                sb.append(thread.getState());
                sb.append(" @ ");
                sb.append(stackTrace.length > 0 ? stackTrace[0] : "???");
                sb.append(z2 ? " IDLE" : "");
                arrayList.add(sb.toString());
            }
        }
    }

    public final Runnable z0() throws InterruptedException {
        return this.o.poll(this.q, TimeUnit.MILLISECONDS);
    }

    public void B0(Runnable runnable) {
        runnable.run();
    }

    public void E0(String str) {
        if (!isRunning()) {
            this.p = str;
            return;
        }
        throw new IllegalStateException("started");
    }

    public boolean a0(Runnable runnable) {
        int i;
        if (isRunning()) {
            int size = this.o.size();
            int iV0 = v0();
            if (this.o.offer(runnable)) {
                if ((iV0 == 0 || size > iV0) && (i = this.j.get()) < this.r) {
                    F0(i);
                }
                return true;
            }
        }
        z.i("Dispatched {} to stopped {}", new Object[]{runnable, this});
        return false;
    }

    public void d0() throws Exception {
        BlockingQueue<Runnable> eVar;
        super.d0();
        this.j.set(0);
        if (this.o == null) {
            if (this.t > 0) {
                eVar = new ArrayBlockingQueue<>(this.t);
            } else {
                int i = this.s;
                eVar = new tk.e<>(i, i);
            }
            this.o = eVar;
        }
        int i2 = this.j.get();
        while (isRunning() && i2 < this.s) {
            F0(i2);
            i2 = this.j.get();
        }
    }

    public void e0() throws Exception {
        super.e0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (this.j.get() > 0 && System.currentTimeMillis() - jCurrentTimeMillis < this.w / 2) {
            Thread.sleep(1L);
        }
        this.o.clear();
        a aVar = new a();
        int i = this.k.get();
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            this.o.offer(aVar);
            i = i2;
        }
        Thread.yield();
        if (this.j.get() > 0) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                ((Thread) it.next()).interrupt();
            }
        }
        while (this.j.get() > 0 && System.currentTimeMillis() - jCurrentTimeMillis < this.w) {
            Thread.sleep(1L);
        }
        Thread.yield();
        int size = this.m.size();
        if (size > 0) {
            vk.c cVar = z;
            cVar.g(size + " threads could not be stopped", new Object[0]);
            if (size == 1 || cVar.f()) {
                for (Thread thread : this.m) {
                    z.k("Couldn't stop " + thread, new Object[0]);
                    StackTraceElement[] stackTrace = thread.getStackTrace();
                    int length = stackTrace.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        StackTraceElement stackTraceElement = stackTrace[i3];
                        z.k(" at " + stackTraceElement, new Object[0]);
                    }
                }
            }
        }
        synchronized (this.n) {
            this.n.notifyAll();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (a0(runnable)) {
        } else {
            throw new RejectedExecutionException();
        }
    }
}
