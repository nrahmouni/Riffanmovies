package io.bidmachine.rendering.internal.state;

import ih.s;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.util.Tag;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d implements io.bidmachine.rendering.internal.state.a {
    private final Tag a;
    private final AtomicBoolean b;
    private final AtomicBoolean c;
    private final AtomicBoolean d;
    private final AtomicBoolean e;
    private final AtomicBoolean f;
    private final AtomicBoolean g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f4j;
    private final AtomicBoolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f5l;
    private final Set m;

    public static final class a implements io.bidmachine.rendering.internal.state.a.b {
        public a() {
        }

        public void a(io.bidmachine.rendering.internal.state.a aVar, io.bidmachine.rendering.internal.state.a.a aVar2) {
            p.g(aVar, "source");
            p.g(aVar2, "event");
            o.b(d.this.a, "Event: " + aVar2, new Object[0]);
        }
    }

    public d(String str) {
        p.g(str, "parent");
        this.a = new Tag("DefaultAdState(" + str + ')');
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.f4j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.f5l = new AtomicBoolean(false);
        this.m = new LinkedHashSet();
        a(new a());
    }

    public boolean b() {
        return this.b.get() && !h();
    }

    public boolean c() {
        boolean zCompareAndSet = this.c.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(io.bidmachine.rendering.internal.state.a.a.a);
        }
        return zCompareAndSet;
    }

    public boolean d() {
        return this.d.get();
    }

    public boolean e() {
        boolean zCompareAndSet = this.i.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(io.bidmachine.rendering.internal.state.a.a.g);
        }
        return zCompareAndSet;
    }

    public boolean f() {
        boolean zCompareAndSet = this.h.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(io.bidmachine.rendering.internal.state.a.a.f);
        }
        return zCompareAndSet;
    }

    public boolean g() {
        return this.f4j.get();
    }

    public boolean h() {
        return this.e.get();
    }

    public boolean i() {
        boolean zCompareAndSet = this.g.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(io.bidmachine.rendering.internal.state.a.a.e);
        }
        return zCompareAndSet;
    }

    public boolean j() {
        boolean zCompareAndSet = this.f4j.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(io.bidmachine.rendering.internal.state.a.a.j);
        }
        return zCompareAndSet;
    }

    public boolean k() {
        boolean zCompareAndSet = this.f5l.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(io.bidmachine.rendering.internal.state.a.a.k);
        }
        return zCompareAndSet;
    }

    public void l() {
        this.d.set(true);
        a(io.bidmachine.rendering.internal.state.a.a.d);
    }

    public boolean m() {
        return this.g.get();
    }

    public final void a(io.bidmachine.rendering.internal.state.a.b bVar) {
        p.g(bVar, "observer");
        if (h()) {
            return;
        }
        synchronized (this.m) {
            this.m.add(bVar);
        }
    }

    public boolean b(boolean z) {
        boolean zCompareAndSet = this.k.compareAndSet(!z, z);
        if (zCompareAndSet) {
            a(z ? io.bidmachine.rendering.internal.state.a.a.h : io.bidmachine.rendering.internal.state.a.a.i);
        }
        return zCompareAndSet;
    }

    public void a() {
        this.e.set(true);
        this.b.set(false);
        this.c.set(false);
        this.d.set(false);
        this.f.set(false);
        this.g.set(false);
        this.h.set(false);
        this.i.set(false);
        this.f4j.set(false);
        this.k.set(false);
        this.f5l.set(false);
        a(io.bidmachine.rendering.internal.state.a.a.l);
        synchronized (this.m) {
            this.m.clear();
            s sVar = s.a;
        }
    }

    public final void b(io.bidmachine.rendering.internal.state.a.b bVar) {
        p.g(bVar, "observer");
        synchronized (this.m) {
            this.m.remove(bVar);
        }
    }

    public boolean a(boolean z) {
        boolean z2 = false;
        this.c.set(false);
        this.b.set(z);
        if (this.f.compareAndSet(false, true) && !h()) {
            z2 = true;
        }
        if (z2) {
            a(z ? io.bidmachine.rendering.internal.state.a.a.b : io.bidmachine.rendering.internal.state.a.a.c);
        }
        return z2;
    }

    private final void a(io.bidmachine.rendering.internal.state.a.a aVar) {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                ((io.bidmachine.rendering.internal.state.a.b) it.next()).a(this, aVar);
            }
            s sVar = s.a;
        }
    }
}
