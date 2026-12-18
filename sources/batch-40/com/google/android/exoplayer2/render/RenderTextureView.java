package com.google.android.exoplayer2.render;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import j3.t0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class RenderTextureView extends TextureView implements com.google.android.exoplayer2.render.a {
    public final String a;
    public com.google.android.exoplayer2.render.a.a b;
    public g4.a c;
    public SurfaceTexture d;
    public boolean e;
    public Surface f;

    public static final class b implements com.google.android.exoplayer2.render.a.b {
        public WeakReference<Surface> a;
        public WeakReference<RenderTextureView> b;

        public RenderTextureView b() {
            WeakReference<RenderTextureView> weakReference = this.b;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        public b(RenderTextureView renderTextureView, SurfaceTexture surfaceTexture) {
            this.b = new WeakReference<>(renderTextureView);
            this.a = new WeakReference<>(new Surface(surfaceTexture));
        }

        public void a(t0 t0Var) {
            boolean zA;
            RenderTextureView renderTextureViewB = b();
            if (t0Var != null && this.a != null && renderTextureViewB != null) {
                SurfaceTexture ownSurfaceTexture = renderTextureViewB.getOwnSurfaceTexture();
                SurfaceTexture surfaceTexture = renderTextureViewB.getSurfaceTexture();
                boolean z = false;
                if (ownSurfaceTexture != null && Build.VERSION.SDK_INT >= 26) {
                    zA = g4.b.a(ownSurfaceTexture);
                } else {
                    zA = false;
                }
                if (ownSurfaceTexture != null && !zA) {
                    z = true;
                }
                if (renderTextureViewB.g() && z) {
                    if (!ownSurfaceTexture.equals(surfaceTexture)) {
                        renderTextureViewB.setSurfaceTexture(ownSurfaceTexture);
                        Log.d("RenderTextureView", "****setSurfaceTexture****");
                        return;
                    }
                    Surface surface = renderTextureViewB.getSurface();
                    if (surface != null) {
                        surface.release();
                    }
                    Surface surface2 = new Surface(ownSurfaceTexture);
                    t0Var.W(surface2);
                    renderTextureViewB.setSurface(surface2);
                    Log.d("RenderTextureView", "****bindSurface****");
                    return;
                }
                Surface surface3 = this.a.get();
                if (surface3 != null) {
                    t0Var.W(surface3);
                    renderTextureViewB.setSurface(surface3);
                    Log.d("RenderTextureView", "****bindSurface****");
                }
            }
        }
    }

    public class c implements TextureView.SurfaceTextureListener {
        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            Log.d("RenderTextureView", "<---onSurfaceTextureAvailable---> : width = " + i + " height = " + i2);
            if (RenderTextureView.this.b != null) {
                RenderTextureView.this.b.a(new b(RenderTextureView.this, surfaceTexture), i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Log.d("RenderTextureView", "***onSurfaceTextureDestroyed***");
            if (RenderTextureView.this.b != null) {
                RenderTextureView.this.b.c(new b(RenderTextureView.this, surfaceTexture));
            }
            return !RenderTextureView.this.e;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            Log.d("RenderTextureView", "onSurfaceTextureSizeChanged : width = " + i + " height = " + i2);
            if (RenderTextureView.this.b != null) {
                RenderTextureView.this.b.b(new b(RenderTextureView.this, surfaceTexture), 0, i, i2);
            }
        }
    }

    public RenderTextureView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    public View getRenderView() {
        return this;
    }

    public RenderTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "RenderTextureView";
        this.c = new g4.a();
        setSurfaceTextureListener(new c());
        a(getMeasuredWidth(), getMeasuredHeight());
    }

    public void a(int i, int i2) {
        Log.d("RenderTextureView", "onUpdateVideoSize : videoWidth = " + i + " videoHeight = " + i2);
        this.c.j(i, i2);
        requestLayout();
    }

    public void b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.c.i(i, i2);
        requestLayout();
    }

    public void c(int i) {
        this.c.f(i);
        requestLayout();
    }

    public void d(int i) {
        this.c.b(i, this);
    }

    public boolean g() {
        return this.e;
    }

    public SurfaceTexture getOwnSurfaceTexture() {
        return this.d;
    }

    public int getResizeMode() {
        return this.c.e();
    }

    public Surface getSurface() {
        return this.f;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.c.a(i, i2);
        setMeasuredDimension(this.c.d(), this.c.c());
    }

    public void setPixelWidthHeightRatio(float f) {
        this.c.g(f);
    }

    public void setRenderCallback(com.google.android.exoplayer2.render.a.a aVar) {
        this.b = aVar;
    }

    public void setSurface(Surface surface) {
        this.f = surface;
    }

    public void setTakeOverSurfaceTexture(boolean z) {
        this.e = z;
    }

    public void setVideoRotation(int i) {
        this.c.h(i);
        setRotation(i);
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d("RenderTextureView", "onTextureViewAttachedToWindow");
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d("RenderTextureView", "onTextureViewDetachedFromWindow");
    }
}
