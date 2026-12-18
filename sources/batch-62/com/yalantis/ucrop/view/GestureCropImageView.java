package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import sc.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class GestureCropImageView extends CropImageView {
    public ScaleGestureDetector D;
    public h E;
    public GestureDetector F;
    public float G;
    public float H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;

    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.A(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f3) {
            GestureCropImageView.this.i(-f, -f3);
            return true;
        }
    }

    public class c extends h.b {
        public c() {
        }

        public boolean a(h hVar) {
            GestureCropImageView.this.g(hVar.c(), GestureCropImageView.this.G, GestureCropImageView.this.H);
            return true;
        }
    }

    public class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.h(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.G, GestureCropImageView.this.H);
            return true;
        }
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.I = true;
        this.J = true;
        this.K = true;
        this.L = 5;
    }

    public final void H() {
        this.F = new GestureDetector(getContext(), new b(), null, true);
        this.D = new ScaleGestureDetector(getContext(), new d());
        this.E = new h(new c());
    }

    public int getDoubleTapScaleSteps() {
        return this.L;
    }

    public void setDoubleTapScaleSteps(int i2) {
        this.L = i2;
    }

    public void setGestureEnabled(boolean z) {
        this.K = z;
    }

    public void setRotateEnabled(boolean z) {
        this.I = z;
    }

    public void setScaleEnabled(boolean z) {
        this.J = z;
    }

    public void e() {
        super.e();
        H();
    }

    public float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.L));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            s();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.G = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.H = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        if (this.K) {
            this.F.onTouchEvent(motionEvent);
        }
        if (this.J) {
            this.D.onTouchEvent(motionEvent);
        }
        if (this.I) {
            this.E.d(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            y();
        }
        return true;
    }
}
