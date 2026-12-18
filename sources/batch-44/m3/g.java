package m3;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.text.Cue;
import java.lang.Exception;
import java.util.ArrayDeque;
import m3.e;
import m3.f;

/* JADX INFO: compiled from: SimpleDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class g<I extends e, O extends f, E extends Exception> implements c<I, O, E> {
    public final Thread a;
    public final Object b = new Object();
    public final ArrayDeque<I> c = new ArrayDeque<>();
    public final ArrayDeque<O> d = new ArrayDeque<>();
    public final I[] e;
    public final O[] f;
    public int g;
    public int h;
    public I i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E f14j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15l;
    public int m;

    /* JADX INFO: compiled from: SimpleDecoder.java */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            g.this.p();
        }
    }

    public abstract I c();

    public abstract O d();

    public abstract E e(Throwable th);

    @Nullable
    public abstract E f(I i, O o, boolean z);

    public final boolean b() {
        return !this.c.isEmpty() && this.h > 0;
    }

    @Override // m3.c
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            I i = this.i;
            if (i != null) {
                m(i);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                m(this.c.removeFirst());
            }
            while (!this.d.isEmpty()) {
                this.d.removeFirst().release();
            }
            this.f14j = null;
        }
    }

    public final boolean g() throws InterruptedException {
        E e;
        synchronized (this.b) {
            while (!this.f15l && !b()) {
                this.b.wait();
            }
            if (this.f15l) {
                return false;
            }
            I iRemoveFirst = this.c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (iRemoveFirst.isEndOfStream()) {
                o.addFlag(4);
            } else {
                if (iRemoveFirst.isDecodeOnly()) {
                    o.addFlag(Cue.TYPE_UNSET);
                }
                try {
                    e = (E) f(iRemoveFirst, o, z);
                } catch (OutOfMemoryError e2) {
                    e = (E) e(e2);
                } catch (RuntimeException e3) {
                    e = (E) e(e3);
                }
                if (e != null) {
                    synchronized (this.b) {
                        this.f14j = e;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    o.release();
                } else if (o.isDecodeOnly()) {
                    this.m++;
                    o.release();
                } else {
                    o.skippedOutputBufferCount = this.m;
                    this.m = 0;
                    this.d.addLast(o);
                }
                m(iRemoveFirst);
            }
            return true;
        }
    }

    @Override // m3.c
    @Nullable
    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public final I dequeueInputBuffer() throws Exception {
        I i;
        synchronized (this.b) {
            k();
            e5.a.f(this.i == null);
            int i2 = this.g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.e;
                int i3 = i2 - 1;
                this.g = i3;
                i = iArr[i3];
            }
            this.i = i;
        }
        return i;
    }

    @Override // m3.c
    @Nullable
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public final O dequeueOutputBuffer() throws Exception {
        synchronized (this.b) {
            k();
            if (this.d.isEmpty()) {
                return null;
            }
            return this.d.removeFirst();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Exception */
    public final void k() throws Exception {
        E e = this.f14j;
        if (e != null) {
            throw e;
        }
    }

    @Override // m3.c
    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public final void queueInputBuffer(I i) throws Exception {
        synchronized (this.b) {
            k();
            e5.a.a(i == this.i);
            this.c.addLast(i);
            j();
            this.i = null;
        }
    }

    @CallSuper
    public void n(O o) {
        synchronized (this.b) {
            o(o);
            j();
        }
    }

    public final void q(int i) {
        e5.a.f(this.g == this.e.length);
        for (I i2 : this.e) {
            i2.b(i);
        }
    }

    @Override // m3.c
    @CallSuper
    public void release() {
        synchronized (this.b) {
            this.f15l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public g(I[] iArr, O[] oArr) {
        this.e = iArr;
        this.g = iArr.length;
        for (int i = 0; i < this.g; i++) {
            ((I[]) this.e)[i] = c();
        }
        this.f = oArr;
        this.h = oArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            ((O[]) this.f)[i2] = d();
        }
        a aVar = new a();
        this.a = aVar;
        aVar.start();
    }

    public final void j() {
        if (b()) {
            this.b.notify();
        }
    }

    public final void m(I i) {
        i.clear();
        I[] iArr = this.e;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
    }

    public final void o(O o) {
        o.clear();
        O[] oArr = this.f;
        int i = this.h;
        this.h = i + 1;
        oArr[i] = o;
    }

    public final void p() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (g());
    }
}
