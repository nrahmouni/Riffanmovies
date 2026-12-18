package j8;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: compiled from: PhotoViewAttacher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class k implements View.OnTouchListener, View.OnLayoutChangeListener {
    public float B;
    public final j8.c E;
    public final ImageView h;
    public GestureDetector i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j8.b f11j;
    public j8.d p;
    public j8.f q;
    public j8.e r;
    public j s;
    public View.OnClickListener t;
    public View.OnLongClickListener u;
    public g v;
    public h w;
    public i x;
    public f y;
    public Interpolator a = new AccelerateDecelerateInterpolator();
    public int b = 200;
    public float c = 1.0f;
    public float d = 1.75f;
    public float e = 3.0f;
    public boolean f = true;
    public boolean g = false;
    public final Matrix k = new Matrix();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f12l = new Matrix();
    public final Matrix m = new Matrix();
    public final RectF n = new RectF();
    public final float[] o = new float[9];
    public int z = 2;
    public int A = 2;
    public boolean C = true;
    public ImageView.ScaleType D = ImageView.ScaleType.FIT_CENTER;

    /* JADX INFO: compiled from: PhotoViewAttacher.java */
    public class a implements j8.c {
        @Override // j8.c
        public void d(float f, float f2, float f3) {
            b(f, f2, f3, 0.0f, 0.0f);
        }

        public a() {
        }

        @Override // j8.c
        public void a(float f, float f2) {
            if (k.this.f11j.e()) {
                return;
            }
            if (k.this.x != null) {
                k.this.x.a(f, f2);
            }
            k.this.m.postTranslate(f, f2);
            k.this.z();
            ViewParent parent = k.this.h.getParent();
            if (!k.this.f || k.this.f11j.e() || k.this.g) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((k.this.z == 2 || ((k.this.z == 0 && f >= 1.0f) || ((k.this.z == 1 && f <= -1.0f) || ((k.this.A == 0 && f2 >= 1.0f) || (k.this.A == 1 && f2 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // j8.c
        public void b(float f, float f2, float f3, float f4, float f5) {
            if (k.this.K() < k.this.e || f < 1.0f) {
                if (k.this.v != null) {
                    k.this.v.a(f, f2, f3);
                }
                k.this.m.postScale(f, f, f2, f3);
                k.this.m.postTranslate(f4, f5);
                k.this.z();
            }
        }

        @Override // j8.c
        public void c(float f, float f2, float f3, float f4) {
            k kVar = k.this;
            kVar.y = kVar.new f(kVar.h.getContext());
            f fVar = k.this.y;
            k kVar2 = k.this;
            int iG = kVar2.G(kVar2.h);
            k kVar3 = k.this;
            fVar.c(iG, kVar3.F(kVar3.h), (int) f3, (int) f4);
            k.this.h.post(k.this.y);
        }
    }

    /* JADX INFO: compiled from: PhotoViewAttacher.java */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (k.this.w == null || k.this.K() > 1.0f || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1) {
                return false;
            }
            return k.this.w.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (k.this.u != null) {
                k.this.u.onLongClick(k.this.h);
            }
        }
    }

    /* JADX INFO: compiled from: PhotoViewAttacher.java */
    public class c implements GestureDetector.OnDoubleTapListener {
        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fK = k.this.K();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (fK < k.this.I()) {
                    k kVar = k.this;
                    kVar.g0(kVar.I(), x, y, true);
                } else if (fK < k.this.I() || fK >= k.this.H()) {
                    k kVar2 = k.this;
                    kVar2.g0(kVar2.J(), x, y, true);
                } else {
                    k kVar3 = k.this;
                    kVar3.g0(kVar3.H(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (k.this.t != null) {
                k.this.t.onClick(k.this.h);
            }
            RectF rectFB = k.this.B();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (k.this.s != null) {
                k.this.s.a(k.this.h, x, y);
            }
            if (rectFB == null) {
                return false;
            }
            if (!rectFB.contains(x, y)) {
                if (k.this.r == null) {
                    return false;
                }
                k.this.r.a(k.this.h);
                return false;
            }
            float fWidth = (x - rectFB.left) / rectFB.width();
            float fHeight = (y - rectFB.top) / rectFB.height();
            if (k.this.q == null) {
                return true;
            }
            k.this.q.a(k.this.h, fWidth, fHeight);
            return true;
        }
    }

    /* JADX INFO: compiled from: PhotoViewAttacher.java */
    public class e implements Runnable {
        public final float a;
        public final float b;
        public final long c = System.currentTimeMillis();
        public final float d;
        public final float e;

        public e(float f, float f2, float f3, float f4) {
            this.a = f3;
            this.b = f4;
            this.d = f;
            this.e = f2;
        }

        public final float a() {
            return k.this.a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / k.this.b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = a();
            float f = this.d;
            k.this.E.d((f + ((this.e - f) * fA)) / k.this.K(), this.a, this.b);
            if (fA < 1.0f) {
                j8.a.a(k.this.h, this);
            }
        }
    }

    /* JADX INFO: compiled from: PhotoViewAttacher.java */
    public class f implements Runnable {
        public final OverScroller a;
        public int b;
        public int c;

        public void c(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF rectFB = k.this.B();
            if (rectFB == null) {
                return;
            }
            int iRound3 = Math.round(-rectFB.left);
            float f = i;
            if (f < rectFB.width()) {
                iRound = Math.round(rectFB.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-rectFB.top);
            float f2 = i2;
            if (f2 < rectFB.height()) {
                iRound2 = Math.round(rectFB.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.b = iRound3;
            this.c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.a.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        public f(Context context) {
            this.a = new OverScroller(context);
        }

        public void a() {
            this.a.forceFinished(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a.isFinished() && this.a.computeScrollOffset()) {
                int currX = this.a.getCurrX();
                int currY = this.a.getCurrY();
                k.this.m.postTranslate(this.b - currX, this.c - currY);
                k.this.z();
                this.b = currX;
                this.c = currY;
                j8.a.a(k.this.h, this);
            }
        }
    }

    public void f0(float f2) {
        h0(f2, false);
    }

    /* JADX INFO: compiled from: PhotoViewAttacher.java */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final RectF C(Matrix matrix) {
        Drawable drawable = this.h.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.n.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.n);
        return this.n;
    }

    public final Matrix D() {
        this.f12l.set(this.k);
        this.f12l.postConcat(this.m);
        return this.f12l;
    }

    public Matrix E() {
        return this.f12l;
    }

    public float H() {
        return this.e;
    }

    public float I() {
        return this.d;
    }

    public float J() {
        return this.c;
    }

    public float K() {
        return (float) Math.sqrt(((float) Math.pow(M(this.m, 0), 2.0d)) + ((float) Math.pow(M(this.m, 3), 2.0d)));
    }

    public ImageView.ScaleType L() {
        return this.D;
    }

    public final float M(Matrix matrix, int i) {
        matrix.getValues(this.o);
        return this.o[i];
    }

    public final void N() {
        this.m.reset();
        d0(this.B);
        P(D());
        A();
    }

    public void O(boolean z) {
        this.f = z;
    }

    public final void P(Matrix matrix) {
        RectF rectFC;
        this.h.setImageMatrix(matrix);
        if (this.p == null || (rectFC = C(matrix)) == null) {
            return;
        }
        this.p.a(rectFC);
    }

    public void Q(float f2) {
        l.a(this.c, this.d, f2);
        this.e = f2;
    }

    public void R(float f2) {
        l.a(this.c, f2, this.e);
        this.d = f2;
    }

    public void S(float f2) {
        l.a(f2, this.d, this.e);
        this.c = f2;
    }

    public void T(View.OnClickListener onClickListener) {
        this.t = onClickListener;
    }

    public void U(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.i.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void V(View.OnLongClickListener onLongClickListener) {
        this.u = onLongClickListener;
    }

    public void W(j8.d dVar) {
        this.p = dVar;
    }

    public void X(j8.e eVar) {
        this.r = eVar;
    }

    public void Y(j8.f fVar) {
        this.q = fVar;
    }

    public void Z(g gVar) {
        this.v = gVar;
    }

    public void a0(h hVar) {
        this.w = hVar;
    }

    public void b0(i iVar) {
        this.x = iVar;
    }

    public void c0(j jVar) {
        this.s = jVar;
    }

    public void d0(float f2) {
        this.m.postRotate(f2 % 360.0f);
        z();
    }

    public void e0(float f2) {
        this.m.setRotate(f2 % 360.0f);
        z();
    }

    public void g0(float f2, float f3, float f4, boolean z) {
        if (f2 < this.c || f2 > this.e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.h.post(new e(K(), f2, f3, f4));
        } else {
            this.m.setScale(f2, f2, f3, f4);
            z();
        }
    }

    public void h0(float f2, boolean z) {
        g0(f2, this.h.getRight() / 2, this.h.getBottom() / 2, z);
    }

    public void j0(int i) {
        this.b = i;
    }

    public void k0(boolean z) {
        this.C = z;
        update();
    }

    public final void l0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fG = G(this.h);
        float F = F(this.h);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.k.reset();
        float f2 = intrinsicWidth;
        float f3 = fG / f2;
        float f4 = intrinsicHeight;
        float f5 = F / f4;
        ImageView.ScaleType scaleType = this.D;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.k.postTranslate((fG - f2) / 2.0f, (F - f4) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f3, f5);
            this.k.postScale(fMax, fMax);
            this.k.postTranslate((fG - (f2 * fMax)) / 2.0f, (F - (f4 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f3, f5));
            this.k.postScale(fMin, fMin);
            this.k.postTranslate((fG - (f2 * fMin)) / 2.0f, (F - (f4 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
            RectF rectF2 = new RectF(0.0f, 0.0f, fG, F);
            if (((int) this.B) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f4, f2);
            }
            int i = d.a[this.D.ordinal()];
            if (i == 1) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        N();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        l0(this.h.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f */
    /* JADX WARN: Code duplicated, block: B:35:0x009b */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2 */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        j8.b bVar;
        boolean z2;
        GestureDetector gestureDetector;
        boolean zE;
        boolean zD;
        boolean z3;
        boolean z4;
        RectF rectFB;
        boolean z5 = false;
        if (!this.C || !l.c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (K() < this.c) {
                    RectF rectFB2 = B();
                    if (rectFB2 != null) {
                        view.post(new e(K(), this.c, rectFB2.centerX(), rectFB2.centerY()));
                        z = true;
                    }
                } else if (K() > this.e && (rectFB = B()) != null) {
                    view.post(new e(K(), this.e, rectFB.centerX(), rectFB.centerY()));
                    z = true;
                }
            }
            bVar = this.f11j;
            if (bVar != null) {
                zE = bVar.e();
                zD = this.f11j.d();
                boolean zF = this.f11j.f(motionEvent);
                if (!zE || this.f11j.e()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!zD || this.f11j.d()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z3 && z4) {
                    z5 = true;
                }
                this.g = z5;
                z2 = zF;
            } else {
                z2 = z;
            }
            gestureDetector = this.i;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        y();
        z = false;
        bVar = this.f11j;
        if (bVar != null) {
            zE = bVar.e();
            zD = this.f11j.d();
            boolean zF2 = this.f11j.f(motionEvent);
            if (zE) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (zD) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z3) {
                z5 = true;
            }
            this.g = z5;
            z2 = zF2;
        } else {
            z2 = z;
        }
        gestureDetector = this.i;
        return gestureDetector == null ? z2 : z2;
    }

    public void update() {
        if (this.C) {
            l0(this.h.getDrawable());
        } else {
            N();
        }
    }

    public final void y() {
        f fVar = this.y;
        if (fVar != null) {
            fVar.a();
            this.y = null;
        }
    }

    public k(ImageView imageView) {
        a aVar = new a();
        this.E = aVar;
        this.h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.B = 0.0f;
        this.f11j = new j8.b(imageView.getContext(), aVar);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    public final boolean A() {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF rectFC = C(D());
        if (rectFC == null) {
            return false;
        }
        float fHeight = rectFC.height();
        float fWidth = rectFC.width();
        float F = F(this.h);
        float f7 = 0.0f;
        if (fHeight <= F) {
            int i = d.a[this.D.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f5 = (F - fHeight) / 2.0f;
                    f6 = rectFC.top;
                } else {
                    f5 = F - fHeight;
                    f6 = rectFC.top;
                }
                f2 = f5 - f6;
            } else {
                f2 = -rectFC.top;
            }
            this.A = 2;
        } else {
            float f8 = rectFC.top;
            if (f8 > 0.0f) {
                this.A = 0;
                f2 = -f8;
            } else {
                float f9 = rectFC.bottom;
                if (f9 < F) {
                    this.A = 1;
                    f2 = F - f9;
                } else {
                    this.A = -1;
                    f2 = 0.0f;
                }
            }
        }
        float fG = G(this.h);
        if (fWidth <= fG) {
            int i2 = d.a[this.D.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (fG - fWidth) / 2.0f;
                    f4 = rectFC.left;
                } else {
                    f3 = fG - fWidth;
                    f4 = rectFC.left;
                }
                f7 = f3 - f4;
            } else {
                f7 = -rectFC.left;
            }
            this.z = 2;
        } else {
            float f10 = rectFC.left;
            if (f10 > 0.0f) {
                this.z = 0;
                f7 = -f10;
            } else {
                float f11 = rectFC.right;
                if (f11 < fG) {
                    f7 = fG - f11;
                    this.z = 1;
                } else {
                    this.z = -1;
                }
            }
        }
        this.m.postTranslate(f7, f2);
        return true;
    }

    public RectF B() {
        A();
        return C(D());
    }

    public final int F(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final int G(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public void i0(ImageView.ScaleType scaleType) {
        if (l.d(scaleType) && scaleType != this.D) {
            this.D = scaleType;
            update();
        }
    }

    public final void z() {
        if (A()) {
            P(D());
        }
    }
}
