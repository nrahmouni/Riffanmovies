package master.flame.danmaku.ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import dj.c;
import dj.d;
import dj.f;
import dj.g;
import ej.k;
import java.util.LinkedList;
import java.util.Locale;
import kj.b;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import sg.bigo.ads.api.AdError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class DanmakuView extends View implements f, g {
    public c.d a;
    public HandlerThread b;
    public volatile c c;
    public boolean d;
    public boolean e;
    public f.a f;
    public float g;
    public float h;
    public lj.a i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8l;
    public Object m;
    public boolean n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9p;
    public LinkedList<Long> q;
    public boolean r;
    public int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f10t;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = DanmakuView.this.c;
            if (cVar == null) {
                return;
            }
            DanmakuView.j(DanmakuView.this);
            if (DanmakuView.this.s > 4 || DanmakuView.super.isShown()) {
                cVar.P();
            } else {
                cVar.postDelayed(this, DanmakuView.this.s * 100);
            }
        }
    }

    public DanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = true;
        this.k = true;
        this.f8l = 0;
        this.m = new Object();
        this.n = false;
        this.o = false;
        this.s = 0;
        this.f10t = new a();
        n();
    }

    public View getView() {
        return this;
    }

    public void hide() {
        this.k = false;
        if (this.c == null) {
            return;
        }
        this.c.C(false);
    }

    public synchronized Looper m(int i) {
        int i2;
        HandlerThread handlerThread = this.b;
        if (handlerThread != null) {
            handlerThread.quit();
            this.b = null;
        }
        if (i == 1) {
            return Looper.getMainLooper();
        }
        if (i != 2) {
            i2 = i != 3 ? 0 : 19;
        } else {
            i2 = -8;
        }
        HandlerThread handlerThread2 = new HandlerThread("DFM Handler Thread #" + i2, i2);
        this.b = handlerThread2;
        handlerThread2.start();
        return this.b.getLooper();
    }

    public final void p() {
        this.r = true;
        o();
    }

    @SuppressLint({"NewApi"})
    public final void q() {
        this.o = true;
        postInvalidateOnAnimation();
    }

    public void show() {
        t(null);
    }

    public void t(Long l4) {
        this.k = true;
        this.r = false;
        if (this.c == null) {
            return;
        }
        this.c.U(l4);
    }

    public final synchronized void w() {
        if (this.c == null) {
            return;
        }
        c cVar = this.c;
        this.c = null;
        x();
        if (cVar != null) {
            cVar.L();
        }
        HandlerThread handlerThread = this.b;
        this.b = null;
        if (handlerThread != null) {
            try {
                handlerThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            handlerThread.quit();
        }
    }

    public static /* synthetic */ int j(DanmakuView danmakuView) {
        int i = danmakuView.s;
        danmakuView.s = i + 1;
        return i;
    }

    public void a(ej.c cVar) {
        if (this.c != null) {
            this.c.u(cVar);
        }
    }

    public long b() {
        if (!this.d) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long jB = b.b();
        o();
        return b.b() - jB;
    }

    public boolean c() {
        return this.c != null && this.c.E();
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public void f(Long l4) {
        if (this.c != null) {
            this.c.Q(l4);
        }
    }

    public DanmakuContext getConfig() {
        if (this.c == null) {
            return null;
        }
        return this.c.z();
    }

    public long getCurrentTime() {
        if (this.c != null) {
            return this.c.A();
        }
        return 0L;
    }

    public k getCurrentVisibleDanmakus() {
        if (this.c != null) {
            return this.c.B();
        }
        return null;
    }

    public f.a getOnDanmakuClickListener() {
        return this.f;
    }

    public float getXOff() {
        return this.g;
    }

    public float getYOff() {
        return this.h;
    }

    public void h(boolean z) {
        this.e = z;
    }

    public boolean isPaused() {
        if (this.c != null) {
            return this.c.F();
        }
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.k && super.isShown();
    }

    public void o() {
        if (this.k) {
            q();
            synchronized (this.m) {
                while (!this.n && this.c != null) {
                    try {
                        this.m.wait(200L);
                    } catch (InterruptedException unused) {
                        if (!this.k || this.c == null || this.c.F()) {
                            break;
                            break;
                            break;
                        }
                        Thread.currentThread().interrupt();
                        this.n = false;
                    }
                }
                this.n = false;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.k && !this.o) {
            super.onDraw(canvas);
            return;
        }
        if (this.r) {
            d.a(canvas);
            this.r = false;
        } else if (this.c != null) {
            ij.a.b bVarX = this.c.x(canvas);
            if (this.j) {
                if (this.q == null) {
                    this.q = new LinkedList<>();
                }
                d.d(canvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(l()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(bVarX.r), Long.valueOf(bVarX.s)));
            }
        }
        this.o = false;
        x();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zK = this.i.k(motionEvent);
        return !zK ? super.onTouchEvent(motionEvent) : zK;
    }

    public void pause() {
        if (this.c != null) {
            this.c.removeCallbacks(this.f10t);
            this.c.I();
        }
    }

    public final void r() {
        if (this.c == null) {
            this.c = new c(m(this.f8l), this, this.k);
        }
    }

    public void resume() {
        if (this.c != null && this.c.E()) {
            this.s = 0;
            this.c.post(this.f10t);
        } else if (this.c == null) {
            s();
        }
    }

    public void setCallback(c.d dVar) {
        this.a = dVar;
        if (this.c != null) {
            this.c.R(dVar);
        }
    }

    public void setDrawingThreadType(int i) {
        this.f8l = i;
    }

    public void setOnDanmakuClickListener(f.a aVar) {
        this.f = aVar;
    }

    public void start() {
        u(0L);
    }

    public void toggle() {
        if (this.d) {
            if (this.c == null) {
                start();
            } else if (this.c.F()) {
                resume();
            } else {
                pause();
            }
        }
    }

    public void u(long j) {
        c cVar = this.c;
        if (cVar == null) {
            r();
            cVar = this.c;
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        if (cVar != null) {
            cVar.obtainMessage(1, Long.valueOf(j)).sendToTarget();
        }
    }

    public final void x() {
        synchronized (this.m) {
            this.n = true;
            this.m.notifyAll();
        }
    }

    public void clear() {
        if (!d()) {
            return;
        }
        if (this.k && Thread.currentThread().getId() != this.f9p) {
            p();
        } else {
            this.r = true;
            q();
        }
    }

    public void g(hj.a aVar, DanmakuContext danmakuContext) {
        r();
        this.c.S(danmakuContext);
        this.c.T(aVar);
        this.c.R(this.a);
        this.c.J();
    }

    public int getViewHeight() {
        return super.getHeight();
    }

    public int getViewWidth() {
        return super.getWidth();
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public boolean isHardwareAccelerated() {
        return super.isHardwareAccelerated();
    }

    public final float l() {
        long jB = b.b();
        this.q.addLast(Long.valueOf(jB));
        Long lPeekFirst = this.q.peekFirst();
        if (lPeekFirst == null) {
            return 0.0f;
        }
        float fLongValue = jB - lPeekFirst.longValue();
        if (this.q.size() > 50) {
            this.q.removeFirst();
        }
        if (fLongValue <= 0.0f) {
            return 0.0f;
        }
        return (this.q.size() * AdError.ERROR_CODE_UNINITIALIZED) / fLongValue;
    }

    public final void n() {
        this.f9p = Thread.currentThread().getId();
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        d.e(true, false);
        this.i = lj.a.j(this);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c != null) {
            this.c.G(i3 - i, i4 - i2);
        }
        this.d = true;
    }

    public void release() {
        v();
        LinkedList<Long> linkedList = this.q;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    public void s() {
        v();
        start();
    }

    public void v() {
        w();
    }

    public DanmakuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = true;
        this.k = true;
        this.f8l = 0;
        this.m = new Object();
        this.n = false;
        this.o = false;
        this.s = 0;
        this.f10t = new a();
        n();
    }
}
