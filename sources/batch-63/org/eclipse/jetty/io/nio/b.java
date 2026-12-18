package org.eclipse.jetty.io.nio;

import ik.i;
import ik.j;
import ik.k;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.Channel;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import tk.p;
import uk.e;

/* JADX INFO: compiled from: SelectorManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b extends uk.a implements e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final vk.c f27r = vk.b.b("org.eclipse.jetty.io.nio");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f28s = Integer.getInteger("org.eclipse.jetty.io.nio.MONITOR_PERIOD", 1000).intValue();
    public static final int t = Integer.getInteger("org.eclipse.jetty.io.nio.MAX_SELECTS", 100000).intValue();
    public static final int u = Integer.getInteger("org.eclipse.jetty.io.nio.BUSY_PAUSE", 50).intValue();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f29v = Integer.getInteger("org.eclipse.jetty.io.nio.IDLE_TICK", 400).intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f31k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d[] f32m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33n = 1;
    public volatile int o = 0;
    public boolean p = true;
    public int q = 0;

    /* JADX INFO: compiled from: SelectorManager.java */
    public class a implements Runnable {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            String name = Thread.currentThread().getName();
            int priority = Thread.currentThread().getPriority();
            try {
                d[] dVarArr = b.this.f32m;
                if (dVarArr == null) {
                    b.f27r.i("Stopped {} on {}", new Object[]{Thread.currentThread(), this});
                    Thread.currentThread().setName(name);
                    if (b.this.z0() != 0) {
                        Thread.currentThread().setPriority(priority);
                        return;
                    }
                    return;
                }
                d dVar = dVarArr[this.a];
                Thread.currentThread().setName(name + " Selector" + this.a);
                if (b.this.z0() != 0) {
                    Thread.currentThread().setPriority(Thread.currentThread().getPriority() + b.this.z0());
                }
                b.f27r.i("Starting {} on {}", new Object[]{Thread.currentThread(), this});
                while (b.this.isRunning()) {
                    try {
                        dVar.h();
                    } catch (IOException e) {
                        b.f27r.h(e);
                    } catch (Exception e2) {
                        b.f27r.e(e2);
                    }
                }
                b.f27r.i("Stopped {} on {}", new Object[]{Thread.currentThread(), this});
                Thread.currentThread().setName(name);
                if (b.this.z0() != 0) {
                    Thread.currentThread().setPriority(priority);
                }
            } catch (Throwable th) {
                b.f27r.i("Stopped {} on {}", new Object[]{Thread.currentThread(), this});
                Thread.currentThread().setName(name);
                if (b.this.z0() != 0) {
                    Thread.currentThread().setPriority(priority);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: org.eclipse.jetty.io.nio.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SelectorManager.java */
    public interface InterfaceRunnableC0006b extends Runnable {
    }

    /* JADX INFO: compiled from: SelectorManager.java */
    public class d implements e {
        public final int a;
        public final al.e b;
        public volatile Selector d;
        public volatile Thread e;
        public int f;
        public long g;
        public boolean h;
        public boolean i;
        public final ConcurrentLinkedQueue<Object> c = new ConcurrentLinkedQueue<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ConcurrentMap<SelectChannelEndPoint, Object> f35k = new ConcurrentHashMap();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile long f34j = System.currentTimeMillis();

        /* JADX INFO: compiled from: SelectorManager.java */
        public class a implements Runnable {
            public final /* synthetic */ long a;

            public a(long j2) {
                this.a = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = d.this.f35k.keySet().iterator();
                while (it.hasNext()) {
                    ((SelectChannelEndPoint) it.next()).B(this.a);
                }
            }

            public String toString() {
                return "Idle-" + super.toString();
            }
        }

        /* JADX INFO: renamed from: org.eclipse.jetty.io.nio.b$d$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SelectorManager.java */
        public class C0007b implements InterfaceRunnableC0006b {
            public C0007b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.m();
            }
        }

        /* JADX INFO: compiled from: SelectorManager.java */
        public class c implements InterfaceRunnableC0006b {
            public final /* synthetic */ ArrayList a;
            public final /* synthetic */ CountDownLatch b;

            public c(ArrayList arrayList, CountDownLatch countDownLatch) {
                this.a = arrayList;
                this.b = countDownLatch;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.i(this.a);
                this.b.countDown();
            }
        }

        /* JADX WARN: Code duplicated, block: B:216:0x00be */
        /* JADX WARN: Code duplicated, block: B:229:0x00cf */
        /* JADX WARN: Code duplicated, block: B:52:0x00b1 */
        /* JADX WARN: Code duplicated, block: B:53:0x00b7 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v1, types: [org.eclipse.jetty.io.nio.b] */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v13, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
        /* JADX WARN: Type inference failed for: r9v15, types: [java.nio.channels.SocketChannel, java.nio.channels.spi.AbstractInterruptibleChannel] */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
        /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
        	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
        	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
        	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
        	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
         */
        public void h() throws IOException {
            Exception e;
            ?? IsConnectable;
            Object objPoll;
            Throwable th;
            Channel channelJ;
            try {
                try {
                    this.e = Thread.currentThread();
                    Selector selector = this.d;
                    if (selector == null) {
                        this.e = null;
                        return;
                    }
                    int size = this.c.size();
                    while (true) {
                        int i = size - 1;
                        if (size <= 0 || (objPoll = this.c.poll()) == null) {
                            break;
                        }
                        try {
                            try {
                                if (objPoll instanceof k) {
                                    SelectChannelEndPoint selectChannelEndPoint = (SelectChannelEndPoint) objPoll;
                                    channelJ = selectChannelEndPoint.j();
                                    try {
                                        selectChannelEndPoint.C();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (b.this.isRunning()) {
                                            b.f27r.e(th);
                                        } else {
                                            b.f27r.a(th);
                                        }
                                        if (channelJ != null) {
                                            try {
                                                channelJ.close();
                                            } catch (IOException e2) {
                                                b.f27r.a(e2);
                                            }
                                        }
                                    }
                                } else if (objPoll instanceof c) {
                                    c cVar = (c) objPoll;
                                    SelectableChannel selectableChannel = cVar.a;
                                    try {
                                        Object obj = cVar.b;
                                        if ((selectableChannel instanceof SocketChannel) && ((SocketChannel) selectableChannel).isConnected()) {
                                            SelectionKey selectionKeyRegister = selectableChannel.register(selector, 1, obj);
                                            SelectChannelEndPoint selectChannelEndPointF = f((SocketChannel) selectableChannel, selectionKeyRegister);
                                            selectionKeyRegister.attach(selectChannelEndPointF);
                                            selectChannelEndPointF.I();
                                        } else if (selectableChannel.isOpen()) {
                                            selectableChannel.register(selector, 8, obj);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        channelJ = selectableChannel;
                                        if (b.this.isRunning()) {
                                            b.f27r.e(th);
                                        } else {
                                            b.f27r.a(th);
                                        }
                                        if (channelJ != null) {
                                            try {
                                                channelJ.close();
                                            } catch (IOException e3) {
                                                b.f27r.a(e3);
                                            }
                                        }
                                    }
                                } else if (objPoll instanceof SocketChannel) {
                                    SocketChannel socketChannel = (SocketChannel) objPoll;
                                    try {
                                        SelectionKey selectionKeyRegister2 = socketChannel.register(selector, 1, null);
                                        SelectChannelEndPoint selectChannelEndPointF2 = f(socketChannel, selectionKeyRegister2);
                                        selectionKeyRegister2.attach(selectChannelEndPointF2);
                                        selectChannelEndPointF2.I();
                                    } catch (Throwable th4) {
                                        channelJ = socketChannel;
                                        th = th4;
                                        if (b.this.isRunning()) {
                                            b.f27r.e(th);
                                        } else {
                                            b.f27r.a(th);
                                        }
                                        if (channelJ != null) {
                                            try {
                                                channelJ.close();
                                            } catch (IOException e4) {
                                                b.f27r.a(e4);
                                            }
                                        }
                                    }
                                } else if (objPoll instanceof InterfaceRunnableC0006b) {
                                    ((Runnable) objPoll).run();
                                } else {
                                    if (!(objPoll instanceof Runnable)) {
                                        throw new IllegalArgumentException(objPoll.toString());
                                    }
                                    b.this.a0((Runnable) objPoll);
                                }
                            } catch (CancelledKeyException e5) {
                                b.f27r.h(e5);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            channelJ = null;
                        }
                        size = i;
                    }
                    int iSelectNow = selector.selectNow();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (iSelectNow == 0 && selector.selectedKeys().isEmpty()) {
                        if (this.h) {
                            try {
                                Thread.sleep(b.u);
                            } catch (InterruptedException e6) {
                                b.f27r.h(e6);
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        this.b.k(jCurrentTimeMillis);
                        long jF = this.b.f();
                        long j2 = this.c.size() == 0 ? b.f29v : 0L;
                        if (j2 <= 0 || jF < 0 || j2 <= jF) {
                            jF = j2;
                        }
                        if (jF > 0) {
                            selector.select(jF);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            this.b.k(jCurrentTimeMillis2);
                            if (b.f28s > 0 && jCurrentTimeMillis2 - jCurrentTimeMillis <= 1) {
                                int i2 = this.f + 1;
                                this.f = i2;
                                if (i2 > b.t) {
                                    this.h = true;
                                    if (!this.i) {
                                        this.i = true;
                                        b.f27r.g("Selector {} is too busy, pausing!", new Object[]{this});
                                    }
                                }
                            }
                        }
                    }
                    if (this.d != null && selector.isOpen()) {
                        for (SelectionKey selectionKey : selector.selectedKeys()) {
                            try {
                                try {
                                    if (selectionKey.isValid()) {
                                        Object objAttachment = selectionKey.attachment();
                                        if (!(objAttachment instanceof SelectChannelEndPoint)) {
                                            IsConnectable = selectionKey.isConnectable();
                                            try {
                                                if (IsConnectable != 0) {
                                                    try {
                                                        IsConnectable = (SocketChannel) selectionKey.channel();
                                                        try {
                                                            if (IsConnectable.finishConnect()) {
                                                                selectionKey.interestOps(1);
                                                                SelectChannelEndPoint selectChannelEndPointF3 = f(IsConnectable, selectionKey);
                                                                selectionKey.attach(selectChannelEndPointF3);
                                                                selectChannelEndPointF3.I();
                                                            } else {
                                                                selectionKey.cancel();
                                                                IsConnectable.close();
                                                            }
                                                        } catch (Exception e7) {
                                                            b.this.u0(IsConnectable, e7, objAttachment);
                                                            selectionKey.cancel();
                                                        }
                                                    } catch (Throwable th6) {
                                                        selectionKey.cancel();
                                                        IsConnectable.close();
                                                        throw th6;
                                                    }
                                                } else {
                                                    SelectChannelEndPoint selectChannelEndPointF4 = f((SocketChannel) selectionKey.channel(), selectionKey);
                                                    selectionKey.attach(selectChannelEndPointF4);
                                                    if (selectionKey.isReadable()) {
                                                        selectChannelEndPointF4.I();
                                                    }
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                if (b.this.isRunning()) {
                                                    b.f27r.e(e);
                                                } else {
                                                    b.f27r.h(e);
                                                }
                                                if (IsConnectable != 0) {
                                                    try {
                                                        IsConnectable.close();
                                                    } catch (IOException e9) {
                                                        b.f27r.a(e9);
                                                    }
                                                }
                                                if (selectionKey != null && !(selectionKey.channel() instanceof ServerSocketChannel) && selectionKey.isValid()) {
                                                    selectionKey.cancel();
                                                }
                                            }
                                        } else if (selectionKey.isReadable() || selectionKey.isWritable()) {
                                            ((SelectChannelEndPoint) objAttachment).I();
                                        }
                                    } else {
                                        selectionKey.cancel();
                                        SelectChannelEndPoint selectChannelEndPoint2 = (SelectChannelEndPoint) selectionKey.attachment();
                                        if (selectChannelEndPoint2 != null) {
                                            selectChannelEndPoint2.C();
                                        }
                                    }
                                } catch (CancelledKeyException e10) {
                                    b.f27r.h(e10);
                                }
                            } catch (Exception e11) {
                                e = e11;
                                IsConnectable = 0;
                            }
                        }
                        selector.selectedKeys().clear();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        this.b.k(jCurrentTimeMillis3);
                        Object objC = this.b.c();
                        while (objC != null) {
                            if (objC instanceof Runnable) {
                                b.this.a0((Runnable) objC);
                            }
                            objC = this.b.c();
                        }
                        if (jCurrentTimeMillis3 - this.f34j > b.f29v) {
                            this.f34j = jCurrentTimeMillis3;
                            b.this.a0(new a((b.this.l <= 0 || ((long) selector.keys().size()) <= b.this.l) ? jCurrentTimeMillis3 : (((long) b.this.f30j) + jCurrentTimeMillis3) - ((long) b.this.f31k)));
                        }
                        if (b.f28s > 0 && jCurrentTimeMillis3 > this.g) {
                            this.f = 0;
                            this.h = false;
                            this.g = jCurrentTimeMillis3 + ((long) b.f28s);
                        }
                        this.e = null;
                        return;
                    }
                    this.e = null;
                } catch (Throwable th7) {
                    this.e = null;
                    throw th7;
                }
            } catch (CancelledKeyException e12) {
                b.f27r.h(e12);
            } catch (ClosedSelectorException e13) {
                if (b.this.isRunning()) {
                    b.f27r.e(e13);
                } else {
                    b.f27r.h(e13);
                }
            }
        }

        public final void m() {
            try {
                synchronized (this) {
                    Selector selector = this.d;
                    if (selector == null) {
                        return;
                    }
                    Selector selectorOpen = Selector.open();
                    for (SelectionKey selectionKey : selector.keys()) {
                        if (selectionKey.isValid() && selectionKey.interestOps() != 0) {
                            SelectableChannel selectableChannelChannel = selectionKey.channel();
                            Object objAttachment = selectionKey.attachment();
                            if (objAttachment == null) {
                                c(selectableChannelChannel);
                            } else {
                                d(selectableChannelChannel, objAttachment);
                            }
                        }
                    }
                    this.d.close();
                    this.d = selectorOpen;
                }
            } catch (IOException e) {
                throw new RuntimeException("recreating selector", e);
            }
        }

        public void o() throws Exception {
            for (int i = 0; i < 100; i++) {
                try {
                    if (this.e == null) {
                        break;
                    }
                    p();
                    Thread.sleep(10L);
                } catch (Exception e) {
                    b.f27r.h(e);
                }
            }
            synchronized (this) {
                for (SelectionKey selectionKey : this.d.keys()) {
                    if (selectionKey != null) {
                        Object objAttachment = selectionKey.attachment();
                        if (objAttachment instanceof k) {
                            try {
                                ((k) objAttachment).close();
                            } catch (IOException e2) {
                                b.f27r.h(e2);
                            }
                        }
                    }
                }
                this.b.b();
                try {
                    Selector selector = this.d;
                    if (selector != null) {
                        selector.close();
                    }
                } catch (IOException e3) {
                    b.f27r.h(e3);
                }
                this.d = null;
            }
        }

        public d(int i) throws Exception {
            this.a = i;
            al.e eVar = new al.e(this);
            this.b = eVar;
            eVar.i(0L);
            this.d = Selector.open();
            this.g = System.currentTimeMillis() + ((long) b.f28s);
        }

        public void c(Object obj) {
            this.c.add(obj);
        }

        public void d(SelectableChannel selectableChannel, Object obj) {
            if (obj == null) {
                c(selectableChannel);
            } else if (obj instanceof k) {
                c(obj);
            } else {
                c(new c(selectableChannel, obj));
            }
        }

        public final SelectChannelEndPoint f(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException {
            SelectChannelEndPoint selectChannelEndPointC0 = b.this.C0(socketChannel, this, selectionKey);
            b.f27r.i("created {}", new Object[]{selectChannelEndPointC0});
            b.this.w0(selectChannelEndPointC0);
            this.f35k.put(selectChannelEndPointC0, this);
            return selectChannelEndPointC0;
        }

        public void g(SelectChannelEndPoint selectChannelEndPoint) {
            b.f27r.i("destroyEndPoint {}", new Object[]{selectChannelEndPoint});
            this.f35k.remove(selectChannelEndPoint);
            b.this.v0(selectChannelEndPoint);
        }

        public void i(List<Object> list) {
            Selector selector = this.d;
            Set<SelectionKey> setKeys = selector.keys();
            list.add(selector + " keys=" + setKeys.size());
            for (SelectionKey selectionKey : setKeys) {
                if (selectionKey.isValid()) {
                    list.add(selectionKey.attachment() + " iOps=" + selectionKey.interestOps() + " rOps=" + selectionKey.readyOps());
                } else {
                    list.add(selectionKey.attachment() + " iOps=-1 rOps=-1");
                }
            }
        }

        public b j() {
            return b.this;
        }

        public long k() {
            return this.b.e();
        }

        public Selector l() {
            return this.d;
        }

        public void n(al.e.a aVar, long j2) {
            if (!(aVar instanceof Runnable)) {
                throw new IllegalArgumentException("!Runnable");
            }
            this.b.h(aVar, j2);
        }

        public void p() {
            try {
                Selector selector = this.d;
                if (selector != null) {
                    selector.wakeup();
                }
            } catch (Exception unused) {
                c(new C0007b());
                m();
            }
        }

        public String toString() {
            Selector selector = this.d;
            Object[] objArr = new Object[3];
            objArr[0] = super.toString();
            int size = -1;
            objArr[1] = Integer.valueOf((selector == null || !selector.isOpen()) ? -1 : selector.keys().size());
            if (selector != null && selector.isOpen()) {
                size = selector.selectedKeys().size();
            }
            objArr[2] = Integer.valueOf(size);
            return String.format("%s keys=%d selected=%d", objArr);
        }

        public void e(al.e.a aVar) {
            aVar.d();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.StackTraceElement] */
        public void z(Appendable appendable, String str) throws IOException {
            ?? stackTrace;
            ?? r5;
            appendable.append(String.valueOf(this)).append(" id=").append(String.valueOf(this.a)).append("\n");
            Thread thread = this.e;
            if (thread == null) {
                stackTrace = 0;
            } else {
                stackTrace = thread.getStackTrace();
            }
            if (stackTrace != 0) {
                int length = stackTrace.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        r5 = stackTrace[i];
                        if (r5.getClassName().startsWith("org.eclipse.jetty.")) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        r5 = "not selecting";
                        break;
                    }
                }
            } else {
                r5 = "not selecting";
                break;
            }
            Selector selector = this.d;
            if (selector != null) {
                ArrayList arrayList = new ArrayList(selector.keys().size() * 2);
                arrayList.add(r5);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                c(new c(arrayList, countDownLatch));
                try {
                    countDownLatch.await(5L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    b.f27r.h(e);
                }
                uk.b.p0(appendable, str, new Collection[]{arrayList});
            }
        }
    }

    public abstract kk.a B0(SocketChannel socketChannel, ik.c cVar, Object obj);

    public abstract SelectChannelEndPoint C0(SocketChannel socketChannel, d dVar, SelectionKey selectionKey) throws IOException;

    public abstract boolean a0(Runnable runnable);

    public abstract void v0(SelectChannelEndPoint selectChannelEndPoint);

    public abstract void w0(SelectChannelEndPoint selectChannelEndPoint);

    public abstract void x0(i iVar, j jVar);

    /* JADX INFO: compiled from: SelectorManager.java */
    public static class c {
        public final SelectableChannel a;
        public final Object b;

        public c(SelectableChannel selectableChannel, Object obj) {
            this.a = selectableChannel;
            this.b = obj;
        }
    }

    public boolean A0() {
        return this.p;
    }

    public void D0(SocketChannel socketChannel, Object obj) {
        int i = this.o;
        this.o = i + 1;
        if (i < 0) {
            i = -i;
        }
        int i2 = i % this.f33n;
        d[] dVarArr = this.f32m;
        if (dVarArr != null) {
            d dVar = dVarArr[i2];
            dVar.d(socketChannel, obj);
            dVar.p();
        }
    }

    public void d0() throws Exception {
        this.f32m = new d[this.f33n];
        int i = 0;
        while (true) {
            d[] dVarArr = this.f32m;
            if (i >= dVarArr.length) {
                break;
            }
            dVarArr[i] = new d(i);
            i++;
        }
        super.d0();
        for (int i2 = 0; i2 < y0(); i2++) {
            if (!a0(new a(i2))) {
                throw new IllegalStateException("!Selecting");
            }
        }
    }

    public void e0() throws Exception {
        d[] dVarArr = this.f32m;
        this.f32m = null;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                if (dVar != null) {
                    dVar.o();
                }
            }
        }
        super.e0();
    }

    public void u0(SocketChannel socketChannel, Throwable th, Object obj) {
        vk.c cVar = f27r;
        cVar.g(th + "," + socketChannel + "," + obj, new Object[0]);
        cVar.a(th);
    }

    public int y0() {
        return this.f33n;
    }

    public int z0() {
        return this.q;
    }

    public void z(Appendable appendable, String str) throws IOException {
        uk.b.q0(appendable, this);
        uk.b.p0(appendable, str, new Collection[]{p.a(this.f32m)});
    }
}
