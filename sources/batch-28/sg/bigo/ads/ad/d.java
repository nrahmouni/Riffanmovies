package sg.bigo.ads.ad;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.r;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class d<T extends Ad, U extends sg.bigo.ads.api.core.c> extends c<T, U> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public d<T, U>.a f39v;
    private boolean w;

    public final class a {
        private long f;
        private long g;
        private int h;
        private long i = 0L;
        private long j = 0L;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f40k = false;
        public int a = -1;
        public boolean b = false;
        public boolean c = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f41l = false;
        public final Runnable d = new Runnable() { // from class: sg.bigo.ads.ad.d.a.1
            @Override // java.lang.Runnable
            public final void run() {
                View view;
                a aVar = a.this;
                d dVar = d.this;
                if (((c) dVar).h || ((aVar.b && aVar.c) || (view = ((c) dVar).c) == null)) {
                    aVar.a();
                    return;
                }
                Rect rect = new Rect();
                boolean z = sg.bigo.ads.common.ab.a.a(view, rect) || (d.this.n() && sg.bigo.ads.api.core.b.b(d.this.o()));
                if (z) {
                    a aVar2 = a.this;
                    if (aVar2.a == -1) {
                        aVar2.a = u.a(view) ? 1 : 0;
                    }
                }
                if (z) {
                    a aVar3 = a.this;
                    if (!aVar3.b) {
                        a.a(aVar3, rect);
                    }
                    a aVar4 = a.this;
                    if (!aVar4.c) {
                        a.b(aVar4, rect);
                    }
                }
                a aVar5 = a.this;
                if (aVar5.b && aVar5.c) {
                    aVar5.a();
                } else {
                    sg.bigo.ads.common.n.d.a(2, aVar5.d, 500L);
                }
            }
        };

        public a() {
        }

        private float a(@NonNull Rect rect) {
            d dVar = d.this;
            if (((c) dVar).c == null || sg.bigo.ads.api.core.b.b(((c) dVar).b.a.x())) {
                return 0.0f;
            }
            float height = ((c) d.this).c.getHeight() * 1.0f * ((c) d.this).c.getWidth();
            float fHeight = rect.height() * 1.0f * rect.width();
            if (height <= 0.0f) {
                return 0.0f;
            }
            return fHeight / height;
        }

        public static /* synthetic */ void a(a aVar, Rect rect) {
            float fA;
            if (aVar.i == 0) {
                aVar.i = SystemClock.elapsedRealtime();
            }
            if (aVar.f40k) {
                fA = 0.0f;
            } else {
                fA = aVar.a(rect);
                View view = ((c) d.this).c;
                int i = aVar.h;
                if ((view != null && view.getMeasuredHeight() > 0 && view.getMeasuredWidth() > 0 && (i == 0 || ((float) i) <= 100.0f * fA)) || (sg.bigo.ads.api.core.b.b(d.this.o()) && !((c) d.this).g)) {
                    aVar.f40k = true;
                }
            }
            long jMax = aVar.a == 1 ? Math.max(r.a.a(1), aVar.f) : aVar.f;
            if (!aVar.f40k || SystemClock.elapsedRealtime() - aVar.i < jMax) {
                return;
            }
            if (fA == 0.0f) {
                fA = aVar.a(rect);
            }
            d.this.a("show_proportion", q.a("%.4f", new Object[]{Float.valueOf(fA)}));
            d.this.a_();
            aVar.b = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:23:0x0053 */
        /* JADX WARN: Code duplicated, block: B:26:0x0058 */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
        
            if (r0 != 12) goto L27;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void b() {
            /*
                r7 = this;
                boolean r0 = r7.f41l
                if (r0 == 0) goto L5
                return
            L5:
                sg.bigo.ads.ad.d r0 = sg.bigo.ads.ad.d.this
                int r0 = r0.p()
                r1 = 2
                if (r0 != r1) goto L15
                sg.bigo.ads.ad.d r0 = sg.bigo.ads.ad.d.this
                long r2 = sg.bigo.ads.ad.d.a(r0)
                goto L1b
            L15:
                sg.bigo.ads.ad.d r0 = sg.bigo.ads.ad.d.this
                long r2 = sg.bigo.ads.ad.d.b(r0)
            L1b:
                r7.f = r2
                sg.bigo.ads.ad.d r0 = sg.bigo.ads.ad.d.this
                int r0 = r0.p()
                if (r0 != r1) goto L2c
                sg.bigo.ads.ad.d r0 = sg.bigo.ads.ad.d.this
                int r0 = sg.bigo.ads.ad.d.c(r0)
                goto L32
            L2c:
                sg.bigo.ads.ad.d r0 = sg.bigo.ads.ad.d.this
                int r0 = sg.bigo.ads.ad.d.d(r0)
            L32:
                r7.h = r0
                sg.bigo.ads.ad.d r0 = sg.bigo.ads.ad.d.this
                int r0 = r0.o()
                sg.bigo.ads.ad.d r2 = sg.bigo.ads.ad.d.this
                int r2 = r2.p()
                r3 = 0
                r4 = 1000(0x3e8, float:1.401E-42)
                r5 = 1
                if (r0 == r5) goto L55
                if (r0 == r1) goto L53
                r6 = 3
                if (r0 == r6) goto L53
                r6 = 4
                if (r0 == r6) goto L58
                r6 = 12
                if (r0 == r6) goto L55
                goto L5a
            L53:
                r3 = r4
                goto L5a
            L55:
                if (r2 == r1) goto L58
                goto L53
            L58:
                r3 = 2000(0x7d0, float:2.803E-42)
            L5a:
                long r2 = (long) r3
                r7.g = r2
                java.lang.Runnable r0 = r7.d
                sg.bigo.ads.common.n.d.a(r1, r0)
                r7.f41l = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.d.a.b():void");
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0057 */
        /* JADX WARN: Code duplicated, block: B:28:0x005e */
        /* JADX WARN: Code duplicated, block: B:39:0x0071 */
        public static /* synthetic */ void b(a aVar, Rect rect) {
            boolean z;
            if (aVar.j == 0) {
                aVar.j = SystemClock.elapsedRealtime();
            }
            float fA = aVar.a(rect);
            d dVar = d.this;
            View view = ((c) dVar).c;
            int iO = dVar.o();
            int iP = d.this.p();
            if (view == null || view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
                z = false;
            } else {
                int height = view.getHeight() * view.getWidth();
                if (iO == 1) {
                    if (iP == 2 ? height <= 242000 ? fA <= 0.5f : fA <= 0.3f : fA <= 0.5f) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else if (iO != 2) {
                    if (iO == 3 || iO == 4) {
                        z = true;
                    } else {
                        if (iO == 12) {
                            if (iP == 2) {
                            }
                        }
                        z = false;
                    }
                } else if (height <= 242000 ? fA <= 0.5f : fA <= 0.3f) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if ((z || (sg.bigo.ads.api.core.b.b(d.this.o()) && !((c) d.this).g)) && SystemClock.elapsedRealtime() - aVar.j >= aVar.g) {
                d.this.d(q.a("%.4f", new Object[]{Float.valueOf(fA)}));
                aVar.c = true;
            }
        }

        public final void a() {
            sg.bigo.ads.common.n.d.a(this.d);
            this.f41l = false;
        }

        public final void a(final View view, boolean z) {
            ((c) d.this).c = view;
            if (view == null) {
                return;
            }
            if (z) {
                sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.d.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.b();
                    }
                });
            } else {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.d.a.3
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view2) {
                        a.this.b();
                        view.removeOnAttachStateChangeListener(this);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view2) {
                        a.this.a();
                    }
                });
            }
        }
    }

    public d(@NonNull g gVar) {
        super(gVar);
        this.w = false;
        this.f39v = new a();
    }

    public static /* synthetic */ long a(d dVar) {
        o.b bVarAz;
        sg.bigo.ads.api.core.c cVar = ((c) dVar).b.a;
        if (!(cVar instanceof o) || (bVarAz = ((o) cVar).az()) == null) {
            return 0L;
        }
        return bVarAz.b();
    }

    public static /* synthetic */ long b(d dVar) {
        o.b bVarAz;
        sg.bigo.ads.api.core.c cVar = ((c) dVar).b.a;
        if (!(cVar instanceof o) || (bVarAz = ((o) cVar).az()) == null) {
            return 0L;
        }
        return bVarAz.d();
    }

    public static /* synthetic */ int c(d dVar) {
        o.b bVarAz;
        sg.bigo.ads.api.core.c cVar = ((c) dVar).b.a;
        if (!(cVar instanceof o) || (bVarAz = ((o) cVar).az()) == null) {
            return 0;
        }
        return bVarAz.a();
    }

    public static /* synthetic */ int d(d dVar) {
        o.b bVarAz;
        sg.bigo.ads.api.core.c cVar = ((c) dVar).b.a;
        if (!(cVar instanceof o) || (bVarAz = ((o) cVar).az()) == null) {
            return 0;
        }
        return bVarAz.c();
    }

    public void a() {
        super.a();
        d<T, U>.a aVar = this.f39v;
        if (aVar != null) {
            aVar.a();
        }
        this.w = false;
        this.f39v = new a();
    }

    public final void a(View view, boolean z) {
        this.f39v.a(view, z);
    }

    public final void d(String str) {
        if (this.w) {
            return;
        }
        this.w = true;
        String strI = i();
        int iIntValue = ((Integer) b("render_style", 0)).intValue();
        if (a("06002029")) {
            sg.bigo.ads.core.d.b.a(this, str, strI, iIntValue);
        }
        sg.bigo.ads.api.b.a aVar = ((sg.bigo.ads.api.b.a) this).T;
        if (aVar != null) {
            aVar.a(str, strI, iIntValue);
        }
    }

    public void destroyInMainThread() {
        super.destroyInMainThread();
        this.f39v.a();
    }

    @CallSuper
    public final void k() {
        super.k();
        this.f39v.a();
    }

    public final void w() {
        this.f39v.b();
    }
}
