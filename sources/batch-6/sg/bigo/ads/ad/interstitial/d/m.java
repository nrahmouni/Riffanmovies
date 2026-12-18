package sg.bigo.ads.ad.interstitial.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Settings;
import okio.internal.ZipKt;
import sg.bigo.ads.R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.common.view.Indicator;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.common.view.ViewFlow;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m extends a {
    public LinearLayout A;
    public sg.bigo.ads.ad.interstitial.multi_img.view.c B;
    public sg.bigo.ads.ad.interstitial.multi_img.view.c C;
    public sg.bigo.ads.ad.interstitial.multi_img.a D;
    public sg.bigo.ads.ad.interstitial.multi_img.view.b E;
    public sg.bigo.ads.ad.interstitial.multi_img.b F;
    private final Set<sg.bigo.ads.ad.interstitial.multi_img.view.d> G;
    private final sg.bigo.ads.ad.b.a.a H;
    private final AtomicBoolean I;
    private final List<Runnable> J;
    public ViewFlow x;
    public Indicator y;
    public RoundedFrameLayout z;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.d.m$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[sg.bigo.ads.ad.interstitial.multi_img.d.values().length];
            a = iArr;
            try {
                iArr[sg.bigo.ads.ad.interstitial.multi_img.d.LTR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[sg.bigo.ads.ad.interstitial.multi_img.d.TILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public m(@NonNull sg.bigo.ads.ad.b.c cVar) {
        super(cVar);
        this.G = new HashSet();
        this.H = new sg.bigo.ads.ad.b.a.a() { // from class: sg.bigo.ads.ad.interstitial.d.m.1
            public final boolean a() {
                ViewFlow viewFlow = m.this.x;
                if (viewFlow != null) {
                    return viewFlow.h;
                }
                return false;
            }
        };
        this.I = new AtomicBoolean(false);
        this.J = new ArrayList();
    }

    private sg.bigo.ads.ad.interstitial.multi_img.view.a a(Context context, sg.bigo.ads.ad.interstitial.multi_img.c cVar, int i, String str, boolean z) {
        final sg.bigo.ads.ad.interstitial.multi_img.view.a aVar = new sg.bigo.ads.ad.interstitial.multi_img.view.a(context, this.F, cVar, D(), i, str, z, new ValueCallback<sg.bigo.ads.ad.interstitial.multi_img.view.a>() { // from class: sg.bigo.ads.ad.interstitial.d.m.4
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(sg.bigo.ads.ad.interstitial.multi_img.view.a aVar2) {
                final sg.bigo.ads.ad.interstitial.multi_img.view.a aVar3 = aVar2;
                m.this.a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.4.1
                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            synchronized (m.this.G) {
                                m.this.G.remove(aVar3);
                            }
                            aVar3.a(bitmap2);
                        }
                    }
                });
            }
        });
        ViewFlow.b bVar = new ViewFlow.b();
        bVar.a = -1;
        bVar.b = -1;
        bVar.c = false;
        bVar.d = cVar.d;
        this.x.addView(((sg.bigo.ads.ad.interstitial.multi_img.view.d) aVar).j, bVar);
        if (this.D != null) {
            ((sg.bigo.ads.ad.interstitial.multi_img.view.d) aVar).r = new sg.bigo.ads.ad.interstitial.multi_img.view.d.a() { // from class: sg.bigo.ads.ad.interstitial.d.m.5
                public final void a() {
                    m.this.D.a(m.this.x.a(((sg.bigo.ads.ad.interstitial.multi_img.view.d) aVar).j));
                }

                public final void b() {
                    ((sg.bigo.ads.ad.interstitial.multi_img.view.d) aVar).r = null;
                    a();
                }
            };
        }
        return aVar;
    }

    public static /* synthetic */ void a(m mVar, final long j, long j2, final long j3) {
        if (j > 0) {
            ViewFlow viewFlow = mVar.x;
            if (!viewFlow.g && !viewFlow.e()) {
                mVar.x.setScrollEnabled(false);
                int iA = sg.bigo.ads.common.utils.e.a(((a) mVar).q.getContext(), 40);
                final int scrollX = mVar.x.getScrollX();
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iA, 0);
                valueAnimatorOfInt.setDuration(2 * j3);
                valueAnimatorOfInt.setStartDelay(j2);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                final AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: sg.bigo.ads.ad.interstitial.d.m.12
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        m.a(m.this, j - 1, 300L, j3);
                    }
                };
                valueAnimatorOfInt.addListener(animatorListenerAdapter);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sg.bigo.ads.ad.interstitial.d.m.13
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (atomicBoolean.get()) {
                            return;
                        }
                        if (m.this.I.get()) {
                            atomicBoolean.set(true);
                            valueAnimator.removeListener(animatorListenerAdapter);
                            valueAnimator.cancel();
                            m.this.J.add(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.13.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                                    m.a(m.this, j, 300L, j3);
                                }
                            });
                            return;
                        }
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue instanceof Integer) {
                            m.this.x.scrollTo(scrollX + ((Integer) animatedValue).intValue(), m.this.x.getScrollY());
                        }
                    }
                });
                valueAnimatorOfInt.start();
                return;
            }
        }
        mVar.x.setScrollEnabled(true);
    }

    public final void A() {
        int iA = this.x.a(((sg.bigo.ads.ad.interstitial.multi_img.view.d) this.E).j);
        if (iA < 0 || iA == this.x.getCurrentItem()) {
            return;
        }
        this.x.b(iA);
    }

    @Nullable
    public final sg.bigo.ads.api.a.m B() {
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        if (bVar != null) {
            return bVar.a;
        }
        return null;
    }

    public boolean C() {
        return E() == sg.bigo.ads.ad.interstitial.multi_img.d.NONE;
    }

    public int D() {
        return w();
    }

    public sg.bigo.ads.ad.interstitial.multi_img.d E() {
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        return bVar != null ? bVar.b : sg.bigo.ads.ad.interstitial.multi_img.d.NONE;
    }

    public sg.bigo.ads.ad.interstitial.multi_img.c F() {
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        return bVar != null ? bVar.d : sg.bigo.ads.ad.interstitial.multi_img.c.FILL_MATCH_SELF;
    }

    public final void G() {
        this.I.set(true);
    }

    public final void H() {
        this.I.set(false);
        if (sg.bigo.ads.ad.interstitial.multi_img.f.a(this.x)) {
            sg.bigo.ads.ad.interstitial.multi_img.f.a(this.x, new ValueCallback<Integer>() { // from class: sg.bigo.ads.ad.interstitial.d.m.14
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Integer num) {
                    Iterator it = m.this.J.iterator();
                    while (it.hasNext()) {
                        m.this.x.post((Runnable) it.next());
                    }
                    m.this.J.clear();
                    sg.bigo.ads.ad.interstitial.multi_img.f.a(m.this.x, (ValueCallback<Integer>) null);
                }
            });
            return;
        }
        Iterator<Runnable> it = this.J.iterator();
        while (it.hasNext()) {
            this.x.post(it.next());
        }
        this.J.clear();
    }

    public void I() {
        if (C()) {
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        int iA = bVar != null ? bVar.a.a("video_play_page.multi_guide") : 0;
        switch (iA) {
            case Settings.HEADER_TABLE_SIZE /* 1 */:
            case Settings.ENABLE_PUSH /* 2 */:
            case 3:
            case Settings.MAX_CONCURRENT_STREAMS /* 4 */:
            case Settings.MAX_FRAME_SIZE /* 5 */:
                a(iA, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.this.x.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.m.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                m mVar = m.this;
                                if (mVar.x.g) {
                                    return;
                                }
                                m.a(mVar, 3L, 0L, 300L);
                            }
                        });
                    }
                });
                break;
            case Settings.MAX_HEADER_LIST_SIZE /* 6 */:
            case Settings.INITIAL_WINDOW_SIZE /* 7 */:
            case ZipKt.COMPRESSION_METHOD_DEFLATED /* 8 */:
            case 9:
            case Settings.COUNT /* 10 */:
                this.x.setFlipInterval((iA - 5) * 1000);
                this.x.c();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0089 */
    public void J() {
        View view;
        boolean z;
        View view2;
        sg.bigo.ads.ad.interstitial.w wVar = ((a) this).s;
        int i = wVar != null ? wVar.i : 0;
        View viewFindViewById = ((a) this).q.findViewById(R.id.inter_media_container);
        sg.bigo.ads.ad.b.a.a(viewFindViewById, 9);
        sg.bigo.ads.ad.b.a.a(this.x, 9);
        sg.bigo.ads.ad.interstitial.w wVar2 = ((a) this).s;
        if (wVar2 == null || !wVar2.g) {
            sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
            if (bVar != null && (view = ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar).l) != null) {
                ((MediaView) view).setOtherClickAreaClick(false);
            }
            ViewGroup viewGroup = ((a) this).q;
            sg.bigo.ads.core.adview.h hVar = sg.bigo.ads.ad.interstitial.q.F;
            sg.bigo.ads.ad.b.a.a(viewGroup, viewFindViewById, 8, hVar, 0);
            sg.bigo.ads.ad.b.a.a(((a) this).q, this.x, 8, hVar, 0);
        } else {
            sg.bigo.ads.ad.interstitial.multi_img.view.b bVar2 = this.E;
            if (bVar2 != null && (view2 = ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar2).l) != null) {
                ((MediaView) view2).setOtherClickAreaClick(true);
            }
            sg.bigo.ads.ad.b.a.a(((a) this).q, viewFindViewById, 8, ((sg.bigo.ads.ad.interstitial.t) this).c, i);
            sg.bigo.ads.ad.b.a.a(((a) this).q, this.x, 8, ((sg.bigo.ads.ad.interstitial.t) this).c, i);
        }
        int i2 = 3;
        if (C()) {
            i2 = i;
            z = false;
        } else {
            sg.bigo.ads.ad.interstitial.multi_img.b bVar3 = this.F;
            int iA = bVar3 != null ? bVar3.a.a("video_play_page.multi_click_type") : 1;
            if (iA == 2) {
                z = false;
            } else {
                if (iA != 3) {
                    i2 = i;
                } else if (i == 1 || i == 2) {
                    z = true;
                }
                z = false;
            }
        }
        sg.bigo.ads.ad.interstitial.w wVar3 = ((a) this).s;
        boolean z2 = wVar3 != null && wVar3.f;
        a(i, z2, i2, z);
        Iterator it = this.x.getItems().iterator();
        while (it.hasNext()) {
            Object tag = ((View) it.next()).getTag(sg.bigo.ads.ad.interstitial.multi_img.view.d.e);
            if (tag instanceof sg.bigo.ads.ad.interstitial.multi_img.view.d) {
                sg.bigo.ads.ad.interstitial.multi_img.view.d dVar = (sg.bigo.ads.ad.interstitial.multi_img.view.d) tag;
                sg.bigo.ads.ad.b.a.a(dVar.j, 5);
                ViewGroup viewGroup2 = ((a) this).q;
                RoundedFrameLayout roundedFrameLayout = dVar.j;
                if (z2) {
                    sg.bigo.ads.ad.b.c cVar = ((sg.bigo.ads.ad.interstitial.t) this).c;
                    if (z) {
                        sg.bigo.ads.ad.b.a.a(viewGroup2, roundedFrameLayout, 8, cVar, this.H);
                    } else {
                        sg.bigo.ads.ad.b.a.a(viewGroup2, roundedFrameLayout, 8, cVar, i2);
                    }
                } else {
                    sg.bigo.ads.ad.b.a.a(viewGroup2, roundedFrameLayout, 8, sg.bigo.ads.ad.interstitial.q.F, 0);
                }
            }
        }
    }

    public final boolean K() {
        View viewA;
        ViewFlow viewFlow = this.x;
        if (viewFlow == null) {
            return false;
        }
        List items = viewFlow.getItems();
        if (sg.bigo.ads.common.utils.k.a(items) || items.size() != 1 || (viewA = this.x.a(0)) == null) {
            return false;
        }
        Object tag = viewA.getTag(sg.bigo.ads.ad.interstitial.multi_img.view.d.e);
        if (tag instanceof sg.bigo.ads.ad.interstitial.multi_img.view.d) {
            sg.bigo.ads.ad.interstitial.multi_img.view.d dVar = (sg.bigo.ads.ad.interstitial.multi_img.view.d) tag;
            sg.bigo.ads.ad.interstitial.multi_img.c cVar = sg.bigo.ads.ad.interstitial.multi_img.c.FILL_MATCH_PARENT;
            dVar.a(cVar);
            dVar.a(4);
            this.x.setViewStyle(3);
            ((ViewFlow.b) viewA.getLayoutParams()).d = cVar.d;
            return true;
        }
        return false;
    }

    public void a(double d) {
        if (d <= 3.0d) {
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar = this.B;
            if (cVar != null) {
                cVar.a(false);
            }
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar2 = this.C;
            if (cVar2 != null) {
                cVar2.a(false);
                return;
            }
            return;
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.c cVar3 = this.B;
        if (cVar3 != null) {
            cVar3.a(true);
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.c cVar4 = this.C;
        if (cVar4 != null) {
            cVar4.a(true);
        }
    }

    public void a(int i, boolean z, int i2, boolean z2) {
        View view;
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar == null || (view = ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar).l) == null) {
            return;
        }
        if (z2) {
            sg.bigo.ads.ad.b.a.a(((a) this).q, view, 8, ((sg.bigo.ads.ad.interstitial.t) this).c, this.H);
        } else {
            sg.bigo.ads.ad.b.a.a(((a) this).q, view, 8, ((sg.bigo.ads.ad.interstitial.t) this).c, i2);
        }
        if (z) {
            ((MediaView) ((sg.bigo.ads.ad.interstitial.multi_img.view.d) this.E).l).setMediaAreaClickable(true);
            ((MediaView) ((sg.bigo.ads.ad.interstitial.multi_img.view.d) this.E).l).b().a(false);
        } else {
            ((MediaView) ((sg.bigo.ads.ad.interstitial.multi_img.view.d) this.E).l).setMediaAreaClickable(false);
            ((MediaView) ((sg.bigo.ads.ad.interstitial.multi_img.view.d) this.E).l).b().a(true);
        }
    }

    public final void a(@NonNull ViewGroup viewGroup, @NonNull View view, final sg.bigo.ads.ad.interstitial.t.a aVar, int i, int i2, int i3, @Nullable View... viewArr) {
        super.a(viewGroup, view, new sg.bigo.ads.ad.interstitial.t.a() { // from class: sg.bigo.ads.ad.interstitial.d.m.7
            public final Pair<String, String> a(@NonNull TextView textView, @Nullable String str, @Nullable String str2) {
                if (textView != null && textView.getTag() == 2 && sg.bigo.ads.common.utils.q.a(str2)) {
                    str2 = ((sg.bigo.ads.ad.interstitial.t) m.this).c.getDescription();
                }
                sg.bigo.ads.ad.interstitial.t.a aVar2 = aVar;
                return aVar2 != null ? aVar2.a(textView, str, str2) : Pair.create(str, str2);
            }
        }, i, i2, i3, viewArr);
        J();
    }

    public final void a(sg.bigo.ads.ad.interstitial.a aVar, @NonNull ViewGroup viewGroup, @NonNull sg.bigo.ads.ad.interstitial.w wVar, @NonNull sg.bigo.ads.ad.interstitial.multi_img.b bVar, sg.bigo.ads.ad.interstitial.f fVar) {
        this.F = bVar;
        a(aVar, viewGroup, wVar, bVar.a, fVar);
    }

    public void a(sg.bigo.ads.ad.interstitial.q qVar) {
    }

    public void b(int i) {
    }

    public final void f() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            ((MediaView) ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar).l).c();
        }
    }

    @Nullable
    public final ViewGroup k() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            return ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar).k;
        }
        return null;
    }

    @Nullable
    public final MediaView l() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            return (MediaView) ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar).l;
        }
        return null;
    }

    @Nullable
    public final Button m() {
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar = this.E;
        if (bVar != null) {
            return bVar.a;
        }
        return null;
    }

    public final void p() {
        super.p();
        synchronized (this.G) {
            if (this.G.isEmpty()) {
                return;
            }
            final HashSet hashSet = new HashSet(this.G);
            this.G.clear();
            a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.11
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 == null) {
                        synchronized (m.this.G) {
                            m.this.G.addAll(hashSet);
                        }
                        return;
                    }
                    for (sg.bigo.ads.ad.interstitial.multi_img.view.d dVar : hashSet) {
                        if (dVar instanceof sg.bigo.ads.ad.interstitial.multi_img.view.b) {
                            ((sg.bigo.ads.ad.interstitial.multi_img.view.b) dVar).a(bitmap2);
                        } else if (dVar instanceof sg.bigo.ads.ad.interstitial.multi_img.view.a) {
                            ((sg.bigo.ads.ad.interstitial.multi_img.view.a) dVar).a(bitmap2);
                        }
                    }
                }
            });
        }
    }

    public final void r() {
    }

    public final void s() {
    }

    @CallSuper
    public void t() {
        super.t();
        Context context = ((a) this).q.getContext();
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.F;
        List<String> listA = bVar != null ? bVar.a() : null;
        sg.bigo.ads.ad.interstitial.multi_img.b bVar2 = this.F;
        boolean z = bVar2 != null && bVar2.e;
        sg.bigo.ads.ad.interstitial.multi_img.d dVarE = E();
        sg.bigo.ads.ad.interstitial.multi_img.c cVarF = F();
        sg.bigo.ads.common.p pVarA = sg.bigo.ads.ad.interstitial.r.a(((sg.bigo.ads.ad.interstitial.t) this).c);
        this.x = (ViewFlow) ((a) this).q.findViewById(R.id.inter_media_ad_view_flow);
        this.y = (Indicator) ((a) this).q.findViewById(R.id.inter_vf_indicator);
        int iX = x();
        if (iX == 3 || iX == 4) {
            this.D = new sg.bigo.ads.ad.interstitial.multi_img.a(((a) this).q, this.x, ((a) this).o, iX);
        }
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar3 = new sg.bigo.ads.ad.interstitial.multi_img.view.b(context, cVarF, z(), w(), iX);
        this.E = bVar3;
        this.z = ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar3).j;
        ((MediaView) ((sg.bigo.ads.ad.interstitial.multi_img.view.d) bVar3).l).setImageBlurBorder(false);
        this.E.a(pVarA.b, pVarA.c);
        if (this.E.b()) {
            final boolean zAQ = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.t) this).c.f()).aQ();
            if (zAQ) {
                synchronized (this.G) {
                    this.G.add(this.E);
                }
            }
            if (this.D != null) {
                ((sg.bigo.ads.ad.interstitial.multi_img.view.d) this.E).r = new sg.bigo.ads.ad.interstitial.multi_img.view.d.a() { // from class: sg.bigo.ads.ad.interstitial.d.m.8
                    public final void a() {
                        m mVar = m.this;
                        m.this.D.a(mVar.x.a(((sg.bigo.ads.ad.interstitial.multi_img.view.d) mVar.E).j));
                    }

                    public final void b() {
                        ((sg.bigo.ads.ad.interstitial.multi_img.view.d) m.this.E).r = null;
                        a();
                    }
                };
            }
            a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.9
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null) {
                        if (zAQ) {
                            synchronized (m.this.G) {
                                m.this.G.remove(m.this.E);
                            }
                        }
                        m.this.E.a(bitmap2);
                    }
                }
            });
        }
        this.A = (LinearLayout) ((a) this).q.findViewById(R.id.inter_media_bottom_layout);
        if (sg.bigo.ads.common.utils.q.a(((sg.bigo.ads.ad.interstitial.t) this).c.getWarning())) {
            ((ViewGroup.MarginLayoutParams) this.A.getLayoutParams()).topMargin = sg.bigo.ads.common.utils.e.a(context, 8);
        }
        a(((a) this).p);
        if (this.F != null) {
            this.x.setDividerWidth(sg.bigo.ads.common.utils.e.a(context, dVarE.f));
            this.x.setContentMaxWidthSpace(sg.bigo.ads.common.utils.e.a(context, dVarE.i));
            this.x.setViewStyle(dVarE.j);
            this.x.setOnItemChangeListener(new sg.bigo.ads.ad.interstitial.multi_img.f(dVarE, this.y, this.D));
            int i = 0;
            for (int i2 = 0; listA != null && i2 < listA.size(); i2++) {
                String str = listA.get(i2);
                if (!TextUtils.isEmpty(str) && URLUtil.isNetworkUrl(str)) {
                    a(context, cVarF, iX, str, ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.t) this).c.f()).al());
                    i++;
                }
            }
            int iMax = Math.max(dVarE == sg.bigo.ads.ad.interstitial.multi_img.d.CENTER ? 2 - i : 0, 0);
            if (z) {
                iMax = Math.max(iMax, 1);
            }
            int i3 = iMax;
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i + 1;
                final sg.bigo.ads.ad.interstitial.multi_img.view.a aVarA = a(context, cVarF, iX, (String) null, false);
                final boolean zAQ2 = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.t) this).c.f()).aQ();
                if (zAQ2) {
                    synchronized (this.G) {
                        this.G.add(aVarA);
                    }
                }
                a(new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.interstitial.d.m.10
                    @Override // android.webkit.ValueCallback
                    public final /* synthetic */ void onReceiveValue(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            if (zAQ2) {
                                synchronized (m.this.G) {
                                    m.this.G.remove(aVarA);
                                }
                            }
                            aVarA.a(bitmap2);
                        }
                    }
                });
                i4++;
                i = i5;
            }
            sg.bigo.ads.ad.interstitial.multi_img.d dVar = sg.bigo.ads.ad.interstitial.multi_img.d.CENTER;
            int i6 = dVarE == dVar ? i >> 1 : 0;
            ViewFlow.b bVar4 = new ViewFlow.b();
            bVar4.a = pVarA.b;
            bVar4.b = pVarA.c;
            bVar4.c = true;
            bVar4.d = cVarF.d;
            this.x.addView(this.z, Math.max(0, i6), bVar4);
            int i7 = AnonymousClass6.a[dVarE.ordinal()];
            if (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) {
                ViewFlow.d dVar2 = new ViewFlow.d() { // from class: sg.bigo.ads.ad.interstitial.d.m.3
                    public final void a() {
                        ((sg.bigo.ads.ad.interstitial.t) m.this).c.a(8, 29);
                    }
                };
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context, true);
                this.B = cVar;
                this.x.setStartView(cVar.a);
                this.x.setOnStartViewShowListener(dVar2);
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar2 = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context, false);
                this.C = cVar2;
                this.x.setEndView(cVar2.a);
                this.x.setOnEndViewShowListener(dVar2);
            }
            int iA = dVarE == dVar ? this.x.a(this.z) : 0;
            this.x.b(iA);
            sg.bigo.ads.ad.interstitial.multi_img.a aVar = this.D;
            if (aVar != null) {
                aVar.b(iA);
            }
        }
        b(y());
        I();
    }

    public boolean z() {
        return false;
    }
}
