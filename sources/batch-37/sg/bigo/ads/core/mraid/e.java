package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e implements sg.bigo.ads.common.d.d {
    private final sg.bigo.ads.core.mraid.c.b A;
    private final sg.bigo.ads.core.mraid.c.b B;
    private int C;

    @NonNull
    public final Context a;

    @NonNull
    public final n b;

    @NonNull
    public final FrameLayout c;

    @NonNull
    public final sg.bigo.ads.core.mraid.a.a d;

    @NonNull
    public final j e;

    @NonNull
    public o f;

    @Nullable
    public b g;

    @Nullable
    public sg.bigo.ads.core.mraid.c.c h;

    @NonNull
    public final sg.bigo.ads.core.mraid.c i;

    @NonNull
    public final sg.bigo.ads.core.mraid.c j;

    @NonNull
    public final c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private WeakReference<Activity> f59l;

    @Nullable
    private ViewGroup m;

    @NonNull
    private final C0033e n;

    @Nullable
    private l o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private sg.bigo.ads.core.mraid.c.c f60p;

    @Nullable
    private Integer q;
    private final int r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f61t;
    private i u;
    private final h v;
    private boolean w;
    private boolean x;
    private sg.bigo.ads.core.mraid.a y;
    private final Handler z;

    public interface a extends b {
        void a(String str, String str2);
    }

    public interface b {
        void a();

        void a(@NonNull String str, @Nullable sg.bigo.ads.common.i iVar);

        boolean a(Activity activity, int i);

        void b();

        boolean b(Activity activity, int i);

        void c();

        void d();

        void e();

        void f();

        void g();
    }

    public class c {
        public int a;
        public int b;

        private c() {
            this.a = -1;
            this.b = -1;
        }

        public /* synthetic */ c(e eVar, byte b) {
            this();
        }

        public final void a() {
            int measuredWidth = e.this.h.getMeasuredWidth();
            int measuredHeight = e.this.h.getMeasuredHeight();
            this.a = measuredWidth;
            this.b = measuredHeight;
        }
    }

    public interface d {
        void a();
    }

    /* JADX INFO: renamed from: sg.bigo.ads.core.mraid.e$e, reason: collision with other inner class name */
    @VisibleForTesting
    public static class C0033e {

        @NonNull
        public final Handler a = new Handler(Looper.getMainLooper());

        @Nullable
        public a b;

        /* JADX INFO: renamed from: sg.bigo.ads.core.mraid.e$e$a */
        public static class a {

            @NonNull
            public final View[] a;

            @NonNull
            public final Handler b;

            @Nullable
            public Runnable c;
            public int d;
            public final Runnable e;

            private a(@NonNull Handler handler, @NonNull View[] viewArr) {
                this.e = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.e.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        for (final View view : a.this.a) {
                            if (view.getHeight() > 0 || view.getWidth() > 0) {
                                a.a(a.this);
                            } else {
                                view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.e.e.a.1.1
                                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                    public final boolean onPreDraw() {
                                        view.getViewTreeObserver().removeOnPreDrawListener(this);
                                        a.a(a.this);
                                        return true;
                                    }
                                });
                            }
                        }
                    }
                };
                this.b = handler;
                this.a = viewArr;
            }

            public /* synthetic */ a(Handler handler, View[] viewArr, byte b) {
                this(handler, viewArr);
            }

            public static /* synthetic */ void a(a aVar) {
                Runnable runnable;
                int i = aVar.d - 1;
                aVar.d = i;
                if (i != 0 || (runnable = aVar.c) == null) {
                    return;
                }
                runnable.run();
                aVar.c = null;
            }

            public final void a() {
                this.b.removeCallbacks(this.e);
                this.c = null;
            }
        }

        public final void a() {
            a aVar = this.b;
            if (aVar != null) {
                aVar.a();
                this.b = null;
            }
        }
    }

    public e(@NonNull Context context, @NonNull n nVar) {
        this(context, nVar, new sg.bigo.ads.core.mraid.c(nVar), new sg.bigo.ads.core.mraid.c(n.b), new C0033e());
    }

    @VisibleForTesting
    private e(@NonNull Context context, @NonNull n nVar, @NonNull sg.bigo.ads.core.mraid.c cVar, @NonNull sg.bigo.ads.core.mraid.c cVar2, @NonNull C0033e c0033e) {
        o oVar = o.a;
        this.f = oVar;
        this.f61t = true;
        this.u = i.c;
        this.w = true;
        byte b2 = 0;
        this.x = false;
        sg.bigo.ads.core.mraid.c.a aVar = new sg.bigo.ads.core.mraid.c.a() { // from class: sg.bigo.ads.core.mraid.e.3
            public final void a() {
                e eVar = e.this;
                eVar.i.a(h.b(eVar.a), h.a(eVar.a), h.d(eVar.a), h.c(eVar.a), eVar.c());
                eVar.i.a(eVar.b);
                sg.bigo.ads.core.mraid.c cVar3 = eVar.i;
                cVar3.a(cVar3.b());
                eVar.i.a(eVar.e);
                eVar.k();
                eVar.a(o.b);
                eVar.i.c("mraidbridge.notifyReadyEvent();");
                b bVar = e.this.g;
                if (bVar != null) {
                    bVar.a();
                }
            }

            public final void a(int i, int i2, int i3, int i4, @NonNull sg.bigo.ads.core.mraid.a.a.EnumC0032a enumC0032a, boolean z) throws sg.bigo.ads.core.mraid.d {
                e eVar = e.this;
                if (eVar.h == null) {
                    throw new sg.bigo.ads.core.mraid.d("Unable to resize after the WebView is destroyed");
                }
                o oVar2 = eVar.f;
                if (oVar2 == o.a || oVar2 == o.e) {
                    return;
                }
                if (oVar2 == o.d) {
                    throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an already expanded ad");
                }
                if (eVar.b == n.b) {
                    throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an interstitial ad");
                }
                eVar.k.a();
                Context context2 = eVar.a;
                int iA = sg.bigo.ads.common.utils.e.a(context2, i);
                int iA2 = sg.bigo.ads.common.utils.e.a(context2, i2);
                int iA3 = sg.bigo.ads.common.utils.e.a(context2, i3);
                int iA4 = sg.bigo.ads.common.utils.e.a(context2, i4);
                Rect rect = eVar.e.g;
                int i5 = rect.left + iA3;
                int i6 = rect.top + iA4;
                Rect rect2 = new Rect(i5, i6, iA + i5, i6 + iA2);
                if (!z) {
                    Rect rect3 = eVar.e.c;
                    if (rect2.width() > rect3.width() || rect2.height() > rect3.height()) {
                        throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + i2 + ") and offset (" + i3 + ", " + i4 + ") that doesn't allow the ad to appear within the max allowed size (" + eVar.e.d.width() + ", " + eVar.e.d.height() + ")");
                    }
                    rect2.offsetTo(e.a(rect3.left, rect2.left, rect3.right - rect2.width()), e.a(rect3.top, rect2.top, rect3.bottom - rect2.height()));
                }
                Rect rect4 = new Rect();
                eVar.d.a(enumC0032a, rect2, rect4);
                if (!eVar.e.c.contains(rect4)) {
                    throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + i2 + ") and offset (" + i3 + ", " + i4 + ") that doesn't allow the close region to appear within the max allowed size (" + eVar.e.d.width() + ", " + eVar.e.d.height() + ")");
                }
                if (!rect2.contains(rect4)) {
                    throw new sg.bigo.ads.core.mraid.d("resizeProperties specified a size (" + i + ", " + iA2 + ") and offset (" + i3 + ", " + i4 + ") that don't allow the close region to appear within the resized ad.");
                }
                eVar.d.setCloseVisible(false);
                eVar.d.setClosePosition(enumC0032a);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect2.width(), rect2.height());
                int i7 = rect2.left;
                Rect rect5 = eVar.e.c;
                layoutParams.leftMargin = i7 - rect5.left;
                layoutParams.topMargin = rect2.top - rect5.top;
                o oVar3 = eVar.f;
                if (oVar3 == o.b) {
                    eVar.c.removeView(eVar.h);
                    eVar.c.setVisibility(4);
                    eVar.d.addView(eVar.h, new FrameLayout.LayoutParams(-1, -1));
                    eVar.j().addView(eVar.d, layoutParams);
                } else if (oVar3 == o.c) {
                    eVar.d.setLayoutParams(layoutParams);
                }
                eVar.d.setClosePosition(enumC0032a);
                eVar.a(o.c);
            }

            public final void a(@NonNull String str) {
                e.this.a(str);
            }

            public final void a(String str, String str2) {
                b bVar = e.this.g;
                if (bVar == null || !(bVar instanceof a)) {
                    return;
                }
                ((a) bVar).a(str, str2);
            }

            public final void a(String str, sg.bigo.ads.common.i iVar) {
                e.this.a(str, iVar);
            }

            public final void a(@Nullable String str, boolean z) throws sg.bigo.ads.core.mraid.d {
                e.this.a(str, z);
            }

            public final void a(sg.bigo.ads.core.mraid.b bVar) {
                if (e.this.j.c()) {
                    return;
                }
                e.this.i.a(bVar);
            }

            public final void a(boolean z) {
                if (e.this.j.c()) {
                    return;
                }
                e.this.i.a(z);
            }

            public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
                e.this.a(z, iVar);
            }

            public final boolean a(@NonNull JsResult jsResult) {
                return e.this.a(jsResult);
            }

            public final void b() {
                b bVar = e.this.g;
                if (bVar != null) {
                    bVar.b();
                }
            }

            public final void b(boolean z) {
                e.this.b(z);
            }

            public final void c() {
                e.this.h();
            }

            public final boolean d() {
                return e.this.a();
            }

            public final void e() {
                e.this.f();
            }

            public final void f() {
                e.this.g();
            }
        };
        this.A = aVar;
        sg.bigo.ads.core.mraid.c.b bVar = new sg.bigo.ads.core.mraid.c.b() { // from class: sg.bigo.ads.core.mraid.e.4
            public final void a() {
                final e eVar = e.this;
                eVar.a(new Runnable() { // from class: sg.bigo.ads.core.mraid.e.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        e eVar2 = e.this;
                        eVar2.j.a(h.b(eVar2.a), h.a(e.this.a), h.d(e.this.a), h.c(e.this.a), e.this.c());
                        e eVar3 = e.this;
                        eVar3.j.a(eVar3.f);
                        e eVar4 = e.this;
                        eVar4.j.a(eVar4.b);
                        sg.bigo.ads.core.mraid.c cVar3 = e.this.j;
                        cVar3.a(cVar3.b());
                        e.this.j.c("mraidbridge.notifyReadyEvent();");
                    }
                });
            }

            public final void a(int i, int i2, int i3, int i4, @NonNull sg.bigo.ads.core.mraid.a.a.EnumC0032a enumC0032a, boolean z) throws sg.bigo.ads.core.mraid.d {
                throw new sg.bigo.ads.core.mraid.d("Not allowed to resize from an expanded state");
            }

            public final void a(@NonNull String str) {
                e.this.a(str);
            }

            public final void a(String str, @Nullable sg.bigo.ads.common.i iVar) {
                e.this.a(str, iVar);
            }

            public final void a(@Nullable String str, boolean z) {
            }

            public final void a(sg.bigo.ads.core.mraid.b bVar2) {
                e.this.i.a(bVar2);
                e.this.j.a(bVar2);
            }

            public final void a(boolean z) {
                e.this.i.a(z);
                e.this.j.a(z);
            }

            public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
                e.this.a(z, iVar);
            }

            public final boolean a(@NonNull JsResult jsResult) {
                return e.this.a(jsResult);
            }

            public final void b() {
            }

            public final void b(boolean z) {
                e.this.b(z);
            }

            public final void c() {
                e.this.h();
            }

            public final boolean d() {
                return e.this.a();
            }

            public final void e() {
                e.this.f();
            }

            public final void f() {
                e.this.g();
            }
        };
        this.B = bVar;
        this.C = -1;
        this.z = new Handler(Looper.getMainLooper());
        this.a = context;
        this.f59l = context instanceof Activity ? new WeakReference<>((Activity) context) : new WeakReference<>(null);
        this.b = nVar;
        this.i = cVar;
        this.j = cVar2;
        this.n = c0033e;
        this.k = new c(this, b2);
        this.f = oVar;
        this.e = new j(context, context.getResources().getDisplayMetrics().density);
        this.c = new FrameLayout(context);
        sg.bigo.ads.core.mraid.a.a aVar2 = new sg.bigo.ads.core.mraid.a.a(context);
        this.d = aVar2;
        aVar2.setOnCloseListener(new sg.bigo.ads.core.mraid.a.a.b() { // from class: sg.bigo.ads.core.mraid.e.1
            @Override // sg.bigo.ads.core.mraid.a.a.b
            public final void a() {
                e.this.g();
            }
        });
        View view = new View(context);
        view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.mraid.e.2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        aVar2.addView(view, new FrameLayout.LayoutParams(-1, -1));
        sg.bigo.ads.common.d.a.a().a(context, this);
        cVar.a = aVar;
        cVar2.a = bVar;
        this.v = new h();
        this.r = 4871;
    }

    public static int a(int i, int i2, int i3) {
        return Math.max(i, Math.min(i2, i3));
    }

    @VisibleForTesting
    private void a(int i) throws sg.bigo.ads.core.mraid.d {
        Activity activity = this.f59l.get();
        if (activity == null || !a(this.u)) {
            throw new sg.bigo.ads.core.mraid.d("Attempted to lock orientation to unsupported value: " + this.u.name());
        }
        if (this.q == null) {
            this.q = Integer.valueOf(activity.getRequestedOrientation());
        }
        b bVar = this.g;
        if (bVar == null || !bVar.a(activity, i)) {
            activity.setRequestedOrientation(i);
        }
    }

    private static void a(@NonNull WebView webView, boolean z) {
        if (z) {
            webView.stopLoading();
            webView.loadUrl("");
        }
        webView.onPause();
    }

    private static boolean a(int i, int i2) {
        return (i & i2) != 0;
    }

    @VisibleForTesting
    private boolean a(i iVar) {
        if (iVar == i.c) {
            return true;
        }
        Activity activity = this.f59l.get();
        if (activity == null) {
            return false;
        }
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, activity.getClass()), 0);
            if (a(activityInfo.configChanges, 128) && a(activityInfo.configChanges, 1024)) {
                return true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private void l() {
        this.i.a();
        this.h = null;
    }

    private void m() {
        this.j.a();
        this.f60p = null;
    }

    @VisibleForTesting
    private void n() throws sg.bigo.ads.core.mraid.d {
        int iA;
        i iVar = this.u;
        if (iVar != i.c) {
            iA = iVar.d;
        } else {
            if (this.f61t) {
                o();
                return;
            }
            Activity activity = this.f59l.get();
            if (activity == null) {
                throw new sg.bigo.ads.core.mraid.d("Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
            }
            iA = sg.bigo.ads.common.aa.b.a(activity);
        }
        a(iA);
    }

    @VisibleForTesting
    private void o() {
        Integer num;
        j().setSystemUiVisibility(this.s);
        Activity activity = this.f59l.get();
        if (activity != null && (num = this.q) != null) {
            b bVar = this.g;
            if (bVar != null && bVar.b(activity, num.intValue())) {
                return;
            } else {
                activity.setRequestedOrientation(this.q.intValue());
            }
        }
        this.q = null;
    }

    private boolean p() {
        return !this.d.a.isVisible();
    }

    private void q() {
        if (this.y != null) {
            this.a.getContentResolver().unregisterContentObserver(this.y);
            this.y = null;
        }
    }

    public final void a(Context context, Intent intent) {
        int rotation;
        if (!"android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) || (rotation = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay().getRotation()) == this.C) {
            return;
        }
        this.C = rotation;
        a((Runnable) null);
    }

    public final void a(@Nullable final Runnable runnable) {
        this.n.a();
        final sg.bigo.ads.core.mraid.c.c cVarB = b();
        if (cVarB == null) {
            return;
        }
        C0033e c0033e = this.n;
        C0033e.a aVar = new C0033e.a(c0033e.a, new View[]{this.c, cVarB}, (byte) 0);
        c0033e.b = aVar;
        aVar.c = new Runnable() { // from class: sg.bigo.ads.core.mraid.e.6
            @Override // java.lang.Runnable
            public final void run() {
                DisplayMetrics displayMetrics = e.this.a.getResources().getDisplayMetrics();
                j jVar = e.this.e;
                jVar.a.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
                jVar.a(jVar.a, jVar.b);
                int[] iArr = new int[2];
                ViewGroup viewGroupI = e.this.i();
                viewGroupI.getLocationOnScreen(iArr);
                j jVar2 = e.this.e;
                int i = iArr[0];
                int i2 = iArr[1];
                jVar2.c.set(i, i2, viewGroupI.getWidth() + i, viewGroupI.getHeight() + i2);
                jVar2.a(jVar2.c, jVar2.d);
                e.this.c.getLocationOnScreen(iArr);
                e eVar = e.this;
                j jVar3 = eVar.e;
                int i3 = iArr[0];
                int i4 = iArr[1];
                jVar3.g.set(i3, i4, eVar.c.getWidth() + i3, e.this.c.getHeight() + i4);
                jVar3.a(jVar3.g, jVar3.h);
                cVarB.getLocationOnScreen(iArr);
                j jVar4 = e.this.e;
                int i5 = iArr[0];
                int i6 = iArr[1];
                jVar4.e.set(i5, i6, cVarB.getWidth() + i5, cVarB.getHeight() + i6);
                jVar4.a(jVar4.e, jVar4.f);
                e eVar2 = e.this;
                eVar2.i.a(eVar2.e);
                if (e.this.j.c()) {
                    e eVar3 = e.this;
                    eVar3.j.a(eVar3.e);
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        aVar.d = aVar.a.length;
        aVar.b.post(aVar.e);
    }

    @VisibleForTesting
    public final void a(@NonNull String str) {
        MraidVideoActivity.a(this.a, str);
    }

    @VisibleForTesting
    public final void a(@NonNull String str, @Nullable sg.bigo.ads.common.i iVar) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if ("tel".equalsIgnoreCase(scheme) || "voicemail".equalsIgnoreCase(scheme) || "sms".equalsIgnoreCase(scheme) || "mailto".equalsIgnoreCase(scheme) || "geo".equalsIgnoreCase(scheme) || "google.streetview".equalsIgnoreCase(scheme)) {
            sg.bigo.ads.common.t.a.a(2, "MraidController", String.format("Uri scheme %s is not allowed.", uri.getScheme()));
            return;
        }
        b bVar = this.g;
        if (bVar != null) {
            bVar.a(str, iVar);
        }
    }

    public final void a(@NonNull String str, @Nullable d dVar) {
        a(dVar);
        this.i.a(str);
    }

    public final void a(@Nullable String str, boolean z) throws sg.bigo.ads.core.mraid.d {
        sg.bigo.ads.core.mraid.a.a aVar;
        sg.bigo.ads.core.mraid.c.c cVar;
        if (this.h == null) {
            throw new sg.bigo.ads.core.mraid.d("Unable to expand after the WebView is destroyed");
        }
        if (this.b == n.b) {
            return;
        }
        o oVar = this.f;
        o oVar2 = o.b;
        if (oVar == oVar2 || oVar == o.c) {
            n();
            boolean z3 = str != null;
            if (z3) {
                sg.bigo.ads.core.mraid.c.c cVarA = sg.bigo.ads.core.mraid.c.a(this.a);
                this.f60p = cVarA;
                if (cVarA == null) {
                    return;
                }
                this.j.a(cVarA);
                this.j.b(str);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            o oVar3 = this.f;
            if (oVar3 == oVar2) {
                this.s = j().getSystemUiVisibility();
                j().setSystemUiVisibility(this.r);
                if (z3) {
                    aVar = this.d;
                    cVar = this.f60p;
                } else {
                    this.k.a();
                    this.c.removeView(this.h);
                    this.c.setVisibility(4);
                    aVar = this.d;
                    cVar = this.h;
                }
                aVar.addView(cVar, layoutParams);
                j().addView(this.d, new FrameLayout.LayoutParams(-1, -1));
            } else if (oVar3 == o.c && z3) {
                this.d.removeView(this.h);
                this.c.addView(this.h, layoutParams);
                this.c.setVisibility(4);
                this.d.addView(this.f60p, layoutParams);
            }
            this.d.setLayoutParams(layoutParams);
            b(z);
            a(o.d);
        }
    }

    public final void a(@Nullable d dVar) {
        sg.bigo.ads.core.mraid.c.c cVarA = sg.bigo.ads.core.mraid.c.a(this.a);
        this.h = cVarA;
        if (cVarA == null) {
            return;
        }
        if (dVar != null) {
            dVar.a();
        }
        this.i.a(this.h);
        this.c.addView(this.h, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void a(@NonNull o oVar) {
        sg.bigo.ads.common.t.a.a(0, 3, "MraidController", "MRAID state set to ".concat(String.valueOf(oVar)));
        o oVar2 = this.f;
        this.f = oVar;
        this.i.a(oVar);
        sg.bigo.ads.core.mraid.c cVar = this.j;
        if (cVar.c) {
            cVar.a(oVar);
        }
        b bVar = this.g;
        if (bVar != null) {
            o oVar3 = o.d;
            if (oVar == oVar3) {
                bVar.d();
            } else if ((oVar2 == oVar3 && oVar == o.b) || oVar == o.e) {
                bVar.f();
            } else {
                o oVar4 = o.c;
                if ((oVar2 == oVar4 && oVar == o.b) || oVar == oVar4) {
                    bVar.e();
                }
            }
        }
        a((Runnable) null);
    }

    public final void a(boolean z) {
        this.w = true;
        q();
        sg.bigo.ads.core.mraid.c.c cVar = this.h;
        if (cVar != null) {
            a(cVar, z);
        }
        sg.bigo.ads.core.mraid.c.c cVar2 = this.f60p;
        if (cVar2 != null) {
            a(cVar2, z);
        }
    }

    @VisibleForTesting
    public final void a(boolean z, i iVar) throws sg.bigo.ads.core.mraid.d {
        if (!a(iVar)) {
            throw new sg.bigo.ads.core.mraid.d("Unable to force orientation to ".concat(String.valueOf(iVar)));
        }
        this.f61t = z;
        this.u = iVar;
        if (this.f == o.d || (this.b == n.b && !this.w)) {
            n();
        }
    }

    @VisibleForTesting
    public final boolean a() {
        l lVar = this.o;
        if (lVar != null) {
            return lVar.b();
        }
        return true;
    }

    @VisibleForTesting
    public final boolean a(@NonNull JsResult jsResult) {
        l lVar = this.o;
        if (lVar != null) {
            return lVar.a();
        }
        jsResult.confirm();
        return true;
    }

    @Nullable
    public final sg.bigo.ads.core.mraid.c.c b() {
        return this.j.c() ? this.f60p : this.h;
    }

    @VisibleForTesting
    public final void b(boolean z) {
        if (z == p()) {
            return;
        }
        this.d.setCloseVisible(!z);
    }

    @VisibleForTesting
    public final boolean c() {
        Activity activity = this.f59l.get();
        if (activity == null || b() == null) {
            return false;
        }
        if (this.b != n.a) {
            return true;
        }
        return h.a(activity);
    }

    public final void d() {
        this.w = false;
        k();
        sg.bigo.ads.core.mraid.c.c cVar = this.h;
        if (cVar != null) {
            cVar.onResume();
        }
        sg.bigo.ads.core.mraid.c.c cVar2 = this.f60p;
        if (cVar2 != null) {
            cVar2.onResume();
        }
    }

    public final void e() {
        this.n.a();
        try {
            sg.bigo.ads.common.d.a.a().a(this);
        } catch (IllegalArgumentException e) {
            if (!e.getMessage().contains("Receiver not registered")) {
                throw e;
            }
        }
        if (!this.w) {
            a(true);
        }
        u.b(this.d);
        l();
        m();
        o();
        q();
        this.m = null;
        u.b(this.c);
        u.b(this.d);
        this.x = true;
    }

    public final void f() {
        b bVar;
        if (this.b != n.b || (bVar = this.g) == null) {
            return;
        }
        bVar.g();
    }

    @VisibleForTesting
    public final void g() {
        o oVar;
        o oVar2;
        ViewGroup.LayoutParams layoutParams;
        sg.bigo.ads.core.mraid.c.c cVar;
        if (this.h == null || (oVar = this.f) == o.a || oVar == (oVar2 = o.e)) {
            return;
        }
        o oVar3 = o.d;
        if (oVar == oVar3 || this.b == n.b) {
            o();
        }
        o oVar4 = this.f;
        if (oVar4 != o.c && oVar4 != oVar3) {
            if (oVar4 == o.b) {
                this.c.setVisibility(4);
                a(oVar2);
                return;
            }
            return;
        }
        if (!this.j.c() || (cVar = this.f60p) == null) {
            this.d.removeView(this.h);
            this.c.addView(this.h, new FrameLayout.LayoutParams(-1, -1));
            this.c.setVisibility(0);
        } else {
            m();
            this.d.removeView(cVar);
        }
        c cVar2 = this.k;
        sg.bigo.ads.core.mraid.c.c cVar3 = e.this.h;
        if (cVar3 != null && cVar2.a > 0 && cVar2.b > 0 && (layoutParams = cVar3.getLayoutParams()) != null) {
            layoutParams.width = cVar2.a;
            layoutParams.height = cVar2.b;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
            }
            e.this.h.setLayoutParams(layoutParams);
        }
        u.b(this.d);
        a(o.b);
    }

    @VisibleForTesting
    public final void h() {
        b bVar = this.g;
        if (bVar != null) {
            bVar.c();
        }
    }

    @NonNull
    public final ViewGroup i() {
        ViewGroup viewGroup = this.m;
        if (viewGroup != null) {
            return viewGroup;
        }
        View viewA = u.a(this.f59l.get(), this.c);
        return viewA instanceof ViewGroup ? (ViewGroup) viewA : this.c;
    }

    @NonNull
    public final ViewGroup j() {
        if (this.m == null) {
            this.m = i();
        }
        return this.m;
    }

    public final void k() {
        o oVar;
        if (this.x || (oVar = this.f) == o.a || oVar == o.e || this.h == null) {
            return;
        }
        Context context = this.a;
        if (this.y != null) {
            q();
        }
        this.y = new sg.bigo.ads.core.mraid.a(this.z, context.getApplicationContext(), new sg.bigo.ads.core.mraid.a.a() { // from class: sg.bigo.ads.core.mraid.e.7
            public final void a(float f) {
                e.this.i.c("mraidbridge.notifyAudioVolumeChangeEvent(" + f + ");");
            }
        });
        context.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.y);
    }
}
