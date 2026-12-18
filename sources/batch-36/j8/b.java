package j8;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: CustomGestureDetector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b {
    public int a = -1;
    public int b = 0;
    public final ScaleGestureDetector c;
    public VelocityTracker d;
    public boolean e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f110h;
    public final float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f111j;

    /* JADX INFO: compiled from: CustomGestureDetector.java */
    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        public float a;
        public float b = 0.0f;

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }

        public a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
                if (scaleFactor >= 0.0f) {
                    b.this.f111j.b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), scaleGestureDetector.getFocusX() - this.a, scaleGestureDetector.getFocusY() - this.b);
                    this.a = scaleGestureDetector.getFocusX();
                    this.b = scaleGestureDetector.getFocusY();
                    return true;
                }
                return true;
            }
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            this.a = scaleGestureDetector.getFocusX();
            this.b = scaleGestureDetector.getFocusY();
            return true;
        }
    }

    public final float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public final float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.c.isInProgress();
    }

    public boolean f(MotionEvent motionEvent) {
        try {
            this.c.onTouchEvent(motionEvent);
            return g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public b(Context context, c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f110h = viewConfiguration.getScaledTouchSlop();
        this.f111j = cVar;
        this.c = new ScaleGestureDetector(context, new a());
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        int i;
        int action = motionEvent.getAction() & 255;
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 6) {
                            int iB = l.b(motionEvent.getAction());
                            if (motionEvent.getPointerId(iB) == this.a) {
                                if (iB == 0) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                this.a = motionEvent.getPointerId(i);
                                this.f = motionEvent.getX(i);
                                this.f109g = motionEvent.getY(i);
                            }
                        }
                    } else {
                        this.a = -1;
                        VelocityTracker velocityTracker = this.d;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.d = null;
                        }
                    }
                } else {
                    float fB = b(motionEvent);
                    float fC = c(motionEvent);
                    float f = fB - this.f;
                    float f2 = fC - this.f109g;
                    if (!this.e) {
                        if (Math.sqrt((f * f) + (f2 * f2)) >= this.f110h) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.e = z;
                    }
                    if (this.e) {
                        this.f111j.a(f, f2);
                        this.f = fB;
                        this.f109g = fC;
                        VelocityTracker velocityTracker2 = this.d;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                this.a = -1;
                if (this.e && this.d != null) {
                    this.f = b(motionEvent);
                    this.f109g = c(motionEvent);
                    this.d.addMovement(motionEvent);
                    this.d.computeCurrentVelocity(1000);
                    float xVelocity = this.d.getXVelocity();
                    float yVelocity = this.d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.i) {
                        this.f111j.c(this.f, this.f109g, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker3 = this.d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.d = null;
                }
            }
        } else {
            this.a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f = b(motionEvent);
            this.f109g = c(motionEvent);
            this.e = false;
        }
        int i3 = this.a;
        if (i3 != -1) {
            i2 = i3;
        }
        this.b = motionEvent.findPointerIndex(i2);
        return true;
    }
}
