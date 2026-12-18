package org.eclipse.jetty.servlet;

import gh.d;
import gh.e;
import gh.i;
import gh.p;
import gh.t;
import io.bidmachine.protobuf.ActionType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import lk.f;
import lk.k;
import nk.n;
import nk.r;
import nk.v;
import org.eclipse.jetty.continuation.ContinuationThrowable;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.io.EofException;
import org.eclipse.jetty.io.RuntimeIOException;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.MultiMap;
import pk.h;
import tk.q;

/* JADX INFO: compiled from: ServletHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c extends h {
    public static final vk.c L;
    public static final vk.c M;
    public f B;
    public sk.b[] D;
    public List<sk.a> F;
    public MultiMap<String> G;
    public PathMap I;
    public org.eclipse.jetty.servlet.b s;
    public pk.c.d t;
    public sk.a[] v;
    public org.eclipse.jetty.servlet.a[] u = new org.eclipse.jetty.servlet.a[0];
    public int w = -1;
    public int x = -1;
    public boolean y = true;
    public int z = 512;
    public boolean A = false;
    public ServletHolder[] C = new ServletHolder[0];
    public final Map<String, org.eclipse.jetty.servlet.a> E = new HashMap();
    public final Map<String, ServletHolder> H = new HashMap();
    public final ConcurrentMap<String, e>[] J = new ConcurrentMap[31];
    public final Queue<String>[] K = new Queue[31];

    /* JADX INFO: compiled from: ServletHandler.java */
    public class a implements e {
        public org.eclipse.jetty.servlet.a a;
        public a b;
        public ServletHolder c;

        public a(Object obj, ServletHolder servletHolder) {
            if (LazyList.size(obj) <= 0) {
                this.c = servletHolder;
            } else {
                this.a = (org.eclipse.jetty.servlet.a) LazyList.get(obj, 0);
                this.b = c.this.V0(LazyList.remove(obj, 0), servletHolder);
            }
        }

        public void a(p pVar, t tVar) throws ServletException, IOException {
            n nVarW = pVar instanceof n ? (n) pVar : nk.b.o().w();
            if (this.a == null) {
                hh.a aVar = (hh.a) pVar;
                if (this.c == null) {
                    if (c.this.A0() == null) {
                        c.this.W0(aVar, (hh.c) tVar);
                        return;
                    } else {
                        c.this.F0(q.a(aVar.t(), aVar.l()), nVarW, aVar, (hh.c) tVar);
                        return;
                    }
                }
                if (c.L.f()) {
                    c.L.i("call servlet " + this.c, new Object[0]);
                }
                this.c.E0(nVarW, pVar, tVar);
                return;
            }
            if (c.L.f()) {
                c.L.i("call filter " + this.a, new Object[0]);
            }
            d dVarY0 = this.a.y0();
            if (this.a.r0()) {
                dVarY0.b(pVar, tVar, this.b);
                return;
            }
            if (!nVarW.W()) {
                dVarY0.b(pVar, tVar, this.b);
                return;
            }
            try {
                nVarW.e0(false);
                dVarY0.b(pVar, tVar, this.b);
            } finally {
                nVarW.e0(true);
            }
        }

        public String toString() {
            if (this.a == null) {
                ServletHolder servletHolder = this.c;
                return servletHolder != null ? servletHolder.toString() : "null";
            }
            return this.a + "->" + this.b.toString();
        }
    }

    /* JADX INFO: compiled from: ServletHandler.java */
    public class b implements e {
        public final n a;
        public final Object b;
        public final ServletHolder c;
        public int d = 0;

        public b(n nVar, Object obj, ServletHolder servletHolder) {
            this.a = nVar;
            this.b = obj;
            this.c = servletHolder;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            for (int i = 0; i < LazyList.size(this.b); i++) {
                sb2.append(LazyList.get(this.b, i).toString());
                sb2.append("->");
            }
            sb2.append(this.c);
            return sb2.toString();
        }

        public void a(p pVar, t tVar) throws ServletException, IOException {
            n nVarW;
            if (c.L.f()) {
                c.L.i("doFilter " + this.d, new Object[0]);
            }
            if (this.d < LazyList.size(this.b)) {
                Object obj = this.b;
                int i = this.d;
                this.d = i + 1;
                org.eclipse.jetty.servlet.a aVar = (org.eclipse.jetty.servlet.a) LazyList.get(obj, i);
                if (c.L.f()) {
                    c.L.i("call filter " + aVar, new Object[0]);
                }
                d dVarY0 = aVar.y0();
                if (!aVar.r0() && this.a.W()) {
                    try {
                        this.a.e0(false);
                        dVarY0.b(pVar, tVar, this);
                        return;
                    } finally {
                        this.a.e0(true);
                    }
                }
                dVarY0.b(pVar, tVar, this);
                return;
            }
            hh.a aVar2 = (hh.a) pVar;
            if (this.c != null) {
                if (c.L.f()) {
                    c.L.i("call servlet " + this.c, new Object[0]);
                }
                this.c.E0(this.a, pVar, tVar);
                return;
            }
            if (c.this.A0() == null) {
                c.this.W0(aVar2, (hh.c) tVar);
                return;
            }
            if (pVar instanceof n) {
                nVarW = (n) pVar;
            } else {
                nVarW = nk.b.o().w();
            }
            c.this.F0(q.a(aVar2.t(), aVar2.l()), nVarW, aVar2, (hh.c) tVar);
        }
    }

    public synchronized void Y0(ServletHolder[] servletHolderArr) {
        if (b() != null) {
            b().E0().update(this, this.C, servletHolderArr, "servlet", true);
        }
        this.C = servletHolderArr;
        a1();
        T0();
    }

    public synchronized void Z0() {
        if (this.v != null) {
            this.F = new ArrayList();
            this.G = new MultiMap<>();
            int i = 0;
            while (true) {
                sk.a[] aVarArr = this.v;
                if (i >= aVarArr.length) {
                    break;
                }
                org.eclipse.jetty.servlet.a aVar = this.E.get(aVarArr[i].e());
                if (aVar == null) {
                    throw new IllegalStateException("No filter named " + this.v[i].e());
                }
                this.v[i].h(aVar);
                if (this.v[i].f() != null) {
                    this.F.add(this.v[i]);
                }
                if (this.v[i].g() != null) {
                    for (String str : this.v[i].g()) {
                        if (str != null) {
                            this.G.add(str, this.v[i]);
                        }
                    }
                }
                i++;
            }
        } else {
            this.F = null;
            this.G = null;
        }
        if (this.D == null || this.H == null) {
            this.I = null;
        } else {
            PathMap pathMap = new PathMap();
            int i2 = 0;
            while (true) {
                sk.b[] bVarArr = this.D;
                if (i2 >= bVarArr.length) {
                    this.I = pathMap;
                    break;
                }
                ServletHolder servletHolder = this.H.get(bVarArr[i2].b());
                if (servletHolder == null) {
                    throw new IllegalStateException("No such servlet: " + this.D[i2].b());
                }
                if (servletHolder.I0() && this.D[i2].a() != null) {
                    for (String str2 : this.D[i2].a()) {
                        if (str2 != null) {
                            pathMap.put(str2, servletHolder);
                        }
                    }
                }
                i2++;
            }
        }
        ConcurrentMap<String, e>[] concurrentMapArr = this.J;
        if (concurrentMapArr != null) {
            int length = concurrentMapArr.length;
            while (true) {
                int i3 = length - 1;
                if (length <= 0) {
                    break;
                }
                ConcurrentMap<String, e> concurrentMap = this.J[i3];
                if (concurrentMap != null) {
                    concurrentMap.clear();
                }
                length = i3;
            }
        }
        vk.c cVar = L;
        if (cVar.f()) {
            cVar.i("filterNameMap=" + this.E, new Object[0]);
            cVar.i("pathFilters=" + this.F, new Object[0]);
            cVar.i("servletFilterMap=" + this.G, new Object[0]);
            cVar.i("servletPathMap=" + this.I, new Object[0]);
            cVar.i("servletNameMap=" + this.H, new Object[0]);
        }
        try {
            org.eclipse.jetty.servlet.b bVar = this.s;
            if ((bVar != null && bVar.isStarted()) || (this.s == null && isStarted())) {
                S0();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void a1() {
        this.E.clear();
        int i = 0;
        if (this.u != null) {
            int i2 = 0;
            while (true) {
                org.eclipse.jetty.servlet.a[] aVarArr = this.u;
                if (i2 >= aVarArr.length) {
                    break;
                }
                this.E.put(aVarArr[i2].getName(), this.u[i2]);
                this.u[i2].w0(this);
                i2++;
            }
        }
        this.H.clear();
        if (this.C != null) {
            while (true) {
                ServletHolder[] servletHolderArr = this.C;
                if (i >= servletHolderArr.length) {
                    break;
                }
                this.H.put(servletHolderArr[i].getName(), this.C[i]);
                this.C[i].w0(this);
                i++;
            }
        }
    }

    @Override // uk.a
    public synchronized void d0() throws Exception {
        k kVar;
        pk.c.d dVarV0 = pk.c.V0();
        this.t = dVarV0;
        org.eclipse.jetty.servlet.b bVar = (org.eclipse.jetty.servlet.b) (dVarV0 == null ? null : dVarV0.b());
        this.s = bVar;
        if (bVar != null && (kVar = (k) bVar.z0(k.class)) != null) {
            this.B = kVar.f();
        }
        a1();
        Z0();
        if (this.y) {
            this.J[1] = new ConcurrentHashMap();
            this.J[2] = new ConcurrentHashMap();
            this.J[4] = new ConcurrentHashMap();
            this.J[8] = new ConcurrentHashMap();
            this.J[16] = new ConcurrentHashMap();
            this.K[1] = new ConcurrentLinkedQueue();
            this.K[2] = new ConcurrentLinkedQueue();
            this.K[4] = new ConcurrentLinkedQueue();
            this.K[8] = new ConcurrentLinkedQueue();
            this.K[16] = new ConcurrentLinkedQueue();
        }
        super.d0();
        org.eclipse.jetty.servlet.b bVar2 = this.s;
        if (bVar2 == null || !(bVar2 instanceof org.eclipse.jetty.servlet.b)) {
            S0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:43:0x00db */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:67:0x0100 */
    /* JADX WARN: Code duplicated, block: B:70:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5 */
    @Override // uk.a
    public synchronized void e0() throws Exception {
        sk.a[] aVarArr;
        int length;
        ArrayList arrayList;
        List listArray2List;
        ServletHolder[] servletHolderArr;
        int length2;
        int i;
        ListIterator listIterator;
        super.e0();
        ArrayList arrayList2 = new ArrayList();
        List listArray2List2 = LazyList.array2List(this.v);
        org.eclipse.jetty.servlet.a[] aVarArr2 = this.u;
        if (aVarArr2 != null) {
            int length3 = aVarArr2.length;
            while (true) {
                int i2 = length3 - 1;
                if (length3 <= 0) {
                    break;
                }
                try {
                    this.u[i2].stop();
                } catch (Exception e) {
                    L.c("EXCEPTION ", e);
                }
                if (this.u[i2].q0() != Holder.Source.EMBEDDED) {
                    this.E.remove(this.u[i2].getName());
                    ListIterator listIterator2 = listArray2List2.listIterator();
                    while (listIterator2.hasNext()) {
                        if (((sk.a) listIterator2.next()).e().equals(this.u[i2].getName())) {
                            listIterator2.remove();
                        }
                    }
                } else {
                    arrayList2.add(this.u[i2]);
                }
                length3 = i2;
            }
            this.u = (org.eclipse.jetty.servlet.a[]) LazyList.toArray(arrayList2, org.eclipse.jetty.servlet.a.class);
            aVarArr = (sk.a[]) LazyList.toArray(listArray2List2, sk.a.class);
            this.v = aVarArr;
            if (aVarArr != null || aVarArr.length == 0) {
                length = -1;
            } else {
                length = aVarArr.length - 1;
            }
            this.x = length;
            this.w = -1;
            arrayList = new ArrayList();
            listArray2List = LazyList.array2List(this.D);
            servletHolderArr = this.C;
            if (servletHolderArr != null) {
                length2 = servletHolderArr.length;
                while (true) {
                    i = length2 - 1;
                    if (length2 > 0) {
                        break;
                    }
                    try {
                        this.C[i].stop();
                    } catch (Exception e2) {
                        L.c("EXCEPTION ", e2);
                    }
                    if (this.C[i].q0() != Holder.Source.EMBEDDED) {
                        this.H.remove(this.C[i].getName());
                        listIterator = listArray2List.listIterator();
                        while (listIterator.hasNext()) {
                            if (((sk.b) listIterator.next()).b().equals(this.C[i].getName())) {
                                listIterator.remove();
                            }
                        }
                    } else {
                        arrayList.add(this.C[i]);
                    }
                    length2 = i;
                }
            }
            this.C = (ServletHolder[]) LazyList.toArray(arrayList, ServletHolder.class);
            this.D = (sk.b[]) LazyList.toArray(listArray2List, sk.b.class);
            this.F = null;
            this.G = null;
            this.I = null;
        } else {
            this.u = (org.eclipse.jetty.servlet.a[]) LazyList.toArray(arrayList2, org.eclipse.jetty.servlet.a.class);
            aVarArr = (sk.a[]) LazyList.toArray(listArray2List2, sk.a.class);
            this.v = aVarArr;
            if (aVarArr != null) {
                length = -1;
            } else {
                length = -1;
            }
            this.x = length;
            this.w = -1;
            arrayList = new ArrayList();
            listArray2List = LazyList.array2List(this.D);
            servletHolderArr = this.C;
            if (servletHolderArr != null) {
                length2 = servletHolderArr.length;
                while (true) {
                    i = length2 - 1;
                    if (length2 > 0) {
                        break;
                        break;
                    }
                    try {
                        this.C[i].stop();
                    } catch (Exception e3) {
                        L.c("EXCEPTION ", e3);
                    }
                    if (this.C[i].q0() != Holder.Source.EMBEDDED) {
                        this.H.remove(this.C[i].getName());
                        listIterator = listArray2List.listIterator();
                        while (listIterator.hasNext()) {
                            if (((sk.b) listIterator.next()).b().equals(this.C[i].getName())) {
                                listIterator.remove();
                            }
                        }
                    } else {
                        arrayList.add(this.C[i]);
                    }
                    length2 = i;
                }
            }
            this.C = (ServletHolder[]) LazyList.toArray(arrayList, ServletHolder.class);
            this.D = (sk.b[]) LazyList.toArray(listArray2List, sk.b.class);
            this.F = null;
            this.G = null;
            this.I = null;
        }
        throw th;
    }

    static {
        vk.c cVarA = vk.b.a(c.class);
        L = cVarA;
        M = cVarA.j("unhandled");
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0207 */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 */
    /* JADX WARN: Code duplicated, block: B:85:0x013c */
    public void C0(String str, n nVar, hh.a aVar, hh.c cVar) throws Throwable {
        sk.a[] aVarArr;
        e eVarL0;
        Throwable th;
        Throwable th2;
        sk.a[] aVarArr2;
        DispatcherType dispatcherTypeF = nVar.F();
        ServletHolder servletHolder = (ServletHolder) nVar.V();
        e eVar = null;
        if (str.startsWith("/")) {
            if (servletHolder == null || (aVarArr2 = this.v) == null || aVarArr2.length <= 0) {
                eVarL0 = null;
            } else {
                eVarL0 = L0(nVar, str, servletHolder);
            }
        } else if (servletHolder == null || (aVarArr = this.v) == null || aVarArr.length <= 0) {
            eVarL0 = null;
        } else {
            eVarL0 = L0(nVar, null, servletHolder);
        }
        L.i("chain={}", new Object[]{eVarL0});
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                if (servletHolder != null) {
                                    p pVarW = aVar instanceof nk.q ? ((nk.q) aVar).w() : aVar;
                                    t tVarQ = cVar instanceof r ? ((r) cVar).q() : cVar;
                                    if (eVarL0 != null) {
                                        eVarL0.a(pVarW, tVarQ);
                                    } else {
                                        servletHolder.E0(nVar, pVarW, tVarQ);
                                    }
                                } else if (A0() == null) {
                                    W0(aVar, cVar);
                                } else {
                                    F0(str, nVar, aVar, cVar);
                                }
                                if (servletHolder != null) {
                                    nVar.m0(true);
                                }
                            } catch (Exception e) {
                                if (!DispatcherType.REQUEST.equals(dispatcherTypeF) && !DispatcherType.ASYNC.equals(dispatcherTypeF)) {
                                    if (e instanceof IOException) {
                                        throw ((IOException) e);
                                    }
                                    if (e instanceof RuntimeException) {
                                        throw ((RuntimeException) e);
                                    }
                                    if (e instanceof ServletException) {
                                        throw ((ServletException) e);
                                    }
                                }
                                if (e instanceof UnavailableException) {
                                    L.a(e);
                                    th2 = e;
                                } else if (e instanceof ServletException) {
                                    L.e(e);
                                    Throwable rootCause = ((ServletException) e).getRootCause();
                                    if (rootCause != null) {
                                        th2 = rootCause;
                                    } else {
                                        th2 = e;
                                    }
                                } else {
                                    th2 = e;
                                }
                                if (th2 instanceof HttpException) {
                                    throw ((HttpException) th2);
                                }
                                if (th2 instanceof RuntimeIOException) {
                                    throw ((RuntimeIOException) th2);
                                }
                                if (th2 instanceof EofException) {
                                    throw ((EofException) th2);
                                }
                                vk.c cVar2 = L;
                                if (cVar2.f()) {
                                    cVar2.c(aVar.v(), th2);
                                    cVar2.i(aVar.toString(), new Object[0]);
                                } else if ((th2 instanceof IOException) || (th2 instanceof UnavailableException)) {
                                    cVar2.d(aVar.v(), th2);
                                } else {
                                    cVar2.g("Error Processing URI: {} - ({}) {}", new Object[]{aVar.v(), th2.getClass().getName(), th2.getMessage()});
                                    vk.c cVar3 = M;
                                    if (cVar3.f()) {
                                        cVar3.d(aVar.v(), th2);
                                    }
                                }
                                aVar.a("javax.servlet.error.exception_type", th2.getClass());
                                aVar.a("javax.servlet.error.exception", th2);
                                if (cVar.a()) {
                                    cVar2.i("Response already committed for handling " + th2, new Object[0]);
                                } else if (!(th2 instanceof UnavailableException)) {
                                    cVar.o(ActionType.ACTION_TYPE_AD_LOADING_VALUE);
                                } else if (((UnavailableException) th2).isPermanent()) {
                                    cVar.o(404);
                                } else {
                                    cVar.o(ActionType.ACTION_TYPE_CLICKING_VALUE);
                                }
                                if (servletHolder != null) {
                                    nVar.m0(true);
                                }
                                if (!aVar.h()) {
                                    return;
                                }
                                ((nk.c) aVar.i()).h();
                            }
                        } catch (EofException e2) {
                            throw e2;
                        }
                    } catch (RuntimeIOException e3) {
                        throw e3;
                    }
                } catch (ContinuationThrowable e4) {
                    throw e4;
                } catch (Error e5) {
                    if (!DispatcherType.REQUEST.equals(dispatcherTypeF) && !DispatcherType.ASYNC.equals(dispatcherTypeF)) {
                        throw e5;
                    }
                    vk.c cVar4 = L;
                    cVar4.c("Error for " + aVar.v(), e5);
                    if (cVar4.f()) {
                        cVar4.i(aVar.toString(), new Object[0]);
                    }
                    aVar.a("javax.servlet.error.exception_type", e5.getClass());
                    aVar.a("javax.servlet.error.exception", e5);
                    if (cVar.a()) {
                        cVar4.d("Response already committed for handling ", e5);
                    } else {
                        cVar.o(ActionType.ACTION_TYPE_AD_LOADING_VALUE);
                    }
                    if (servletHolder != null) {
                        nVar.m0(true);
                    }
                    if (!aVar.h()) {
                        return;
                    }
                    ((nk.c) aVar.i()).h();
                }
            } catch (Throwable th3) {
                th = th3;
                if (servletHolder != null) {
                    nVar.m0(true);
                }
                if (eVar != null && aVar.h()) {
                    ((nk.c) aVar.i()).h();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            eVar = eVarL0;
            if (servletHolder != null) {
                nVar.m0(true);
            }
            if (eVar != null) {
                ((nk.c) aVar.i()).h();
            }
            throw th;
        }
    }

    public void J0(d dVar) {
        org.eclipse.jetty.servlet.b bVar = this.s;
        if (bVar != null) {
            bVar.n1(dVar);
        }
    }

    public void K0(i iVar) {
        org.eclipse.jetty.servlet.b bVar = this.s;
        if (bVar != null) {
            bVar.o1(iVar);
        }
    }

    public e L0(n nVar, String str, ServletHolder servletHolder) {
        Object objAdd;
        MultiMap<String> multiMap;
        ConcurrentMap<String, e>[] concurrentMapArr;
        e eVar;
        String name = str == null ? servletHolder.getName() : str;
        int iC = sk.a.c(nVar.F());
        if (this.y && (concurrentMapArr = this.J) != null && (eVar = concurrentMapArr[iC].get(name)) != null) {
            return eVar;
        }
        if (str == null || this.F == null) {
            objAdd = null;
        } else {
            objAdd = null;
            for (int i = 0; i < this.F.size(); i++) {
                sk.a aVar = this.F.get(i);
                if (aVar.b(str, iC)) {
                    objAdd = LazyList.add(objAdd, aVar.d());
                }
            }
        }
        if (servletHolder != null && (multiMap = this.G) != null && multiMap.size() > 0 && this.G.size() > 0) {
            Object obj = this.G.get(servletHolder.getName());
            for (int i2 = 0; i2 < LazyList.size(obj); i2++) {
                sk.a aVar2 = (sk.a) LazyList.get(obj, i2);
                if (aVar2.a(iC)) {
                    objAdd = LazyList.add(objAdd, aVar2.d());
                }
            }
            Object obj2 = this.G.get("*");
            for (int i3 = 0; i3 < LazyList.size(obj2); i3++) {
                sk.a aVar3 = (sk.a) LazyList.get(obj2, i3);
                if (aVar3.a(iC)) {
                    objAdd = LazyList.add(objAdd, aVar3.d());
                }
            }
        }
        if (objAdd == null) {
            return null;
        }
        if (!this.y) {
            if (LazyList.size(objAdd) > 0) {
                return new b(nVar, objAdd, servletHolder);
            }
            return null;
        }
        a aVarV0 = LazyList.size(objAdd) > 0 ? V0(objAdd, servletHolder) : null;
        ConcurrentMap<String, e> concurrentMap = this.J[iC];
        Queue<String> queue = this.K[iC];
        while (this.z > 0 && concurrentMap.size() >= this.z) {
            String strPoll = queue.poll();
            if (strPoll == null) {
                concurrentMap.clear();
                break;
            }
            concurrentMap.remove(strPoll);
        }
        concurrentMap.put(name, aVarV0);
        queue.add(name);
        return aVarV0;
    }

    public sk.a[] M0() {
        return this.v;
    }

    public org.eclipse.jetty.servlet.a[] N0() {
        return this.u;
    }

    public PathMap.a O0(String str) {
        PathMap pathMap = this.I;
        if (pathMap == null) {
            return null;
        }
        return pathMap.getMatch(str);
    }

    public gh.k P0() {
        return this.t;
    }

    public sk.b[] Q0() {
        return this.D;
    }

    public ServletHolder[] R0() {
        return this.C;
    }

    public void S0() throws Exception {
        MultiException multiException = new MultiException();
        if (this.u != null) {
            int i = 0;
            while (true) {
                org.eclipse.jetty.servlet.a[] aVarArr = this.u;
                if (i >= aVarArr.length) {
                    break;
                }
                aVarArr[i].start();
                i++;
            }
        }
        ServletHolder[] servletHolderArr = this.C;
        if (servletHolderArr != null) {
            ServletHolder[] servletHolderArr2 = (ServletHolder[]) servletHolderArr.clone();
            Arrays.sort(servletHolderArr2);
            for (int i2 = 0; i2 < servletHolderArr2.length; i2++) {
                try {
                    if (servletHolderArr2[i2].m0() != null || servletHolderArr2[i2].B0() == null) {
                        servletHolderArr2[i2].start();
                    } else {
                        ServletHolder servletHolder = (ServletHolder) this.I.match(servletHolderArr2[i2].B0());
                        if (servletHolder == null || servletHolder.m0() == null) {
                            multiException.add(new IllegalStateException("No forced path servlet for " + servletHolderArr2[i2].B0()));
                        } else {
                            servletHolderArr2[i2].s0(servletHolder.m0());
                            servletHolderArr2[i2].start();
                        }
                    }
                } catch (Throwable th) {
                    L.d("EXCEPTION ", th);
                    multiException.add(th);
                }
            }
            multiException.ifExceptionThrow();
        }
    }

    public void T0() {
        Queue<String> queue = this.K[1];
        if (queue != null) {
            queue.clear();
            this.K[2].clear();
            this.K[4].clear();
            this.K[8].clear();
            this.K[16].clear();
            this.J[1].clear();
            this.J[2].clear();
            this.J[4].clear();
            this.J[8].clear();
            this.J[16].clear();
        }
    }

    public boolean U0() {
        return this.A;
    }

    public a V0(Object obj, ServletHolder servletHolder) {
        return new a(obj, servletHolder);
    }

    public void W0(hh.a aVar, hh.c cVar) throws IOException {
        vk.c cVar2 = L;
        if (cVar2.f()) {
            cVar2.i("Not Found " + aVar.v(), new Object[0]);
        }
    }

    public f f() {
        return this.B;
    }

    public void D0(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        ServletHolder servletHolder;
        String strPathMatch;
        String strT = nVar.t();
        String strL = nVar.l();
        DispatcherType dispatcherTypeF = nVar.F();
        if (str.startsWith("/")) {
            PathMap.a aVarO0 = O0(str);
            if (aVarO0 != null) {
                servletHolder = (ServletHolder) aVarO0.getValue();
                String str2 = (String) aVarO0.getKey();
                if (aVarO0.a() != null) {
                    strPathMatch = aVarO0.a();
                } else {
                    strPathMatch = PathMap.pathMatch(str2, str);
                }
                String strPathInfo = PathMap.pathInfo(str2, str);
                if (DispatcherType.INCLUDE.equals(dispatcherTypeF)) {
                    nVar.a("javax.servlet.include.servlet_path", strPathMatch);
                    nVar.a("javax.servlet.include.path_info", strPathInfo);
                } else {
                    nVar.B0(strPathMatch);
                    nVar.p0(strPathInfo);
                }
            } else {
                servletHolder = null;
            }
        } else {
            servletHolder = this.H.get(str);
        }
        vk.c cVar2 = L;
        if (cVar2.f()) {
            cVar2.i("servlet {}|{}|{} -> {}", new Object[]{nVar.g(), nVar.t(), nVar.l(), servletHolder});
        }
        try {
            v.a aVarV = nVar.V();
            nVar.G0(servletHolder);
            if (E0()) {
                G0(str, nVar, aVar, cVar);
            } else {
                h hVar = ((h) this).q;
                if (hVar != null) {
                    hVar.D0(str, nVar, aVar, cVar);
                } else {
                    h hVar2 = ((h) this).p;
                    if (hVar2 != null) {
                        hVar2.C0(str, nVar, aVar, cVar);
                    } else {
                        C0(str, nVar, aVar, cVar);
                    }
                }
            }
            if (aVarV != null) {
                nVar.G0(aVarV);
            }
        } finally {
            if (0 != 0) {
                nVar.G0(null);
            }
            if (!DispatcherType.INCLUDE.equals(dispatcherTypeF)) {
                nVar.B0(strT);
                nVar.p0(strL);
            }
        }
    }

    public void I0(ServletHolder servletHolder, String str) {
        ServletHolder[] servletHolderArrR0 = R0();
        if (servletHolderArrR0 != null) {
            servletHolderArrR0 = (ServletHolder[]) servletHolderArrR0.clone();
        }
        try {
            Y0((ServletHolder[]) LazyList.addToArray(servletHolderArrR0, servletHolder, ServletHolder.class));
            sk.b bVar = new sk.b();
            bVar.d(servletHolder.getName());
            bVar.c(str);
            X0((sk.b[]) LazyList.addToArray(Q0(), bVar, sk.b.class));
        } catch (Exception e) {
            Y0(servletHolderArrR0);
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new RuntimeException(e);
        }
    }

    public void X0(sk.b[] bVarArr) {
        if (b() != null) {
            b().E0().update(this, this.D, bVarArr, "servletMapping", true);
        }
        this.D = bVarArr;
        Z0();
        T0();
    }

    public void d(nk.p pVar) {
        nk.p pVarB = b();
        if (pVarB != null && pVarB != pVar) {
            b().E0().update(this, this.u, null, "filter", true);
            b().E0().update(this, this.v, null, "filterMapping", true);
            b().E0().update(this, this.C, null, "servlet", true);
            b().E0().update(this, this.D, null, "servletMapping", true);
        }
        super.d(pVar);
        if (pVar != null && pVarB != pVar) {
            pVar.E0().update(this, null, this.u, "filter", true);
            pVar.E0().update(this, null, this.v, "filterMapping", true);
            pVar.E0().update(this, null, this.C, "servlet", true);
            pVar.E0().update(this, null, this.D, "servletMapping", true);
        }
    }

    @Override // uk.e
    public void z(Appendable appendable, String str) throws IOException {
        super.s0(appendable);
        uk.b.p0(appendable, str, new Collection[]{tk.p.a(P()), u0(), tk.p.a(M0()), tk.p.a(N0()), tk.p.a(Q0()), tk.p.a(R0())});
    }
}
