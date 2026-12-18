package com.inmobi.media;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Ib extends k8 implements ViewPager.OnPageChangeListener {
    public final String b;
    public final ViewPager c;
    public final Point d;
    public final Point e;
    public boolean f;
    public d8 g;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ib(Context context) {
        super(context, (byte) 0);
        wh.p.g(context, "context");
        this.b = Ib.class.getSimpleName();
        this.d = new Point();
        this.e = new Point();
        setClipChildren(false);
        setLayerType(1, null);
        ViewPager viewPager = new ViewPager(getContext());
        this.c = viewPager;
        viewPager.addOnPageChangeListener(this);
        addView(viewPager);
    }

    public final void a(H7 h7, l8 l8Var, int i, int i2, d8 d8Var) {
        FrameLayout.LayoutParams layoutParams;
        wh.p.g(h7, "scrollableContainerAsset");
        wh.p.g(l8Var, "dataSource");
        D7 d7 = h7.B > 0 ? (D7) h7.A.get(0) : null;
        if (d7 != null) {
            HashMap map = d9.c;
            ViewGroup.LayoutParams layoutParamsA = N8.a(d7, this);
            wh.p.e(layoutParamsA, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            layoutParams = (FrameLayout.LayoutParams) layoutParamsA;
            layoutParams.setMarginStart(20);
            layoutParams.setMarginEnd(20);
            layoutParams.gravity = i2;
        } else {
            layoutParams = null;
        }
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            viewPager.setLayoutParams(layoutParams);
            viewPager.setAdapter(l8Var instanceof Q7 ? (Q7) l8Var : null);
            viewPager.setOffscreenPageLimit(2);
            viewPager.setPageMargin(16);
            viewPager.setCurrentItem(i);
        }
        this.g = d8Var;
    }

    public final void onPageScrollStateChanged(int i) {
        this.f = i != 0;
    }

    public final void onPageScrolled(int i, float f, int i2) {
        if (this.f) {
            invalidate();
        }
    }

    public final void onPageSelected(int i) {
        wh.p.f(this.b, "TAG");
        ViewPager viewPager = this.c;
        ViewGroup.LayoutParams layoutParams = viewPager != null ? viewPager.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        d8 d8Var = this.g;
        if (d8Var != null) {
            if (layoutParams2 != null) {
                d8Var.k = i;
                H7 h7B = d8Var.c.b(i);
                if (h7B != null) {
                    W7 w7 = d8Var.d;
                    wh.p.g(h7B, "asset");
                    X7 x7 = w7.a;
                    if (!x7.a) {
                        t7 t7Var = x7.b;
                        t7Var.getClass();
                        wh.p.g(h7B, "asset");
                        if (!t7Var.n.contains(Integer.valueOf(i)) && !t7Var.t) {
                            t7Var.m();
                            if (!t7Var.t) {
                                t7Var.n.add(Integer.valueOf(i));
                                h7B.y = System.currentTimeMillis();
                                if (t7Var.r) {
                                    HashMap mapA = t7Var.a(h7B);
                                    f5 f5Var = t7Var.j;
                                    if (f5Var != null) {
                                        String str = t7Var.m;
                                        wh.p.f(str, "TAG");
                                        ((g5) f5Var).a(str, "Page-view impression record request");
                                    }
                                    h7B.a("page_view", mapA, null, t7Var.j);
                                } else {
                                    t7Var.o.add(h7B);
                                }
                            }
                        }
                    }
                }
                int i2 = d8Var.k;
                int i3 = 1;
                if (i2 == 0) {
                    i3 = 8388611;
                } else if (i2 == d8Var.c.d() - 1) {
                    i3 = 8388613;
                }
                layoutParams2.gravity = i3;
            }
            ViewPager viewPager2 = this.c;
            if (viewPager2 != null) {
                viewPager2.requestLayout();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Point point = this.d;
        point.x = i / 2;
        point.y = i2 / 2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        double dCeil;
        double dCeil2;
        int i;
        ViewPager viewPager;
        wh.p.g(motionEvent, "ev");
        int action = motionEvent.getAction();
        if (action == 0) {
            this.e.x = (int) motionEvent.getX();
            this.e.y = (int) motionEvent.getY();
            Point point = this.d;
            int i2 = point.x;
            Point point2 = this.e;
            motionEvent.offsetLocation(i2 - point2.x, point.y - point2.y);
        } else if (action != 1) {
            Point point3 = this.d;
            int i3 = point3.x;
            Point point4 = this.e;
            motionEvent.offsetLocation(i3 - point4.x, point3.y - point4.y);
        } else {
            float f = this.e.x;
            float x = motionEvent.getX();
            ViewPager viewPager2 = this.c;
            wh.p.d(viewPager2);
            int currentItem = viewPager2.getCurrentItem();
            PagerAdapter adapter = this.c.getAdapter();
            wh.p.d(adapter);
            int count = adapter.getCount();
            int width = this.c.getWidth();
            int width2 = getWidth();
            if (currentItem == 0 || count - 1 == currentItem) {
                int i4 = width2 - width;
                if (currentItem == 0) {
                    float f2 = i4;
                    if (f > f2 && x > f2) {
                        dCeil2 = Math.ceil((x - f2) / width);
                        i = (int) dCeil2;
                    }
                    if (i != 0) {
                        motionEvent.setAction(3);
                        viewPager = this.c;
                        if (viewPager != null) {
                            viewPager.setCurrentItem(viewPager.getCurrentItem() + i);
                        }
                    }
                    Point point5 = this.d;
                    int i5 = point5.x;
                    Point point6 = this.e;
                    motionEvent.offsetLocation(i5 - point6.x, point5.y - point6.y);
                } else {
                    float f3 = i4;
                    if (f < f3 && x < f3) {
                        dCeil = Math.ceil((f3 - x) / width);
                        dCeil2 = -dCeil;
                        i = (int) dCeil2;
                    }
                    if (i != 0) {
                        motionEvent.setAction(3);
                        viewPager = this.c;
                        if (viewPager != null) {
                            viewPager.setCurrentItem(viewPager.getCurrentItem() + i);
                        }
                    }
                    Point point7 = this.d;
                    int i6 = point7.x;
                    Point point8 = this.e;
                    motionEvent.offsetLocation(i6 - point8.x, point7.y - point8.y);
                }
                i = 0;
                if (i != 0) {
                    motionEvent.setAction(3);
                    viewPager = this.c;
                    if (viewPager != null) {
                        viewPager.setCurrentItem(viewPager.getCurrentItem() + i);
                    }
                }
                Point point9 = this.d;
                int i7 = point9.x;
                Point point10 = this.e;
                motionEvent.offsetLocation(i7 - point10.x, point9.y - point10.y);
            } else {
                float f4 = (width2 - width) / 2;
                if (f >= f4 || x >= f4) {
                    float f5 = (width2 + width) / 2;
                    if (f <= f5 || x <= f5) {
                        i = 0;
                    } else {
                        dCeil2 = Math.ceil((x - f5) / width);
                    }
                    if (i != 0) {
                        motionEvent.setAction(3);
                        viewPager = this.c;
                        if (viewPager != null) {
                            viewPager.setCurrentItem(viewPager.getCurrentItem() + i);
                        }
                    }
                    Point point11 = this.d;
                    int i8 = point11.x;
                    Point point12 = this.e;
                    motionEvent.offsetLocation(i8 - point12.x, point11.y - point12.y);
                } else {
                    dCeil = Math.ceil((f4 - x) / width);
                    dCeil2 = -dCeil;
                }
                i = (int) dCeil2;
                if (i != 0) {
                    motionEvent.setAction(3);
                    viewPager = this.c;
                    if (viewPager != null) {
                        viewPager.setCurrentItem(viewPager.getCurrentItem() + i);
                    }
                }
                Point point13 = this.d;
                int i9 = point13.x;
                Point point14 = this.e;
                motionEvent.offsetLocation(i9 - point14.x, point13.y - point14.y);
            }
        }
        ViewPager viewPager3 = this.c;
        if (viewPager3 != null) {
            return viewPager3.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
