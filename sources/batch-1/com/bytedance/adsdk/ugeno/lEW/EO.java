package com.bytedance.adsdk.ugeno.lEW;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class EO extends ViewGroup {
    private int AK;
    private float AXM;
    private VelocityTracker BS;
    private final ArrayList<MY> Bc;
    private float DM;
    private final Rect DmF;
    private boolean Dxv;
    public com.bytedance.adsdk.ugeno.lEW.MY EO;
    private Parcelable EV;
    private boolean Ea;
    private int HSR;
    private Cc HTA;
    private ArrayList<View> Hg;
    private int IlO;
    private List<tV> Jz;
    private EdgeEffect KC;
    private int NV;
    private int OOq;
    private int Tx;
    private float YA;
    private boolean bWL;
    private int cL;
    private Drawable cl;
    private int dY;
    private vCE ea;
    private int es;
    private boolean fdM;
    private int gQ;
    private int hL;
    private Scroller hp;
    private List<Object> ii;
    private boolean kBB;
    private final MY lEW;
    private int lMM;
    private float mmj;
    private tV nm;
    private float nvX;
    private boolean oc;
    private int oeT;
    private int pFe;
    private boolean pP;
    private boolean quf;
    private final Runnable qvT;
    private ClassLoader rp;
    private int ssS;
    public int tV;
    private boolean tl;
    private int ts;
    private EdgeEffect uvo;
    private int vAh;
    private int vSq;
    private tV wD;
    private boolean wPn;
    private float xF;
    private int zLG;
    private int zPa;
    public static final int[] MY = {R.attr.layout_gravity};
    private static final Comparator<MY> Cc = new Comparator<MY>() { // from class: com.bytedance.adsdk.ugeno.lEW.EO.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public int compare(MY my, MY my2) {
            return my.MY - my2.MY;
        }
    };
    private static final Interpolator vCE = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.lEW.EO.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final lEW qz = new lEW();

    public static class Bc extends com.bytedance.adsdk.ugeno.lEW.IlO {
        public static final Parcelable.Creator<Bc> CREATOR = new Parcelable.ClassLoaderCreator<Bc>() { // from class: com.bytedance.adsdk.ugeno.lEW.EO.Bc.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public Bc createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new Bc(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public Bc createFromParcel(Parcel parcel) {
                return new Bc(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public Bc[] newArray(int i) {
                return new Bc[i];
            }
        };
        public Parcelable EO;
        public int MY;
        public ClassLoader tV;

        public Bc(Parcelable parcelable) {
            super(parcelable);
        }

        public Bc(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.MY = parcel.readInt();
            this.EO = parcel.readParcelable(classLoader);
            this.tV = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.MY + "}";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.MY);
            parcel.writeParcelable(this.EO, i);
        }
    }

    public interface Cc {
        void IlO(View view, float f);
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface IlO {
    }

    public static class MY {
        public float Cc;
        public boolean EO;
        public Object IlO;
        public int MY;
        public float tV;
    }

    public interface tV {
        void EV(int i);

        void IlO(int i, float f, int i2);

        void rp(int i);
    }

    public class vCE extends DataSetObserver {
        public vCE() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            EO.this.MY();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            EO.this.MY();
        }
    }

    private void Cc(int i) {
        tV tVVar = this.wD;
        if (tVVar != null) {
            tVVar.EV(i);
        }
        List<tV> list = this.Jz;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                tV tVVar2 = this.Jz.get(i2);
                if (tVVar2 != null) {
                    tVVar2.EV(i);
                }
            }
        }
        tV tVVar3 = this.nm;
        if (tVVar3 != null) {
            tVVar3.EV(i);
        }
    }

    private void NV() {
        this.wPn = false;
        this.oc = false;
        VelocityTracker velocityTracker = this.BS;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.BS = null;
        }
    }

    private boolean lEW() {
        this.zLG = -1;
        NV();
        this.uvo.onRelease();
        this.KC.onRelease();
        return this.uvo.isFinished() || this.KC.isFinished();
    }

    private boolean tV(int i) {
        if (this.Bc.size() == 0) {
            if (this.Ea) {
                return false;
            }
            this.fdM = false;
            IlO(0, 0.0f, 0);
            if (this.fdM) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        MY myDmF = DmF();
        int clientWidth = getClientWidth();
        int i2 = this.zPa;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = myDmF.MY;
        float f2 = ((i / f) - myDmF.Cc) / (myDmF.tV + (i2 / f));
        this.fdM = false;
        IlO(i4, f2, (int) (i3 * f2));
        if (this.fdM) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private void vCE() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0015EO) getChildAt(i).getLayoutParams()).IlO) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    public void EO() {
        IlO(this.tV);
    }

    public void IlO() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.hp = new Scroller(context, vCE);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.lMM = viewConfiguration.getScaledPagingTouchSlop();
        this.ssS = (int) (400.0f * f);
        this.gQ = viewConfiguration.getScaledMaximumFlingVelocity();
        this.uvo = new EdgeEffect(context);
        this.KC = new EdgeEffect(context);
        this.HSR = (int) (25.0f * f);
        this.AK = (int) (2.0f * f);
        this.vSq = (int) (f * 16.0f);
    }

    public void MY(tV tVVar) {
        List<tV> list = this.Jz;
        if (list != null) {
            list.remove(tVVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        MY myIlO;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (myIlO = IlO(childAt)) != null && myIlO.MY == this.tV) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.bWL = true;
        if (this.hp.isFinished() || !this.hp.computeScrollOffset()) {
            IlO(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.hp.getCurrX();
        int currY = this.hp.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!tV(currX)) {
                this.hp.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            lEW();
            return false;
        }
        if (action != 0) {
            if (this.wPn) {
                return true;
            }
            if (this.oc) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.mmj = x;
            this.nvX = x;
            float y = motionEvent.getY();
            this.DM = y;
            this.YA = y;
            this.zLG = motionEvent.getPointerId(0);
            this.oc = false;
            this.bWL = true;
            this.hp.computeScrollOffset();
            if (this.ts != 2 || Math.abs(this.hp.getFinalX() - this.hp.getCurrX()) <= this.AK) {
                IlO(false);
                this.wPn = false;
            } else {
                this.hp.abortAnimation();
                this.tl = false;
                EO();
                this.wPn = true;
                EO(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.zLG;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.nvX;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.DM);
                if (f != 0.0f && !IlO(this.nvX, f) && IlO(this, false, (int) f, (int) x2, (int) y2)) {
                    this.nvX = x2;
                    this.YA = y2;
                    this.oc = true;
                    return false;
                }
                int i2 = this.lMM;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.wPn = true;
                    EO(true);
                    setScrollState(1);
                    this.nvX = f > 0.0f ? this.mmj + this.lMM : this.mmj - this.lMM;
                    this.YA = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.oc = true;
                }
                if (this.wPn && MY(x2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            IlO(motionEvent);
        }
        if (this.BS == null) {
            this.BS = VelocityTracker.obtain();
        }
        this.BS.addMovement(motionEvent);
        return this.wPn;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C0015EO c0015eo;
        C0015EO c0015eo2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.dY = Math.min(measuredWidth / 10, this.vSq);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c0015eo2 = (C0015EO) childAt.getLayoutParams()) != null && c0015eo2.IlO) {
                int i6 = c0015eo2.MY;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) c0015eo2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c0015eo2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.oeT = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.vAh = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.kBB = true;
        EO();
        this.kBB = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0015eo = (C0015EO) childAt2.getLayoutParams()) == null || !c0015eo.IlO)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0015eo.EO), 1073741824), this.vAh);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.tl = false;
        IlO(i, !this.Ea, false);
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.cl = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.lEW.EO$EO, reason: collision with other inner class name */
    public static class C0015EO extends ViewGroup.LayoutParams {
        public int Cc;
        public float EO;
        public boolean IlO;
        public int MY;
        public boolean tV;
        public int vCE;

        public C0015EO() {
            super(-1, -1);
            this.EO = 0.0f;
        }

        public C0015EO(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.EO = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, EO.MY);
            this.MY = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class lEW implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C0015EO c0015eo = (C0015EO) view.getLayoutParams();
            C0015EO c0015eo2 = (C0015EO) view2.getLayoutParams();
            boolean z = c0015eo.IlO;
            if (z != c0015eo2.IlO) {
                if (z) {
                    return 1;
                }
                return -1;
            }
            return c0015eo.Cc - c0015eo2.Cc;
        }
    }

    private void Bc() {
        if (this.pFe != 0) {
            ArrayList<View> arrayList = this.Hg;
            if (arrayList == null) {
                this.Hg = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.Hg.add(getChildAt(i));
            }
            Collections.sort(this.Hg, qz);
        }
    }

    private static boolean EO(View view) {
        return view.getClass().getAnnotation(IlO.class) != null;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.pP != z) {
            this.pP = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.EO == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.xF));
        }
        return i > 0 && scrollX < ((int) (((float) clientWidth) * this.AXM));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0015EO) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0015EO();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0015EO(getContext(), attributeSet);
    }

    public com.bytedance.adsdk.ugeno.lEW.MY getAdapter() {
        return this.EO;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.pFe == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0015EO) this.Hg.get(i2).getLayoutParams()).vCE;
    }

    public int getCurrentItem() {
        return this.tV;
    }

    public int getOffscreenPageLimit() {
        return this.OOq;
    }

    public int getPageMargin() {
        return this.zPa;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.qvT);
        Scroller scroller = this.hp;
        if (scroller != null && !scroller.isFinished()) {
            this.hp.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.zPa <= 0 || this.cl == null || this.Bc.size() <= 0 || this.EO == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f2 = width;
        float f3 = this.zPa / f2;
        int i2 = 0;
        MY my = this.Bc.get(0);
        float f4 = my.Cc;
        int size = this.Bc.size();
        int i3 = my.MY;
        int i4 = this.Bc.get(size - 1).MY;
        while (i3 < i4) {
            while (true) {
                i = my.MY;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                my = this.Bc.get(i2);
            }
            if (i3 == i) {
                float f5 = my.Cc;
                float f6 = my.tV;
                f = (f5 + f6) * f2;
                f4 = f5 + f6 + f3;
            } else {
                float fIlO = this.EO.IlO(i3);
                f = (f4 + fIlO) * f2;
                f4 += fIlO + f3;
            }
            if (this.zPa + f > scrollX) {
                this.cl.setBounds(Math.round(f), this.cL, Math.round(this.zPa + f), this.es);
                this.cl.draw(canvas);
            }
            if (f > scrollX + width) {
                return;
            }
            i3++;
            f3 = f3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071 */
    /* JADX WARN: Code duplicated, block: B:24:0x0075 */
    /* JADX WARN: Code duplicated, block: B:26:0x0079 */
    /* JADX WARN: Code duplicated, block: B:27:0x007b */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 */
    /* JADX WARN: Code duplicated, block: B:29:0x008e */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        MY myIlO;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0015EO c0015eo = (C0015EO) childAt.getLayoutParams();
                if (c0015eo.IlO) {
                    int i9 = c0015eo.MY;
                    int i10 = i9 & 7;
                    int i11 = i9 & 112;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 != 16) {
                            if (i11 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, paddingTop + childAt.getMeasuredHeight());
                            i7++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i13 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i13;
                        int i14 = paddingLeft + scrollX;
                        childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i15;
                    if (i11 != 16) {
                        if (i11 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i11 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i17 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i17;
                    int i18 = paddingLeft + scrollX;
                    childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                    i7++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i19 = (i5 - paddingLeft) - paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                C0015EO c0015eo2 = (C0015EO) childAt2.getLayoutParams();
                if (!c0015eo2.IlO && (myIlO = IlO(childAt2)) != null) {
                    float f = i19;
                    int i21 = ((int) (myIlO.Cc * f)) + paddingLeft;
                    if (c0015eo2.tV) {
                        c0015eo2.tV = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c0015eo2.EO), 1073741824), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i21, paddingTop, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.cL = paddingTop;
        this.es = i6 - paddingBottom;
        this.hL = i7;
        if (this.Ea) {
            z2 = false;
            IlO(this.tV, false, 0, false);
        } else {
            z2 = false;
        }
        this.Ea = z2;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bc)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bc bc = (Bc) parcelable;
        super.onRestoreInstanceState(bc.IlO());
        if (this.EO != null) {
            IlO(bc.MY, false, true);
            return;
        }
        this.NV = bc.MY;
        this.EV = bc.EO;
        this.rp = bc.tV;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.lEW.MY my;
        int iFindPointerIndex;
        if (this.quf) {
            return true;
        }
        boolean zLEW = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (my = this.EO) == null || my.IlO() == 0) {
            return false;
        }
        if (this.BS == null) {
            this.BS = VelocityTracker.obtain();
        }
        this.BS.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.hp.abortAnimation();
            this.tl = false;
            EO();
            float x = motionEvent.getX();
            this.mmj = x;
            this.nvX = x;
            float y = motionEvent.getY();
            this.DM = y;
            this.YA = y;
            this.zLG = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.nvX = motionEvent.getX(actionIndex);
                            this.zLG = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        IlO(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.zLG);
                        if (iFindPointerIndex2 != -1) {
                            this.nvX = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.wPn) {
                    IlO(this.tV, true, 0, false);
                    zLEW = lEW();
                }
            } else if (!this.wPn) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.zLG);
                if (iFindPointerIndex3 == -1) {
                    zLEW = lEW();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x2 - this.nvX);
                    float y2 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y2 - this.YA);
                    if (fAbs > this.lMM && fAbs > fAbs2) {
                        this.wPn = true;
                        EO(true);
                        float f = this.mmj;
                        this.nvX = x2 - f > 0.0f ? f + this.lMM : f - this.lMM;
                        this.YA = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.wPn) {
                        zLEW = false | MY(motionEvent.getX(iFindPointerIndex));
                    }
                }
            } else if (this.wPn && (iFindPointerIndex = motionEvent.findPointerIndex(this.zLG)) != -1) {
                zLEW = false | MY(motionEvent.getX(iFindPointerIndex));
            }
        } else if (this.wPn) {
            VelocityTracker velocityTracker = this.BS;
            velocityTracker.computeCurrentVelocity(1000, this.gQ);
            int xVelocity = (int) velocityTracker.getXVelocity(this.zLG);
            this.tl = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            MY myDmF = DmF();
            float f2 = clientWidth;
            float f3 = this.zPa / f2;
            int i = myDmF.MY;
            float f4 = ((scrollX / f2) - myDmF.Cc) / (myDmF.tV + f3);
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.zLG);
            if (iFindPointerIndex4 != -1) {
                IlO(IlO(i, f4, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.mmj)), true, true, xVelocity);
                zLEW = lEW();
            }
        }
        if (zLEW) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.kBB) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.lEW.MY my) {
        com.bytedance.adsdk.ugeno.lEW.MY my2 = this.EO;
        if (my2 != null) {
            my2.IlO(null);
            for (int i = 0; i < this.Bc.size(); i++) {
                MY my3 = this.Bc.get(i);
                this.EO.IlO(this, my3.MY, my3.IlO);
            }
            this.Bc.clear();
            vCE();
            this.tV = 0;
            scrollTo(0, 0);
        }
        this.EO = my;
        this.IlO = 0;
        if (my != null) {
            if (this.ea == null) {
                this.ea = new vCE();
            }
            this.EO.IlO(this.ea);
            this.tl = false;
            boolean z = this.Ea;
            this.Ea = true;
            this.IlO = this.EO.IlO();
            int i2 = this.NV;
            if (i2 >= 0) {
                IlO(i2, false, true);
                this.NV = -1;
                this.EV = null;
                this.rp = null;
            } else if (z) {
                requestLayout();
            } else {
                EO();
            }
        }
        List<Object> list = this.ii;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.ii.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.ii.get(i3);
        }
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.OOq) {
            this.OOq = i;
            EO();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(tV tVVar) {
        this.wD = tVVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.zPa;
        this.zPa = i;
        int width = getWidth();
        IlO(width, width, i, i2);
        requestLayout();
    }

    public void setScrollState(int i) {
        if (this.ts == i) {
            return;
        }
        this.ts = i;
        if (this.HTA != null) {
            MY(i != 0);
        }
        vCE(i);
    }

    public void setScroller(Scroller scroller) {
        this.hp = scroller;
    }

    public EO(Context context) {
        super(context);
        this.Bc = new ArrayList<>();
        this.lEW = new MY();
        this.DmF = new Rect();
        this.NV = -1;
        this.EV = null;
        this.rp = null;
        this.xF = -3.4028235E38f;
        this.AXM = Float.MAX_VALUE;
        this.OOq = 1;
        this.zLG = -1;
        this.Ea = true;
        this.Dxv = false;
        this.qvT = new Runnable() { // from class: com.bytedance.adsdk.ugeno.lEW.EO.3
            @Override // java.lang.Runnable
            public void run() {
                EO.this.setScrollState(0);
                EO.this.EO();
            }
        };
        this.ts = 0;
        IlO();
    }

    private MY DmF() {
        float scrollX;
        float f;
        int i;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        if (clientWidth > 0) {
            scrollX = getScrollX() / clientWidth;
        } else {
            scrollX = 0.0f;
        }
        if (clientWidth > 0) {
            f = this.zPa / clientWidth;
        } else {
            f = 0.0f;
        }
        MY my = null;
        int i2 = 0;
        int i3 = -1;
        boolean z = true;
        float f3 = 0.0f;
        while (i2 < this.Bc.size()) {
            MY my2 = this.Bc.get(i2);
            if (!z && my2.MY != (i = i3 + 1)) {
                my2 = this.lEW;
                my2.Cc = f2 + f3 + f;
                my2.MY = i;
                my2.tV = this.EO.IlO(i);
                i2--;
            }
            f2 = my2.Cc;
            float f4 = my2.tV + f2 + f;
            if (!z && scrollX < f2) {
                return my;
            }
            if (scrollX >= f4 && i2 != this.Bc.size() - 1) {
                i3 = my2.MY;
                f3 = my2.tV;
                i2++;
                z = false;
                my = my2;
            } else {
                return my2;
            }
        }
        return my;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void MY() {
        int iIlO = this.EO.IlO();
        this.IlO = iIlO;
        boolean z = this.Bc.size() < (this.OOq * 2) + 1 && this.Bc.size() < iIlO;
        int iMax = this.tV;
        int i = 0;
        while (i < this.Bc.size()) {
            MY my = this.Bc.get(i);
            int iIlO2 = this.EO.IlO(my.IlO);
            if (iIlO2 != -1) {
                if (iIlO2 == -2) {
                    this.Bc.remove(i);
                    i--;
                    this.EO.IlO(this, my.MY, my.IlO);
                    int i2 = this.tV;
                    if (i2 == my.MY) {
                        iMax = Math.max(0, Math.min(i2, iIlO - 1));
                    }
                } else {
                    int i3 = my.MY;
                    if (i3 != iIlO2) {
                        if (i3 == this.tV) {
                            iMax = iIlO2;
                        }
                        my.MY = iIlO2;
                    }
                }
                z = true;
            }
            i++;
        }
        Collections.sort(this.Bc, Cc);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C0015EO c0015eo = (C0015EO) getChildAt(i4).getLayoutParams();
                if (!c0015eo.IlO) {
                    c0015eo.EO = 0.0f;
                }
            }
            IlO(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        MY myIlO;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (myIlO = IlO(childAt)) != null && myIlO.MY == this.tV) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0015EO c0015eo = (C0015EO) layoutParams;
        boolean zEO = c0015eo.IlO | EO(view);
        c0015eo.IlO = zEO;
        if (this.kBB) {
            if (!zEO) {
                c0015eo.tV = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !IlO(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        MY myIlO;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (myIlO = IlO(childAt)) != null && myIlO.MY == this.tV && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.lEW.MY my;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (my = this.EO) == null || my.IlO() <= 1)) {
            this.uvo.finish();
            this.KC.finish();
        } else {
            if (!this.uvo.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.xF * width);
                this.uvo.setSize(height, width);
                zDraw = false | this.uvo.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.KC.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.AXM + 1.0f)) * width2);
                this.KC.setSize(height2, width2);
                zDraw |= this.KC.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.cl;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Ea = true;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        MY myIlO;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (myIlO = IlO(childAt)) != null && myIlO.MY == this.tV && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bc bc = new Bc(super.onSaveInstanceState());
        bc.MY = this.tV;
        com.bytedance.adsdk.ugeno.lEW.MY my = this.EO;
        if (my != null) {
            bc.EO = my.MY();
        }
        return bc;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.zPa;
            IlO(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.cl) {
            return false;
        }
        return true;
    }

    private void EO(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void vCE(int i) {
        tV tVVar = this.wD;
        if (tVVar != null) {
            tVVar.rp(i);
        }
        List<tV> list = this.Jz;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                tV tVVar2 = this.Jz.get(i2);
                if (tVVar2 != null) {
                    tVVar2.rp(i);
                }
            }
        }
        tV tVVar3 = this.nm;
        if (tVVar3 != null) {
            tVVar3.rp(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb */
    public boolean EO(int i) {
        boolean z;
        View viewFindFocus = findFocus();
        boolean zTV = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z = false;
                    break;
                }
                if (parent == this) {
                    z = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i == 17 || i == 1) {
                zTV = tV();
            } else if (i == 66 || i == 2) {
                zTV = Cc();
            }
        } else if (i == 17) {
            int i2 = IlO(this.DmF, viewFindNextFocus).left;
            int i3 = IlO(this.DmF, viewFindFocus).left;
            if (viewFindFocus != null && i2 >= i3) {
                zTV = tV();
            } else {
                zTV = viewFindNextFocus.requestFocus();
            }
        } else if (i == 66) {
            int i4 = IlO(this.DmF, viewFindNextFocus).left;
            int i5 = IlO(this.DmF, viewFindFocus).left;
            if (viewFindFocus == null || i4 > i5) {
                zTV = viewFindNextFocus.requestFocus();
            } else {
                zTV = Cc();
            }
        }
        if (zTV) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zTV;
    }

    public boolean Cc() {
        com.bytedance.adsdk.ugeno.lEW.MY my = this.EO;
        if (my == null || this.tV >= my.IlO() - 1) {
            return false;
        }
        IlO(this.tV + 1, true);
        return true;
    }

    public void IlO(int i, boolean z) {
        this.tl = false;
        IlO(i, z, false);
    }

    public boolean tV() {
        int i = this.tV;
        if (i <= 0) {
            return false;
        }
        IlO(i - 1, true);
        return true;
    }

    public void IlO(int i, boolean z, boolean z2) {
        IlO(i, z, z2, 0);
    }

    public void IlO(int i, boolean z, boolean z2, int i2) {
        com.bytedance.adsdk.ugeno.lEW.MY my = this.EO;
        if (my != null && my.IlO() > 0) {
            if (!z2 && this.tV == i && this.Bc.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.EO.IlO()) {
                i = this.EO.IlO() - 1;
            }
            int i3 = this.OOq;
            int i4 = this.tV;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.Bc.size(); i5++) {
                    this.Bc.get(i5).EO = true;
                }
            }
            boolean z3 = this.tV != i;
            if (this.Ea) {
                this.tV = i;
                if (z3) {
                    Cc(i);
                }
                requestLayout();
                return;
            }
            IlO(i);
            IlO(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public MY MY(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return IlO(view);
            }
        }
    }

    public MY MY(int i) {
        for (int i2 = 0; i2 < this.Bc.size(); i2++) {
            MY my = this.Bc.get(i2);
            if (my.MY == i) {
                return my;
            }
        }
        return null;
    }

    private void MY(int i, float f, int i2) {
        tV tVVar = this.wD;
        if (tVVar != null) {
            tVVar.IlO(i, f, i2);
        }
        List<tV> list = this.Jz;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                tV tVVar2 = this.Jz.get(i3);
                if (tVVar2 != null) {
                    tVVar2.IlO(i, f, i2);
                }
            }
        }
        tV tVVar3 = this.nm;
        if (tVVar3 != null) {
            tVVar3.IlO(i, f, i2);
        }
    }

    private void IlO(int i, boolean z, int i2, boolean z2) {
        MY MY2 = MY(i);
        int clientWidth = MY2 != null ? (int) (getClientWidth() * Math.max(this.xF, Math.min(MY2.Cc, this.AXM))) : 0;
        if (z) {
            IlO(clientWidth, 0, i2);
            if (z2) {
                Cc(i);
                return;
            }
            return;
        }
        if (z2) {
            Cc(i);
        }
        IlO(false);
        scrollTo(clientWidth, 0);
        tV(clientWidth);
    }

    private void MY(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.Tx : 0, null);
        }
    }

    private boolean MY(float f) {
        boolean z;
        boolean z2;
        float f2 = this.nvX - f;
        this.nvX = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.xF * clientWidth;
        float f4 = this.AXM * clientWidth;
        boolean z3 = false;
        MY my = this.Bc.get(0);
        ArrayList<MY> arrayList = this.Bc;
        MY my2 = arrayList.get(arrayList.size() - 1);
        if (my.MY != 0) {
            f3 = my.Cc * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (my2.MY != this.EO.IlO() - 1) {
            f4 = my2.Cc * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.uvo.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.KC.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.nvX += scrollX - i;
        scrollTo(i, getScrollY());
        tV(i);
        return z3;
    }

    public void IlO(tV tVVar) {
        if (this.Jz == null) {
            this.Jz = new ArrayList();
        }
        this.Jz.add(tVVar);
    }

    public void IlO(boolean z, Cc cc) {
        IlO(z, cc, 2);
    }

    public void IlO(boolean z, Cc cc, int i) {
        boolean z2 = cc != null;
        boolean z3 = z2 != (this.HTA != null);
        this.HTA = cc;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.pFe = z ? 2 : 1;
            this.Tx = i;
        } else {
            this.pFe = 0;
        }
        if (z3) {
            EO();
        }
    }

    public float IlO(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public void IlO(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.hp;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.bWL ? this.hp.getCurrX() : this.hp.getStartX();
            this.hp.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            IlO(false);
            EO();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fIlO = f2 + (IlO(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fIlO / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.EO.IlO(this.tV)) + this.zPa)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.bWL = false;
        this.hp.startScroll(i4, scrollY, i5, i6, iMin);
        postInvalidateOnAnimation();
    }

    public MY IlO(int i, int i2) {
        MY my = new MY();
        my.MY = i;
        my.IlO = this.EO.IlO(this, i);
        my.tV = this.EO.IlO(i);
        if (i2 >= 0 && i2 < this.Bc.size()) {
            this.Bc.add(i2, my);
        } else {
            this.Bc.add(my);
        }
        return my;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f1 */
    public void IlO(int i) {
        MY MY2;
        String hexString;
        MY myIlO;
        MY myIlO2;
        MY my;
        int i2 = this.tV;
        if (i2 != i) {
            MY2 = MY(i2);
            this.tV = i;
        } else {
            MY2 = null;
        }
        if (this.EO == null) {
            Bc();
            return;
        }
        if (this.tl) {
            Bc();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        int i3 = this.OOq;
        int iMax = Math.max(0, this.tV - i3);
        int iIlO = this.EO.IlO();
        int iMin = Math.min(iIlO - 1, this.tV + i3);
        if (iIlO == this.IlO) {
            int i4 = 0;
            while (true) {
                if (i4 < this.Bc.size()) {
                    myIlO = this.Bc.get(i4);
                    int i5 = myIlO.MY;
                    int i6 = this.tV;
                    if (i5 >= i6) {
                        if (i5 != i6) {
                            break;
                        } else {
                            break;
                        }
                    }
                    i4++;
                }
                myIlO = null;
                break;
            }
            if (myIlO == null && iIlO > 0) {
                myIlO = IlO(this.tV, i4);
            }
            if (myIlO != null) {
                int i7 = i4 - 1;
                MY my2 = i7 >= 0 ? this.Bc.get(i7) : null;
                int clientWidth = getClientWidth();
                float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - myIlO.tV) + (getPaddingLeft() / clientWidth);
                float f = 0.0f;
                for (int i8 = this.tV - 1; i8 >= 0; i8--) {
                    if (f >= paddingLeft && i8 < iMax) {
                        if (my2 == null) {
                            break;
                        }
                        if (i8 == my2.MY && !my2.EO) {
                            this.Bc.remove(i7);
                            this.EO.IlO(this, i8, my2.IlO);
                            i7--;
                            i4--;
                            if (i7 >= 0) {
                                my = this.Bc.get(i7);
                            } else {
                                my = null;
                            }
                            my2 = my;
                        }
                    } else {
                        if (my2 != null && i8 == my2.MY) {
                            f += my2.tV;
                            i7--;
                            if (i7 >= 0) {
                                my = this.Bc.get(i7);
                            } else {
                                my = null;
                            }
                        } else {
                            f += IlO(i8, i7 + 1).tV;
                            i4++;
                            if (i7 >= 0) {
                                my = this.Bc.get(i7);
                            } else {
                                my = null;
                            }
                        }
                        my2 = my;
                    }
                }
                float f2 = myIlO.tV;
                int i9 = i4 + 1;
                if (f2 < 2.0f) {
                    MY my3 = i9 < this.Bc.size() ? this.Bc.get(i9) : null;
                    float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                    int i10 = this.tV;
                    while (true) {
                        i10++;
                        if (i10 >= iIlO) {
                            break;
                        }
                        if (f2 >= paddingRight && i10 > iMin) {
                            if (my3 == null) {
                                break;
                            }
                            if (i10 == my3.MY && !my3.EO) {
                                this.Bc.remove(i9);
                                this.EO.IlO(this, i10, my3.IlO);
                                if (i9 < this.Bc.size()) {
                                    my3 = this.Bc.get(i9);
                                } else {
                                    my3 = null;
                                }
                            }
                        } else if (my3 != null && i10 == my3.MY) {
                            f2 += my3.tV;
                            i9++;
                            if (i9 < this.Bc.size()) {
                                my3 = this.Bc.get(i9);
                            } else {
                                my3 = null;
                            }
                        } else {
                            MY myIlO3 = IlO(i10, i9);
                            i9++;
                            f2 += myIlO3.tV;
                            if (i9 < this.Bc.size()) {
                                my3 = this.Bc.get(i9);
                            } else {
                                my3 = null;
                            }
                        }
                    }
                }
                IlO(myIlO, i4, MY2);
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C0015EO c0015eo = (C0015EO) childAt.getLayoutParams();
                c0015eo.vCE = i11;
                if (!c0015eo.IlO && c0015eo.EO == 0.0f && (myIlO2 = IlO(childAt)) != null) {
                    c0015eo.EO = myIlO2.tV;
                    c0015eo.Cc = myIlO2.MY;
                }
            }
            Bc();
            if (hasFocus()) {
                View viewFindFocus = findFocus();
                MY MY3 = viewFindFocus != null ? MY(viewFindFocus) : null;
                if (MY3 == null || MY3.MY != this.tV) {
                    for (int i12 = 0; i12 < getChildCount(); i12++) {
                        View childAt2 = getChildAt(i12);
                        MY myIlO4 = IlO(childAt2);
                        if (myIlO4 != null && myIlO4.MY == this.tV && childAt2.requestFocus(2)) {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        try {
            hexString = getResources().getResourceName(getId());
        } catch (Resources.NotFoundException unused) {
            hexString = Integer.toHexString(getId());
        }
        throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.IlO + ", found: " + iIlO + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.EO.getClass());
    }

    private void IlO(MY my, int i, MY my2) {
        int i2;
        int i3;
        MY my3;
        MY my4;
        int iIlO = this.EO.IlO();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.zPa / clientWidth : 0.0f;
        if (my2 != null) {
            int i4 = my2.MY;
            int i5 = my.MY;
            if (i4 < i5) {
                float fIlO = my2.Cc + my2.tV + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= my.MY && i7 < this.Bc.size()) {
                    MY my5 = this.Bc.get(i7);
                    while (true) {
                        my4 = my5;
                        if (i6 <= my4.MY || i7 >= this.Bc.size() - 1) {
                            break;
                        }
                        i7++;
                        my5 = this.Bc.get(i7);
                    }
                    while (i6 < my4.MY) {
                        fIlO += this.EO.IlO(i6) + f;
                        i6++;
                    }
                    my4.Cc = fIlO;
                    fIlO += my4.tV + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.Bc.size() - 1;
                float fIlO2 = my2.Cc;
                while (true) {
                    i4--;
                    if (i4 < my.MY || size < 0) {
                        break;
                    }
                    MY my6 = this.Bc.get(size);
                    while (true) {
                        my3 = my6;
                        if (i4 >= my3.MY || size <= 0) {
                            break;
                        }
                        size--;
                        my6 = this.Bc.get(size);
                    }
                    while (i4 > my3.MY) {
                        fIlO2 -= this.EO.IlO(i4) + f;
                        i4--;
                    }
                    fIlO2 -= my3.tV + f;
                    my3.Cc = fIlO2;
                }
            }
        }
        int size2 = this.Bc.size();
        float fIlO3 = my.Cc;
        int i8 = my.MY;
        int i9 = i8 - 1;
        this.xF = i8 == 0 ? fIlO3 : -3.4028235E38f;
        int i10 = iIlO - 1;
        this.AXM = i8 == i10 ? (my.tV + fIlO3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            MY my7 = this.Bc.get(i11);
            while (true) {
                i3 = my7.MY;
                if (i9 <= i3) {
                    break;
                }
                fIlO3 -= this.EO.IlO(i9) + f;
                i9--;
            }
            fIlO3 -= my7.tV + f;
            my7.Cc = fIlO3;
            if (i3 == 0) {
                this.xF = fIlO3;
            }
            i11--;
            i9--;
        }
        float fIlO4 = my.Cc + my.tV + f;
        int i12 = my.MY + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            MY my8 = this.Bc.get(i13);
            while (true) {
                i2 = my8.MY;
                if (i12 >= i2) {
                    break;
                }
                fIlO4 += this.EO.IlO(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.AXM = (my8.tV + fIlO4) - 1.0f;
            }
            my8.Cc = fIlO4;
            fIlO4 += my8.tV + f;
            i13++;
            i12++;
        }
        this.Dxv = false;
    }

    public MY IlO(View view) {
        for (int i = 0; i < this.Bc.size(); i++) {
            MY my = this.Bc.get(i);
            if (this.EO.IlO(view, my.IlO)) {
                return my;
            }
        }
        return null;
    }

    private void IlO(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.Bc.isEmpty()) {
            if (!this.hp.isFinished()) {
                this.hp.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        MY MY2 = MY(this.tV);
        int iMin = (int) ((MY2 != null ? Math.min(MY2.Cc, this.AXM) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            IlO(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063 */
    public void IlO(int i, float f, int i2) {
        int iMax;
        int width;
        int left;
        if (this.hL > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                C0015EO c0015eo = (C0015EO) childAt.getLayoutParams();
                if (c0015eo.IlO) {
                    int i4 = c0015eo.MY & 7;
                    if (i4 == 1) {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    } else {
                        if (i4 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i4 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    }
                    int i5 = iMax;
                    width = paddingLeft;
                    paddingLeft = i5;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        MY(i, f, i2);
        if (this.HTA != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((C0015EO) childAt2.getLayoutParams()).IlO) {
                    this.HTA.IlO(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.fdM = true;
    }

    private void IlO(boolean z) {
        boolean z2 = this.ts == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.hp.isFinished()) {
                this.hp.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.hp.getCurrX();
                int currY = this.hp.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        tV(currX);
                    }
                }
            }
        }
        this.tl = false;
        for (int i = 0; i < this.Bc.size(); i++) {
            MY my = this.Bc.get(i);
            if (my.EO) {
                my.EO = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                postOnAnimation(this.qvT);
            } else {
                this.qvT.run();
            }
        }
    }

    private boolean IlO(float f, float f2) {
        if (f >= this.dY || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.dY)) && f2 < 0.0f;
        }
        return true;
    }

    private int IlO(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.HSR || Math.abs(i2) <= this.ssS) {
            i += (int) (f + (i >= this.tV ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.Bc.size() <= 0) {
            return i;
        }
        MY my = this.Bc.get(0);
        ArrayList<MY> arrayList = this.Bc;
        return Math.max(my.MY, Math.min(i, arrayList.get(arrayList.size() - 1).MY));
    }

    private void IlO(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.zLG) {
            int i = actionIndex == 0 ? 1 : 0;
            this.nvX = motionEvent.getX(i);
            this.zLG = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.BS;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean IlO(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && IlO(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public boolean IlO(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return tV();
                }
                return EO(17);
            }
            if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return Cc();
                }
                return EO(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return EO(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return EO(1);
                }
            }
        }
        return false;
    }

    private Rect IlO(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
