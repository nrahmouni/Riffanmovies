package ek;

import ik.j;
import ik.k;
import java.io.IOException;
import java.io.InterruptedIOException;
import org.eclipse.jetty.client.HttpDestination;
import org.eclipse.jetty.io.Buffers;

/* JADX INFO: compiled from: BlockingHttpConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends a {
    public static final vk.c s = vk.b.a(d.class);
    public boolean p;
    public ik.d q;
    public boolean r;

    public j e() throws IOException {
        i iVar;
        boolean z;
        Throwable th;
        j jVarJ = this;
        boolean z2 = false;
        while (((ik.b) this).b.isOpen() && jVarJ == this) {
            try {
                boolean z3 = true;
                s.i("open={} more={}", new Object[]{Boolean.valueOf(((ik.b) this).b.isOpen()), Boolean.valueOf(((a) this).f.i())});
                synchronized (this) {
                    iVar = ((a) this).k;
                    while (iVar == null) {
                        try {
                            wait();
                            iVar = ((a) this).k;
                            if (this.r) {
                                throw new InterruptedException();
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                        throw th;
                    }
                }
                vk.c cVar = s;
                cVar.i("exchange {}", new Object[]{iVar});
                try {
                    if (!((a) this).e.a() && iVar.s() == 2) {
                        cVar.i("commit", new Object[0]);
                        m();
                    }
                    while (((a) this).e.a() && !((a) this).e.isComplete()) {
                        if (((a) this).e.z() > 0) {
                            s.i("flushed", new Object[0]);
                        }
                        if (((a) this).e.k(2)) {
                            if (this.q == null) {
                                this.q = iVar.n(null);
                            }
                            if (this.q == null) {
                                s.i("complete", new Object[0]);
                                ((a) this).e.complete();
                            } else if (((a) this).e.D()) {
                                s.i("addChunk", new Object[0]);
                                ik.d dVar = this.q;
                                ik.d dVarN = iVar.n(null);
                                this.q = dVarN;
                                ((a) this).e.w(dVar, dVarN == null);
                                if (this.q == null) {
                                    iVar.Y(4);
                                }
                            }
                        }
                    }
                    if (((a) this).e.isComplete() && !this.p) {
                        s.i("requestComplete", new Object[0]);
                        this.p = true;
                        iVar.k().f();
                    }
                    if (!((a) this).f.isComplete() && ((a) this).f.a()) {
                        s.i("parsed", new Object[0]);
                    }
                    ((ik.b) this).b.flush();
                    vk.c cVar2 = s;
                    cVar2.i("{} {}", new Object[]{((a) this).e, ((a) this).f});
                    cVar2.i("{}", new Object[]{((ik.b) this).b});
                    if (z2 || (((a) this).e.isComplete() && ((a) this).f.isComplete())) {
                        boolean z4 = !z2 && ((a) this).f.s() && ((a) this).e.s();
                        ((a) this).e.r(z4);
                        q();
                        if (z4) {
                            ((ik.b) this).b.r((int) ((a) this).d.h().D0());
                        }
                        synchronized (this) {
                            i iVar2 = ((a) this).k;
                            ((a) this).k = null;
                            if (iVar2 != null) {
                                iVar2.f(((a) this).d.h());
                            }
                            if (((a) this).h == 101) {
                                jVarJ = iVar2.J(((ik.b) this).b);
                                ((a) this).l = null;
                                ((a) this).l = null;
                            }
                            i iVar3 = ((a) this).l;
                            if (iVar3 != null) {
                                if (z4 && jVarJ == this) {
                                    ((a) this).k = iVar3;
                                } else {
                                    ((a) this).d.v(iVar3);
                                }
                                ((a) this).l = null;
                            }
                            if (((a) this).k == null && !o()) {
                                HttpDestination httpDestination = ((a) this).d;
                                if (z4) {
                                    z3 = false;
                                }
                                httpDestination.s(this, z3);
                            }
                        }
                    } else {
                        continue;
                    }
                } catch (Throwable th2) {
                    try {
                        vk.c cVar3 = s;
                        cVar3.d("Failure on " + ((a) this).k, th2);
                        try {
                            synchronized (this) {
                                try {
                                    if (iVar.s() != 10 && iVar.s() != 11 && !iVar.w() && iVar.Y(9)) {
                                        iVar.k().e(th2);
                                    }
                                    cVar3.i("{} {}", new Object[]{((a) this).e, ((a) this).f});
                                    cVar3.i("{}", new Object[]{((ik.b) this).b});
                                    ((a) this).e.r(false);
                                    q();
                                    synchronized (this) {
                                        i iVar4 = ((a) this).k;
                                        ((a) this).k = null;
                                        if (iVar4 != null) {
                                            iVar4.f(((a) this).d.h());
                                        }
                                        if (((a) this).h == 101) {
                                            jVarJ = iVar4.J(((ik.b) this).b);
                                            ((a) this).l = null;
                                            ((a) this).l = null;
                                        }
                                        i iVar5 = ((a) this).l;
                                        if (iVar5 != null) {
                                            ((a) this).d.v(iVar5);
                                            ((a) this).l = null;
                                        }
                                        if (((a) this).k == null && !o()) {
                                            ((a) this).d.s(this, true);
                                        }
                                        z2 = true;
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            z = true;
                            vk.c cVar4 = s;
                            cVar4.i("{} {}", new Object[]{((a) this).e, ((a) this).f});
                            cVar4.i("{}", new Object[]{((ik.b) this).b});
                            if (!(z || (((a) this).e.isComplete() && ((a) this).f.isComplete()))) {
                                throw th;
                            }
                            boolean z5 = !z && ((a) this).f.s() && ((a) this).e.s();
                            ((a) this).e.r(z5);
                            q();
                            if (z5) {
                                ((ik.b) this).b.r((int) ((a) this).d.h().D0());
                            }
                            synchronized (this) {
                                i iVar6 = ((a) this).k;
                                ((a) this).k = null;
                                if (iVar6 != null) {
                                    iVar6.f(((a) this).d.h());
                                }
                                if (((a) this).h == 101) {
                                    jVarJ = iVar6.J(((ik.b) this).b);
                                    ((a) this).l = null;
                                    ((a) this).l = null;
                                }
                                i iVar7 = ((a) this).l;
                                if (iVar7 != null) {
                                    if (z5 && jVarJ == this) {
                                        ((a) this).k = iVar7;
                                    } else {
                                        ((a) this).d.v(iVar7);
                                    }
                                    ((a) this).l = null;
                                }
                                if (((a) this).k == null && !o()) {
                                    ((a) this).d.s(this, z5 ? false : true);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        z = z2;
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                ((a) this).f.q();
                ((a) this).e.q();
                throw th6;
            }
        }
        ((a) this).f.q();
        ((a) this).e.q();
        return jVarJ;
    }

    public void n(i iVar) {
        synchronized (this) {
            super.n(iVar);
            this.r = true;
            notifyAll();
        }
    }

    public void q() throws IOException {
        this.p = false;
        this.r = false;
        super.q();
    }

    public void a(long j2) {
        try {
            s.i("onIdleExpired {}ms {} {}", new Object[]{Long.valueOf(j2), this, ((ik.b) this).b});
            this.r = true;
            ((ik.b) this).b.close();
        } catch (IOException e) {
            s.h(e);
            try {
                ((ik.b) this).b.close();
            } catch (IOException e2) {
                s.h(e2);
            }
        }
        synchronized (this) {
            notifyAll();
        }
    }

    public d(Buffers buffers, Buffers buffers2, k kVar) {
        super(buffers, buffers2, kVar);
        this.r = false;
    }

    public boolean r(i iVar) throws IOException {
        boolean zR = super.r(iVar);
        if (zR) {
            synchronized (this) {
                notifyAll();
            }
        }
        return zR;
    }
}
