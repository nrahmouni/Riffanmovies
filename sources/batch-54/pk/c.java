package pk;

import gh.k;
import gh.l;
import gh.r;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.servlet.DispatcherType;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletException;
import javax.servlet.ServletRequestEvent;
import nk.i;
import nk.n;
import nk.p;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.util.LazyList;
import tk.o;
import tk.q;

/* JADX INFO: compiled from: ContextHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c extends h implements tk.b, p.a {
    public static final vk.c W = vk.b.a(c.class);
    public static final ThreadLocal<d> X = new ThreadLocal<>();
    public hk.p A;
    public e B;
    public String[] C;
    public Set<String> D;
    public EventListener[] E;
    public vk.c F;
    public boolean G;
    public int H;
    public int I;
    public boolean J;
    public boolean K;
    public Object L;
    public Object M;
    public Object N;
    public Object O;
    public Object P;
    public Map<String, Object> Q;
    public String[] R;
    public final CopyOnWriteArrayList<a> S;
    public boolean T;
    public boolean U;
    public volatile int V;
    public d s;
    public final tk.c t;
    public final tk.c u;
    public final Map<String, String> v;
    public ClassLoader w;
    public String x;
    public String y;
    public wk.e z;

    /* JADX INFO: compiled from: ContextHandler.java */
    public interface a {
    }

    /* JADX INFO: compiled from: ContextHandler.java */
    public static class b implements a {
    }

    /* JADX INFO: renamed from: pk.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContextHandler.java */
    public static class C0017c implements uk.e {
        public final ClassLoader a;

        public void z(Appendable appendable, String str) throws IOException {
            ClassLoader parent;
            appendable.append(String.valueOf(this.a)).append("\n");
            ClassLoader classLoader = this.a;
            if (classLoader == null || (parent = classLoader.getParent()) == null) {
                return;
            }
            boolean z = parent instanceof uk.e;
            Object c0017c = parent;
            if (!z) {
                c0017c = new C0017c(parent);
            }
            ClassLoader classLoader2 = this.a;
            if (classLoader2 instanceof URLClassLoader) {
                uk.b.p0(appendable, str, new Collection[]{tk.p.a(((URLClassLoader) classLoader2).getURLs()), Collections.singleton(c0017c)});
            } else {
                uk.b.p0(appendable, str, new Collection[]{Collections.singleton(c0017c)});
            }
        }

        public C0017c(ClassLoader classLoader) {
            this.a = classLoader;
        }
    }

    /* JADX INFO: compiled from: ContextHandler.java */
    public class d implements k {
        public int a = 3;
        public int b = 0;
        public boolean c = true;

        public synchronized Enumeration a() {
            HashSet hashSet;
            hashSet = new HashSet();
            if (c.this.u != null) {
                Enumeration enumerationC = c.this.u.c();
                while (enumerationC.hasMoreElements()) {
                    hashSet.add(enumerationC.nextElement());
                }
            }
            Enumeration enumerationC2 = c.this.t.c();
            while (enumerationC2.hasMoreElements()) {
                hashSet.add(enumerationC2.nextElement());
            }
            return Collections.enumeration(hashSet);
        }

        public gh.h d(String str) {
            String strSubstring;
            if (str == null || !str.startsWith("/")) {
                return null;
            }
            try {
                int iIndexOf = str.indexOf(63);
                if (iIndexOf > 0) {
                    strSubstring = str.substring(iIndexOf + 1);
                    str = str.substring(0, iIndexOf);
                } else {
                    strSubstring = null;
                }
                String strB = q.b(q.d(str));
                if (strB != null) {
                    return new nk.h(c.this, q.a(g(), str), strB, strSubstring);
                }
            } catch (Exception e) {
                c.W.h(e);
            }
            return null;
        }

        public synchronized Object getAttribute(String str) {
            Object attribute;
            attribute = c.this.getAttribute(str);
            if (attribute == null && c.this.u != null) {
                attribute = c.this.u.getAttribute(str);
            }
            return attribute;
        }

        public d() {
        }

        public c b() {
            return c.this;
        }

        public String c(String str) {
            return c.this.getInitParameter(str);
        }

        public void e(String str) {
            c.this.F.k(str, new Object[0]);
        }

        public Enumeration f() {
            return c.this.Z0();
        }

        public String g() {
            return (c.this.x == null || !c.this.x.equals("/")) ? c.this.x : "";
        }

        /* JADX WARN: Code duplicated, block: B:38:0x009b */
        /* JADX WARN: Code duplicated, block: B:42:0x00af */
        /* JADX WARN: Code duplicated, block: B:90:0x00a1 */
        public k getContext(String str) {
            int i;
            int i2;
            d dVar = this;
            ArrayList arrayList = new ArrayList();
            i[] iVarArrV = c.this.b().V(c.class);
            int length = iVarArrV.length;
            int i3 = 0;
            String str2 = null;
            while (i3 < length) {
                i iVar = iVarArrV[i3];
                if (iVar == null) {
                    i = length;
                } else {
                    c cVar = (c) iVar;
                    String strU0 = cVar.U0();
                    if (!str.equals(strU0) && ((!str.startsWith(strU0) || str.charAt(strU0.length()) != '/') && !"/".equals(strU0))) {
                        i = length;
                    } else if (c.this.d1() == null || c.this.d1().length <= 0) {
                        i = length;
                        if (str2 == null || strU0.length() > str2.length()) {
                            arrayList.clear();
                            str2 = strU0;
                        }
                        if (str2.equals(strU0)) {
                            arrayList.add(cVar);
                        }
                    } else {
                        if (cVar.d1() != null && cVar.d1().length > 0) {
                            for (String str3 : c.this.d1()) {
                                String[] strArrD1 = cVar.d1();
                                int length2 = strArrD1.length;
                                int i4 = 0;
                                while (i4 < length2) {
                                    if (str3.equals(strArrD1[i4])) {
                                        if (str2 != null) {
                                            i2 = length;
                                            if (strU0.length() > str2.length()) {
                                            }
                                            if (str2.equals(strU0)) {
                                                arrayList.add(cVar);
                                            }
                                        } else {
                                            i2 = length;
                                        }
                                        arrayList.clear();
                                        str2 = strU0;
                                        if (str2.equals(strU0)) {
                                            arrayList.add(cVar);
                                        }
                                    } else {
                                        i2 = length;
                                    }
                                    i4++;
                                    length = i2;
                                }
                            }
                        }
                        i = length;
                    }
                }
                i3++;
                dVar = this;
                length = i;
            }
            if (arrayList.size() > 0) {
                return ((c) arrayList.get(0)).s;
            }
            String str4 = null;
            for (i iVar2 : iVarArrV) {
                if (iVar2 != null) {
                    c cVar2 = (c) iVar2;
                    String strU1 = cVar2.U0();
                    if (str.equals(strU1) || ((str.startsWith(strU1) && str.charAt(strU1.length()) == '/') || "/".equals(strU1))) {
                        if (str4 == null || strU1.length() > str4.length()) {
                            arrayList.clear();
                            str4 = strU1;
                        }
                        if (str4.equals(strU1)) {
                            arrayList.add(cVar2);
                        }
                    }
                }
            }
            if (arrayList.size() > 0) {
                return ((c) arrayList.get(0)).s;
            }
            return null;
        }

        public void h(String str, Throwable th) {
            c.this.F.c(str, th);
        }

        public void i(boolean z) {
            this.c = z;
        }

        public String toString() {
            return "ServletContext@" + c.this.toString();
        }
    }

    public c() {
        this.x = "/";
        this.H = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormKeys", -1).intValue();
        this.I = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormContentSize", -1).intValue();
        this.J = false;
        this.K = false;
        this.S = new CopyOnWriteArrayList<>();
        this.T = false;
        this.U = true;
        this.s = new d();
        this.t = new tk.c();
        this.u = new tk.c();
        this.v = new HashMap();
        M0(new b());
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public void d0() throws Exception {
        Throwable th;
        ?? CurrentThread;
        ClassLoader contextClassLoader;
        int i;
        this.V = 0;
        if (this.x == null) {
            throw new IllegalStateException("Null contextPath");
        }
        this.F = vk.b.b(W0() == null ? U0() : W0());
        d dVar = null;
        try {
            CurrentThread = this.w;
            try {
                if (CurrentThread != 0) {
                    CurrentThread = Thread.currentThread();
                    try {
                        contextClassLoader = CurrentThread.getContextClassLoader();
                        CurrentThread.setContextClassLoader(this.w);
                        CurrentThread = CurrentThread;
                    } catch (Throwable th2) {
                        th = th2;
                        contextClassLoader = null;
                        X.set(dVar);
                        if (this.w != null) {
                            CurrentThread.setContextClassLoader(contextClassLoader);
                        }
                        throw th;
                    }
                } else {
                    CurrentThread = 0;
                    contextClassLoader = null;
                }
                if (this.A == null) {
                    this.A = new hk.p();
                }
                ThreadLocal<d> threadLocal = X;
                d dVar2 = threadLocal.get();
                try {
                    threadLocal.set(this.s);
                    l1();
                    synchronized (this) {
                        try {
                            if (this.T) {
                                i = 2;
                            } else {
                                i = this.U ? 1 : 3;
                            }
                            this.V = i;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    threadLocal.set(dVar2);
                    if (this.w != null) {
                        CurrentThread.setContextClassLoader(contextClassLoader);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    dVar = dVar2;
                    X.set(dVar);
                    if (this.w != null) {
                        CurrentThread.setContextClassLoader(contextClassLoader);
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            CurrentThread = 0;
            contextClassLoader = null;
        }
    }

    public boolean e1(String str) {
        boolean z = false;
        if (str != null && this.R != null) {
            while (str.startsWith("//")) {
                str = q.c(str);
            }
            int i = 0;
            while (!z) {
                String[] strArr = this.R;
                if (i >= strArr.length) {
                    break;
                }
                int i2 = i + 1;
                boolean zG = o.g(str, strArr[i]);
                i = i2;
                z = zG;
            }
        }
        return z;
    }

    public void j1(EventListener[] eventListenerArr) {
        this.L = null;
        this.M = null;
        this.N = null;
        this.O = null;
        this.E = eventListenerArr;
        for (int i = 0; eventListenerArr != null && i < eventListenerArr.length; i++) {
            EventListener eventListener = this.E[i];
            if (eventListener instanceof l) {
                this.L = LazyList.add(this.L, eventListener);
            }
            if (eventListener instanceof r) {
                this.N = LazyList.add(this.N, eventListener);
            }
            if (eventListener instanceof gh.q) {
                this.O = LazyList.add(this.O, eventListener);
            }
        }
    }

    public void removeAttribute(String str) {
        Q0(str, null);
        this.t.removeAttribute(str);
    }

    public void t(boolean z) {
        int i;
        synchronized (this) {
            this.T = z;
            if (!isRunning()) {
                i = 0;
            } else if (this.T) {
                i = 2;
            } else {
                i = this.U ? 1 : 3;
            }
            this.V = i;
        }
    }

    public static d V0() {
        return X.get();
    }

    /* JADX WARN: Code duplicated, block: B:101:? */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:47:0x00df */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee */
    /* JADX WARN: Code duplicated, block: B:52:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:56:0x0106 */
    /* JADX WARN: Code duplicated, block: B:59:0x012c */
    /* JADX WARN: Code duplicated, block: B:60:0x0130 */
    /* JADX WARN: Code duplicated, block: B:62:0x0134 */
    /* JADX WARN: Code duplicated, block: B:63:0x0138 */
    /* JADX WARN: Code duplicated, block: B:65:0x013c */
    /* JADX WARN: Code duplicated, block: B:66:0x0140 */
    /* JADX WARN: Code duplicated, block: B:69:0x0147 */
    /* JADX WARN: Code duplicated, block: B:71:0x014b */
    public void D0(String str, n nVar, hh.a aVar, hh.c cVar) throws Throwable {
        String str2;
        String strC;
        ClassLoader classLoader;
        Thread threadCurrentThread;
        Throwable th;
        String str3;
        String strT;
        String str4;
        String strG;
        String strL;
        ThreadLocal<d> threadLocal;
        h hVar;
        h hVar2;
        vk.c cVar2 = W;
        if (cVar2.f()) {
            cVar2.i("scope {}|{}|{} @ {}", new Object[]{nVar.g(), nVar.t(), nVar.l(), this});
        }
        DispatcherType dispatcherTypeF = nVar.F();
        d context = nVar.getContext();
        try {
            try {
                try {
                    try {
                        try {
                            if (context != this.s) {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (DispatcherType.REQUEST.equals(dispatcherTypeF) || DispatcherType.ASYNC.equals(dispatcherTypeF) || (DispatcherType.ERROR.equals(dispatcherTypeF) && nVar.y().r())) {
                                                        strC = this.J ? q.c(str) : str;
                                                        if (!P0(strC, nVar, cVar)) {
                                                            return;
                                                        }
                                                        if (strC.length() > this.x.length()) {
                                                            if (this.x.length() > 1) {
                                                                strC = strC.substring(this.x.length());
                                                            }
                                                            str2 = strC;
                                                        } else if (this.x.length() == 1) {
                                                            str2 = "/";
                                                        } else {
                                                            strC = "/";
                                                            str2 = null;
                                                        }
                                                        if (this.w != null) {
                                                            threadCurrentThread = Thread.currentThread();
                                                            ClassLoader contextClassLoader = threadCurrentThread.getContextClassLoader();
                                                            threadCurrentThread.setContextClassLoader(this.w);
                                                            classLoader = contextClassLoader;
                                                        }
                                                        try {
                                                            strG = nVar.g();
                                                            try {
                                                                strT = nVar.t();
                                                                try {
                                                                    strL = nVar.l();
                                                                    try {
                                                                        nVar.j0(this.s);
                                                                        threadLocal = X;
                                                                        try {
                                                                            threadLocal.set(this.s);
                                                                            if (!DispatcherType.INCLUDE.equals(dispatcherTypeF) && strC.startsWith("/")) {
                                                                                if (this.x.length() == 1) {
                                                                                    nVar.k0("");
                                                                                } else {
                                                                                    nVar.k0(this.x);
                                                                                }
                                                                                nVar.B0(null);
                                                                                nVar.p0(str2);
                                                                            }
                                                                            if (cVar2.f()) {
                                                                                cVar2.i("context={}|{}|{} @ {}", new Object[]{nVar.g(), nVar.t(), nVar.l(), this});
                                                                            }
                                                                            if (E0()) {
                                                                                G0(strC, nVar, aVar, cVar);
                                                                            } else {
                                                                                hVar = ((h) this).q;
                                                                                if (hVar != null) {
                                                                                    hVar.D0(strC, nVar, aVar, cVar);
                                                                                } else {
                                                                                    hVar2 = ((h) this).p;
                                                                                    if (hVar2 != null) {
                                                                                        hVar2.C0(strC, nVar, aVar, cVar);
                                                                                    } else {
                                                                                        C0(strC, nVar, aVar, cVar);
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (context != this.s) {
                                                                                if (this.w != null) {
                                                                                    threadCurrentThread.setContextClassLoader(classLoader);
                                                                                }
                                                                                nVar.j0(context);
                                                                                threadLocal.set(context);
                                                                                nVar.k0(strG);
                                                                                nVar.B0(strT);
                                                                                nVar.p0(strL);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            str3 = strL;
                                                                            str4 = strG;
                                                                            if (context != this.s) {
                                                                                if (this.w != null) {
                                                                                    threadCurrentThread.setContextClassLoader(classLoader);
                                                                                }
                                                                                nVar.j0(context);
                                                                                X.set(context);
                                                                                nVar.k0(str4);
                                                                                nVar.B0(strT);
                                                                                nVar.p0(str3);
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        str3 = strL;
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    str3 = null;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                str3 = null;
                                                                strT = null;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            str3 = null;
                                                            strT = null;
                                                            str4 = null;
                                                        }
                                                    } else {
                                                        str2 = str;
                                                    }
                                                    threadLocal.set(this.s);
                                                    if (!DispatcherType.INCLUDE.equals(dispatcherTypeF)) {
                                                        if (this.x.length() == 1) {
                                                            nVar.k0("");
                                                        } else {
                                                            nVar.k0(this.x);
                                                        }
                                                        nVar.B0(null);
                                                        nVar.p0(str2);
                                                    }
                                                    if (cVar2.f()) {
                                                        cVar2.i("context={}|{}|{} @ {}", new Object[]{nVar.g(), nVar.t(), nVar.l(), this});
                                                    }
                                                    if (E0()) {
                                                        G0(strC, nVar, aVar, cVar);
                                                    } else {
                                                        hVar = ((h) this).q;
                                                        if (hVar != null) {
                                                            hVar.D0(strC, nVar, aVar, cVar);
                                                        } else {
                                                            hVar2 = ((h) this).p;
                                                            if (hVar2 != null) {
                                                                hVar2.C0(strC, nVar, aVar, cVar);
                                                            } else {
                                                                C0(strC, nVar, aVar, cVar);
                                                            }
                                                        }
                                                    }
                                                    if (context != this.s) {
                                                        if (this.w != null) {
                                                            threadCurrentThread.setContextClassLoader(classLoader);
                                                        }
                                                        nVar.j0(context);
                                                        threadLocal.set(context);
                                                        nVar.k0(strG);
                                                        nVar.B0(strT);
                                                        nVar.p0(strL);
                                                        return;
                                                    }
                                                    return;
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    str3 = strL;
                                                    str4 = strG;
                                                    if (context != this.s) {
                                                        if (this.w != null) {
                                                            threadCurrentThread.setContextClassLoader(classLoader);
                                                        }
                                                        nVar.j0(context);
                                                        X.set(context);
                                                        nVar.k0(str4);
                                                        nVar.B0(strT);
                                                        nVar.p0(str3);
                                                    }
                                                    throw th;
                                                }
                                                nVar.j0(this.s);
                                                threadLocal = X;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                str3 = strL;
                                            }
                                            strL = nVar.l();
                                        } catch (Throwable th9) {
                                            th = th9;
                                            str3 = null;
                                        }
                                        strT = nVar.t();
                                    } catch (Throwable th10) {
                                        th = th10;
                                        str3 = null;
                                        strT = null;
                                    }
                                    strG = nVar.g();
                                } catch (Throwable th11) {
                                    th = th11;
                                    str3 = null;
                                    strT = null;
                                    str4 = null;
                                }
                                strC = str2;
                                if (this.w != null) {
                                    threadCurrentThread = Thread.currentThread();
                                    ClassLoader contextClassLoader2 = threadCurrentThread.getContextClassLoader();
                                    threadCurrentThread.setContextClassLoader(this.w);
                                    classLoader = contextClassLoader2;
                                }
                            } else {
                                str2 = str;
                                strC = str2;
                            }
                            threadLocal.set(this.s);
                            if (!DispatcherType.INCLUDE.equals(dispatcherTypeF)) {
                                if (this.x.length() == 1) {
                                    nVar.k0("");
                                } else {
                                    nVar.k0(this.x);
                                }
                                nVar.B0(null);
                                nVar.p0(str2);
                            }
                            if (cVar2.f()) {
                                cVar2.i("context={}|{}|{} @ {}", new Object[]{nVar.g(), nVar.t(), nVar.l(), this});
                            }
                            if (E0()) {
                                G0(strC, nVar, aVar, cVar);
                            } else {
                                hVar = ((h) this).q;
                                if (hVar != null) {
                                    hVar.D0(strC, nVar, aVar, cVar);
                                } else {
                                    hVar2 = ((h) this).p;
                                    if (hVar2 != null) {
                                        hVar2.C0(strC, nVar, aVar, cVar);
                                    } else {
                                        C0(strC, nVar, aVar, cVar);
                                    }
                                }
                            }
                            if (context != this.s) {
                                if (this.w != null) {
                                    threadCurrentThread.setContextClassLoader(classLoader);
                                }
                                nVar.j0(context);
                                threadLocal.set(context);
                                nVar.k0(strG);
                                nVar.B0(strT);
                                nVar.p0(strL);
                                return;
                            }
                            return;
                        } catch (Throwable th12) {
                            th = th12;
                            str3 = strL;
                            str4 = strG;
                            if (context != this.s) {
                                if (this.w != null) {
                                    threadCurrentThread.setContextClassLoader(classLoader);
                                }
                                nVar.j0(context);
                                X.set(context);
                                nVar.k0(str4);
                                nVar.B0(strT);
                                nVar.p0(str3);
                            }
                            throw th;
                        }
                        nVar.j0(this.s);
                        threadLocal = X;
                    } catch (Throwable th13) {
                        th = th13;
                        str3 = strL;
                    }
                    strL = nVar.l();
                } catch (Throwable th14) {
                    th = th14;
                    str3 = null;
                }
                strT = nVar.t();
            } catch (Throwable th15) {
                th = th15;
                str3 = null;
                strT = null;
            }
            strG = nVar.g();
        } catch (Throwable th16) {
            th = th16;
            str3 = null;
            strT = null;
            str4 = null;
        }
        classLoader = null;
        threadCurrentThread = null;
    }

    public void M0(a aVar) {
        this.S.add(aVar);
    }

    public void Q0(String str, Object obj) {
        Map<String, Object> map = this.Q;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        k1(str, obj);
    }

    public wk.e R0() {
        wk.e eVar = this.z;
        if (eVar == null) {
            return null;
        }
        return eVar;
    }

    public ClassLoader S0() {
        return this.w;
    }

    public String T0() {
        ClassLoader classLoader = this.w;
        if (classLoader == null || !(classLoader instanceof URLClassLoader)) {
            return null;
        }
        URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
        StringBuilder sb = new StringBuilder();
        for (URL url : uRLs) {
            try {
                File fileB = f1(url).b();
                if (fileB != null && fileB.exists()) {
                    if (sb.length() > 0) {
                        sb.append(File.pathSeparatorChar);
                    }
                    sb.append(fileB.getAbsolutePath());
                }
            } catch (IOException e) {
                W.a(e);
            }
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    public String U0() {
        return this.x;
    }

    public String W0() {
        return this.y;
    }

    public e X0() {
        return this.B;
    }

    public EventListener[] Y0() {
        return this.E;
    }

    public Enumeration Z0() {
        return Collections.enumeration(this.v.keySet());
    }

    public int a1() {
        return this.I;
    }

    public int b1() {
        return this.H;
    }

    public d c1() {
        return this.s;
    }

    public void d(p pVar) {
        if (this.B == null) {
            super.d(pVar);
            return;
        }
        p pVarB = b();
        if (pVarB != null && pVarB != pVar) {
            pVarB.E0().update(this, this.B, null, "error", true);
        }
        super.d(pVar);
        if (pVar != null && pVar != pVarB) {
            pVar.E0().update(this, null, this.B, "error", true);
        }
        this.B.d(pVar);
    }

    public String[] d1() {
        return this.C;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public void e0() throws Exception {
        ClassLoader contextClassLoader;
        Throwable th;
        ?? CurrentThread;
        this.V = 0;
        ThreadLocal<d> threadLocal = X;
        d dVar = threadLocal.get();
        threadLocal.set(this.s);
        try {
            CurrentThread = this.w;
            try {
                if (CurrentThread != 0) {
                    CurrentThread = Thread.currentThread();
                    try {
                        contextClassLoader = CurrentThread.getContextClassLoader();
                        CurrentThread.setContextClassLoader(this.w);
                        CurrentThread = CurrentThread;
                    } catch (Throwable th2) {
                        contextClassLoader = null;
                        th = th2;
                        W.k("stopped {}", new Object[]{this});
                        X.set(dVar);
                        if (this.w != null) {
                            CurrentThread.setContextClassLoader(contextClassLoader);
                        }
                        throw th;
                    }
                } else {
                    CurrentThread = 0;
                    contextClassLoader = null;
                }
                super.e0();
                if (this.L != null) {
                    ServletContextEvent servletContextEvent = new ServletContextEvent(this.s);
                    int size = LazyList.size(this.L);
                    while (true) {
                        int i = size - 1;
                        if (size <= 0) {
                            break;
                        }
                        ((l) LazyList.get(this.L, i)).i(servletContextEvent);
                        size = i;
                    }
                }
                j1((EventListener[]) LazyList.toArray(this.P, EventListener.class));
                this.P = null;
                e eVar = this.B;
                if (eVar != null) {
                    eVar.stop();
                }
                Enumeration enumerationA = this.s.a();
                while (enumerationA.hasMoreElements()) {
                    Q0((String) enumerationA.nextElement(), null);
                }
                W.k("stopped {}", new Object[]{this});
                X.set(dVar);
                if (this.w != null) {
                    CurrentThread.setContextClassLoader(contextClassLoader);
                }
                this.u.x();
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            contextClassLoader = null;
            th = th4;
            CurrentThread = 0;
        }
    }

    public final String g1(String str) {
        if (str == null) {
            return null;
        }
        return str.endsWith(".") ? str.substring(0, str.length() - 1) : str;
    }

    public Object getAttribute(String str) {
        return this.t.getAttribute(str);
    }

    public String getInitParameter(String str) {
        return this.v.get(str);
    }

    public void h1(String str) {
        if (str != null && str.length() > 1 && str.endsWith("/")) {
            throw new IllegalArgumentException("ends with /");
        }
        this.x = str;
        if (b() != null) {
            if (b().G() || b().isStarted()) {
                i[] iVarArrV = b().V(pk.d.class);
                for (int i = 0; iVarArrV != null && i < iVarArrV.length; i++) {
                    ((pk.d) iVarArrV[i]).D0();
                }
            }
        }
    }

    public void i1(e eVar) {
        if (eVar != null) {
            eVar.d(b());
        }
        if (b() != null) {
            b().E0().update(this, this.B, eVar, "errorHandler", true);
        }
        this.B = eVar;
    }

    public void k1(String str, Object obj) {
        b().E0().update(this, this.Q.put(str, obj), obj, str, true);
    }

    public void l1() throws Exception {
        String str = this.v.get("org.eclipse.jetty.server.context.ManagedAttributes");
        if (str != null) {
            this.Q = new HashMap();
            for (String str2 : str.split(",")) {
                this.Q.put(str2, null);
            }
            Enumeration enumerationA = this.s.a();
            while (enumerationA.hasMoreElements()) {
                String str3 = (String) enumerationA.nextElement();
                Q0(str3, this.s.getAttribute(str3));
            }
        }
        super.d0();
        e eVar = this.B;
        if (eVar != null) {
            eVar.start();
        }
        if (this.L != null) {
            ServletContextEvent servletContextEvent = new ServletContextEvent(this.s);
            for (int i = 0; i < LazyList.size(this.L); i++) {
                O0((l) LazyList.get(this.L, i), servletContextEvent);
            }
        }
    }

    public void x() {
        Enumeration enumerationC = this.t.c();
        while (enumerationC.hasMoreElements()) {
            Q0((String) enumerationC.nextElement(), null);
        }
        this.t.x();
    }

    public void C0(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        DispatcherType dispatcherTypeF = nVar.F();
        boolean zH0 = nVar.H0();
        try {
            try {
                if (zH0) {
                    Object obj = this.O;
                    if (obj != null) {
                        int size = LazyList.size(obj);
                        for (int i = 0; i < size; i++) {
                            nVar.w((EventListener) LazyList.get(this.O, i));
                        }
                    }
                    Object obj2 = this.N;
                    if (obj2 != null) {
                        int size2 = LazyList.size(obj2);
                        ServletRequestEvent servletRequestEvent = new ServletRequestEvent(this.s, aVar);
                        for (int i2 = 0; i2 < size2; i2++) {
                            ((r) LazyList.get(this.N, i2)).l(servletRequestEvent);
                        }
                    }
                }
                if (DispatcherType.REQUEST.equals(dispatcherTypeF) && e1(str)) {
                    throw new HttpException(404);
                }
                if (E0()) {
                    F0(str, nVar, aVar, cVar);
                } else {
                    h hVar = ((h) this).q;
                    if (hVar != null && hVar == ((g) this).o) {
                        hVar.C0(str, nVar, aVar, cVar);
                    } else {
                        i iVar = ((g) this).o;
                        if (iVar != null) {
                            iVar.L(str, nVar, aVar, cVar);
                        }
                    }
                }
                if (zH0) {
                    if (this.N != null) {
                        ServletRequestEvent servletRequestEvent2 = new ServletRequestEvent(this.s, aVar);
                        int size3 = LazyList.size(this.N);
                        while (true) {
                            int i3 = size3 - 1;
                            if (size3 <= 0) {
                                break;
                            }
                            ((r) LazyList.get(this.N, i3)).v(servletRequestEvent2);
                            size3 = i3;
                        }
                    }
                    Object obj3 = this.O;
                    if (obj3 != null) {
                        int size4 = LazyList.size(obj3);
                        while (true) {
                            int i4 = size4 - 1;
                            if (size4 > 0) {
                                nVar.d0((EventListener) LazyList.get(this.O, i4));
                                size4 = i4;
                            } else {
                                return;
                            }
                        }
                    }
                }
            } catch (HttpException e) {
                W.a(e);
                nVar.m0(true);
                cVar.m(e.getStatus(), e.getReason());
                if (zH0) {
                    if (this.N != null) {
                        ServletRequestEvent servletRequestEvent3 = new ServletRequestEvent(this.s, aVar);
                        int size5 = LazyList.size(this.N);
                        while (true) {
                            int i5 = size5 - 1;
                            if (size5 <= 0) {
                                break;
                            }
                            ((r) LazyList.get(this.N, i5)).v(servletRequestEvent3);
                            size5 = i5;
                        }
                    }
                    Object obj4 = this.O;
                    if (obj4 != null) {
                        int size6 = LazyList.size(obj4);
                        while (true) {
                            int i6 = size6 - 1;
                            if (size6 > 0) {
                                nVar.d0((EventListener) LazyList.get(this.O, i6));
                                size6 = i6;
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            if (zH0) {
                if (this.N != null) {
                    ServletRequestEvent servletRequestEvent4 = new ServletRequestEvent(this.s, aVar);
                    int size7 = LazyList.size(this.N);
                    while (true) {
                        int i7 = size7 - 1;
                        if (size7 <= 0) {
                            break;
                        }
                        ((r) LazyList.get(this.N, i7)).v(servletRequestEvent4);
                        size7 = i7;
                    }
                }
                Object obj5 = this.O;
                if (obj5 != null) {
                    int size8 = LazyList.size(obj5);
                    while (true) {
                        int i8 = size8 - 1;
                        if (size8 <= 0) {
                            break;
                        }
                        nVar.d0((EventListener) LazyList.get(this.O, i8));
                        size8 = i8;
                    }
                }
            }
            throw th;
        }
    }

    public void N0(EventListener eventListener) {
        if (!isStarted() && !G()) {
            this.P = LazyList.add(this.P, eventListener);
        }
        j1((EventListener[]) LazyList.addToArray(Y0(), eventListener, EventListener.class));
    }

    public void O0(l lVar, ServletContextEvent servletContextEvent) {
        lVar.o(servletContextEvent);
    }

    public boolean P0(String str, n nVar, hh.c cVar) throws ServletException, IOException {
        String name;
        DispatcherType dispatcherTypeF = nVar.F();
        int i = this.V;
        if (i != 0 && i != 2) {
            if (i != 3) {
                if (DispatcherType.REQUEST.equals(dispatcherTypeF) && nVar.X()) {
                    return false;
                }
                String[] strArr = this.C;
                if (strArr != null && strArr.length > 0) {
                    String strG1 = g1(nVar.s());
                    boolean zEqualsIgnoreCase = false;
                    int i2 = 0;
                    while (!zEqualsIgnoreCase) {
                        String[] strArr2 = this.C;
                        if (i2 >= strArr2.length) {
                            break;
                        }
                        String str2 = strArr2[i2];
                        if (str2 != null) {
                            if (str2.startsWith("*.")) {
                                zEqualsIgnoreCase = str2.regionMatches(true, 2, strG1, strG1.indexOf(".") + 1, str2.length() - 2);
                            } else {
                                zEqualsIgnoreCase = str2.equalsIgnoreCase(strG1);
                            }
                        }
                        i2++;
                    }
                    if (!zEqualsIgnoreCase) {
                        return false;
                    }
                }
                Set<String> set = this.D;
                if (set != null && set.size() > 0 && ((name = nk.b.o().n().getName()) == null || !this.D.contains(name))) {
                    return false;
                }
                if (this.x.length() > 1) {
                    if (!str.startsWith(this.x)) {
                        return false;
                    }
                    if (str.length() > this.x.length() && str.charAt(this.x.length()) != '/') {
                        return false;
                    }
                    if (!this.G && this.x.length() == str.length()) {
                        nVar.m0(true);
                        if (nVar.e() != null) {
                            cVar.g(q.a(nVar.v(), "/") + "?" + nVar.e());
                        } else {
                            cVar.g(q.a(nVar.v(), "/"));
                        }
                        return false;
                    }
                }
                return true;
            }
            nVar.m0(true);
            cVar.o(503);
        }
        return false;
    }

    public void a(String str, Object obj) {
        Q0(str, obj);
        this.t.a(str, obj);
    }

    public wk.e f1(URL url) throws IOException {
        return wk.e.g(url);
    }

    public String toString() {
        String name;
        String[] strArrD1 = d1();
        StringBuilder sb = new StringBuilder();
        Package r2 = getClass().getPackage();
        if (r2 != null && (name = r2.getName()) != null && name.length() > 0) {
            for (String str : name.split("\\.")) {
                sb.append(str.charAt(0));
                sb.append('.');
            }
        }
        sb.append(getClass().getSimpleName());
        sb.append('{');
        sb.append(U0());
        sb.append(',');
        sb.append(R0());
        if (strArrD1 != null && strArrD1.length > 0) {
            sb.append(',');
            sb.append(strArrD1[0]);
        }
        sb.append('}');
        return sb.toString();
    }

    public void z(Appendable appendable, String str) throws IOException {
        s0(appendable);
        uk.b.p0(appendable, str, new Collection[]{Collections.singletonList(new C0017c(S0())), tk.p.a(P()), u0(), this.v.entrySet(), this.t.b(), this.u.b()});
    }

    public c(d dVar) {
        this.x = "/";
        this.H = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormKeys", -1).intValue();
        this.I = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormContentSize", -1).intValue();
        this.J = false;
        this.K = false;
        this.S = new CopyOnWriteArrayList<>();
        this.T = false;
        this.U = true;
        this.s = dVar;
        this.t = new tk.c();
        this.u = new tk.c();
        this.v = new HashMap();
        M0(new b());
    }
}
