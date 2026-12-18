package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class P4 implements L9 {
    public final WeakReference a;
    public x b;
    public P c;
    public RelativeLayout d;
    public Q3 e;
    public I9 f;
    public float g;
    public f5 h;
    public final O4 i;
    public final N4 j;

    public final void a(Intent intent, SparseArray sparseArray) {
        Q3 q3;
        Window window;
        wh.p.g(intent, "intent");
        wh.p.g(sparseArray, "adContainers");
        if (!intent.hasExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX")) {
            b();
            return;
        }
        x xVar = (x) sparseArray.get(intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1));
        if (xVar == null) {
            b();
            return;
        }
        int intExtra = intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
        if (intExtra == 0) {
            w fullScreenEventsListener = xVar.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.a();
            }
            b();
            return;
        }
        if (intent.getBooleanExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false) && (this.a.get() instanceof InMobiAdActivity)) {
            Object obj = this.a.get();
            wh.p.e(obj, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
            if (!((InMobiAdActivity) obj).g) {
                Object obj2 = this.a.get();
                wh.p.e(obj2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                ((InMobiAdActivity) obj2).g = true;
                if (!(xVar instanceof Ya) ? false : ((Ya) xVar).H0) {
                    f5 f5Var = this.h;
                    if (f5Var != null) {
                        ((g5) f5Var).a("InMobiActivityViewHandler", "showInImmersiveMode");
                    }
                    Object obj3 = this.a.get();
                    InMobiAdActivity inMobiAdActivity = obj3 instanceof InMobiAdActivity ? (InMobiAdActivity) obj3 : null;
                    if (inMobiAdActivity != null && (window = inMobiAdActivity.getWindow()) != null) {
                        E3 e3 = E3.a;
                        if (e3.z()) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.layoutInDisplayCutoutMode = 3;
                            window.setAttributes(attributes);
                            WindowCompat.setDecorFitsSystemWindows(window, false);
                        } else if (e3.x()) {
                            WindowManager.LayoutParams attributes2 = window.getAttributes();
                            attributes2.layoutInDisplayCutoutMode = 1;
                            window.setAttributes(attributes2);
                            WindowCompat.setDecorFitsSystemWindows(window, false);
                        }
                        if (e3.z()) {
                            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                            if (insetsController != null) {
                                insetsController.setSystemBarsBehavior(2);
                            }
                            if (insetsController != null) {
                                insetsController.hide(WindowInsetsCompat.Type.systemBars());
                            }
                            if (insetsController != null) {
                                insetsController.hide(WindowInsetsCompat.Type.displayCutout());
                            }
                        } else if (e3.F()) {
                            window.getDecorView().setSystemUiVisibility(5638);
                        }
                    }
                } else {
                    Activity activity = (Activity) this.a.get();
                    if (activity != null) {
                        wh.p.g(activity, "<this>");
                        try {
                            activity.requestWindowFeature(1);
                            activity.getWindow().setFlags(1024, 1024);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if ((200 == intExtra && !wh.p.b("html", xVar.getMarkupType())) || ((202 == intExtra && !wh.p.b("htmlUrl", xVar.getMarkupType())) || (201 == intExtra && !wh.p.b("inmobiJson", xVar.getMarkupType())))) {
            w fullScreenEventsListener2 = xVar.getFullScreenEventsListener();
            if (fullScreenEventsListener2 != null) {
                fullScreenEventsListener2.a();
            }
            b();
            return;
        }
        try {
            this.b = xVar;
            xVar.setFullScreenActivityContext((Activity) this.a.get());
            a();
            Activity activity2 = (Activity) this.a.get();
            if (activity2 != null) {
                RelativeLayout relativeLayout = new RelativeLayout(activity2);
                relativeLayout.setId(65534);
                this.d = relativeLayout;
            }
            a(xVar);
            P p = this.c;
            if (p != null) {
                p.f();
            }
            Activity activity3 = (Activity) this.a.get();
            if (activity3 != null) {
                FrameLayout frameLayout = (FrameLayout) activity3.findViewById(R.id.content);
                RelativeLayout relativeLayout2 = frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null;
                RelativeLayout relativeLayout3 = this.d;
                if (relativeLayout3 != null && relativeLayout2 != null) {
                    RelativeLayout relativeLayout4 = (RelativeLayout) relativeLayout2.findViewById(65534);
                    if (relativeLayout4 != null) {
                        relativeLayout2.removeView(relativeLayout4);
                    }
                    relativeLayout2.addView(relativeLayout3);
                    P p2 = this.c;
                    if (p2 != null) {
                        p2.e();
                    }
                }
            }
            if (xVar instanceof Ya) {
                ((Ya) xVar).setEmbeddedBrowserJSCallbacks(this.j);
            }
            if ((xVar instanceof Ya) && (q3 = this.e) != null) {
                q3.setUserLeftApplicationListener(((Ya) xVar).getListener());
            }
        } catch (Exception e) {
            xVar.setFullScreenActivityContext(null);
            w fullScreenEventsListener3 = xVar.getFullScreenEventsListener();
            if (fullScreenEventsListener3 != null) {
                fullScreenEventsListener3.a();
            }
            b();
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public P4(InMobiAdActivity inMobiAdActivity) {
        wh.p.g(inMobiAdActivity, "activity");
        this.a = new WeakReference(inMobiAdActivity);
        this.f = J9.a(N3.g());
        this.g = 1.0f;
        this.i = new O4(this);
        this.j = new N4(this);
    }

    public final void b() {
        Activity activity = (Activity) this.a.get();
        if (activity instanceof InMobiAdActivity) {
            ((InMobiAdActivity) activity).finish();
        }
    }

    public final void c() {
        O3 o3D;
        if (this.e == null) {
            return;
        }
        x xVar = this.b;
        if (xVar == null) {
            o3D = N3.d();
        } else {
            if (!(!(xVar instanceof Ya) ? false : ((Ya) xVar).H0)) {
                Activity activity = (Activity) this.a.get();
                if (activity != null) {
                    wh.p.d(activity);
                    if (y2.a(activity)) {
                    }
                }
                o3D = N3.d();
            }
            o3D = N3.h();
        }
        float f = o3D.a;
        float f2 = o3D.c;
        float f3 = f * f2;
        float f4 = o3D.b * f2;
        if (J9.b(this.f)) {
            a(yh.b.b((1 - this.g) * f3), -1);
        } else {
            a(-1, yh.b.b((1 - this.g) * f4));
        }
    }

    public final void d() {
        try {
            Q3 q3 = this.e;
            if (q3 != null) {
                ViewParent parent = q3.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(q3);
                }
                ViewParent parent2 = q3.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.post(new z6.v1(q3));
                }
            }
            Q3 q4 = this.e;
            if (q4 != null) {
                Y3 y3 = q4.c;
                if (y3 != null) {
                    y3.destroy();
                }
                q4.c = null;
                q4.d = null;
                q4.e = null;
                Pd pd = q4.g;
                if (pd != null) {
                    pd.a();
                }
                q4.removeAllViews();
            }
            this.e = null;
        } catch (Exception unused) {
        }
    }

    public final void a() {
        Activity activity = (Activity) this.a.get();
        if (activity == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        if ((frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null) != null) {
            return;
        }
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setId(65519);
        relativeLayout.setBackgroundColor(0);
        frameLayout.removeAllViews();
        frameLayout.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r1 = new com.inmobi.media.D4(r4.a, r5, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.inmobi.media.x r5) {
        /*
            r4 = this;
            java.lang.ref.WeakReference r0 = r4.a
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            android.widget.RelativeLayout r0 = r4.d
            if (r0 != 0) goto L10
            return
        L10:
            java.lang.String r1 = r5.getMarkupType()
            int r2 = r1.hashCode()
            r3 = -1084172778(0xffffffffbf60d616, float:-0.8782667)
            if (r2 == r3) goto L40
            r3 = 3213227(0x3107ab, float:4.50269E-39)
            if (r2 == r3) goto L30
            r3 = 1236050372(0x49aca1c4, float:1414200.5)
            if (r2 != r3) goto L67
            java.lang.String r2 = "htmlUrl"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
            goto L38
        L30:
            java.lang.String r2 = "html"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
        L38:
            com.inmobi.media.D4 r1 = new com.inmobi.media.D4
            java.lang.ref.WeakReference r2 = r4.a
            r1.<init>(r2, r5, r0)
            goto L4f
        L40:
            java.lang.String r2 = "inmobiJson"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
            com.inmobi.media.b6 r1 = new com.inmobi.media.b6
            java.lang.ref.WeakReference r2 = r4.a
            r1.<init>(r2, r5, r0)
        L4f:
            r4.c = r1
            com.inmobi.media.I9 r0 = r4.f
            r1.a(r0)
            float r0 = r4.g
            r1.c = r0
            boolean r0 = r5 instanceof com.inmobi.media.Ya
            if (r0 != 0) goto L60
            r5 = 0
            goto L64
        L60:
            com.inmobi.media.Ya r5 = (com.inmobi.media.Ya) r5
            boolean r5 = r5.H0
        L64:
            r1.d = r5
            return
        L67:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "InMobiActivityViewHandler: Unknown Markup type"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P4.a(com.inmobi.media.x):void");
    }

    @Override // com.inmobi.media.L9
    public final void a(I9 i9) {
        wh.p.g(i9, "orientation");
        if (((Activity) this.a.get()) == null) {
            return;
        }
        P p = this.c;
        if (p != null) {
            p.a(i9);
        }
        I9 i10 = this.f;
        if (i10 != i9 && J9.b(i10) != J9.b(i9)) {
            Objects.toString(i9);
            this.f = i9;
            P p2 = this.c;
            if (p2 != null) {
                p2.e();
            }
            c();
            return;
        }
        Objects.toString(i9);
        this.f = i9;
    }

    public static final void a(P4 p4) {
        p4.g = 1.0f;
        P p = p4.c;
        if (p != null) {
            p.c = 1.0f;
            p.e();
        }
        Q3 q3 = p4.e;
        if (q3 != null) {
            q3.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        }
        p4.d();
    }

    public static final void a(Q3 q3) {
        wh.p.g(q3, "$this_run");
        q3.getParent().requestLayout();
    }

    public final void a(int i, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        Activity activity = (Activity) this.a.get();
        if (activity == null) {
            return;
        }
        J9.b(this.f);
        if (J9.b(this.f)) {
            layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(11);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(12);
        }
        RelativeLayout relativeLayout = (RelativeLayout) ((FrameLayout) activity.findViewById(R.id.content)).findViewById(65519);
        wh.p.d(relativeLayout);
        if (((RelativeLayout) relativeLayout.findViewById(65518)) != null) {
            Q3 q3 = this.e;
            if (q3 == null) {
                return;
            }
            q3.setLayoutParams(layoutParams);
            return;
        }
        Q3 q4 = this.e;
        if (q4 != null) {
            relativeLayout.addView(q4, layoutParams);
        }
    }
}
