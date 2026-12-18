package sg.bigo.ads.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.media3.database.VersionTable;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ViewFlow extends sg.bigo.ads.common.view.a {
    private static final Interpolator s = new Interpolator() { // from class: sg.bigo.ads.common.view.ViewFlow.1
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private float A;
    private float B;
    private int C;
    private VelocityTracker D;
    private int E;
    private int F;
    private int G;
    private int H;
    private boolean I;
    private final Runnable J;
    private int K;
    private boolean L;
    private boolean M;
    public int a;
    public int b;
    public int c;
    public int d;
    public View e;
    public View f;
    public boolean g;
    public boolean h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f37j;
    private final a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38l;
    private int m;
    private int n;
    private d o;
    private d p;
    private p q;
    private boolean r;
    private Scroller t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;
    private float y;
    private float z;

    public static class a implements c {
        public c a;
        public int b;
        private final ViewFlow c;

        private a(ViewFlow viewFlow) {
            this.b = 0;
            this.c = viewFlow;
        }

        public /* synthetic */ a(ViewFlow viewFlow, byte b) {
            this(viewFlow);
        }

        @Override // sg.bigo.ads.common.view.ViewFlow.c
        public final void a(final int i) {
            this.c.post(new Runnable() { // from class: sg.bigo.ads.common.view.ViewFlow.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = a.this;
                    int i2 = aVar.b;
                    int i3 = i;
                    if (i2 == i3) {
                        return;
                    }
                    aVar.b = i3;
                    c cVar = aVar.a;
                    if (cVar != null) {
                        cVar.a(i3);
                    }
                }
            });
        }

        @Override // sg.bigo.ads.common.view.ViewFlow.c
        public final void a(final int i, final int i2) {
            this.c.post(new Runnable() { // from class: sg.bigo.ads.common.view.ViewFlow.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = a.this.a;
                    if (cVar != null) {
                        cVar.a(i, i2);
                    }
                }
            });
        }

        @Override // sg.bigo.ads.common.view.ViewFlow.c
        public final void a(@NonNull final View view, final int i) {
            this.c.post(new Runnable() { // from class: sg.bigo.ads.common.view.ViewFlow.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = a.this.a;
                    if (cVar != null) {
                        cVar.a(view, i);
                    }
                }
            });
        }

        @Override // sg.bigo.ads.common.view.ViewFlow.c
        public final void a(@NonNull final View view, final int i, final float f) {
            this.c.post(new Runnable() { // from class: sg.bigo.ads.common.view.ViewFlow.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = a.this.a;
                    if (cVar != null) {
                        cVar.a(view, i, f);
                    }
                }
            });
        }
    }

    public static class b extends ViewGroup.LayoutParams {
        public int a;
        public int b;
        public boolean c;
        public int d;
        public int e;

        public b() {
            this((byte) 0);
        }

        private b(byte b) {
            super(-1, -1);
            this.e = 17;
        }
    }

    public interface c {
        void a(int i);

        void a(int i, int i2);

        void a(@NonNull View view, int i);

        void a(@NonNull View view, int i, float f);
    }

    public interface d {
        void a();
    }

    public ViewFlow(Context context) {
        this(context, null);
    }

    public ViewFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new a(this, (byte) 0);
        this.a = 0;
        this.b = 0;
        this.f38l = 0;
        this.c = 3;
        this.r = true;
        this.g = false;
        this.h = false;
        this.C = -1;
        this.I = true;
        this.J = new Runnable() { // from class: sg.bigo.ads.common.view.ViewFlow.2
            @Override // java.lang.Runnable
            public final void run() {
                ViewFlow.this.setScrollState(0);
            }
        };
        this.K = 0;
        this.M = false;
        removeAllViews();
        setFocusable(true);
        setOverScrollMode(2);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        Context context2 = getContext();
        this.t = new Scroller(context2, s);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.x = viewConfiguration.getScaledPagingTouchSlop();
        this.E = (int) (400.0f * f);
        this.F = viewConfiguration.getScaledMaximumFlingVelocity();
        this.G = (int) (25.0f * f);
        this.H = (int) (2.0f * f);
        this.i = (int) (f * 16.0f);
    }

    private void a(int i, int i2) {
        int scrollX;
        int iAbs;
        if (this.b == 0) {
            return;
        }
        Scroller scroller = this.t;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.u ? this.t.getCurrX() : this.t.getStartX();
            this.t.abortAnimation();
        } else {
            scrollX = getScrollX();
        }
        int i3 = scrollX;
        int scrollY = getScrollY();
        int i4 = i - i3;
        int i5 = 0 - scrollY;
        if (i4 == 0 && i5 == 0) {
            a(false);
            setScrollState(0);
            return;
        }
        setScrollState(2);
        int measuredWidth = getMeasuredWidth();
        float f = measuredWidth / 2;
        float fB = f + (b(Math.min(1.0f, (Math.abs(i4) * 1.0f) / measuredWidth)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fB / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i4) / getChildAt(this.a).getWidth()) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.u = false;
        this.t.startScroll(i3, scrollY, i4, i5, iMin);
        sg.bigo.ads.common.e.a.a(this);
    }

    private void a(@IntRange(from = 0) int i, boolean z, int i2) {
        int iMax;
        int measuredWidth;
        int measuredWidth2;
        if (this.b <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(0, i), this.b - 1);
        View childAt = getChildAt(0);
        if (childAt != null && childAt == this.e) {
            iMin++;
        }
        View childAt2 = getChildAt(iMin);
        if (childAt2 != null) {
            iMax = f() ? childAt2.getLeft() - ((getMeasuredWidth() - childAt2.getMeasuredWidth()) / 2) : childAt2.getLeft() - Math.max(this.d, this.m);
        } else {
            iMax = 0;
        }
        if (getChildAt(getChildCount() - 1) != null) {
            if (this.f != null) {
                measuredWidth = this.n - getMeasuredWidth();
                measuredWidth2 = this.f.getMeasuredWidth();
            } else {
                measuredWidth = this.n;
                measuredWidth2 = getMeasuredWidth();
            }
            iMax = (int) Math.max(0.0f, Math.min(iMax, measuredWidth - measuredWidth2));
        }
        if (iMax == getScrollX()) {
            return;
        }
        if (z) {
            a(iMax, i2);
        } else {
            a(false);
            scrollTo(iMax, 0);
        }
    }

    private void a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.C) {
            int i = actionIndex == 0 ? 1 : 0;
            this.y = motionEvent.getX(i);
            this.C = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.D;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public static /* synthetic */ void a(ViewFlow viewFlow) {
        int scrollX = viewFlow.getScrollX();
        if (viewFlow.e != null) {
            View childAt = viewFlow.getChildAt(0);
            View view = viewFlow.e;
            if (childAt == view && scrollX < view.getRight()) {
                viewFlow.c(0);
                return;
            }
        }
        if (viewFlow.f != null) {
            View childAt2 = viewFlow.getChildAt(viewFlow.getChildCount() - 1);
            View view2 = viewFlow.f;
            if (childAt2 != view2 || scrollX <= view2.getLeft() - viewFlow.getMeasuredWidth()) {
                return;
            }
            viewFlow.c(viewFlow.getItemCount() - 1);
        }
    }

    private void a(boolean z) {
        boolean z2 = this.K == 2;
        if (z2 && (true ^ this.t.isFinished())) {
            this.t.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.t.getCurrX();
            int currY = this.t.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
        }
        if (z2) {
            if (z) {
                sg.bigo.ads.common.e.a.a(this, this.J);
            } else {
                this.J.run();
            }
        }
    }

    private boolean a(float f) {
        float f2 = this.y - f;
        this.y = f;
        float fMax = Math.max(0.0f, Math.min(getScrollX() + f2, getScrollRange()));
        sg.bigo.ads.common.t.a.b("ViewFlow", "performDrag, getScrollRange()=" + getScrollRange() + ", scrollX=" + fMax);
        int i = (int) fMax;
        this.y = this.y + (fMax - ((float) i));
        scrollTo(i, getScrollY());
        return false;
    }

    private static float b(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    private void c(@IntRange(from = 0) int i) {
        a(i, true, -20);
    }

    private boolean f() {
        int i = this.c;
        return i == 2 || i == 3;
    }

    private boolean g() {
        this.C = -1;
        i();
        return true;
    }

    private int getScrollRange() {
        return Math.max(0, this.n - getMeasuredWidth());
    }

    private void h() {
        this.h = false;
        this.v = true;
    }

    private void i() {
        this.v = false;
        this.w = false;
        this.h = false;
        VelocityTracker velocityTracker = this.D;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.D = null;
        }
    }

    private void j() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public final int a(View view) {
        if (view == null) {
            return -1;
        }
        List<View> items = getItems();
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i) == view) {
                return i;
            }
        }
        return -1;
    }

    @Nullable
    public final View a(int i) {
        List<View> items = getItems();
        if (i < 0 || i >= items.size()) {
            return null;
        }
        return items.get(i);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039 */
    @Override // sg.bigo.ads.common.view.a
    public final void a() {
        int i;
        int itemCount = getItemCount();
        if (itemCount <= 1) {
            return;
        }
        int currentItem = getCurrentItem();
        if (this.L) {
            if (currentItem == 0) {
                i = currentItem + 1;
                this.L = false;
            } else {
                i = currentItem - 1;
            }
        } else if (currentItem != itemCount - 1) {
            View view = this.f;
            int measuredWidth = this.n;
            if (view != null) {
                measuredWidth -= view.getMeasuredWidth();
            }
            if (getScrollX() + getMeasuredWidth() >= measuredWidth) {
                i = currentItem - 1;
                this.L = true;
            } else {
                i = currentItem + 1;
            }
        } else {
            i = currentItem - 1;
            this.L = true;
        }
        c(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (i < 0) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt != null && childAt == this.f) {
                i = getChildCount() - 1;
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 != null && childAt2 == this.e) {
                i++;
            }
        }
        super.addView(view, i, layoutParams);
    }

    public final void b(int i) {
        this.a = i;
        if (this.I) {
            requestLayout();
        } else {
            c(i);
        }
    }

    @Override // sg.bigo.ads.common.view.a
    public final boolean b() {
        return !this.v;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof b) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.u = true;
        if (this.t.isFinished() || !this.t.computeScrollOffset()) {
            a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.t.getCurrX();
        int currY = this.t.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
        }
        sg.bigo.ads.common.e.a.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        this.g = true;
        if (!this.M) {
            onTouchEvent(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    public final boolean e() {
        int measuredWidth = this.n;
        View view = this.e;
        if (view != null) {
            measuredWidth -= view.getRight();
        }
        View view2 = this.f;
        if (view2 != null) {
            measuredWidth -= view2.getMeasuredWidth();
        }
        return getWidth() >= measuredWidth;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public int getContentMaxWidthSpace() {
        return this.d;
    }

    @IntRange(from = 0)
    public int getCurrentItem() {
        return this.a;
    }

    @IntRange(from = 0)
    public int getItemCount() {
        return this.b;
    }

    @NonNull
    public List<View> getItems() {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != this.e && childAt != this.f) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    public c getOnItemChangeListener() {
        return this.k.a;
    }

    public int getViewStyle() {
        return this.c;
    }

    @Override // sg.bigo.ads.common.view.a, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I = true;
    }

    @Override // sg.bigo.ads.common.view.a, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.J);
        Scroller scroller = this.t;
        if (scroller != null && !scroller.isFinished()) {
            this.t.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M = false;
        if (this.r) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            g();
            return false;
        }
        if (action != 0) {
            if (this.v) {
                return true;
            }
            if (this.w) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.A = x;
            this.y = x;
            float y = motionEvent.getY();
            this.B = y;
            this.z = y;
            this.C = motionEvent.getPointerId(0);
            this.w = false;
            this.u = true;
            this.t.computeScrollOffset();
            if (this.K != 2 || Math.abs(this.t.getFinalX() - this.t.getCurrX()) <= this.H) {
                a(false);
                this.v = false;
            } else {
                this.t.abortAnimation();
                h();
                j();
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.C;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.y;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.B);
                if (f != 0.0f) {
                    float f2 = this.y;
                    if (!((f2 < ((float) this.f37j) && f > 0.0f) || (f2 > ((float) (getWidth() - this.f37j)) && f < 0.0f))) {
                        if (getWidth() < this.n) {
                            this.y = x2;
                            this.z = y2;
                            this.w = true;
                            return false;
                        }
                    }
                }
                int i2 = this.x;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    h();
                    j();
                    setScrollState(1);
                    float f3 = this.A;
                    float f4 = this.x;
                    this.y = f > 0.0f ? f3 + f4 : f3 - f4;
                    this.z = y2;
                } else if (fAbs2 > i2) {
                    this.w = true;
                }
                if (this.v) {
                    a(x2);
                }
            }
        } else if (action == 6) {
            a(motionEvent);
        }
        if (this.D == null) {
            this.D = VelocityTracker.obtain();
        }
        this.D.addMovement(motionEvent);
        return this.v;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        int iMax;
        float f3;
        float fMax;
        int i5;
        int i6;
        int i7;
        float measuredHeight;
        this.k.a(this.b);
        this.n = 0;
        int childCount = getChildCount();
        if (childCount <= 0) {
            return;
        }
        float fAbs = Math.abs(i4 - i2);
        int iAbs = Math.abs(i3 - i);
        View view = this.e;
        if (view != null) {
            if (view != null) {
                float measuredHeight2 = (fAbs - view.getMeasuredHeight()) / 2.0f;
                View view2 = this.e;
                view2.layout(0, (int) measuredHeight2, view2.getMeasuredWidth(), (int) (measuredHeight2 + this.e.getMeasuredHeight()));
            }
            this.n += this.e.getRight();
        }
        View view3 = null;
        boolean z2 = true;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt != this.e && childAt != this.f) {
                int i9 = this.c;
                if (i9 != 2) {
                    if (i9 != 3) {
                        i5 = this.n + (z2 ? this.d : this.m);
                    } else {
                        if (view3 != null) {
                            this.n = (int) (this.n + ((iAbs - view3.getMeasuredWidth()) / 2.0f));
                        }
                        f3 = this.n;
                        fMax = (iAbs - childAt.getMeasuredWidth()) / 2.0f;
                    }
                    this.n = i5;
                    i6 = ((b) childAt.getLayoutParams()).e;
                    if (i6 != 48) {
                        if (i6 != 80) {
                            measuredHeight = (fAbs - childAt.getMeasuredHeight()) / 2.0f;
                        } else {
                            measuredHeight = fAbs - childAt.getMeasuredHeight();
                        }
                        i7 = (int) measuredHeight;
                    } else {
                        i7 = 0;
                    }
                    int i10 = this.n;
                    childAt.layout(i10, i7, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + i7);
                    this.n = childAt.getRight();
                    z2 = false;
                    view3 = childAt;
                } else {
                    f3 = this.n;
                    fMax = z2 ? Math.max(this.d, (iAbs - childAt.getMeasuredWidth()) / 2.0f) : this.m;
                }
                i5 = (int) (f3 + fMax);
                this.n = i5;
                i6 = ((b) childAt.getLayoutParams()).e;
                if (i6 != 48) {
                    if (i6 != 80) {
                        measuredHeight = (fAbs - childAt.getMeasuredHeight()) / 2.0f;
                    } else {
                        measuredHeight = fAbs - childAt.getMeasuredHeight();
                    }
                    i7 = (int) measuredHeight;
                } else {
                    i7 = 0;
                }
                int i11 = this.n;
                childAt.layout(i11, i7, childAt.getMeasuredWidth() + i11, childAt.getMeasuredHeight() + i7);
                this.n = childAt.getRight();
                z2 = false;
                view3 = childAt;
            }
        }
        if (view3 != null) {
            int i12 = this.c;
            if (i12 != 2) {
                if (i12 != 3) {
                    iMax = this.n + this.d;
                } else {
                    f = this.n;
                    f2 = 0.0f;
                }
                this.n = iMax;
            } else {
                f = this.n;
                f2 = this.d;
            }
            iMax = (int) (f + Math.max(f2, (iAbs - view3.getMeasuredWidth()) / 2.0f));
            this.n = iMax;
        }
        View view4 = this.f;
        if (view4 != null) {
            int measuredWidth = this.n;
            if (view4 != null) {
                View view5 = this.e;
                int right = view5 != null ? view5.getRight() : 0;
                if (measuredWidth - right < getMeasuredWidth()) {
                    measuredWidth = getMeasuredWidth() + right;
                }
                float measuredHeight3 = (fAbs - this.f.getMeasuredHeight()) / 2.0f;
                View view6 = this.f;
                view6.layout(measuredWidth, (int) measuredHeight3, view6.getMeasuredWidth() + measuredWidth, (int) (measuredHeight3 + this.f.getMeasuredHeight()));
            }
            this.n = this.f.getRight();
        }
        if (this.I) {
            a(this.a, false, 0);
        } else {
            c(this.a);
        }
        this.I = false;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b8 */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        p pVarA;
        p pVarA2;
        p pVar;
        b bVar;
        int i3;
        int i4 = 0;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f37j = Math.min(measuredWidth / 10, this.i);
        int measuredWidth2 = getMeasuredWidth() - (this.d * 2);
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = getChildAt(i5);
                if (childAt != this.e && childAt != this.f && (bVar = (b) childAt.getLayoutParams()) != null && bVar.c) {
                    int i6 = bVar.a;
                    if (i6 > 0 && (i3 = bVar.b) > 0) {
                        pVarA = p.a(i6, i3, measuredWidth2, measuredHeight);
                        break;
                    }
                    break;
                }
                i5++;
            }
            pVarA = null;
            break;
        }
        if (pVarA == null && (pVar = this.q) != null) {
            pVarA = p.a(pVar.b, pVar.c, measuredWidth2, measuredHeight);
        }
        this.a = Math.min(Math.max(0, this.a), this.b - 1);
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt2 = getChildAt(i7);
            if (childAt2 == this.e || childAt2 == this.f) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), i4), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), i4));
            } else {
                b bVar2 = (b) childAt2.getLayoutParams();
                if (bVar2 != null) {
                    int i8 = bVar2.a;
                    int i9 = bVar2.b;
                    if (this.c == Integer.MIN_VALUE) {
                        pVarA2 = p.a(i8, i9, measuredHeight);
                    } else {
                        int i10 = bVar2.d;
                        if (i10 != 1 && i10 != 2) {
                            pVarA2 = new p(measuredWidth2, measuredHeight);
                        } else if (i10 == 2 && pVarA != null) {
                            pVarA2 = pVarA;
                        } else if (i8 <= 0 || i9 <= 0) {
                            pVarA2 = new p(measuredWidth2, measuredHeight);
                        } else {
                            pVarA2 = p.a(i8, i9, measuredWidth2, measuredHeight);
                        }
                    }
                    int i11 = pVarA2.b;
                    ((ViewGroup.LayoutParams) bVar2).width = i11;
                    ((ViewGroup.LayoutParams) bVar2).height = pVarA2.c;
                    i4 = 0;
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, i11), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, ((ViewGroup.LayoutParams) bVar2).height), 1073741824));
                }
            }
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        int iMin;
        int i5;
        super.onScrollChanged(i, i2, i3, i4);
        View childAt = getChildAt(0);
        if (childAt == null || childAt != this.e) {
            iMin = i;
            i5 = 0;
        } else {
            iMin = Math.max(childAt.getRight(), i);
            i5 = 1;
        }
        int childCount = getChildCount();
        View childAt2 = getChildAt(childCount - 1);
        if (childAt2 != null && childAt2 == this.f) {
            iMin = Math.min(childAt2.getLeft() - getMeasuredWidth(), iMin);
            childCount--;
        }
        float measuredWidth = f() ? iMin + ((getMeasuredWidth() * 1.0f) / 2.0f) : iMin + this.d;
        View childAt3 = getChildAt(this.a + i5);
        int measuredWidth2 = (childAt3 == null || childAt3.getMeasuredWidth() <= 0) ? getMeasuredWidth() - (this.d * 2) : childAt3.getMeasuredWidth();
        sg.bigo.ads.common.t.a.a("ViewFlow", "computeScrollOffset, ----- begin -----");
        for (int i6 = i5; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            if (childAt4 != null) {
                float fMax = Math.max(-1.0f, Math.min(1.0f, (f() ? (int) (((childAt4.getLeft() + ((childAt4.getMeasuredWidth() * 1.0f) / 2.0f)) - measuredWidth) + 0.5f) : childAt4.getLeft() - measuredWidth) / measuredWidth2));
                int i7 = i6 - i5;
                if (((float) childAt4.getLeft()) < measuredWidth && ((float) childAt4.getRight()) > measuredWidth) {
                    this.f38l = i7;
                }
                this.k.a(childAt4, i7, fMax);
                if (fMax == 0.0f && this.a != i7) {
                    this.a = i7;
                    this.f38l = i7;
                    this.k.a(childAt4, i7);
                }
            }
        }
        sg.bigo.ads.common.t.a.a("ViewFlow", "computeScrollOffset, ----- end -----");
        a aVar = this.k;
        if (aVar != null) {
            aVar.a(i, getScrollRange());
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0214 */
    /* JADX WARN: Code duplicated, block: B:134:0x026e */
    /* JADX WARN: Code duplicated, block: B:54:0x00de */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed */
    /* JADX WARN: Code duplicated, block: B:67:0x0139 */
    /* JADX WARN: Code duplicated, block: B:73:0x0155 */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int pointerId;
        d dVar;
        int right;
        int scrollRange;
        boolean zG;
        this.M = true;
        boolean zG2 = false;
        if (!this.r) {
            return false;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || getChildCount() == 0) {
            return false;
        }
        if (this.D == null) {
            this.D = VelocityTracker.obtain();
        }
        this.D.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        if (this.v) {
                            a(this.a, true, 0);
                            zG = g();
                        } else {
                            zG = false;
                        }
                        this.h = false;
                        zG2 = zG;
                    } else if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.y = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        a(motionEvent);
                        this.y = motionEvent.getX(motionEvent.findPointerIndex(this.C));
                    }
                } else if (!this.v) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.C);
                    if (iFindPointerIndex == -1) {
                        zG2 = g();
                    } else {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float fAbs = Math.abs(x - this.y);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float fAbs2 = Math.abs(y - this.z);
                        if (fAbs > this.x && fAbs > fAbs2) {
                            h();
                            j();
                            float f = this.A;
                            this.y = x - f > 0.0f ? f + this.x : f - this.x;
                            this.z = y;
                            setScrollState(1);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                        if (this.v) {
                            a(motionEvent.getX(motionEvent.findPointerIndex(this.C)));
                        } else {
                            this.h = true;
                        }
                    }
                } else if (this.v) {
                    a(motionEvent.getX(motionEvent.findPointerIndex(this.C)));
                } else {
                    this.h = true;
                }
            } else if (this.v) {
                VelocityTracker velocityTracker = this.D;
                velocityTracker.computeCurrentVelocity(VersionTable.FEATURE_EXTERNAL, this.F);
                int xVelocity = (int) velocityTracker.getXVelocity(this.C);
                int scrollX = getScrollX();
                int x2 = (int) (motionEvent.getX(motionEvent.findPointerIndex(this.C)) - this.A);
                if (Integer.MIN_VALUE != this.c) {
                    int i = this.f38l;
                    int i2 = (Math.abs(x2) <= this.G || Math.abs(xVelocity) <= this.E || xVelocity > 0) ? i : i + 1;
                    if (i2 == i) {
                        double measuredWidth = (x2 * 1.0f) / a(i).getMeasuredWidth();
                        if (measuredWidth > 0.1d) {
                            i--;
                        } else if (measuredWidth < -0.1d) {
                            i++;
                        }
                    } else {
                        i = i2;
                    }
                    int iMax = Math.max(Math.min(i, this.a + 1), this.a - 1);
                    int childCount = getChildCount();
                    if (childCount > 0) {
                        View view = this.e;
                        if (view != null && view == getChildAt(0)) {
                            childCount--;
                        }
                        View view2 = this.f;
                        if (view2 != null && view2 == getChildAt(getChildCount() - 1)) {
                            childCount--;
                        }
                        iMax = Math.max(0, Math.min(iMax, childCount - 1));
                    }
                    a(iMax, true, xVelocity);
                } else if (Math.abs(xVelocity) > this.E) {
                    int i3 = -xVelocity;
                    if (this.e != null) {
                        View childAt = getChildAt(0);
                        View view3 = this.e;
                        if (childAt == view3) {
                            right = view3.getRight();
                        } else {
                            right = 0;
                        }
                    } else {
                        right = 0;
                    }
                    if (this.f != null) {
                        View childAt2 = getChildAt(getChildCount() - 1);
                        View view4 = this.f;
                        if (childAt2 == view4) {
                            scrollRange = view4.getLeft() - getMeasuredWidth();
                        } else {
                            scrollRange = getScrollRange();
                        }
                    } else {
                        scrollRange = getScrollRange();
                    }
                    int i4 = scrollRange;
                    if (getChildCount() > 0) {
                        this.t.fling(getScrollX(), getScrollY(), i3, 0, right, i4, 0, 0);
                        postInvalidateOnAnimation();
                    }
                } else {
                    post(new Runnable() { // from class: sg.bigo.ads.common.view.ViewFlow.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewFlow.a(ViewFlow.this);
                        }
                    });
                }
                if (scrollX == 0 && x2 > 0 && this.e != null && getChildAt(0) == this.e) {
                    dVar = this.o;
                    if (dVar != null) {
                        dVar.a();
                    }
                } else if (this.f != null) {
                    View childAt3 = getChildAt(getChildCount() - 1);
                    View view5 = this.f;
                    if (childAt3 == view5 && x2 < 0 && scrollX == view5.getRight() - getMeasuredWidth() && (dVar = this.p) != null) {
                        dVar.a();
                    }
                }
                zG = g();
                this.h = false;
                zG2 = zG;
            } else {
                if (Integer.MIN_VALUE != this.c) {
                    c(this.f38l);
                } else {
                    post(new Runnable() { // from class: sg.bigo.ads.common.view.ViewFlow.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewFlow.a(ViewFlow.this);
                        }
                    });
                }
                zG = false;
                this.h = false;
                zG2 = zG;
            }
            if (zG2) {
                sg.bigo.ads.common.e.a.a(this);
            }
            return true;
        }
        this.t.abortAnimation();
        float x3 = motionEvent.getX();
        this.A = x3;
        this.y = x3;
        float y2 = motionEvent.getY();
        this.B = y2;
        this.z = y2;
        pointerId = motionEvent.getPointerId(0);
        this.C = pointerId;
        if (zG2) {
            sg.bigo.ads.common.e.a.a(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view == this.f || view == this.e || view == null) {
            return;
        }
        this.b++;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view == this.f || view == this.e || view == null) {
            return;
        }
        this.b--;
    }

    public void setContentMaxWidthSpace(int i) {
        int iMax = Math.max(0, i);
        if (this.d != iMax) {
            this.d = iMax;
            requestLayout();
        }
    }

    public void setDividerWidth(int i) {
        int iMax = Math.max(0, i);
        if (this.m != iMax) {
            this.m = iMax;
            if (this.c != 3) {
                requestLayout();
            }
        }
    }

    public void setEndView(View view) {
        View view2 = this.f;
        if (view != view2) {
            if (view2 != null) {
                removeView(view2);
            }
            this.f = view;
            if (view != null) {
                addView(view);
            }
            requestLayout();
        }
    }

    public void setMainChildSize(p pVar) {
        this.q = pVar;
    }

    public void setOnEndViewShowListener(d dVar) {
        this.p = dVar;
    }

    public void setOnItemChangeListener(c cVar) {
        this.k.a = cVar;
    }

    public void setOnStartViewShowListener(d dVar) {
        this.o = dVar;
    }

    public void setScrollEnabled(boolean z) {
        this.r = z;
    }

    public void setScrollState(int i) {
        if (this.K == i) {
            return;
        }
        this.K = i;
    }

    public void setStartView(View view) {
        View view2 = this.e;
        if (view != view2) {
            if (view2 != null) {
                removeView(view2);
            }
            this.e = view;
            if (view != null) {
                addView(view, 0);
            }
            requestLayout();
        }
    }

    public void setViewStyle(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }
}
