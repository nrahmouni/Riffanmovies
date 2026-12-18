package sg.bigo.ads.ad.interstitial;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.R;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.AutoNextLineLinearLayout;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class p {

    @NonNull
    public final d A;

    @NonNull
    public final e B;
    public c C;

    @Nullable
    private final f F;

    @Nullable
    private Runnable G;

    @Nullable
    private Runnable H;

    @Nullable
    private View I;
    private int M;
    private long N;
    private boolean O;

    @Nullable
    private Runnable P;
    public final Context a;

    @NonNull
    public final sg.bigo.ads.ad.b.c b;

    @Nullable
    public final sg.bigo.ads.api.core.c c;

    @Nullable
    public final sg.bigo.ads.api.a.m d;

    @Nullable
    public Runnable e;

    @Nullable
    public FrameLayout f;

    @Nullable
    public FrameLayout g;

    @Nullable
    public AlertDialog h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f76o;
    public boolean p;
    public int q;
    public long s;
    public List<Integer> t;
    public long u;

    @Nullable
    public Runnable v;

    @Nullable
    public Runnable w;

    @Nullable
    public Runnable x;

    @NonNull
    public final a z;
    public boolean i = true;
    private boolean J = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f74j = false;
    private boolean K = false;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f75l = false;
    public boolean m = false;
    public boolean n = false;
    public int r = 0;
    private long L = -1L;

    @NonNull
    private final List<Runnable> Q = new ArrayList();

    @NonNull
    public final b y = new b();
    public boolean D = false;
    public int E = 0;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.p$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!p.a(p.this)) {
                Runnable runnable = p.this.x;
                if (runnable != null) {
                    runnable.run();
                    p.this.x = null;
                }
                p.this.g();
            }
            p.b(p.this);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.p$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ sg.bigo.ads.ad.b.c b;
        public final /* synthetic */ sg.bigo.ads.api.core.c c;

        public AnonymousClass3(Context context, sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.core.c cVar2) {
            this.a = context;
            this.b = cVar;
            this.c = cVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p.a(p.this, this.a, this.b, this.c);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static class a {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;
        public boolean e;
        public int f;
        public boolean g;
        public int h;
        public boolean i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f77j;
        public float k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f78l;

        @Nullable
        public View m;

        @Nullable
        public View n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @Nullable
        public View f79o;

        @Nullable
        public p p;

        @NonNull
        public final Map<View, sg.bigo.ads.core.adview.h> q;

        @NonNull
        public final sg.bigo.ads.core.adview.h r;

        private a() {
            this.a = 0;
            this.q = new HashMap();
            this.r = new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.p.a.1
                public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Disable click by style config.");
                }
            };
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        public static /* synthetic */ View a(a aVar, View view, float f, float f2) {
            ArrayList arrayList = new ArrayList();
            aVar.a(view, f, f2, 0, new int[2], arrayList);
            if (arrayList.size() > 0) {
                return arrayList.get(arrayList.size() - 1);
            }
            return null;
        }

        private void a(View view, float f, float f2, int i, @NonNull int[] iArr, @NonNull List<View> list) {
            if (i > 10) {
                return;
            }
            int i2 = i + 1;
            if (view == null) {
                return;
            }
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            if (f > i3 && f < i3 + view.getWidth() && f2 > i4 && f2 < i4 + view.getHeight() && (view.getTag() instanceof Integer) && this.q.containsKey(view)) {
                list.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    a(viewGroup.getChildAt(i5), f, f2, i2, iArr, list);
                }
            }
        }

        private void a(final sg.bigo.ads.ad.b.c cVar, @NonNull final View view, final int i) {
            final int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.p.a.2
                public boolean a;
                public int b;
                public int c;
                public final /* synthetic */ int h = 11;

                private View a(float f) {
                    a aVar = a.this;
                    if (f < aVar.h) {
                        return aVar.n;
                    }
                    int i2 = aVar.f;
                    if (i2 <= 0 || f <= aVar.f77j - i2) {
                        return null;
                    }
                    return aVar.f79o;
                }

                /* JADX WARN: Code duplicated, block: B:29:0x00bc */
                /* JADX WARN: Code duplicated, block: B:30:0x00be */
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    boolean z;
                    int i2;
                    int iIntValue;
                    String str;
                    if (motionEvent.getActionMasked() == 0) {
                        a.this.k = motionEvent.getRawX();
                        a.this.f78l = motionEvent.getRawY();
                        this.b = view.getScrollX();
                        this.c = view.getScrollY();
                        this.a = false;
                        a aVar = a.this;
                        aVar.m = a(aVar.f78l);
                        a aVar2 = a.this;
                        if (aVar2.m == null) {
                            aVar2.m = a.a(aVar2, view, motionEvent.getRawX(), motionEvent.getRawY());
                        }
                        return !view.isScrollContainer();
                    }
                    if (motionEvent.getActionMasked() == 2) {
                        if (i == 3 && (Math.abs(motionEvent.getRawX() - a.this.k) >= scaledTouchSlop || Math.abs(motionEvent.getRawY() - a.this.f78l) >= scaledTouchSlop)) {
                            this.a = true;
                        }
                    } else if (motionEvent.getActionMasked() == 1) {
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        View viewA = a(rawY);
                        if (viewA == null) {
                            viewA = a.a(a.this, view, motionEvent.getRawX(), motionEvent.getRawY());
                        }
                        int i3 = i;
                        if (i3 == 2) {
                            if (a.this.m == viewA) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else if (i3 == 3) {
                            a aVar3 = a.this;
                            if (aVar3.m != viewA || this.a || Math.abs(rawX - aVar3.k) >= scaledTouchSlop || Math.abs(rawY - a.this.f78l) >= scaledTouchSlop) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else if (viewA != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            sg.bigo.ads.core.adview.h hVarA = null;
                            a aVar4 = a.this;
                            if (viewA == aVar4.n) {
                                viewA = view;
                                sg.bigo.ads.ad.b.c cVar2 = cVar;
                                hVarA = aVar4.a(cVar2, aVar4.i ? cVar2 : aVar4.r);
                                iIntValue = 24;
                                if (!a.this.i) {
                                    str = "Forbid click by up area.";
                                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", str);
                                }
                                i2 = iIntValue;
                            } else {
                                if (viewA == aVar4.f79o) {
                                    viewA = view;
                                    sg.bigo.ads.ad.b.c cVar3 = cVar;
                                    hVarA = aVar4.a(cVar3, aVar4.g ? cVar3 : aVar4.r);
                                    iIntValue = 25;
                                    if (!a.this.g) {
                                        str = "Forbid click by below area.";
                                        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", str);
                                    }
                                } else {
                                    if (viewA != null) {
                                        hVarA = aVar4.q.get(viewA);
                                        Object tag = viewA.getTag();
                                        if (tag instanceof Integer) {
                                            iIntValue = ((Integer) tag).intValue();
                                        }
                                    }
                                    i2 = 0;
                                }
                                i2 = iIntValue;
                            }
                            if (viewA != null) {
                                if (hVarA == null) {
                                    hVarA = a.this.r;
                                }
                                sg.bigo.ads.core.adview.h hVar = hVarA;
                                int[] iArr = new int[2];
                                View view3 = view2;
                                view3.getLocationOnScreen(iArr);
                                View view4 = view;
                                int x = (int) motionEvent.getX();
                                int y = (int) motionEvent.getY();
                                a aVar5 = a.this;
                                int left = ((int) aVar5.k) - iArr[0];
                                int i4 = ((int) aVar5.f78l) - iArr[1];
                                int i5 = this.h;
                                int i6 = 0;
                                int top2 = i4;
                                int top3 = y;
                                int left2 = x;
                                while (i6 < 100 && (view3.getParent() instanceof ViewGroup)) {
                                    i6++;
                                    if (view3 == view4 || (view3 instanceof NativeAdView)) {
                                        break;
                                    }
                                    left2 += view3.getLeft();
                                    left += view3.getLeft();
                                    top3 += view3.getTop();
                                    top2 += view3.getTop();
                                    view3 = (View) view3.getParent();
                                }
                                if (hVar != null) {
                                    hVar.a(left2, top3, left, top2, i5, i2);
                                }
                            }
                        }
                        if (Math.abs(rawX - a.this.k) < scaledTouchSlop && Math.abs(rawY - a.this.f78l) < scaledTouchSlop) {
                            return true;
                        }
                    }
                    return false;
                }
            });
        }

        private void a(sg.bigo.ads.ad.b.c cVar, @NonNull View view, @NonNull View view2, sg.bigo.ads.core.adview.h hVar, int i) {
            if (hVar == null) {
                view2.setOnTouchListener(null);
            } else {
                a(cVar, view, i);
            }
        }

        public final sg.bigo.ads.core.adview.h a(final sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.core.adview.h hVar) {
            return hVar == cVar ? new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.p.a.3
                public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
                    a.this.p.m = true;
                    cVar.a(i, i2, i3, i4, i5, i6);
                }
            } : hVar;
        }

        public final void a(sg.bigo.ads.ad.b.c cVar, @NonNull View view, @NonNull View view2, int i, @Nullable sg.bigo.ads.core.adview.h hVar) {
            if (view.getTag() != null) {
                sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Error that touch view exists another tag.");
            }
            view.setTag(R.id.content, "TouchView");
            view2.setTag(Integer.valueOf(i));
            if (hVar != null) {
                this.q.put(view2, hVar);
            }
            a(cVar, view, view2, hVar, this.a);
        }
    }

    public class b {
        public boolean a = false;

        public b() {
        }

        private void b(Runnable runnable) {
            p.b(p.this);
            sg.bigo.ads.common.n.d.a(2, runnable);
        }

        public final boolean a() {
            p pVar = p.this;
            if (pVar.i && !this.a) {
                this.a = true;
                Runnable runnable = pVar.w;
                if (runnable != null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to close button pressed in main page.");
                    b(runnable);
                    return true;
                }
            }
            return false;
        }

        public final boolean a(@Nullable Runnable runnable) {
            Runnable runnable2;
            p pVar = p.this;
            if (pVar.i && !this.a) {
                this.a = true;
                Runnable runnable3 = pVar.w;
                if (runnable3 == null && (runnable2 = pVar.v) != null) {
                    sg.bigo.ads.common.n.d.a(runnable2);
                    p pVar2 = p.this;
                    runnable3 = pVar2.v;
                    pVar2.w = runnable3;
                }
                if (runnable3 != null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to video completion.");
                    p.this.x = runnable;
                    b(runnable3);
                    return true;
                }
            }
            return false;
        }
    }

    public interface c {
        boolean a(Runnable runnable);
    }

    public static class d {
        public int a;
        public int b;
        public int c;

        private d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    public static class e {
        public long a;
        public boolean b;
        private boolean c;
        private final Map<Integer, Long> d;

        private e() {
            this.d = new HashMap();
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        public static int a(int i, boolean z) {
            if (i == 1) {
                return z ? 2 : 1;
            }
            if (i == 2) {
                return 4;
            }
            if (i == 3) {
                return 3;
            }
            if (i == 4) {
                return 5;
            }
            return i == 5 ? 6 : 0;
        }

        private static int a(@NonNull String str, int i) {
            return (str + i).hashCode();
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i, String str, int i2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iA = a(str, i2);
            if (this.d.get(Integer.valueOf(iA)) == null) {
                this.d.put(Integer.valueOf(iA), Long.valueOf(SystemClock.elapsedRealtime()));
                sg.bigo.ads.core.d.b.a(cVar, a(i, false), 1, String.valueOf(iA), 0L, false, 0, null);
            }
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i, String str, int i2, int i3, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iA = a(str, i2);
            Long l2 = this.d.get(Integer.valueOf(iA));
            if (l2 == null) {
                return;
            }
            sg.bigo.ads.core.d.b.a(cVar, a(i, false), 6, String.valueOf(iA), SystemClock.elapsedRealtime() - l2.longValue(), true, i3, str2);
        }

        public final void a(sg.bigo.ads.api.core.c cVar, boolean z, int i, String str) {
            if (this.c || this.a <= 0) {
                return;
            }
            this.c = true;
            sg.bigo.ads.core.d.b.a(cVar, a(1, z), 4, null, SystemClock.elapsedRealtime() - this.a, true, i, str);
        }

        public final void b(sg.bigo.ads.api.core.c cVar, int i, String str, int i2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iA = a(str, i2);
            Long l2 = this.d.get(Integer.valueOf(iA));
            if (l2 == null) {
                return;
            }
            sg.bigo.ads.core.d.b.a(cVar, a(i, false), 5, String.valueOf(iA), SystemClock.elapsedRealtime() - l2.longValue(), false, 0, null);
        }
    }

    public p(Context context, @NonNull sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.core.c cVar2, sg.bigo.ads.api.a.m mVar, boolean z, f fVar, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        byte b2 = 0;
        this.f76o = false;
        this.z = new a(b2);
        this.A = new d(b2);
        this.B = new e(b2);
        this.a = context;
        this.b = cVar;
        this.c = cVar2;
        this.F = fVar;
        this.d = mVar;
        this.f76o = z;
        this.e = runnable;
        this.G = runnable2;
        this.H = runnable3;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x042e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r49v0, types: [sg.bigo.ads.ad.interstitial.p] */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.view.ViewGroup] */
    @Nullable
    private View a(Context context, sg.bigo.ads.ad.b.c cVar, final sg.bigo.ads.api.core.c cVar2, boolean z) {
        String strC;
        String strA;
        String strA2;
        String str;
        String[] strArr;
        String[] strArrD;
        String str2;
        int i;
        View viewA;
        int i2;
        View view;
        boolean z2;
        final String strB;
        View viewFindViewById;
        sg.bigo.ads.api.core.o.a aVarAu;
        String strN = cVar2.n();
        if (TextUtils.isEmpty(strN)) {
            return null;
        }
        sg.bigo.ads.api.core.c.d dVarQ = cVar2.q();
        if (dVarQ != null) {
            strC = dVarQ.a();
            strA = dVarQ.b();
            strA2 = dVarQ.c();
            String strF = dVarQ.f();
            String[] strArrE = dVarQ.e();
            strArrD = dVarQ.d();
            strArr = strArrE;
            str = strF;
        } else {
            strC = null;
            strA = null;
            strA2 = null;
            str = null;
            strArr = null;
            strArrD = null;
        }
        boolean z3 = cVar2 instanceof sg.bigo.ads.core.a.a;
        if (z3) {
            sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar2;
            if ((TextUtils.isEmpty(strC) || !URLUtil.isNetworkUrl(strC)) && (aVarAu = aVar.au()) != null) {
                strC = aVarAu.c();
            }
            if (TextUtils.isEmpty(strA)) {
                strA = aVar.s();
            }
            if (TextUtils.isEmpty(strA2)) {
                strA2 = aVar.t();
            }
            if (TextUtils.isEmpty(strC) || !URLUtil.isNetworkUrl(strC)) {
                if (aVar.aQ()) {
                    strC = sg.bigo.ads.common.o.b(context, aVar.aM());
                } else {
                    String strAS = aVar.aS();
                    if (!TextUtils.isEmpty(strAS) && URLUtil.isNetworkUrl(strAS)) {
                        strC = strAS;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(strA)) {
            strA = sg.bigo.ads.common.utils.a.a(context, R.string.bigo_ad_title_default, new Object[0]);
        }
        if (TextUtils.isEmpty(strA2)) {
            strA2 = sg.bigo.ads.common.utils.a.a(context, R.string.bigo_ad_description_default, new Object[0]);
        }
        String strC2 = (TextUtils.isEmpty(null) || sg.bigo.ads.common.utils.q.a() < 4.0f) ? sg.bigo.ads.ad.b.f.c(strN) : null;
        String strB2 = TextUtils.isEmpty(null) ? sg.bigo.ads.ad.b.f.b(strN) : null;
        String strA3 = TextUtils.isEmpty(null) ? sg.bigo.ads.ad.b.f.a(strN) : null;
        try {
            ?? r9 = this.f76o;
            try {
                if (r9 == 0) {
                    str2 = strA3;
                    r9 = 0;
                    i = R.layout.bigo_ad_layout_interstitial_mid_page_native_view;
                    viewA = sg.bigo.ads.common.utils.a.a(context, i, r9, false);
                } else if (z) {
                    str2 = strA3;
                    try {
                        viewA = sg.bigo.ads.common.utils.a.a(context, R.layout.bigo_ad_layout_interstitial_mid_page_native_view_landscape, null, false);
                    } catch (Throwable unused) {
                        return null;
                    }
                } else {
                    str2 = strA3;
                    f fVar = this.F;
                    if (fVar == null || !fVar.d) {
                        r9 = 0;
                        i = R.layout.bigo_ad_layout_interstitial_mid_page_native_fallback_view_landscape;
                    } else {
                        i = R.layout.bigo_ad_layout_interstitial_mid_page_native_fallback_view_download_info_landscape;
                        r9 = 0;
                    }
                    viewA = sg.bigo.ads.common.utils.a.a(context, i, r9, false);
                }
                View viewFindViewById2 = viewA == null ? null : viewA.findViewById(R.id.inter_mid_native_view);
                if (viewFindViewById2 == null) {
                    return viewA;
                }
                final AdImageView adImageView = (AdImageView) viewFindViewById2.findViewById(R.id.inter_iv_icon);
                String str3 = strB2;
                TextView textView = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_title);
                TextView textView2 = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_desc);
                TextView textView3 = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_desc_below);
                TextView textView4 = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_company_name);
                View viewFindViewById3 = viewFindViewById2.findViewById(R.id.inter_ll_start_rate);
                TextView textView5 = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_start_rate);
                TextView textView6 = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_comment);
                TextView textView7 = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_download_num);
                View viewFindViewById4 = viewFindViewById2.findViewById(R.id.inter_tv_download_num_desc);
                TextView textView8 = (TextView) viewFindViewById2.findViewById(R.id.inter_tv_age);
                View viewFindViewById5 = viewFindViewById2.findViewById(R.id.inter_iv_age);
                View viewFindViewById6 = viewFindViewById2.findViewById(R.id.bigo_ad_btn_cta);
                View viewFindViewById7 = viewFindViewById2.findViewById(R.id.bigo_ad_btn_cta_inner);
                View viewFindViewById8 = viewFindViewById2.findViewById(R.id.inter_tv_gp_info_extra_about);
                View viewFindViewById9 = viewFindViewById2.findViewById(R.id.inter_iv_gp_info_extra_arrow);
                ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.inter_ll_media);
                AutoNextLineLinearLayout autoNextLineLinearLayout = (AutoNextLineLinearLayout) viewFindViewById2.findViewById(R.id.inter_fbl_genre);
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) viewFindViewById2.findViewById(R.id.inter_fl_icon);
                String str4 = strA2;
                if (roundedFrameLayout != null) {
                    roundedFrameLayout.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context, 1));
                    roundedFrameLayout.setStrokeColor(sg.bigo.ads.common.utils.q.b("#05000000", -7829368));
                }
                int iA = r.a(cVar, this.A.c, null);
                if (z && (viewFindViewById = viewFindViewById2.findViewById(R.id.inter_ll_native_extra)) != null) {
                    viewFindViewById.setVisibility(0);
                }
                if (!TextUtils.isEmpty(strC) && adImageView != null) {
                    adImageView.setIconTag(true);
                    adImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    adImageView.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#FFE1E1E6", -7829368));
                    adImageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_icon_default_only_icon));
                    final ArrayList arrayList = new ArrayList();
                    sg.bigo.ads.common.p.g gVar = new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.p.4
                        public final void a(int i3, @NonNull String str5, String str6) {
                        }

                        public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar2) {
                            adImageView.setBackground(null);
                        }
                    };
                    adImageView.a(gVar);
                    arrayList.add(gVar);
                    a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            arrayList.clear();
                            adImageView.a();
                        }
                    });
                    adImageView.a(strC, cVar2.al());
                    a(viewFindViewById2, adImageView, 1, cVar, cVar);
                }
                if (!TextUtils.isEmpty(strA) && textView != null) {
                    textView.setText(strA);
                    a(viewFindViewById2, textView, 2, cVar, cVar);
                }
                if (!TextUtils.isEmpty(str4)) {
                    if (textView2 != null) {
                        textView2.setText(str4);
                        a(viewFindViewById2, textView2, 6, cVar, cVar);
                    }
                    if (z && textView3 != null) {
                        textView3.setText(strA2);
                        a(viewFindViewById2, textView3, 6, cVar, cVar);
                    }
                }
                if (TextUtils.isEmpty(str) || textView4 == null) {
                    i2 = iA;
                } else {
                    textView4.setVisibility(0);
                    textView4.setText(str);
                    i2 = iA;
                    textView4.setTextColor(i2);
                    a(viewFindViewById2, textView4, 26, cVar, cVar);
                }
                if (!TextUtils.isEmpty(strC2) && textView5 != null) {
                    textView5.setText(strC2);
                    a(viewFindViewById2, textView5, 26, cVar, cVar);
                }
                if (viewFindViewById3 != null) {
                    a(viewFindViewById2, viewFindViewById3, 26, cVar, cVar);
                }
                if (!TextUtils.isEmpty(str3) && str3 != null) {
                    textView6.setText(str3 + " " + sg.bigo.ads.common.utils.a.a(context, R.string.bigo_ad_comment_num_text, new Object[0]));
                    a(viewFindViewById2, textView6, 26, cVar, cVar);
                }
                if (!TextUtils.isEmpty(str2) && textView7 != null) {
                    textView7.setText(str2);
                    a(viewFindViewById2, textView7, 26, cVar, cVar);
                }
                if (viewFindViewById4 != null) {
                    a(viewFindViewById2, viewFindViewById4, 26, cVar, cVar);
                }
                if (!TextUtils.isEmpty("Everyone") && textView8 != null) {
                    textView8.setText("Everyone");
                    a(viewFindViewById2, textView8, 26, cVar, cVar);
                }
                if (viewFindViewById5 != null) {
                    a(viewFindViewById2, viewFindViewById5, 26, cVar, cVar);
                }
                if (viewFindViewById6 != null) {
                    if (viewFindViewById7 != null) {
                        viewFindViewById7.setBackgroundColor(i2);
                    }
                    a(viewFindViewById2, viewFindViewById6, 7, cVar, cVar);
                }
                if (z && strArr != null && strArr.length > 0 && viewGroup != null) {
                    a(context, viewGroup, cVar, cVar2, strArr);
                }
                if (z || !z3) {
                    view = viewFindViewById2;
                } else {
                    view = viewFindViewById2;
                    RoundedFrameLayout roundedFrameLayout2 = (RoundedFrameLayout) view.findViewById(R.id.inter_ll_fallback_media);
                    if (roundedFrameLayout2 != null) {
                        roundedFrameLayout2.setVisibility(0);
                    }
                    final AdImageView adImageView2 = (AdImageView) view.findViewById(R.id.inter_iv_fallback_media);
                    if (adImageView2 != null) {
                        sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) cVar2;
                        String strAS2 = aVar2.aS();
                        if (!TextUtils.isEmpty(strAS2) && URLUtil.isNetworkUrl(strAS2)) {
                            z2 = false;
                            strB = strAS2;
                        } else if (aVar2.aQ()) {
                            strB = sg.bigo.ads.common.o.b(context, aVar2.aM());
                            if (TextUtils.isEmpty(strB)) {
                                z2 = false;
                                strB = null;
                            } else {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                            strB = null;
                        }
                        if (!TextUtils.isEmpty(strB)) {
                            final ArrayList arrayList2 = new ArrayList();
                            if (!z2) {
                                this.B.a(cVar2, 4, strB, -1);
                            }
                            sg.bigo.ads.common.p.g gVar2 = new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.p.6
                                public final void a(int i3, @NonNull String str5, String str6) {
                                    p.this.B.a(cVar2, 4, strB, -1, i3, str5);
                                }

                                public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar2) {
                                    p.this.B.b(cVar2, 4, strB, -1);
                                }
                            };
                            adImageView2.a(gVar2);
                            arrayList2.add(gVar2);
                            a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    arrayList2.clear();
                                    adImageView2.a();
                                }
                            });
                            roundedFrameLayout2.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context, 1));
                            roundedFrameLayout2.setStrokeColor(sg.bigo.ads.common.utils.q.b("#08000000", -7829368));
                            adImageView2.a(strB, cVar2.al());
                            a aVar3 = this.z;
                            a(view, adImageView2, 5, cVar, aVar3.c ? cVar : aVar3.r);
                        }
                    }
                }
                if (strArrD != null && strArrD.length > 0 && autoNextLineLinearLayout != null) {
                    a(context, view, cVar, autoNextLineLinearLayout, strArrD);
                }
                if (viewFindViewById8 != null) {
                    a aVar4 = this.z;
                    a(view, viewFindViewById8, 27, cVar, aVar4.b ? cVar : aVar4.r);
                }
                if (viewFindViewById9 != null) {
                    a aVar5 = this.z;
                    a(view, viewFindViewById9, 27, cVar, aVar5.b ? cVar : aVar5.r);
                }
                a aVar6 = this.z;
                a(view, view, 18, cVar, aVar6.b ? cVar : aVar6.r);
                return viewA;
            } catch (Throwable unused2) {
                return r9;
            }
        } catch (Throwable unused3) {
            return null;
        }
    }

    @NonNull
    private FrameLayout a(@NonNull Context context, @NonNull View view, boolean z) {
        int i;
        FrameLayout frameLayout = new FrameLayout(context);
        int i2 = this.A.b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, z ? -1 : -2);
        if (i2 == 1) {
            int iA = sg.bigo.ads.common.utils.e.a(context, 10);
            layoutParams.topMargin = iA;
            layoutParams.bottomMargin = iA;
            layoutParams.leftMargin = iA;
            layoutParams.rightMargin = iA;
            i = 17;
        } else {
            layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context, 40);
            i = 80;
        }
        layoutParams.gravity = i;
        frameLayout.addView(view, layoutParams);
        return frameLayout;
    }

    @NonNull
    private static LinearLayout a(Context context, View view, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#F0F3F4", -7829368));
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.bigo_ad_btn_close);
        imageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_ic_close_gray_light));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 24), sg.bigo.ads.common.utils.e.a(context, 24), 21);
        layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 20);
        frameLayout.addView(imageView, layoutParams);
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, 48)));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, i));
        return linearLayout;
    }

    private void a(@NonNull Context context, View view, sg.bigo.ads.ad.b.c cVar, @NonNull AutoNextLineLinearLayout autoNextLineLinearLayout, @NonNull String[] strArr) {
        for (String str : strArr) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    TextView textView = new TextView(context);
                    textView.setText(str);
                    textView.setTextColor(sg.bigo.ads.common.utils.q.b("#5F6367", -7829368));
                    textView.setTextSize(13.0f);
                    textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 5), sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 5));
                    textView.setGravity(17);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setStroke(sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.q.b("#DBDDE0", -7829368));
                    gradientDrawable.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 14));
                    textView.setBackground(gradientDrawable);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, sg.bigo.ads.common.utils.e.a(context, 28));
                    layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context, 12);
                    layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 12);
                    a(view, textView, 27, cVar, cVar);
                    autoNextLineLinearLayout.addView(textView, layoutParams);
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    private void a(@NonNull Context context, ViewGroup viewGroup, sg.bigo.ads.ad.b.c cVar, @NonNull final sg.bigo.ads.api.core.c cVar2, @NonNull String[] strArr) {
        String[] strArr2;
        ViewGroup viewGroup2;
        String[] strArr3 = strArr;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        final ArrayList arrayList = new ArrayList();
        int i = 0;
        ViewGroup viewGroup3 = linearLayout;
        while (i < strArr3.length) {
            final String str = strArr3[i];
            if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
                strArr2 = strArr3;
                viewGroup2 = viewGroup3;
            } else {
                final int iA = sg.bigo.ads.common.utils.e.a(context, 200);
                final RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
                roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 4));
                roundedFrameLayout.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context, 1));
                roundedFrameLayout.setStrokeColor(sg.bigo.ads.common.utils.q.b("#08000000", -7829368));
                final AdImageView adImageView = new AdImageView(context);
                adImageView.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#FFE1E1E6", -7829368));
                adImageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_icon_default_only_icon));
                this.B.a(cVar2, 2, str, i);
                ViewGroup viewGroup4 = viewGroup3;
                final int i2 = i;
                sg.bigo.ads.common.p.g gVar = new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.p.8
                    public final void a(int i3, @NonNull String str2, String str3) {
                        p.this.B.a(cVar2, 2, str, i2, i3, str2);
                    }

                    public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                        ViewGroup.LayoutParams layoutParams;
                        adImageView.setBackground(null);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        if (width > 0 && height > 0 && (layoutParams = roundedFrameLayout.getLayoutParams()) != null) {
                            layoutParams.width = (width * iA) / height;
                        }
                        adImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        p.this.B.b(cVar2, 2, str, i2);
                    }
                };
                adImageView.a(gVar);
                arrayList.add(gVar);
                a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        adImageView.a();
                    }
                });
                adImageView.a(str, cVar2.al());
                roundedFrameLayout.addView(adImageView, new FrameLayout.LayoutParams(-1, -1));
                a aVar = this.z;
                a(viewGroup, roundedFrameLayout, 5, cVar, aVar.c ? cVar : aVar.r);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 100), iA);
                layoutParams.leftMargin = i == 0 ? sg.bigo.ads.common.utils.e.a(context, 20) : sg.bigo.ads.common.utils.e.a(context, 12);
                strArr2 = strArr;
                if (i + 1 == strArr2.length) {
                    layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 20);
                }
                viewGroup2 = viewGroup4;
                viewGroup2.addView(roundedFrameLayout, layoutParams);
            }
            a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.10
                @Override // java.lang.Runnable
                public final void run() {
                    arrayList.clear();
                }
            });
            i++;
            strArr3 = strArr2;
            viewGroup3 = viewGroup2;
        }
        View view = viewGroup3;
        a aVar2 = this.z;
        a(viewGroup, viewGroup, 18, cVar, aVar2.d ? cVar : aVar2.r);
        viewGroup.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@NonNull View view, @NonNull View view2, int i, @NonNull sg.bigo.ads.ad.b.c cVar, @Nullable sg.bigo.ads.core.adview.h hVar) {
        a aVar = this.z;
        aVar.a(cVar, view, view2, i, aVar.a(cVar, hVar));
    }

    private void a(@NonNull Runnable runnable) {
        this.Q.add(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074 */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(p pVar, final Context context, final sg.bigo.ads.ad.b.c cVar, final sg.bigo.ads.api.core.c cVar2) {
        p pVar2;
        String[] strArrE;
        String strConcat;
        boolean z;
        sg.bigo.ads.core.h.e eVarA;
        p pVar3 = pVar;
        int i = 0;
        int i2 = 0;
        while (!pVar3.J) {
            if (i2 > 10) {
                pVar3.a(cVar2);
                return;
            }
            int i3 = pVar3.M;
            List<Integer> list = pVar3.t;
            if (list == null || i3 >= list.size()) {
                sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Failed to retrieve render way for index: " + i3 + ".");
                pVar3.a(cVar2);
                return;
            }
            Integer num = list.get(i3);
            pVar3.M++;
            int iIntValue = num.intValue();
            View viewA = null;
            if (iIntValue == 1) {
                sg.bigo.ads.common.t.a.a(i, 3, "InterstitialMidPageRenderer", "Start to render web view for mid page.");
                String strO = cVar2.o();
                if (TextUtils.isEmpty(strO) || !URLUtil.isNetworkUrl(strO)) {
                    strO = null;
                }
                if (TextUtils.isEmpty(strO)) {
                    String strN = cVar2.n();
                    if (TextUtils.isEmpty(strN)) {
                        strConcat = strO;
                        z = i;
                    } else {
                        strConcat = "https://play.google.com/store/apps/details?id=".concat(String.valueOf(strN));
                        z = 1;
                    }
                } else {
                    strConcat = strO;
                    z = i;
                }
                if (TextUtils.isEmpty(strConcat) || (eVarA = sg.bigo.ads.core.h.e.a(context)) == null) {
                    pVar2 = pVar3;
                    i2 = i2;
                } else {
                    pVar.a(eVarA, eVarA, 28, cVar, cVar);
                    final boolean z2 = z;
                    eVarA.setWebViewClient(new sg.bigo.ads.core.h.d() { // from class: sg.bigo.ads.ad.interstitial.p.13
                        public boolean a = false;

                        @Override // sg.bigo.ads.core.h.d
                        public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                            sg.bigo.ads.core.d.b.a(3002, 10105, "[MidPage] The render process was gone.");
                            if (this.a) {
                                return;
                            }
                            this.a = true;
                            p.a(p.this, context, cVar, cVar2, 1);
                            p.this.B.a(cVar2, z2, -1, "onRenderProcessGone");
                        }

                        @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
                        public final void onPageFinished(WebView webView, String str) {
                            super.onPageFinished(webView, str);
                            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "onPageFinished  ".concat(String.valueOf(str)));
                            if (this.a) {
                                return;
                            }
                            this.a = true;
                            p.this.a(1, z2);
                            e eVar = p.this.B;
                            sg.bigo.ads.api.core.c cVar3 = cVar2;
                            boolean z3 = z2;
                            if (eVar.b || eVar.a <= 0) {
                                return;
                            }
                            eVar.b = true;
                            sg.bigo.ads.core.d.b.a(cVar3, e.a(1, z3), 3, null, SystemClock.elapsedRealtime() - eVar.a, false, 0, null);
                        }

                        @Override // android.webkit.WebViewClient
                        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                            super.onPageStarted(webView, str, bitmap);
                            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "onPageStarted ".concat(String.valueOf(str)));
                        }

                        @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
                        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                            e eVar;
                            sg.bigo.ads.api.core.c cVar3;
                            int i4;
                            boolean z3;
                            super.onReceivedError(webView, webResourceRequest, webResourceError);
                            String string = "onReceivedError";
                            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "onReceivedError");
                            if (this.a) {
                                return;
                            }
                            this.a = true;
                            p.a(p.this, context, cVar, cVar2, 1);
                            if (webResourceError == null) {
                                eVar = p.this.B;
                                cVar3 = cVar2;
                                z3 = z2;
                                i4 = -1;
                            } else {
                                CharSequence description = webResourceError.getDescription();
                                e eVar2 = p.this.B;
                                sg.bigo.ads.api.core.c cVar4 = cVar2;
                                boolean z4 = z2;
                                int errorCode = webResourceError.getErrorCode();
                                string = description == null ? "null" : description.toString();
                                eVar = eVar2;
                                cVar3 = cVar4;
                                i4 = errorCode;
                                z3 = z4;
                            }
                            eVar.a(cVar3, z3, i4, string);
                        }

                        @Override // android.webkit.WebViewClient
                        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                            return true;
                        }
                    });
                    e eVar = pVar3.B;
                    if (eVar.a <= 0) {
                        eVar.a = SystemClock.elapsedRealtime();
                        sg.bigo.ads.core.d.b.a(cVar2, e.a(1, z), 1, null, 0L, false, 0, null);
                    }
                    eVarA.loadUrl(strConcat);
                    viewA = a(context, eVarA, -2);
                    pVar2 = pVar3;
                }
            } else {
                i2 = i2;
                if (iIntValue == 2) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Start to render native view for mid page.");
                    sg.bigo.ads.api.core.c.d dVarQ = cVar2.q();
                    if (dVarQ != null && (strArrE = dVarQ.e()) != null && strArrE.length > 0 && (viewA = pVar3.a(context, cVar, cVar2, true)) != null) {
                        pVar3.a(2, false);
                    }
                    pVar2 = pVar3;
                } else if (iIntValue == 3) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Start to render image view for mid page.");
                    final String strP = cVar2.p();
                    if (TextUtils.isEmpty(strP) || !URLUtil.isNetworkUrl(strP)) {
                        pVar2 = pVar;
                    } else {
                        final ImageView imageView = new ImageView(context);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setBackgroundColor(-1);
                        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1, 17));
                        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
                        roundedFrameLayout.setId(R.id.bigo_ad_btn_close);
                        roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 12));
                        View view = new View(context);
                        view.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#33000000", -7829368));
                        roundedFrameLayout.addView(view, new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 24), sg.bigo.ads.common.utils.e.a(context, 24), 17));
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setBackground(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_ic_close));
                        roundedFrameLayout.addView(imageView2, new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 12), 17));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 24), sg.bigo.ads.common.utils.e.a(context, 24), 53);
                        layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context, 18);
                        layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 22);
                        frameLayout.addView(roundedFrameLayout, layoutParams);
                        final FrameLayout frameLayoutB = pVar3.b(context, frameLayout, true);
                        final FrameLayout frameLayout2 = new FrameLayout(context);
                        frameLayout2.addView(frameLayoutB, new FrameLayout.LayoutParams(-1, -2, pVar3.A.b != 1 ? 80 : 17));
                        pVar3.B.a(cVar2, 3, strP, 100);
                        sg.bigo.ads.common.p.e.a(((sg.bigo.ads.ad.c) cVar).b.e, strP, cVar2.al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.p.11
                            public final void a(int i4, @NonNull String str, String str2) {
                                p.a(p.this, context, cVar, cVar2, 2);
                                p.this.B.a(cVar2, 3, strP, 100, i4, str);
                            }

                            public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                                final int width = bitmap.getWidth();
                                final int height = bitmap.getHeight();
                                frameLayout2.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.11.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i4;
                                        int i5;
                                        int width2 = frameLayout2.getWidth();
                                        int height2 = frameLayout2.getHeight();
                                        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                        if (width2 <= 0 || height2 <= 0 || (i4 = width) <= 0 || (i5 = height) <= 0) {
                                            layoutParams2.width = -1;
                                            layoutParams2.height = -1;
                                            return;
                                        }
                                        if ((i4 * 1.0f) / i5 > (width2 * 1.0f) / height2) {
                                            layoutParams2.width = width2;
                                            layoutParams2.height = (width2 * i5) / i4;
                                        } else {
                                            layoutParams2.width = (i4 * height2) / i5;
                                            layoutParams2.height = height2;
                                        }
                                        imageView.requestLayout();
                                    }
                                });
                                imageView.setImageBitmap(bitmap);
                                p pVar4 = p.this;
                                FrameLayout frameLayout3 = frameLayoutB;
                                ImageView imageView3 = imageView;
                                sg.bigo.ads.ad.b.c cVar3 = cVar;
                                a aVar = pVar4.z;
                                pVar4.a(frameLayout3, imageView3, 5, cVar3, aVar.c ? cVar3 : aVar.r);
                                p pVar5 = p.this;
                                FrameLayout frameLayout4 = frameLayoutB;
                                sg.bigo.ads.ad.b.c cVar4 = cVar;
                                a aVar2 = pVar5.z;
                                pVar5.a(frameLayout4, frameLayout4, 18, cVar4, aVar2.d ? cVar4 : aVar2.r);
                                p.this.a(3, false);
                                p.this.B.b(cVar2, 3, strP, 100);
                            }
                        });
                        pVar2 = pVar;
                        viewA = frameLayout2;
                    }
                } else if (iIntValue == 4) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Start to render fallback view for mid page.");
                    pVar2 = pVar;
                    viewA = pVar2.a(context, cVar, cVar2, false);
                    if (viewA != null) {
                        pVar2.a(4, false);
                    }
                } else {
                    pVar2 = pVar;
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Error content view id.");
                }
            }
            if (viewA != null) {
                pVar2.I = viewA;
                return;
            } else {
                i2++;
                pVar3 = pVar2;
                i = 0;
            }
        }
        sg.bigo.ads.common.t.a.a(i, 3, "InterstitialMidPageRenderer", "Failed to retrieve render way for already.");
    }

    public static /* synthetic */ void a(p pVar, final Context context, final sg.bigo.ads.ad.b.c cVar, final sg.bigo.ads.api.core.c cVar2, int i) {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view render failed, try next render way.");
        pVar.r = i;
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.15
            @Override // java.lang.Runnable
            public final void run() {
                p.a(p.this, context, cVar, cVar2);
            }
        });
    }

    @UiThread
    private void a(sg.bigo.ads.api.core.c cVar) {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "All render way failed.");
        this.f74j = true;
        sg.bigo.ads.core.d.b.a(cVar, "0", e.a(this.q, this.p), this.r);
        e();
    }

    public static /* synthetic */ boolean a(p pVar) {
        String str;
        String str2;
        final Context context = pVar.a;
        final sg.bigo.ads.ad.b.c cVar = pVar.b;
        final sg.bigo.ads.api.core.c cVar2 = pVar.c;
        if (pVar.a(context, cVar, cVar2, pVar.d)) {
            final int i = pVar.q;
            final boolean z = pVar.p;
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Try show mid page.");
            View view = pVar.I;
            boolean z2 = pVar.J;
            boolean z3 = pVar.f74j;
            if (z2 && view != null) {
                StringBuilder sb = new StringBuilder("Show mid page content, render way: ");
                if (i == 1) {
                    str2 = "WEB_VIEW";
                } else if (i == 2) {
                    str2 = "NATIVE";
                } else if (i == 3) {
                    str2 = "IMAGE";
                } else if (i != 4) {
                    str2 = i != 5 ? "UNKNOWN" : "LOADING";
                } else {
                    str2 = "FALLBACK";
                }
                sb.append(str2);
                sb.append(".");
                sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", sb.toString());
                if (pVar.j()) {
                    boolean z4 = pVar.q == 3;
                    final FrameLayout frameLayoutA = pVar.a(context, pVar.b(context, view, z4), z4);
                    pVar.K = true;
                    if (cVar2 instanceof sg.bigo.ads.core.a.a) {
                        ((sg.bigo.ads.core.a.a) cVar2).g(e.a(i, z));
                    }
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.18
                        @Override // java.lang.Runnable
                        public final void run() {
                            p pVar2 = p.this;
                            Context context2 = context;
                            sg.bigo.ads.ad.b.c cVar3 = cVar;
                            sg.bigo.ads.api.core.c cVar4 = cVar2;
                            FrameLayout frameLayout = frameLayoutA;
                            if (!pVar2.f75l) {
                                pVar2.a(context2, cVar3, cVar4, frameLayout);
                                pVar2.f = frameLayout;
                                return;
                            }
                            FrameLayout frameLayout2 = pVar2.g;
                            if (frameLayout2 != null) {
                                frameLayout2.removeAllViews();
                                pVar2.a(frameLayout);
                                frameLayout2.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                            }
                            pVar2.f = frameLayout2;
                            pVar2.f75l = false;
                            if ((cVar4 instanceof sg.bigo.ads.core.a.a) && pVar2.s == 0) {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                pVar2.s = jElapsedRealtime;
                                ((sg.bigo.ads.core.a.a) cVar4).b(jElapsedRealtime);
                            }
                            sg.bigo.ads.core.d.b.a(cVar4, "1", e.a(pVar2.q, pVar2.p), pVar2.r);
                        }
                    });
                }
                return true;
            }
            if (z3) {
                str = "Failed to show mid page due to unavailable.";
            } else {
                if (!z2 && view != null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page loading.");
                    if (pVar.j()) {
                        final FrameLayout frameLayout = new FrameLayout(context);
                        View viewA = sg.bigo.ads.common.utils.a.a(context, pVar.f76o ? R.layout.bigo_ad_layout_interstitial_mid_page_loading_view_landscape : R.layout.bigo_ad_layout_interstitial_mid_page_loading_view, null, false);
                        if (viewA != null) {
                            pVar.f75l = true;
                            FrameLayout frameLayoutA2 = pVar.a(context, (View) pVar.b(context, a(context, viewA, -1), true), true);
                            frameLayout.addView(frameLayoutA2, new FrameLayout.LayoutParams(-1, -1));
                            a aVar = pVar.z;
                            pVar.a(viewA, viewA, 18, cVar, aVar.b ? cVar : aVar.r);
                            a aVar2 = pVar.z;
                            pVar.a(frameLayoutA2, frameLayoutA2, 18, cVar, aVar2.b ? cVar : aVar2.r);
                            pVar.g = frameLayout;
                            if (cVar2 instanceof sg.bigo.ads.core.a.a) {
                                ((sg.bigo.ads.core.a.a) cVar2).g(6);
                            }
                            pVar.q = 5;
                            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.21
                                @Override // java.lang.Runnable
                                public final void run() {
                                    p.this.a(context, cVar, cVar2, frameLayout);
                                }
                            });
                        }
                    }
                    return true;
                }
                str = "Failed to show mid page due to unknown reason.";
            }
            sg.bigo.ads.common.t.a.a(0, "InterstitialMidPageRenderer", str);
        }
        return false;
    }

    @NonNull
    private FrameLayout b(@NonNull Context context, @NonNull View view, boolean z) {
        int i = this.A.b;
        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
        if (i == 1) {
            roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 12));
        } else {
            roundedFrameLayout.a(sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 0), sg.bigo.ads.common.utils.e.a(context, 0));
        }
        roundedFrameLayout.addView(view, new FrameLayout.LayoutParams(-1, z ? -1 : -2));
        return roundedFrameLayout;
    }

    public static /* synthetic */ void b(p pVar) {
        pVar.v = null;
        pVar.w = null;
    }

    private void i() {
        Runnable runnable;
        if (this.y.a) {
            if ((this.K || this.f75l) && this.n && (runnable = this.H) != null) {
                runnable.run();
                this.H = null;
            }
        }
    }

    private boolean j() {
        return (!this.i || this.K || this.k) ? false : true;
    }

    public final void a() {
        if (this.P != null || this.L <= 0) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.12
            @Override // java.lang.Runnable
            public final void run() {
                p pVar = p.this;
                pVar.f74j = true;
                pVar.h();
            }
        };
        this.P = runnable;
        sg.bigo.ads.common.n.d.a(2, runnable, this.L);
    }

    public final void a(int i, boolean z) {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view rendered.");
        this.J = true;
        this.q = i;
        this.p = z;
        if (this.f75l) {
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Loading page is showing, turn to show mid page.");
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.14
                @Override // java.lang.Runnable
                public final void run() {
                    p.a(p.this);
                }
            });
        }
    }

    public final void a(long j2) {
        Runnable runnable = this.v;
        this.N = SystemClock.elapsedRealtime();
        sg.bigo.ads.common.n.d.a(runnable);
        sg.bigo.ads.common.n.d.a(2, runnable, j2);
    }

    @UiThread
    public final void a(@NonNull final Context context, @NonNull final sg.bigo.ads.ad.b.c cVar, final sg.bigo.ads.api.core.c cVar2, @NonNull final FrameLayout frameLayout) {
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.22
            @Override // java.lang.Runnable
            public final void run() {
                p pVar = p.this;
                pVar.D = false;
                boolean zA = pVar.a(frameLayout);
                if (cVar2 instanceof sg.bigo.ads.core.a.a) {
                    p pVar2 = p.this;
                    if (pVar2.s == 0) {
                        pVar2.s = SystemClock.elapsedRealtime();
                        ((sg.bigo.ads.core.a.a) cVar2).b(p.this.s);
                    }
                }
                sg.bigo.ads.api.core.c cVar3 = cVar2;
                p pVar3 = p.this;
                sg.bigo.ads.core.d.b.a(cVar3, "1", e.a(pVar3.q, pVar3.p), p.this.r);
                Context context2 = context;
                if (context2 instanceof Activity) {
                    Activity activity = (Activity) context2;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        return;
                    }
                }
                AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setCancelable(!zA).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sg.bigo.ads.ad.interstitial.p.22.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        p pVar4 = p.this;
                        pVar4.k = true;
                        pVar4.f75l = false;
                    }
                }).create();
                alertDialogCreate.requestWindowFeature(1);
                alertDialogCreate.show();
                Window window = alertDialogCreate.getWindow();
                window.getDecorView().setPadding(0, 0, 0, 0);
                window.setGravity(17);
                window.setContentView(frameLayout);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
                p.this.h = alertDialogCreate;
                frameLayout.setVisibility(4);
                frameLayout.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.22.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                        int i = p.this.A.b;
                        frameLayout.setVisibility(0);
                        if (i == 1) {
                            sg.bigo.ads.ad.interstitial.c.d(frameLayout);
                        } else {
                            sg.bigo.ads.ad.interstitial.c.a(frameLayout, 400L, new sg.bigo.ads.common.utils.b.c());
                        }
                    }
                });
                p pVar4 = p.this;
                Runnable runnable2 = pVar4.e;
                if (runnable2 != null) {
                    runnable2.run();
                    pVar4.e = null;
                    pVar4.n = true;
                }
            }
        };
        c cVar3 = this.C;
        if (cVar3 != null) {
            this.D = cVar3.a(runnable);
        } else {
            runnable.run();
        }
    }

    public final boolean a(Context context, sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.core.c cVar2, sg.bigo.ads.api.a.m mVar) {
        String str;
        if (context == null) {
            str = "Invalid context.";
        } else if (cVar == null) {
            str = "Invalid native ad.";
        } else if (cVar2 == null) {
            str = "Invalid adData.";
        } else if (mVar == null) {
            str = "Invalid style config.";
        } else {
            if (!this.K) {
                return true;
            }
            str = "Mid page has been shown.";
        }
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", str);
        return false;
    }

    @UiThread
    public final boolean a(@NonNull FrameLayout frameLayout) {
        int iA;
        final View viewFindViewById = frameLayout.findViewById(R.id.bigo_ad_btn_cta);
        if (viewFindViewById != null && this.z.e) {
            sg.bigo.ads.ad.interstitial.c.e(viewFindViewById);
            a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.2
                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewById.clearAnimation();
                }
            });
        }
        final View viewFindViewById2 = frameLayout.findViewById(R.id.bigo_ad_btn_close);
        if (viewFindViewById2 == null) {
            return false;
        }
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.p.19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p.this.e();
            }
        });
        sg.bigo.ads.api.a.m mVar = this.d;
        if (mVar != null) {
            iA = mVar.a("mid_page.force_staying_time");
            if (iA < 0 || iA > 5) {
                iA = 3;
            }
        } else {
            iA = 0;
        }
        if (iA == 0) {
            viewFindViewById2.setVisibility(0);
            return true;
        }
        viewFindViewById2.setVisibility(4);
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.20
            @Override // java.lang.Runnable
            public final void run() {
                viewFindViewById2.setVisibility(0);
            }
        }, iA * 1000);
        return true;
    }

    public final void b() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Disable mid page.");
        this.i = false;
    }

    public final void c() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page resume.");
        sg.bigo.ads.api.a.m mVar = this.d;
        boolean z = mVar != null && mVar.a("endpage.is_endpage", 1) == 0 && !this.d.c("layer.is_show_layer") && -1 == this.E;
        if (this.m && !z) {
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Dismiss page after click.");
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.16
                @Override // java.lang.Runnable
                public final void run() {
                    p.this.f();
                }
            });
        } else {
            if (!this.O || this.u <= 0 || this.v == null) {
                return;
            }
            this.O = false;
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Resume show task for " + this.u + " ms.");
            a(this.u);
        }
    }

    public final void d() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page pause.");
        Runnable runnable = this.v;
        if (this.O || this.u <= 0 || runnable == null) {
            return;
        }
        this.O = true;
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Pause show task.");
        sg.bigo.ads.common.n.d.a(runnable);
        this.u -= SystemClock.elapsedRealtime() - this.N;
    }

    public final void e() {
        int i = this.A.b;
        final FrameLayout frameLayout = this.f75l ? this.g : this.f;
        if (frameLayout == null) {
            f();
            return;
        }
        sg.bigo.ads.common.utils.b.c cVar = new sg.bigo.ads.common.utils.b.c() { // from class: sg.bigo.ads.ad.interstitial.p.17
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                frameLayout.clearAnimation();
                frameLayout.setVisibility(8);
                p.this.f();
            }
        };
        if (i == 1) {
            sg.bigo.ads.ad.interstitial.c.c(frameLayout, cVar);
        } else {
            sg.bigo.ads.ad.interstitial.c.b(frameLayout, cVar);
        }
    }

    public final void f() {
        if (this.h != null) {
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Dismiss mid page.");
            this.h.dismiss();
            this.h = null;
            g();
            i();
        }
        h();
    }

    public final void g() {
        Runnable runnable;
        if (!this.n || (runnable = this.G) == null) {
            return;
        }
        runnable.run();
        this.e = null;
    }

    public final void h() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page clean unused resource.");
        Iterator<Runnable> it = this.Q.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.Q.clear();
        Runnable runnable = this.v;
        if (runnable != null) {
            sg.bigo.ads.common.n.d.a(runnable);
        }
        Runnable runnable2 = this.P;
        if (runnable2 != null) {
            sg.bigo.ads.common.n.d.a(runnable2);
        }
        this.v = null;
        this.w = null;
        this.k = true;
        this.f = null;
    }
}
