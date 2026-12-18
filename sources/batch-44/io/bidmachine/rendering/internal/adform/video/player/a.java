package io.bidmachine.rendering.internal.adform.video.player;

import android.net.Uri;
import android.view.View;
import androidx.annotation.CallSuper;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.utils.UiUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class a implements b {
    private d f;
    private Uri i;
    private long k;
    private volatile boolean g = false;
    private volatile boolean h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f3j = -1L;
    private final C0000a a = new C0000a(16);
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final AtomicBoolean c = new AtomicBoolean(false);
    private final AtomicBoolean d = new AtomicBoolean(false);
    private final AtomicLong e = new AtomicLong(-1L);

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.video.player.a$a, reason: collision with other inner class name */
    public class C0000a implements n {
        private final AtomicBoolean a = new AtomicBoolean(false);
        private final AtomicInteger b = new AtomicInteger(0);
        private final int c;

        public C0000a(int i) {
            this.c = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            this.a.set(false);
            UiUtils.cancelOnUiThread(this);
        }

        public void onRun() {
            if (this.a.get()) {
                if (a.this.F()) {
                    a();
                }
                a aVar = a.this;
                aVar.b(aVar.r());
                UiUtils.onUiThread(this, this.c);
            }
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }

        private void a() {
            Long lR = a.this.r();
            if (lR == null) {
                return;
            }
            long jG = a.this.g();
            if (jG <= 0) {
                return;
            }
            float fLongValue = (lR.longValue() * 100.0f) / jG;
            int i = this.b.get();
            if (fLongValue > (i * 25.0f) - 1.0f) {
                if (i == 0) {
                    a.this.O();
                } else if (i == 1) {
                    a.this.M();
                } else if (i == 2) {
                    a.this.N();
                } else if (i == 3) {
                    a.this.P();
                } else if (i == 4) {
                    a.this.L();
                }
                this.b.incrementAndGet();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            this.b.set(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            d();
            this.a.set(true);
            UiUtils.onUiThread(this);
        }
    }

    private void R() {
        try {
            this.f3j = x();
        } catch (Exception unused) {
        }
    }

    private void a(boolean z, Long l2) {
        try {
            if (l2 != null) {
                this.k = l2.longValue();
            }
            if (z) {
                if (l2 != null) {
                    c(l2.longValue());
                }
                C();
            } else {
                E();
                Uri uri = this.i;
                if (uri != null) {
                    c(uri);
                }
                D();
            }
        } catch (Exception e) {
            a(e);
        }
    }

    private d s() {
        return this.f;
    }

    public boolean A() {
        return h();
    }

    public void B() {
        j();
    }

    public void C() {
        k();
    }

    public void D() {
        n();
    }

    public void E() {
        o();
    }

    public boolean F() {
        try {
            return z();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean G() {
        try {
            return A();
        } catch (Exception unused) {
            return false;
        }
    }

    public void H() {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.c(this);
    }

    public void I() {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.d(this);
    }

    public void J() {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.b(this);
    }

    public void K() {
        d dVarS;
        if (this.b.compareAndSet(false, true) && (dVarS = s()) != null) {
            dVarS.f(this);
        }
    }

    public void L() {
        d dVarS;
        if (this.d.compareAndSet(false, true) && (dVarS = s()) != null) {
            dVarS.i(this);
        }
    }

    public void M() {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.a(this);
    }

    public void N() {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.h(this);
    }

    public void O() {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.g(this);
    }

    public void P() {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.e(this);
    }

    public void Q() {
        if (this.d.get()) {
            return;
        }
        this.a.c();
    }

    public abstract void a(float f);

    public abstract void a(long j2);

    public abstract long b();

    public void b(float f) {
        f(f);
        d(f);
    }

    public abstract void b(Uri uri);

    public abstract long c();

    public void c(Uri uri) {
        b(uri);
    }

    public abstract float d();

    public void e(float f) {
        try {
            c(f);
        } catch (Exception unused) {
        }
    }

    public void f(float f) {
        boolean z;
        if (f == 0.0f && !this.g) {
            z = true;
        } else if (!this.g) {
            return;
        } else {
            z = false;
        }
        this.g = z;
        a(z);
    }

    public abstract boolean f();

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public long g() {
        return this.f3j;
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public float getVolume() {
        try {
            return y();
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public abstract boolean h();

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void i() {
        e(1.0f);
    }

    public abstract void j();

    public abstract void k();

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void l() {
        e(0.0f);
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void m() {
        try {
            this.d.set(false);
            this.a.b();
            a((Long) 0L);
        } catch (Exception e) {
            b(e);
        }
    }

    public abstract void n();

    public abstract void o();

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public abstract /* synthetic */ View p();

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void pause() {
        try {
            this.c.set(false);
            B();
            this.k = w();
        } catch (Exception unused) {
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void play() {
        try {
            this.h = true;
            a(this.d.get() ? Long.valueOf(g()) : null);
        } catch (Exception e) {
            b(e);
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void prepare() {
        try {
            D();
        } catch (Exception e) {
            c(e);
        }
    }

    public void q() {
        this.a.d();
    }

    public Long r() {
        try {
            return Long.valueOf(w());
        } catch (Exception unused) {
            return null;
        }
    }

    public void t() {
        H();
        q();
    }

    public void u() {
        J();
        Q();
    }

    public void v() {
        R();
        if (this.c.compareAndSet(true, false)) {
            a(true, Long.valueOf(this.k));
        }
        K();
    }

    public long w() {
        return b();
    }

    public long x() {
        return c();
    }

    public float y() {
        return d();
    }

    public boolean z() {
        return f();
    }

    private void a(Long l2) {
        this.c.set(true);
        a(G(), l2);
    }

    public void b(long j2) {
        a(j2);
    }

    public void c(float f) {
        a(f);
    }

    public void d(float f) {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.a(this, f);
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void e() {
        if (!this.h || this.d.get()) {
            return;
        }
        pause();
        c(g());
        I();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void a() {
        this.f = null;
        q();
    }

    public void b(Error error) {
        if (this.d.get()) {
            return;
        }
        d dVarS = s();
        if (dVarS != null) {
            dVarS.a(this, error);
        }
        L();
    }

    public void c(Error error) {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.b(this, error);
    }

    public void a(Error error) {
        if (this.h) {
            b(error);
        } else {
            c(error);
        }
    }

    public void b(Throwable th) {
        b(Error.create(th));
    }

    public void c(Throwable th) {
        c(Error.create(th));
    }

    public void a(Throwable th) {
        a(Error.create(th));
    }

    public void b(Long l2) {
        d dVarS;
        if (l2 == null || this.e.getAndSet(l2.longValue()) == l2.longValue() || this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.a((b) this, l2.longValue());
    }

    public void c(long j2) {
        try {
            b(j2);
        } catch (Exception unused) {
        }
    }

    public void a(boolean z) {
        d dVarS;
        if (this.d.get() || (dVarS = s()) == null) {
            return;
        }
        dVarS.a(this, z);
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void a(d dVar) {
        this.f = dVar;
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public void a(Uri uri) {
        try {
            c(uri);
            this.i = uri;
        } catch (Exception unused) {
        }
    }
}
