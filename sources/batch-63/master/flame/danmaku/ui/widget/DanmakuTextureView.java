package master.flame.danmaku.ui.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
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
import sg.bigo.ads.api.AdTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@SuppressLint({"NewApi"})
public class DanmakuTextureView extends TextureView implements f, g, TextureView.SurfaceTextureListener {
    public c.d a;
    public HandlerThread b;
    public c c;
    public boolean d;
    public boolean e;
    public f.a f;
    public float g;
    public float h;
    public a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinkedList<Long> f17m;

    public DanmakuTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = true;
        this.f16k = true;
        this.l = 0;
        k();
    }

    public synchronized long b() {
        if (!this.d) {
            return 0L;
        }
        long jB = b.b();
        if (!isShown()) {
            return -1L;
        }
        Canvas canvasLockCanvas = lockCanvas();
        if (canvasLockCanvas != null) {
            c cVar = this.c;
            if (cVar != null) {
                ij.a.b bVarX = cVar.x(canvasLockCanvas);
                if (this.f15j) {
                    if (this.f17m == null) {
                        this.f17m = new LinkedList<>();
                    }
                    b.b();
                    d.d(canvasLockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(i()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(bVarX.r), Long.valueOf(bVarX.s)));
                }
            }
            if (this.d) {
                unlockCanvasAndPost(canvasLockCanvas);
            }
        }
        return b.b() - jB;
    }

    public synchronized void clear() {
        if (d()) {
            Canvas canvasLockCanvas = lockCanvas();
            if (canvasLockCanvas != null) {
                d.a(canvasLockCanvas);
                unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    public View getView() {
        return this;
    }

    public void hide() {
        this.f16k = false;
        c cVar = this.c;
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

    @TargetApi(AdTag.NATIVE_AD_VIEW)
    public final void k() {
        setLayerType(2, null);
        setOpaque(false);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        setSurfaceTextureListener(this);
        d.e(true, true);
        this.i = a.j(this);
    }

    public void n(Long l) {
        this.f16k = true;
        c cVar = this.c;
        if (cVar == null) {
            return;
        }
        cVar.U(l);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.d = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public synchronized boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.d = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final synchronized void q() {
        c cVar = this.c;
        if (cVar != null) {
            cVar.L();
            this.c = null;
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

    public void show() {
        n(null);
    }

    public void a(ej.c cVar) {
        c cVar2 = this.c;
        if (cVar2 != null) {
            cVar2.u(cVar);
        }
    }

    public boolean c() {
        c cVar = this.c;
        return cVar != null && cVar.E();
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public void f(Long l) {
        c cVar = this.c;
        if (cVar != null) {
            cVar.Q(l);
        }
    }

    public DanmakuContext getConfig() {
        c cVar = this.c;
        if (cVar == null) {
            return null;
        }
        return cVar.z();
    }

    public long getCurrentTime() {
        c cVar = this.c;
        if (cVar != null) {
            return cVar.A();
        }
        return 0L;
    }

    public k getCurrentVisibleDanmakus() {
        c cVar = this.c;
        if (cVar != null) {
            return cVar.B();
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
        c cVar = this.c;
        if (cVar != null) {
            return cVar.F();
        }
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.f16k && super.isShown();
    }

    public final void l() {
        if (this.c == null) {
            this.c = new c(j(this.l), this, this.f16k);
        }
    }

    public void o(long j2) {
        c cVar = this.c;
        if (cVar == null) {
            l();
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        this.c.obtainMessage(1, Long.valueOf(j2)).sendToTarget();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        c cVar = this.c;
        if (cVar != null) {
            cVar.G(i, i2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zK = this.i.k(motionEvent);
        return !zK ? super.onTouchEvent(motionEvent) : zK;
    }

    public void pause() {
        c cVar = this.c;
        if (cVar != null) {
            cVar.I();
        }
    }

    public void resume() {
        c cVar = this.c;
        if (cVar != null && cVar.E()) {
            this.c.P();
        } else if (this.c == null) {
            m();
        }
    }

    public void setCallback(c.d dVar) {
        this.a = dVar;
        c cVar = this.c;
        if (cVar != null) {
            cVar.R(dVar);
        }
    }

    public void setDrawingThreadType(int i) {
        this.l = i;
    }

    public void setOnDanmakuClickListener(f.a aVar) {
        this.f = aVar;
    }

    public void start() {
        o(0L);
    }

    public void toggle() {
        if (this.d) {
            c cVar = this.c;
            if (cVar == null) {
                start();
            } else if (cVar.F()) {
                resume();
            } else {
                pause();
            }
        }
    }

    public void g(hj.a aVar, DanmakuContext danmakuContext) {
        l();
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

    public final float i() {
        long jB = b.b();
        this.f17m.addLast(Long.valueOf(jB));
        Long lPeekFirst = this.f17m.peekFirst();
        if (lPeekFirst == null) {
            return 0.0f;
        }
        float fLongValue = jB - lPeekFirst.longValue();
        if (this.f17m.size() > 50) {
            this.f17m.removeFirst();
        }
        if (fLongValue <= 0.0f) {
            return 0.0f;
        }
        return (this.f17m.size() * 1000) / fLongValue;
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
        LinkedList<Long> linkedList = this.f17m;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = true;
        this.f16k = true;
        this.l = 0;
        k();
    }
}
