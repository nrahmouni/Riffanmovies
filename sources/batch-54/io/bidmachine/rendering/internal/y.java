package io.bidmachine.rendering.internal;

import androidx.annotation.CallSuper;
import io.bidmachine.rendering.utils.UiUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class y implements v, q, t, s, x, w, g {
    private final io.bidmachine.rendering.internal.event.b a;
    private final List b = new CopyOnWriteArrayList();

    public class a extends b {
        public a() {
            super(null);
        }

        @Override // io.bidmachine.rendering.internal.y.b, io.bidmachine.rendering.internal.n
        public void onRun() {
            y.this.q().j();
            y.this.b.remove(this);
        }

        @Override // io.bidmachine.rendering.internal.y.b, io.bidmachine.rendering.internal.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.y.b, io.bidmachine.rendering.internal.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static abstract class b implements n {
        private long a;
        private long b;

        private b() {
        }

        private long c() {
            return Math.max(this.b - System.currentTimeMillis(), 0L);
        }

        public void a() {
            this.a = c();
            UiUtils.cancelOnUiThread(this);
        }

        public void b() {
            long j4 = this.a;
            if (j4 > 0) {
                UiUtils.onUiThread(this, j4);
            } else {
                UiUtils.onUiThread(this);
            }
        }

        @Override // io.bidmachine.rendering.internal.n
        public abstract /* synthetic */ void onRun() throws Throwable;

        @Override // io.bidmachine.rendering.internal.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }

        public void a(long j4) {
            this.a = j4;
            this.b = System.currentTimeMillis() + j4;
            b();
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public y(io.bidmachine.rendering.internal.event.b bVar) {
        this.a = bVar;
    }

    @Override // io.bidmachine.rendering.internal.s
    public void a(long j4, long j5, float f) {
    }

    @Override // io.bidmachine.rendering.internal.x
    public void a(String str) {
    }

    public void b() {
    }

    public void e() {
    }

    public void i() {
    }

    public void l() {
    }

    public void m() {
    }

    @Override // io.bidmachine.rendering.internal.v
    public void n() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
    }

    @Override // io.bidmachine.rendering.internal.v
    public void pause() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
    }

    public io.bidmachine.rendering.internal.event.b q() {
        return this.a;
    }

    public abstract String r();

    public void a() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        this.b.clear();
    }

    @Override // io.bidmachine.rendering.internal.v
    public void a(long j4) {
        a aVar = new a();
        this.b.add(aVar);
        aVar.a(j4);
    }
}
