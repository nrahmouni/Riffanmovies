package org.eclipse.jetty.io;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: PooledBuffers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c extends a {
    public final Queue<ik.d> f;
    public final Queue<ik.d> g;
    public final Queue<ik.d> h;
    public final AtomicInteger i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f23j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f24l;

    public ik.d b() {
        ik.d dVarPoll = this.f.poll();
        if (dVarPoll == null) {
            return j();
        }
        this.i.decrementAndGet();
        return dVarPoll;
    }

    public ik.d c(int i) {
        if (this.k && i == e()) {
            return b();
        }
        if (this.f24l && i == d()) {
            return getBuffer();
        }
        ik.d dVarPoll = this.h.poll();
        while (dVarPoll != null && dVarPoll.b0() != i) {
            this.i.decrementAndGet();
            dVarPoll = this.h.poll();
        }
        if (dVarPoll == null) {
            return i(i);
        }
        this.i.decrementAndGet();
        return dVarPoll;
    }

    public ik.d getBuffer() {
        ik.d dVarPoll = this.g.poll();
        if (dVarPoll == null) {
            return h();
        }
        this.i.decrementAndGet();
        return dVarPoll;
    }

    public String toString() {
        return String.format("%s [%d/%d@%d,%d/%d@%d,%d/%d@-]", getClass().getSimpleName(), Integer.valueOf(this.f.size()), Integer.valueOf(this.f23j), Integer.valueOf(((a) this).b), Integer.valueOf(this.g.size()), Integer.valueOf(this.f23j), Integer.valueOf(((a) this).d), Integer.valueOf(this.h.size()), Integer.valueOf(this.f23j));
    }

    public c(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3, int i3) {
        boolean z;
        super(type, i, type2, i2, type3);
        this.i = new AtomicInteger();
        this.f = new ConcurrentLinkedQueue();
        this.g = new ConcurrentLinkedQueue();
        this.h = new ConcurrentLinkedQueue();
        if (type == type3) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        this.f24l = type2 == type3;
        this.f23j = i3;
    }

    public void a(ik.d dVar) {
        dVar.clear();
        if (!dVar.d0() && !dVar.V()) {
            if (this.i.incrementAndGet() > this.f23j) {
                this.i.decrementAndGet();
                return;
            }
            if (g(dVar)) {
                this.f.add(dVar);
            } else if (f(dVar)) {
                this.g.add(dVar);
            } else {
                this.h.add(dVar);
            }
        }
    }
}
