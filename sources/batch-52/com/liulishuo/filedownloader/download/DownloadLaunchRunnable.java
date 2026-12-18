package com.liulishuo.filedownloader.download;

import android.os.Process;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import j7.z;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import t7.e;
import t7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DownloadLaunchRunnable implements Runnable, m7.c {
    public static final ThreadPoolExecutor B = t7.b.c("ConnectionBlock");
    public long A;
    public final m7.b a;
    public final int b;
    public final FileDownloadModel c;
    public final FileDownloadHeader d;
    public final boolean e;
    public final boolean f;
    public final l7.a g;
    public final z h;
    public boolean i;
    public int j;
    public boolean k;
    public final boolean l;
    public final ArrayList<c> m;
    public c n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final AtomicBoolean s;
    public volatile boolean t;
    public volatile boolean u;
    public volatile Exception v;
    public String w;
    public long x;
    public long y;
    public long z;

    public class DiscardSafely extends Throwable {
        public DiscardSafely() {
        }
    }

    public class RetryDirectly extends Throwable {
        public RetryDirectly() {
        }
    }

    public static class b {
        public FileDownloadModel a;
        public FileDownloadHeader b;
        public z c;
        public Integer d;
        public Integer e;
        public Boolean f;
        public Boolean g;
        public Integer h;

        public DownloadLaunchRunnable a() {
            if (this.a == null || this.c == null || this.d == null || this.e == null || this.f == null || this.g == null || this.h == null) {
                throw new IllegalArgumentException();
            }
            return new DownloadLaunchRunnable(this.a, this.b, this.c, this.d.intValue(), this.e.intValue(), this.f.booleanValue(), this.g.booleanValue(), this.h.intValue());
        }

        public b b(Integer num) {
            this.e = num;
            return this;
        }

        public b c(Boolean bool) {
            this.f = bool;
            return this;
        }

        public b d(FileDownloadHeader fileDownloadHeader) {
            this.b = fileDownloadHeader;
            return this;
        }

        public b e(Integer num) {
            this.h = num;
            return this;
        }

        public b f(Integer num) {
            this.d = num;
            return this;
        }

        public b g(FileDownloadModel fileDownloadModel) {
            this.a = fileDownloadModel;
            return this;
        }

        public b h(z zVar) {
            this.c = zVar;
            return this;
        }

        public b i(Boolean bool) {
            this.g = bool;
            return this;
        }
    }

    public void onError(Exception exc) {
        this.u = true;
        this.v = exc;
        if (this.t) {
            if (t7.d.a) {
                t7.d.a(this, "the task[%d] has already been paused, so pass the error callback", new Object[]{Integer.valueOf(this.c.e())});
            }
        } else {
            for (c cVar : (ArrayList) this.m.clone()) {
                if (cVar != null) {
                    cVar.a();
                }
            }
        }
    }

    public void u() {
        this.t = true;
        c cVar = this.n;
        if (cVar != null) {
            cVar.d();
        }
        for (c cVar2 : (ArrayList) this.m.clone()) {
            if (cVar2 != null) {
                cVar2.d();
            }
        }
    }

    public final void w(long j, int i) throws InterruptedException {
        long j2 = j / ((long) i);
        int iE = this.c.e();
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? -1L : (j3 + j2) - 1;
            q7.a aVar = new q7.a();
            aVar.i(iE);
            aVar.j(i2);
            aVar.k(j3);
            aVar.g(j3);
            aVar.h(j4);
            arrayList.add(aVar);
            this.g.p(aVar);
            j3 += j2;
            i2++;
        }
        this.c.r(i);
        this.g.n(iE, i);
        l(arrayList, j);
    }

    public final void x(int i, List<q7.a> list) throws InterruptedException {
        if (i <= 1 || list.size() != i) {
            throw new IllegalArgumentException();
        }
        l(list, this.c.k());
    }

    public final void z() throws IllegalAccessException, FileDownloadSecurityException, IOException, RetryDirectly {
        k7.b bVarC = null;
        try {
            com.liulishuo.filedownloader.download.a aVarA = new com.liulishuo.filedownloader.download.a.b().c(this.c.e()).f(this.c.l()).d(this.c.b()).e(this.d).b(this.k ? com.liulishuo.filedownloader.download.b.b.e() : com.liulishuo.filedownloader.download.b.b.d()).a();
            bVarC = aVarA.c();
            p(aVarA.g(), aVarA, bVarC);
        } finally {
            if (bVarC != null) {
                bVarC.a();
            }
        }
    }

    public DownloadLaunchRunnable(FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, z zVar, int i, int i2, boolean z, boolean z2, int i3) {
        this.b = 5;
        this.k = false;
        this.m = new ArrayList<>(5);
        this.x = 0L;
        this.y = 0L;
        this.z = 0L;
        this.A = 0L;
        this.s = new AtomicBoolean(true);
        this.t = false;
        this.i = false;
        this.c = fileDownloadModel;
        this.d = fileDownloadHeader;
        this.e = z;
        this.f = z2;
        this.g = m7.a.j().f();
        this.l = m7.a.j().m();
        this.h = zVar;
        this.j = i3;
        this.a = new m7.b(fileDownloadModel, i3, i, i2);
    }

    public boolean a(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.o && code == 416 && !this.i) {
                f.f(this.c.i(), this.c.j());
                this.i = true;
                return true;
            }
        }
        return this.j > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    public void c(c cVar, long j, long j2) {
        if (this.t) {
            if (t7.d.a) {
                t7.d.a(this, "the task[%d] has already been paused, so pass the completed callback", new Object[]{Integer.valueOf(this.c.e())});
                return;
            }
            return;
        }
        int i = cVar.h;
        if (t7.d.a) {
            t7.d.a(this, "the connection has been completed(%d): [%d, %d)  %d", new Object[]{Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.c.k())});
        }
        if (!this.o) {
            synchronized (this.m) {
                this.m.remove(cVar);
            }
        } else {
            if (j == 0 || j2 == this.c.k()) {
                return;
            }
            t7.d.b(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", new Object[]{Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.c.k()), Integer.valueOf(this.c.e())});
        }
    }

    public void d(Exception exc) {
        if (this.t) {
            if (t7.d.a) {
                t7.d.a(this, "the task[%d] has already been paused, so pass the retry callback", new Object[]{Integer.valueOf(this.c.e())});
            }
        } else {
            int i = this.j;
            int i2 = i - 1;
            this.j = i2;
            if (i < 0) {
                t7.d.b(this, "valid retry times is less than 0(%d) for download task(%d)", new Object[]{Integer.valueOf(i2), Integer.valueOf(this.c.e())});
            }
            this.a.t(exc, this.j);
        }
    }

    public void e(long j) {
        if (this.t) {
            return;
        }
        this.a.s(j);
    }

    public void f() {
        this.g.j(this.c.e(), this.c.g());
    }

    public final void h() throws DiscardSafely, RetryDirectly {
        int iE = this.c.e();
        if (this.c.p()) {
            String strI = this.c.i();
            int iR = f.r(this.c.l(), strI);
            if (t7.c.d(iE, strI, this.e, false)) {
                this.g.remove(iE);
                this.g.d(iE);
                throw new DiscardSafely();
            }
            FileDownloadModel fileDownloadModelM = this.g.m(iR);
            if (fileDownloadModelM != null) {
                if (t7.c.e(iE, fileDownloadModelM, this.h, false)) {
                    this.g.remove(iE);
                    this.g.d(iE);
                    throw new DiscardSafely();
                }
                List<q7.a> listL = this.g.l(iR);
                this.g.remove(iR);
                this.g.d(iR);
                f.e(this.c.i());
                if (f.G(iR, fileDownloadModelM)) {
                    this.c.x(fileDownloadModelM.g());
                    this.c.z(fileDownloadModelM.k());
                    this.c.s(fileDownloadModelM.b());
                    this.c.r(fileDownloadModelM.a());
                    this.g.update(this.c);
                    if (listL != null) {
                        for (q7.a aVar : listL) {
                            aVar.i(iE);
                            this.g.p(aVar);
                        }
                    }
                    throw new RetryDirectly();
                }
            }
            if (t7.c.c(iE, this.c.g(), this.c.j(), strI, this.h)) {
                this.g.remove(iE);
                this.g.d(iE);
                throw new DiscardSafely();
            }
        }
    }

    public final void i() throws FileDownloadGiveUpRetryException {
        if (this.f && !f.a("android.permission.ACCESS_NETWORK_STATE")) {
            throw new FileDownloadGiveUpRetryException(f.o("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", new Object[]{Integer.valueOf(this.c.e()), "android.permission.ACCESS_NETWORK_STATE"}));
        }
        if (this.f && f.M()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    public final void l(List<q7.a> list, long j) throws InterruptedException {
        int iE = this.c.e();
        String strB = this.c.b();
        String strL = this.w;
        if (strL == null) {
            strL = this.c.l();
        }
        String strJ = this.c.j();
        if (t7.d.a) {
            t7.d.a(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", new Object[]{Integer.valueOf(list.size()), Integer.valueOf(iE), Long.valueOf(j)});
        }
        boolean z = this.p;
        long j2 = 0;
        long jA = 0;
        for (q7.a aVar : list) {
            long jA2 = aVar.b() == -1 ? j - aVar.a() : (aVar.b() - aVar.a()) + 1;
            jA += aVar.a() - aVar.e();
            if (jA2 != j2) {
                c cVarA = new c.b().g(iE).c(Integer.valueOf(aVar.d())).b(this).i(strL).e(z ? strB : null).f(this.d).j(this.f).d(com.liulishuo.filedownloader.download.b.b.b(aVar.e(), aVar.a(), aVar.b(), jA2)).h(strJ).a();
                if (t7.d.a) {
                    t7.d.a(this, "enable multiple connection: %s", new Object[]{aVar});
                }
                if (cVarA == null) {
                    throw new IllegalArgumentException("the download runnable must not be null!");
                }
                this.m.add(cVarA);
            } else if (t7.d.a) {
                t7.d.a(this, "pass connection[%d-%d], because it has been completed", new Object[]{Integer.valueOf(aVar.c()), Integer.valueOf(aVar.d())});
            }
            j2 = 0;
        }
        if (jA != this.c.g()) {
            t7.d.i(this, "correct the sofar[%d] from connection table[%d]", new Object[]{Long.valueOf(this.c.g()), Long.valueOf(jA)});
            this.c.x(jA);
        }
        ArrayList arrayList = new ArrayList(this.m.size());
        for (c cVar : this.m) {
            if (this.t) {
                cVar.d();
            } else {
                arrayList.add(Executors.callable(cVar));
            }
        }
        if (this.t) {
            this.c.y((byte) -2);
            return;
        }
        List<Future> listInvokeAll = B.invokeAll(arrayList);
        if (t7.d.a) {
            for (Future future : listInvokeAll) {
                t7.d.a(this, "finish sub-task for [%d] %B %B", new Object[]{Integer.valueOf(iE), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled())});
            }
        }
    }

    public int m() {
        return this.c.e();
    }

    public String n() {
        return this.c.j();
    }

    public final void o(long j, String str) throws IllegalAccessException, IOException {
        s7.a aVarC = null;
        if (j != -1) {
            try {
                aVarC = f.c(this.c.j());
                long length = new File(str).length();
                long j2 = j - length;
                long jX = f.x(str);
                if (jX < j2) {
                    throw new FileDownloadOutOfSpaceException(jX, j2, length);
                }
                if (!e.a().f) {
                    aVarC.setLength(j);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    aVarC.close();
                }
                throw th;
            }
        }
        if (aVarC != null) {
            aVarC.close();
        }
    }

    public final void p(Map<String, List<String>> map, com.liulishuo.filedownloader.download.a aVar, k7.b bVar) throws FileDownloadSecurityException, IOException, IllegalArgumentException, RetryDirectly {
        boolean z;
        int iE = this.c.e();
        int responseCode = bVar.getResponseCode();
        this.q = f.E(responseCode, bVar);
        boolean z2 = responseCode == 200 || responseCode == 201 || responseCode == 0;
        long jM = f.m(bVar);
        String strB = this.c.b();
        String strJ = f.j(iE, bVar);
        if (responseCode != 412 && ((strB == null || strB.equals(strJ) || !(z2 || this.q)) && !(responseCode == 201 && aVar.h()))) {
            if (responseCode == 416) {
                if (!this.q || jM < 0) {
                    if (this.c.g() > 0) {
                        t7.d.i(this, "get 416, precondition failed and just retry", new Object[0]);
                    } else if (!this.k) {
                        this.k = true;
                        t7.d.i(this, "get 416, precondition failed and need to retry with discarding range", new Object[0]);
                    }
                    z = true;
                } else {
                    t7.d.i(this, "get 416 but the Content-Range is returned, no need to retry", new Object[0]);
                }
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.w = aVar.e();
            if (!this.q && !z2) {
                throw new FileDownloadHttpException(responseCode, map, bVar.e());
            }
            String strL = this.c.p() ? f.l(bVar, this.c.l()) : null;
            this.r = jM == -1;
            this.a.n(this.p && this.q, jM, strJ, strL);
            return;
        }
        if (this.p) {
            t7.d.i(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response code is %d", new Object[]{Integer.valueOf(iE), strB, strJ, Integer.valueOf(responseCode)});
        }
        this.g.d(this.c.e());
        f.f(this.c.i(), this.c.j());
        this.p = false;
        if (strB != null && strB.equals(strJ)) {
            t7.d.i(this, "the old etag[%s] is the same to the new etag[%s], but the response status code is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", new Object[]{strB, strJ, Integer.valueOf(responseCode), Integer.valueOf(iE)});
            strJ = null;
        }
        this.c.x(0L);
        this.c.z(0L);
        this.c.s(strJ);
        this.c.q();
        this.g.b(iE, this.c.b(), this.c.g(), this.c.k(), this.c.a());
        throw new RetryDirectly();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f */
    public void q(List<q7.a> list) {
        long jG;
        int iA = this.c.a();
        String strJ = this.c.j();
        String strI = this.c.i();
        boolean z = iA > 1;
        if (this.k || ((z && !this.l) || !f.G(this.c.e(), this.c))) {
            jG = 0;
        } else if (!this.l) {
            jG = new File(strJ).length();
        } else if (!z) {
            jG = this.c.g();
        } else if (iA != list.size()) {
            jG = 0;
        } else {
            jG = q7.a.f(list);
        }
        this.c.x(jG);
        boolean z2 = jG > 0;
        this.p = z2;
        if (z2) {
            return;
        }
        this.g.d(this.c.e());
        f.f(strI, strJ);
    }

    public boolean r() {
        return this.s.get() || this.a.l();
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01c0 */
    /* JADX WARN: Code duplicated, block: B:14:0x0069 */
    /* JADX WARN: Code duplicated, block: B:165:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:17:0x0073 */
    @Override // java.lang.Runnable
    public void run() {
        IOException e;
        Exception e2;
        try {
            Process.setThreadPriority(10);
            if (this.c.h() != 1) {
                if (this.c.h() != -2) {
                    onError(new RuntimeException(f.o("Task[%d] can't start the download runnable, because its status is %d not %d", new Object[]{Integer.valueOf(this.c.e()), Byte.valueOf(this.c.h()), (byte) 1})));
                } else if (t7.d.a) {
                    t7.d.a(this, "High concurrent cause, start runnable but already paused %d", new Object[]{Integer.valueOf(this.c.e())});
                }
                this.a.b();
                if (this.t) {
                    this.a.q();
                } else if (this.u) {
                    this.a.o(this.v);
                } else {
                    try {
                        this.a.m();
                    } catch (IOException e3) {
                        e = e3;
                        this.a.o(e);
                    }
                }
            } else {
                if (!this.t) {
                    this.a.u();
                }
                while (true) {
                    if (this.t) {
                        if (t7.d.a) {
                            t7.d.a(this, "High concurrent cause, start runnable but already paused %d", new Object[]{Integer.valueOf(this.c.e())});
                        }
                        this.a.b();
                        if (this.t) {
                            this.a.q();
                        } else if (this.u) {
                            this.a.o(this.v);
                        } else {
                            try {
                                this.a.m();
                            } catch (IOException e4) {
                                e = e4;
                                this.a.o(e);
                            }
                        }
                    } else {
                        try {
                            i();
                            z();
                            h();
                            List listL = this.g.l(this.c.e());
                            q(listL);
                            if (this.t) {
                                this.c.y((byte) -2);
                                this.a.b();
                                if (this.t) {
                                    this.a.q();
                                } else if (this.u) {
                                    this.a.o(this.v);
                                } else {
                                    try {
                                        this.a.m();
                                    } catch (IOException e5) {
                                        e = e5;
                                        this.a.o(e);
                                    }
                                }
                            } else {
                                long jK = this.c.k();
                                o(jK, this.c.j());
                                int iG = g(jK);
                                if (iG <= 0) {
                                    throw new IllegalAccessException(f.o("invalid connection count %d, the connection count must be larger than 0", new Object[]{Integer.valueOf(iG)}));
                                }
                                if (jK == 0) {
                                    this.a.b();
                                    if (this.t) {
                                        this.a.q();
                                    } else if (this.u) {
                                        this.a.o(this.v);
                                    } else {
                                        try {
                                            this.a.m();
                                        } catch (IOException e6) {
                                            e = e6;
                                            this.a.o(e);
                                        }
                                    }
                                } else {
                                    if (!this.t) {
                                        boolean z = iG == 1;
                                        this.o = z;
                                        if (z) {
                                            y(jK);
                                        } else {
                                            this.a.p();
                                            if (this.p) {
                                                x(iG, listL);
                                            } else {
                                                w(jK, iG);
                                            }
                                        }
                                        this.a.b();
                                        if (this.t) {
                                            this.a.q();
                                        } else if (this.u) {
                                            this.a.o(this.v);
                                        } else {
                                            try {
                                                this.a.m();
                                            } catch (IOException e7) {
                                                this.a.o(e7);
                                            }
                                        }
                                        this.s.set(false);
                                        return;
                                    }
                                    this.c.y((byte) -2);
                                    this.a.b();
                                    if (this.t) {
                                        this.a.q();
                                    } else if (this.u) {
                                        this.a.o(this.v);
                                    } else {
                                        try {
                                            this.a.m();
                                        } catch (IOException e8) {
                                            e = e8;
                                            this.a.o(e);
                                        }
                                    }
                                }
                            }
                        } catch (DiscardSafely unused) {
                            this.a.b();
                            if (!this.t) {
                                if (this.u) {
                                    this.a.o(this.v);
                                } else {
                                    try {
                                        this.a.m();
                                    } catch (IOException e9) {
                                        e = e9;
                                        this.a.o(e);
                                    }
                                }
                            }
                        } catch (RetryDirectly unused2) {
                            this.c.y((byte) 5);
                        } catch (FileDownloadGiveUpRetryException e10) {
                            e2 = e10;
                            if (a(e2)) {
                                d(e2);
                            } else {
                                onError(e2);
                            }
                        } catch (FileDownloadSecurityException e11) {
                            e2 = e11;
                            if (a(e2)) {
                                d(e2);
                            } else {
                                onError(e2);
                            }
                        } catch (IOException e12) {
                            e2 = e12;
                            if (a(e2)) {
                                d(e2);
                            } else {
                                onError(e2);
                            }
                        } catch (IllegalAccessException e13) {
                            e2 = e13;
                            if (a(e2)) {
                                d(e2);
                            } else {
                                onError(e2);
                            }
                        } catch (IllegalArgumentException e14) {
                            e2 = e14;
                            if (a(e2)) {
                                d(e2);
                            } else {
                                onError(e2);
                            }
                        } catch (InterruptedException e15) {
                            e2 = e15;
                            if (a(e2)) {
                                d(e2);
                            } else {
                                onError(e2);
                            }
                        }
                    }
                }
            }
            this.s.set(false);
        } catch (Throwable th) {
            this.a.b();
            if (this.t) {
                this.a.q();
            } else if (this.u) {
                this.a.o(this.v);
            } else {
                try {
                    this.a.m();
                } catch (IOException e16) {
                    this.a.o(e16);
                }
            }
            this.s.set(false);
            throw th;
        }
    }

    public final boolean s() {
        return (!this.p || this.c.a() > 1) && this.q && this.l && !this.r;
    }

    public void v() {
        q(this.g.l(this.c.e()));
        this.a.r();
    }

    public final void y(long j) throws IllegalAccessException, IOException {
        com.liulishuo.filedownloader.download.b bVarC;
        if (this.q) {
            bVarC = com.liulishuo.filedownloader.download.b.b.c(this.c.g(), this.c.g(), j - this.c.g());
        } else {
            this.c.x(0L);
            bVarC = com.liulishuo.filedownloader.download.b.b.a(j);
        }
        this.n = new c.b().g(this.c.e()).c(-1).b(this).i(this.c.l()).e(this.c.b()).f(this.d).j(this.f).d(bVarC).h(this.c.j()).a();
        this.c.r(1);
        this.g.n(this.c.e(), 1);
        if (!this.t) {
            this.n.run();
        } else {
            this.c.y((byte) -2);
            this.n.d();
        }
    }

    public final int g(long j) {
        if (s()) {
            if (this.p) {
                return this.c.a();
            }
            return m7.a.j().c(this.c.e(), this.c.l(), this.c.f(), j);
        }
        return 1;
    }
}
