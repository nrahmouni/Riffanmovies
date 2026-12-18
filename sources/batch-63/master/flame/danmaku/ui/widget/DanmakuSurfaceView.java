package master.flame.danmaku.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import dj.c;
import dj.d;
import dj.f;
import dj.g;
import ej.k;
import java.util.LinkedList;
import java.util.Locale;
import kj.b;
import lj.a;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DanmakuSurfaceView extends SurfaceView implements f, g, SurfaceHolder.Callback {
    public c.d a;
    public SurfaceHolder b;
    public HandlerThread c;
    public c d;
    public boolean e;
    public boolean f;
    public f.a g;
    public float h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f11j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedList<Long> f14n;

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = true;
        this.l = true;
        this.f13m = 0;
        k();
    }

    public View getView() {
        return this;
    }

    public void hide() {
        this.l = false;
        c cVar = this.d;
        if (cVar == null) {
            return;
        }
        cVar.C(false);
    }

    @Override // android.view.View
    public boolean isHardwareAccelerated() {
        return false;
    }

    public synchronized Looper j(int i) {
        int i2;
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.c = null;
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
        this.c = handlerThread2;
        handlerThread2.start();
        return this.c.getLooper();
    }

    public final void k() {
        setZOrderMediaOverlay(true);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        SurfaceHolder holder = getHolder();
        this.b = holder;
        holder.addCallback(this);
        this.b.setFormat(-2);
        d.e(true, true);
        this.f11j = a.j(this);
    }

    public void n(Long l) {
        this.l = true;
        c cVar = this.d;
        if (cVar == null) {
            return;
        }
        cVar.U(l);
    }

    public final synchronized void q() {
        c cVar = this.d;
        if (cVar != null) {
            cVar.L();
            this.d = null;
        }
        HandlerThread handlerThread = this.c;
        this.c = null;
        if (handlerThread != null) {
            try {
                handlerThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            handlerThread.quit();
        }
    }

    public void show() {
        n(null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.e = true;
        Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
        if (canvasLockCanvas != null) {
            d.a(canvasLockCanvas);
            surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.e = false;
    }

    public void a(ej.c cVar) {
        c cVar2 = this.d;
        if (cVar2 != null) {
            cVar2.u(cVar);
        }
    }

    public long b() {
        if (!this.e) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long jB = b.b();
        Canvas canvasLockCanvas = this.b.lockCanvas();
        if (canvasLockCanvas != null) {
            c cVar = this.d;
            if (cVar != null) {
                ij.a.b bVarX = cVar.x(canvasLockCanvas);
                if (this.f12k) {
                    if (this.f14n == null) {
                        this.f14n = new LinkedList<>();
                    }
                    b.b();
                    d.d(canvasLockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(i()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(bVarX.r), Long.valueOf(bVarX.s)));
                }
            }
            if (this.e) {
                this.b.unlockCanvasAndPost(canvasLockCanvas);
            }
        }
        return b.b() - jB;
    }

    public boolean c() {
        c cVar = this.d;
        return cVar != null && cVar.E();
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.f;
    }

    public void f(Long l) {
        c cVar = this.d;
        if (cVar != null) {
            cVar.Q(l);
        }
    }

    public DanmakuContext getConfig() {
        c cVar = this.d;
        if (cVar == null) {
            return null;
        }
        return cVar.z();
    }

    public long getCurrentTime() {
        c cVar = this.d;
        if (cVar != null) {
            return cVar.A();
        }
        return 0L;
    }

    public k getCurrentVisibleDanmakus() {
        c cVar = this.d;
        if (cVar != null) {
            return cVar.B();
        }
        return null;
    }

    public f.a getOnDanmakuClickListener() {
        return this.g;
    }

    public float getXOff() {
        return this.h;
    }

    public float getYOff() {
        return this.i;
    }

    public void h(boolean z) {
        this.f = z;
    }

    public boolean isPaused() {
        c cVar = this.d;
        if (cVar != null) {
            return cVar.F();
        }
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.l && super.isShown();
    }

    public final void l() {
        if (this.d == null) {
            this.d = new c(j(this.f13m), this, this.l);
        }
    }

    public void o(long j2) {
        c cVar = this.d;
        if (cVar == null) {
            l();
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        this.d.obtainMessage(1, Long.valueOf(j2)).sendToTarget();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zK = this.f11j.k(motionEvent);
        return !zK ? super.onTouchEvent(motionEvent) : zK;
    }

    public void pause() {
        c cVar = this.d;
        if (cVar != null) {
            cVar.I();
        }
    }

    public void resume() {
        c cVar = this.d;
        if (cVar != null && cVar.E()) {
            this.d.P();
        } else if (this.d == null) {
            m();
        }
    }

    public void setCallback(c.d dVar) {
        this.a = dVar;
        c cVar = this.d;
        if (cVar != null) {
            cVar.R(dVar);
        }
    }

    public void setDrawingThreadType(int i) {
        this.f13m = i;
    }

    public void setOnDanmakuClickListener(f.a aVar) {
        this.g = aVar;
    }

    public void start() {
        o(0L);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        c cVar = this.d;
        if (cVar != null) {
            cVar.G(i2, i3);
        }
    }

    public void toggle() {
        if (this.e) {
            c cVar = this.d;
            if (cVar == null) {
                start();
            } else if (cVar.F()) {
                resume();
            } else {
                pause();
            }
        }
    }

    public void clear() {
        Canvas canvasLockCanvas;
        if (d() && (canvasLockCanvas = this.b.lockCanvas()) != null) {
            d.a(canvasLockCanvas);
            this.b.unlockCanvasAndPost(canvasLockCanvas);
        }
    }

    public void g(hj.a aVar, DanmakuContext danmakuContext) {
        l();
        this.d.S(danmakuContext);
        this.d.T(aVar);
        this.d.R(this.a);
        this.d.J();
    }

    public int getViewHeight() {
        return super.getHeight();
    }

    public int getViewWidth() {
        return super.getWidth();
    }

    public final float i() {
        long jB = b.b();
        this.f14n.addLast(Long.valueOf(jB));
        Long lPeekFirst = this.f14n.peekFirst();
        if (lPeekFirst == null) {
            return 0.0f;
        }
        float fLongValue = jB - lPeekFirst.longValue();
        if (this.f14n.size() > 50) {
            this.f14n.removeFirst();
        }
        if (fLongValue <= 0.0f) {
            return 0.0f;
        }
        return (this.f14n.size() * 1000) / fLongValue;
    }

    public void m() {
        p();
        start();
    }

    public void p() {
        q();
    }

    public void release() {
        p();
        LinkedList<Long> linkedList = this.f14n;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = true;
        this.l = true;
        this.f13m = 0;
        k();
    }
}
