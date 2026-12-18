package com.inmobi.media;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.text.Regex;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class t7 implements x, Application.ActivityLifecycleCallbacks {
    public boolean A;
    public int B;
    public t7 C;
    public boolean D;
    public D7 E;
    public String F;
    public Intent G;
    public Ya H;
    public Ya I;
    public t7 J;
    public byte K;
    public s7 L;
    public final A M;
    public final p7 N;
    public final l7 O;
    public final q7 P;
    public final k7 Q;
    public LinkedHashMap R;
    public final String S;
    public final o7 T;
    public final byte a;
    public final P7 b;
    public final String c;
    public final Set d;
    public final long e;
    public final boolean f;
    public final String g;
    public final Z2 h;
    public final u6 i;
    public final f5 j;
    public final ih.h k;
    public final r7 l;
    public final String m;
    public final HashSet n;
    public final ArrayList o;
    public ld p;
    public d8 q;
    public boolean r;
    public final AdConfig s;
    public boolean t;
    public boolean u;
    public t7 v;
    public O0 w;
    public WeakReference x;
    public int y;
    public WeakReference z;

    public t7(Context context, byte b, P7 p7, String str, Set set, AdConfig adConfig, long j, boolean z, String str2, Z2 z2, u6 u6Var, f5 f5Var) {
        wh.p.g(context, "context");
        wh.p.g(p7, "mNativeDataModel");
        wh.p.g(str, "impressionId");
        wh.p.g(adConfig, "adConfig");
        wh.p.g(str2, "creativeId");
        this.a = b;
        this.b = p7;
        this.c = str;
        this.d = set;
        this.e = j;
        this.f = z;
        this.g = str2;
        this.h = z2;
        this.i = u6Var;
        this.j = f5Var;
        this.k = kotlin.b.b(n7.a);
        this.l = new r7(this);
        this.m = t7.class.getSimpleName();
        this.n = new HashSet();
        this.o = new ArrayList();
        this.s = adConfig;
        this.v = this;
        this.x = new WeakReference(null);
        this.y = -1;
        this.N = new p7(this);
        this.O = new l7(this);
        this.P = new q7(this);
        this.Q = new k7(this);
        this.x = new WeakReference(context);
        Kb.a(context, this);
        H7 h7 = p7.e;
        if (h7 != null) {
            h7.y = System.currentTimeMillis();
        }
        this.K = (byte) -1;
        this.M = A.a;
        new Handler(Looper.getMainLooper()).post(new z6.k6(this));
        this.S = "native";
        this.T = new o7(this);
    }

    public final D7 a(P7 p7, D7 d7) {
        wh.p.g(d7, "asset");
        if (p7 == null) {
            return null;
        }
        String str = d7.h;
        if (str.length() == 0) {
            d7.k = (byte) 0;
            return d7;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        if (strArr.length == 1) {
            d7.k = a(strArr[0]);
            return d7;
        }
        D7 d7M = p7.m(strArr[0]);
        if (d7M == null) {
            return a(p7.g, d7);
        }
        if (wh.p.b(d7M, d7)) {
            return null;
        }
        d7M.k = a(strArr[1]);
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str2 = this.m;
            StringBuilder sbA = j6.a(str2, "TAG", "Referenced asset (");
            sbA.append(d7M.b);
            sbA.append(')');
            ((g5) f5Var).a(str2, sbA.toString());
        }
        return d7M;
    }

    public final D7 b(P7 p7, D7 d7) {
        f5 f5Var;
        if (p7 == null) {
            return null;
        }
        String str = d7.p;
        String str2 = d7.q;
        D7 d7A = a(d7, p7, str);
        if (d7A == null) {
            d7A = a(d7, p7, str2);
        }
        if (d7A != null && (f5Var = this.j) != null) {
            String str3 = this.m;
            StringBuilder sbA = j6.a(str3, "TAG", "Referenced asset (");
            sbA.append(d7A.b);
            sbA.append(')');
            ((g5) f5Var).a(str3, sbA.toString());
        }
        return d7A;
    }

    public final boolean c() {
        return this.t;
    }

    public final Context d() {
        Activity activityF = f();
        return activityF != null ? activityF : (Context) this.x.get();
    }

    public final void e() {
    }

    public final String getMarkupType() {
        return "inmobiJson";
    }

    public View getVideoContainerView() {
        return null;
    }

    public boolean n() {
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
        wh.p.g(bundle, "outState");
    }

    public static final void d(t7 t7Var) {
        wh.p.g(t7Var, "this$0");
        t7Var.A = true;
        t7Var.b((D7) null);
    }

    public void c(D7 d7) {
        t8 t8VarA;
        ValueAnimator valueAnimator;
        wh.p.g(d7, "asset");
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "triggerAssetAction");
        }
        byte b = d7.k;
        if (b == 0 || b == 5) {
            return;
        }
        if (b == 2) {
            this.A = true;
            Ya ya = this.H;
            if (ya != null) {
                f5 f5Var2 = ya.i;
                if (f5Var2 != null) {
                    String str2 = Ya.P0;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).a(str2, "skipToInterActive");
                }
                ya.b("window.imraid.broadcastEvent('skip');");
            }
            t8 t8VarA2 = a(g());
            if (t8VarA2 != null) {
                t8VarA2.b();
            }
            b(d7);
            Z2 z2 = this.h;
            if (z2 == null || z2.g.get()) {
                return;
            }
            z2.d.h = 1;
            wh.p.d(z2.c);
            return;
        }
        if (b == 3) {
            try {
                Ya ya2 = this.H;
                if (ya2 != null) {
                    f5 f5Var3 = ya2.i;
                    if (f5Var3 != null) {
                        String str3 = Ya.P0;
                        wh.p.f(str3, "TAG");
                        ((g5) f5Var3).a(str3, "replayToInterActive");
                    }
                    ya2.b("window.imraid.broadcastEvent('replay');");
                }
                View viewG = g();
                if (viewG != null) {
                    ViewParent parent = viewG.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(viewG);
                    }
                }
                t7 t7Var = this.v;
                t7 t7Var2 = t7Var instanceof t7 ? t7Var : null;
                if (t7Var2 != null && (t8VarA = a(t7Var2.g())) != null && (valueAnimator = t8VarA.n) != null && valueAnimator.isRunning()) {
                    valueAnimator.setCurrentPlayTime(t8VarA.f * ((long) 1000));
                    t8VarA.l = 360 * 1.0f;
                    t8VarA.invalidate();
                }
                if (!wh.p.b("VIDEO", d7.c)) {
                    f5 f5Var4 = this.j;
                    if (f5Var4 != null) {
                        String str4 = this.m;
                        wh.p.f(str4, "TAG");
                        ((g5) f5Var4).b(str4, "Action 3 not valid for asset of type: " + d7.c);
                        return;
                    }
                    return;
                }
                if (t7Var instanceof A8) {
                    View videoContainerView = ((A8) t7Var).getVideoContainerView();
                    M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                    if (m8 != null) {
                        L8 videoView = m8.getVideoView();
                        Object tag = videoView.getTag();
                        C8 c8 = tag instanceof C8 ? (C8) tag : null;
                        if (c8 != null) {
                            if (c8.c()) {
                                videoView.k();
                            } else {
                                videoView.c();
                            }
                        } else if (1 == this.a) {
                            videoView.k();
                        } else {
                            videoView.c();
                        }
                        if (c8 != null) {
                            a(c8);
                        }
                        videoView.start();
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                f5 f5Var5 = this.j;
                if (f5Var5 != null) {
                    String str5 = this.m;
                    ((g5) f5Var5).b(str5, Ed.a(e, j6.a(str5, "TAG", "Encountered unexpected error in handling replay action on video: ")));
                }
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in replaying video");
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
                return;
            }
        }
        if (b == 1) {
            try {
                Ya ya3 = this.H;
                if (ya3 != null) {
                    f5 f5Var6 = ya3.i;
                    if (f5Var6 != null) {
                        String str6 = Ya.P0;
                        wh.p.f(str6, "TAG");
                        ((g5) f5Var6).a(str6, "closeToInterActive");
                    }
                    ya3.b("window.imraid.broadcastEvent('close');");
                }
                a();
                return;
            } catch (Exception e2) {
                f5 f5Var7 = this.j;
                if (f5Var7 != null) {
                    String str7 = this.m;
                    ((g5) f5Var7).b(str7, Ed.a(e2, j6.a(str7, "TAG", "Encountered unexpected error in handling exit action on video: ")));
                }
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
                w5 w5Var2 = w5.a;
                w5.d.a(c5.a(e2, "event"));
                return;
            }
        }
        if (b != 4) {
            this.A = true;
            Ya ya4 = this.H;
            if (ya4 != null) {
                f5 f5Var8 = ya4.i;
                if (f5Var8 != null) {
                    String str8 = Ya.P0;
                    wh.p.f(str8, "TAG");
                    ((g5) f5Var8).a(str8, "skipToInterActive");
                }
                ya4.b("window.imraid.broadcastEvent('skip');");
            }
            t8 t8VarA3 = a(g());
            if (t8VarA3 != null) {
                t8VarA3.b();
            }
            b(d7);
            return;
        }
        try {
            if (this.a == 0) {
                f5 f5Var9 = this.j;
                if (f5Var9 != null) {
                    String str9 = this.m;
                    wh.p.f(str9, "TAG");
                    ((g5) f5Var9).c(str9, "launchFullscreen");
                }
                t7 t7VarC = c(this);
                if (t7VarC == null) {
                    return;
                }
                O0 o0 = t7VarC.w;
                if (o0 != null) {
                    o0.e();
                }
                A a = this.M;
                int iHashCode = hashCode();
                m7 m7Var = new m7(this, t7VarC);
                a.getClass();
                A.a(iHashCode, m7Var);
            }
        } catch (Exception e3) {
            f5 f5Var10 = this.j;
            if (f5Var10 != null) {
                String str10 = this.m;
                ((g5) f5Var10).b(str10, Ed.a(e3, j6.a(str10, "TAG", "Encountered unexpected error in handling fullscreen action ")));
            }
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in launching fullscreen ad");
            w5 w5Var3 = w5.a;
            w5.d.a(c5.a(e3, "event"));
        }
    }

    public final Activity f() {
        WeakReference weakReference = this.z;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final View g() {
        ld ldVar = this.p;
        if (ldVar != null) {
            return ldVar.b();
        }
        return null;
    }

    public final AdConfig getAdConfig() {
        return this.s;
    }

    public final String getAdType() {
        return this.S;
    }

    public String getCreativeId() {
        return this.g;
    }

    public final Object getDataModel() {
        return this.b;
    }

    public w getFullScreenEventsListener() {
        return this.N;
    }

    public String getImpressionId() {
        return this.c;
    }

    public final byte getPlacementType() {
        return this.a;
    }

    public final d8 h() {
        ld ldVar = this.p;
        X7 x7C = ldVar != null ? ldVar.c() : null;
        X7 x7 = x7C instanceof X7 ? x7C : null;
        if (x7 != null) {
            this.q = x7.e;
        }
        return this.q;
    }

    public rd i() {
        return this.T;
    }

    public final Context j() {
        return (1 == this.a || k()) ? f() : (Context) this.x.get();
    }

    public boolean k() {
        return this.a == 0 && f() != null;
    }

    public void l() {
        ld ldVar;
        Z0 z0;
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onPause");
        }
        this.u = true;
        t8 t8VarA = a(g());
        if (t8VarA != null) {
            t8VarA.b();
        }
        d8 d8VarH = h();
        if (d8VarH != null && (z0 = d8VarH.l) != null) {
            z0.a();
        }
        Context contextD = d();
        if (contextD == null || (ldVar = this.p) == null) {
            return;
        }
        ldVar.a(contextD, (byte) 1);
    }

    public final void m() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "reportFirstPageRendered");
        }
        H7 h7B = this.b.b(0);
        if (this.n.contains(0) || h7B == null || this.t) {
            return;
        }
        this.n.add(0);
        h7B.y = System.currentTimeMillis();
        if (!this.r) {
            this.o.add(h7B);
            return;
        }
        HashMap mapA = a(h7B);
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            String str2 = this.m;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "Page-view impression record request");
        }
        h7B.a("page_view", mapA, null, this.j);
    }

    public final void o() {
        new Handler(Looper.getMainLooper()).post(new z6.l6(this));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        wh.p.g(activity, "activity");
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onActivityDestroyed");
        }
        ld ldVar = this.p;
        if (ldVar != null) {
            ldVar.a(activity, (byte) 2);
        }
        Z2 z2 = this.h;
        if (z2 != null) {
            z2.b();
        }
        Context context = (Context) this.x.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ld ldVar;
        wh.p.g(activity, "activity");
        if (wh.p.b(d(), activity)) {
            f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.m;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "onResume");
            }
            this.u = false;
            t8 t8VarA = a(g());
            if (t8VarA != null) {
                t8VarA.c();
            }
            p();
            Context contextD = d();
            if (contextD == null || (ldVar = this.p) == null) {
                return;
            }
            ldVar.a(contextD, (byte) 0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        wh.p.g(activity, "activity");
        if (wh.p.b(d(), activity)) {
            l();
        }
    }

    public final void q() {
        O0 o0;
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "unlockRewards");
        }
        if (n()) {
            this.A = true;
            HashMap map = this.b.h;
            if (map == null || (o0 = this.w) == null) {
                return;
            }
            wh.p.g(map, "rewards");
            f5 f5Var2 = o0.a.j;
            if (f5Var2 != null) {
                String strE = Q0.e();
                wh.p.f(strE, "<get-TAG>(...)");
                ((g5) f5Var2).a(strE, "onAdRewardsUnlocked");
            }
            if (o0.a.Z()) {
                return;
            }
            E0 e0 = (E0) o0.b.get();
            if (e0 != null) {
                e0.b(new HashMap(map));
                return;
            }
            f5 f5Var3 = o0.a.j;
            if (f5Var3 != null) {
                ((g5) f5Var3).b("InMobi", "Listener was garbage collected.Unable to give callback");
            }
        }
    }

    public final void setFullScreenActivityContext(Activity activity) {
        this.z = new WeakReference(activity);
    }

    public md getViewableAd() {
        z9 z9Var;
        ld e9;
        Context contextJ = j();
        if (this.p == null && contextJ != null) {
            f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.m;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "fireLoadedAndServedBeacons");
            }
            H7 h7 = this.b.e;
            if (h7 != null) {
                HashMap mapA = a(h7);
                a((byte) 1, mapA);
                a((byte) 2, mapA);
            }
            this.p = new r5(contextJ, this, new od(this, this.H, this.j), this.j);
            Set<Hc> set = this.d;
            if (set != null) {
                for (Hc hc : set) {
                    try {
                        if (hc.a == 3) {
                            f5 f5Var2 = this.j;
                            if (f5Var2 != null) {
                                String str2 = this.m;
                                wh.p.f(str2, "TAG");
                                ((g5) f5Var2).a(str2, "OMID tracker");
                            }
                            Object obj = hc.b.get("omidAdSession");
                            if (obj instanceof z9) {
                                z9Var = (z9) obj;
                            } else {
                                z9Var = null;
                            }
                            ld ldVar = this.p;
                            if (z9Var != null && ldVar != null) {
                                if (this.K == 0) {
                                    e9 = new D9(this, ldVar, z9Var, this.j);
                                } else {
                                    e9 = new E9(this, ldVar, z9Var, this.j);
                                }
                                this.p = e9;
                            } else {
                                f5 f5Var3 = this.j;
                                if (f5Var3 != null) {
                                    String str3 = this.m;
                                    wh.p.f(str3, "TAG");
                                    ((g5) f5Var3).b(str3, "Did not find a OMID ad session; the OMID decorator will not be applied.");
                                }
                            }
                        }
                    } catch (Exception e) {
                        f5 f5Var4 = this.j;
                        if (f5Var4 != null) {
                            String str4 = this.m;
                            ((g5) f5Var4).b(str4, Ed.a(e, j6.a(str4, "TAG", "Exception occurred while creating the Display viewable ad : ")));
                        }
                        w5 w5Var = w5.a;
                        w5.d.a(c5.a(e, "event"));
                    }
                }
            }
        }
        return this.p;
    }

    public final void p() {
        Z0 z0;
        d8 d8VarH = h();
        if (d8VarH != null && (z0 = d8VarH.l) != null && !z0.c) {
            z0.c = true;
            z0.a(z0.b);
        }
    }

    public void b(View view) {
        O0 o0;
        if (this.r || this.t) {
            return;
        }
        this.r = true;
        Z2 z2 = this.h;
        if (z2 != null) {
            z2.a();
        }
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "A viewable impression is reported on ad view.");
        }
        H7 h7 = this.b.e;
        if (h7 != null) {
            h7.a("Impression", a(h7), this.O, this.j);
        }
        m();
        for (D7 d7 : this.o) {
            HashMap mapA = a(d7);
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.m;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).a(str2, "Page-view impression record request");
            }
            d7.a("page_view", mapA, null, this.j);
        }
        this.o.clear();
        ld ldVar = this.p;
        if (ldVar != null) {
            ldVar.a((byte) 0);
        }
        t7 t7VarC = c(this);
        if (t7VarC == null || (o0 = t7VarC.w) == null) {
            return;
        }
        o0.f();
    }

    public final void a(Context context) {
        this.x = new WeakReference(context);
        Kb.a(context, this);
    }

    public static final void a(t7 t7Var) {
        wh.p.g(t7Var, "this$0");
        A a = t7Var.M;
        int iHashCode = t7Var.hashCode();
        q7 q7Var = t7Var.P;
        a.getClass();
        A.a(iHashCode, q7Var);
    }

    public final void a(byte b, Map map) {
        H7 h7;
        if (this.t || b == 0 || b == 3) {
            return;
        }
        if (b == 1) {
            H7 h8 = this.b.e;
            if (h8 != null) {
                f5 f5Var = this.j;
                if (f5Var != null) {
                    String str = this.m;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).a(str, "reportAdLoad");
                }
                h8.a("load", (HashMap) map, null, this.j);
                return;
            }
            return;
        }
        if (b != 2 || (h7 = this.b.e) == null) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            String str2 = this.m;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "reportAdServed");
        }
        h7.a("client_fill", (HashMap) map, null, this.j);
    }

    public static final void b(t7 t7Var) {
        wh.p.g(t7Var, "$it");
        A a = t7Var.M;
        int iHashCode = t7Var.hashCode();
        q7 q7Var = t7Var.P;
        a.getClass();
        A.a(iHashCode, q7Var);
    }

    public final void a(View view, D7 d7) {
        String strA;
        O0 o0;
        wh.p.g(d7, "asset");
        if (this.t) {
            return;
        }
        m();
        D7 d7B = b(this.b, d7);
        if (d7B != null) {
            HashMap mapA = a(d7B);
            a(d7B, mapA);
            if (!wh.p.b(d7B, d7)) {
                a(d7, mapA);
            }
        } else {
            f5 f5Var = this.j;
            if (f5Var != null) {
                String str = this.m;
                wh.p.f(str, "TAG");
                ((g5) f5Var).b(str, "Couldn't find an asset reference for this asset click URL");
            }
            a(d7, a(d7));
        }
        t7 t7VarC = c(this);
        if (t7VarC == null) {
            return;
        }
        String str2 = d7.p;
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = wh.p.i(str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            strA = i7.a(length, 1, str2, i);
        } else {
            strA = null;
        }
        if (y2.a(strA) && (o0 = t7VarC.w) != null) {
            o0.a();
        }
        D7 d7A = a(this.b, d7);
        if (d7A != null) {
            if (view != null && wh.p.b("VIDEO", d7A.c) && 5 == d7A.k) {
                view.setVisibility(4);
                d7.v = 4;
            }
            c(d7A);
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            String str3 = this.m;
            wh.p.f(str3, "TAG");
            ((g5) f5Var2).b(str3, "Couldn't find an asset reference for this asset action! Ignoring the asset action ...");
        }
    }

    public final void b(D7 d7) {
        md viewableAd;
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "showEndCard");
        }
        t7 t7Var = this.J;
        if (t7Var != null && g() != null) {
            try {
                View viewG = g();
                ViewGroup viewGroup = viewG instanceof ViewGroup ? (ViewGroup) viewG : null;
                View viewA = (viewGroup == null || (viewableAd = t7Var.getViewableAd()) == null) ? null : viewableAd.a(null, viewGroup, false);
                if (viewA != null) {
                    if (viewGroup != null) {
                        viewGroup.addView(viewA);
                    }
                    viewA.setClickable(true);
                    t7Var.p();
                    if (d7 instanceof C8) {
                        kd kdVarD = ((C8) d7).d();
                        ad adVar = kdVarD != null ? ((jd) kdVarD).j : null;
                        if (adVar == null) {
                            return;
                        }
                        adVar.g = true;
                        return;
                    }
                    return;
                }
                f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    String str2 = this.m;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).b(str2, "Could not inflate the end card. Closing the ad");
                }
                a();
                return;
            } catch (Exception e) {
                f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    String str3 = this.m;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var3).a(str3, "Failed to show end card Exception", e);
                }
                a();
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
                return;
            }
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            String str4 = this.m;
            wh.p.f(str4, "TAG");
            ((g5) f5Var4).b(str4, "End card container is null; end card will not be shown");
        }
        I6.a((byte) 2, "InMobi", "Failed to show end card");
        a();
    }

    public void b() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "destroyContainer");
        }
        if (this.t) {
            return;
        }
        this.t = true;
        Z2 z2 = this.h;
        if (z2 != null) {
            z2.b();
        }
        this.y = -1;
        t7 t7Var = this.C;
        if (t7Var != null) {
            t7Var.a();
        }
        this.w = null;
        d8 d8VarH = h();
        if (d8VarH != null) {
            Z0 z0 = d8VarH.l;
            Iterator it = z0.b.iterator();
            while (it.hasNext()) {
                ((Y0) it.next()).a.cancel();
            }
            z0.b.clear();
            d8VarH.n = true;
            d8VarH.i.clear();
            d8VarH.p = null;
            l8 l8Var = d8VarH.j;
            if (l8Var != null) {
                l8Var.destroy();
            }
            d8VarH.j = null;
        }
        this.q = null;
        this.o.clear();
        ld ldVar = this.p;
        if (ldVar != null) {
            ldVar.e();
        }
        ld ldVar2 = this.p;
        if (ldVar2 != null) {
            ldVar2.a();
        }
        Context context = (Context) this.x.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
        this.x.clear();
        WeakReference weakReference = this.z;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.H = null;
        t7 t7Var2 = this.J;
        if (t7Var2 != null) {
            t7Var2.b();
        }
        this.J = null;
        A a = this.M;
        int iHashCode = hashCode();
        a.getClass();
        SparseArray sparseArray = A.b;
        sparseArray.remove(iHashCode);
        wh.p.f("A", "TAG");
        sparseArray.size();
    }

    public final D7 a(D7 d7, P7 p7, String str) {
        if (w2.a((Context) this.x.get(), str) || str == null || str.length() == 0) {
            return d7;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        D7 d7M = p7.m(strArr[0]);
        if (d7M == null) {
            return b(p7.g, d7);
        }
        if (wh.p.b(d7M, d7)) {
            return null;
        }
        if (strArr.length <= 2) {
            d7M.l = (byte) 1;
        } else {
            d7M.l = M7.a(strArr[2]);
        }
        return d7M;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        if (r7.equals("replay") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
    
        if (r7.equals("reload") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008c, code lost:
    
        return 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte a(java.lang.String r7) {
        /*
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            wh.p.f(r0, r1)
            java.lang.String r7 = r7.toLowerCase(r0)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(locale)"
            wh.p.f(r7, r0)
            int r0 = r7.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
            r4 = r3
        L19:
            if (r3 > r0) goto L3e
            if (r4 != 0) goto L1f
            r5 = r3
            goto L20
        L1f:
            r5 = r0
        L20:
            char r5 = r7.charAt(r5)
            r6 = 32
            int r5 = wh.p.i(r5, r6)
            if (r5 > 0) goto L2e
            r5 = r1
            goto L2f
        L2e:
            r5 = r2
        L2f:
            if (r4 != 0) goto L38
            if (r5 != 0) goto L35
            r4 = r1
            goto L19
        L35:
            int r3 = r3 + 1
            goto L19
        L38:
            if (r5 != 0) goto L3b
            goto L3e
        L3b:
            int r0 = r0 + (-1)
            goto L19
        L3e:
            java.lang.String r7 = com.inmobi.media.i7.a(r0, r1, r7, r3)
            int r0 = r7.hashCode()
            switch(r0) {
                case -934641255: goto L83;
                case -934524953: goto L7a;
                case 0: goto L74;
                case 3127582: goto L6b;
                case 3443508: goto L60;
                case 3532159: goto L55;
                case 110066619: goto L4a;
                default: goto L49;
            }
        L49:
            goto L8e
        L4a:
            java.lang.String r0 = "fullscreen"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L53
            goto L8e
        L53:
            r1 = 4
            goto L8f
        L55:
            java.lang.String r0 = "skip"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L5e
            goto L8e
        L5e:
            r1 = 2
            goto L8f
        L60:
            java.lang.String r0 = "play"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L69
            goto L8e
        L69:
            r1 = 5
            goto L8f
        L6b:
            java.lang.String r0 = "exit"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L8f
            goto L8e
        L74:
            java.lang.String r0 = ""
            r7.equals(r0)
            goto L8e
        L7a:
            java.lang.String r0 = "replay"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L8c
            goto L8e
        L83:
            java.lang.String r0 = "reload"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L8c
            goto L8e
        L8c:
            r1 = 3
            goto L8f
        L8e:
            r1 = r2
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.t7.a(java.lang.String):byte");
    }

    public final void a(D7 d7, boolean z) {
        wh.p.g(d7, "asset");
        P7 p7 = this.b;
        if (!p7.q || this.t) {
            return;
        }
        D7 d7B = b(p7, d7);
        if (d7B != null) {
            HashMap mapA = a(d7B);
            String str = d7.g;
            wh.p.g(str, "<set-?>");
            d7B.g = str;
            String strA = null;
            t6 t6Var = ((TelemetryConfig.LandingPageConfig) this.k.getValue()).getNativeEnabled() ? new t6(this.i, l6.a(d7B.p), 0, 12) : null;
            l6.a(h6.d, t6Var, null, 12);
            if (wh.p.b("VIDEO", d7B.c) || d7B.f) {
                f5 f5Var = this.j;
                if (f5Var != null) {
                    String str2 = this.m;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var).a(str2, "Asset interaction requested");
                }
                String str3 = d7B.g;
                ld ldVar = this.p;
                if (ldVar != null) {
                    ldVar.a((byte) 4);
                }
                if (wh.p.b("NO_ACTION", str3)) {
                    l6.a(h6.e, t6Var, 10, 8);
                    return;
                }
                String str4 = d7B.p;
                if (2 == d7B.l) {
                    wh.p.e(d7B, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    kd kdVarD = ((C8) d7B).d();
                    ad adVar = kdVarD != null ? ((jd) kdVarD).j : null;
                    String str5 = adVar != null ? adVar.c : null;
                    if (str5 != null) {
                        int length = str5.length() - 1;
                        int i = 0;
                        boolean z2 = false;
                        while (i <= length) {
                            boolean z3 = wh.p.i(str5.charAt(!z2 ? i : length), 32) <= 0;
                            if (z2) {
                                if (!z3) {
                                    break;
                                } else {
                                    length--;
                                }
                            } else if (z3) {
                                i++;
                            } else {
                                z2 = true;
                            }
                        }
                        strA = i7.a(length, 1, str5, i);
                    }
                    if (y2.a(strA)) {
                        str4 = str5;
                    }
                }
                if (!w2.a(d(), str4)) {
                    f5 f5Var2 = this.j;
                    if (f5Var2 != null) {
                        String str6 = this.m;
                        wh.p.f(str6, "TAG");
                        ((g5) f5Var2).b(str6, "Invalid url:" + str4 + " will use fallback");
                    }
                    str4 = d7B.q;
                    if (!w2.a(d(), str4)) {
                        f5 f5Var3 = this.j;
                        if (f5Var3 != null) {
                            String str7 = this.m;
                            ((g5) f5Var3).b(str7, k6.a(str7, "TAG", "Invalid fallback url:", str4));
                        }
                        l6.a(h6.e, t6Var, 3, 8);
                        return;
                    }
                }
                boolean z4 = p9.a;
                wh.p.d(str4);
                String strA2 = p9.a(str4, mapA);
                Z2 z5 = this.h;
                if (z5 != null && !z5.g.get()) {
                    z5.d.g = 1;
                    wh.p.d(z5.c);
                }
                if (this.D && !z) {
                    t7 t7VarC = c(this);
                    if (t7VarC == null) {
                        return;
                    }
                    O0 o0 = t7VarC.w;
                    if (o0 != null) {
                        if (wh.p.b("INAPP", str3) && w2.a(strA2)) {
                            o0.e();
                        } else {
                            o0.g();
                        }
                    }
                    this.E = d7B;
                    this.F = strA2;
                    return;
                }
                a(d7B, str3, strA2, t6Var);
                return;
            }
            return;
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            String str8 = this.m;
            wh.p.f(str8, "TAG");
            ((g5) f5Var4).b(str8, "Couldn't find an asset reference for this asset click URL");
        }
    }

    public static t7 c(t7 t7Var) {
        if (t7Var == null) {
            return null;
        }
        if (t7Var.f() != null || wh.p.b(t7Var, t7Var.v)) {
            return t7Var;
        }
        t7 t7Var2 = t7Var.v;
        return c(t7Var2 instanceof t7 ? t7Var2 : null);
    }

    public final void a(D7 d7, HashMap map) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "Click impression record requested");
        }
        if (2 == d7.l) {
            C8 c8 = d7 instanceof C8 ? (C8) d7 : null;
            kd kdVarD = c8 != null ? c8.d() : null;
            ad adVar = kdVarD != null ? ((jd) kdVarD).j : null;
            if ((adVar != null ? adVar.c : null) != null && d7.p != null) {
                if (adVar.f.isEmpty()) {
                    return;
                }
                Iterator it = adVar.a("click").iterator();
                while (it.hasNext()) {
                    D7.a((u8) it.next(), map, null, this.j);
                }
                return;
            }
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.m;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).a(str2, "reportAdClick");
            }
            d7.a("click", map, null, this.j);
            return;
        }
        f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            String str3 = this.m;
            wh.p.f(str3, "TAG");
            ((g5) f5Var3).a(str3, "reportAdClick");
        }
        d7.a("click", map, null, this.j);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c */
    /* JADX WARN: Code duplicated, block: B:12:0x0032 */
    /* JADX WARN: Code duplicated, block: B:13:0x0035 */
    /* JADX WARN: Code duplicated, block: B:16:0x003b */
    /* JADX WARN: Code duplicated, block: B:19:0x0045 */
    /* JADX WARN: Code duplicated, block: B:37:0x0043 */
    /* JADX WARN: Code duplicated, block: B:38:0x004c */
    /* JADX WARN: Code duplicated, block: B:41:0x0039 */
    public final HashMap a(D7 d7) {
        H7 h7;
        wh.p.g(d7, "asset");
        HashMap map = new HashMap(4);
        if (this.t) {
            return map;
        }
        wh.p.g(d7, "child");
        H7 h8 = null;
        if (d7 instanceof H7) {
            H7 h9 = (H7) d7;
            if (fi.y.B("card_scrollable", ((D7) h9).b, true)) {
                h8 = h9;
                map = map;
                this = this;
            } else {
                h7 = d7.r;
                if (h7 instanceof H7) {
                    h7 = null;
                }
                while (h7 != null) {
                    if (fi.y.B("card_scrollable", ((D7) h7).b, true)) {
                        h8 = h7;
                        break;
                    }
                    h7 = ((D7) h7).r;
                    if (h7 instanceof H7) {
                        map = map;
                        this = this;
                        h7 = null;
                    }
                }
            }
        } else {
            h7 = d7.r;
            if (h7 instanceof H7) {
                h7 = null;
            }
            while (h7 != null) {
                if (fi.y.B("card_scrollable", ((D7) h7).b, true)) {
                    h8 = h7;
                    break;
                }
                h7 = ((D7) h7).r;
                if (h7 instanceof H7) {
                    map = map;
                    this = this;
                    h7 = null;
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (h8 != null) {
            long j = h8.y;
            if (j != 0) {
                jCurrentTimeMillis = j;
            }
        }
        H7 h10 = this.b.e;
        map.put("$LTS", String.valueOf(h10 != null ? h10.y : 0L));
        map.put("$STS", String.valueOf(jCurrentTimeMillis));
        map.put("$TS", String.valueOf(System.currentTimeMillis()));
        Object map2 = this.b.t;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map.putAll(map2);
        return map;
    }

    public static t8 a(View view) {
        View viewFindViewWithTag = view != null ? view.findViewWithTag("timerView") : null;
        if (viewFindViewWithTag instanceof t8) {
            return (t8) viewFindViewWithTag;
        }
        return null;
    }

    public final void a(C8 c8) {
        kd kdVarD = c8.d();
        ad adVar = kdVarD != null ? ((jd) kdVarD).j : null;
        if (adVar == null || !adVar.g) {
            return;
        }
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "Invoking close end card trackers.");
        }
        Iterator it = adVar.a("closeEndCard").iterator();
        while (it.hasNext()) {
            D7.a((u8) it.next(), a((D7) c8), null, this.j);
        }
        adVar.g = false;
    }

    public final void a() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str = this.m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "dismissCurrentViewContainer");
        }
        if (this.t) {
            return;
        }
        try {
            t7 t7VarC = c(this);
            if (t7VarC == null) {
                return;
            }
            t7VarC.q();
            SparseArray sparseArray = InMobiAdActivity.k;
            wh.p.g(t7VarC, "container");
            InMobiAdActivity.k.remove(t7VarC.hashCode());
            if (t7VarC instanceof A8) {
                View videoContainerView = t7VarC.getVideoContainerView();
                M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                if (m8 != null) {
                    L8 videoView = m8.getVideoView();
                    Object tag = videoView.getTag();
                    if (tag instanceof C8) {
                        HashMap map = ((D7) ((C8) tag)).t;
                        map.put("seekPosition", Integer.valueOf(videoView.getCurrentPosition()));
                        map.put("lastMediaVolume", Integer.valueOf(videoView.getVolume()));
                        D7 d7 = ((D7) ((C8) tag)).w;
                        if (d7 instanceof C8) {
                            ((C8) d7).a((C8) tag);
                        }
                        a((C8) tag);
                    }
                }
            }
            WeakReference weakReference = t7VarC.z;
            Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).e = true;
                ((InMobiAdActivity) activity).finish();
                int i = this.y;
                if (i != -1) {
                    ((InMobiAdActivity) activity).overridePendingTransition(0, i);
                }
            }
            t7 t7Var = this.v;
            if (!(t7Var instanceof t7)) {
                t7Var = null;
            }
            if (t7Var != null) {
                t7Var.C = null;
                new Handler(Looper.getMainLooper()).post(new z6.j6(t7Var));
            }
        } catch (Exception e) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str2 = this.m;
                ((g5) f5Var2).b(str2, Ed.a(e, j6.a(str2, "TAG", "Encountered unexpected error in handling exit action on video: ")));
            }
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void a(D7 d7, String str, String str2, t6 t6Var) {
        Exception e;
        ih.s sVar;
        O0 o0;
        ih.s sVar2;
        wh.p.g(d7, "asset");
        wh.p.g(str, "interactionMode");
        wh.p.g(str2, "url");
        f5 f5Var = this.j;
        if (f5Var != null) {
            String str3 = this.m;
            wh.p.f(str3, "TAG");
            ((g5) f5Var).c(str3, "openUrl");
        }
        if (wh.p.b("EMBEDDED", str)) {
            if (t6Var != null) {
                t6Var.g = "IN_CUSTOM";
            }
            Integer numA = a(str2, d7, t6Var);
            if (numA != null) {
                l6.a(h6.g, t6Var, Integer.valueOf(numA.intValue()), 8);
                sVar2 = ih.s.a;
            } else {
                sVar2 = null;
            }
            if (sVar2 == null) {
                l6.a(h6.f, t6Var, null, 12);
                return;
            }
            return;
        }
        if (wh.p.b("INAPP", str)) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str4 = this.m;
                wh.p.f(str4, "TAG");
                ((g5) f5Var2).c(str4, "openUrlInCCT");
            }
            Context context = (Context) this.x.get();
            if (context == null) {
                return;
            }
            if (f() == null && (o0 = this.w) != null) {
                o0.e();
            }
            String strA = s3.a(context);
            try {
                boolean zIsCCTEnabled = this.s.isCCTEnabled();
                try {
                    if (strA != null && zIsCCTEnabled) {
                        new h2(str2, null, context, this.Q, this.l, t6Var, "NATIVE").a();
                        return;
                    }
                    f5 f5Var3 = this.j;
                    if (f5Var3 != null) {
                        String str5 = this.m;
                        wh.p.f(str5, "TAG");
                        ((g5) f5Var3).a(str5, "ChromeCustomTab fallback to Embedded");
                    }
                    if (t6Var != null) {
                        t6Var.g = "IN_CUSTOM";
                    }
                    Integer numA2 = a(str2, d7, t6Var);
                    if (numA2 != null) {
                        l6.a(h6.g, t6Var, Integer.valueOf(numA2.intValue()), 8);
                        sVar = ih.s.a;
                    } else {
                        sVar = null;
                    }
                    if (sVar == null) {
                        l6.a(h6.f, t6Var, null, 12);
                    }
                } catch (Exception e2) {
                    e = e2;
                    Exception exc = e;
                    try {
                        w2.a(context, str2, this.l, "NATIVE");
                        if (t6Var != null) {
                            t6Var.g = "EX_NATIVE";
                        }
                        l6.a(h6.f, t6Var, null, 12);
                    } catch (Exception e3) {
                        f5 f5Var4 = this.j;
                        if (f5Var4 != null) {
                            String str6 = this.m;
                            wh.p.f(str6, "TAG");
                            ((g5) f5Var4).a(str6, "Exception occurred while opening External ", e3);
                        }
                        l6.a(h6.g, t6Var, 9, 8);
                    }
                    f5 f5Var5 = this.j;
                    if (f5Var5 != null) {
                        String str7 = this.m;
                        wh.p.f(str7, "TAG");
                        ((g5) f5Var5).a(str7, "Fallback to External while opening cct", exc);
                    }
                }
            } catch (Exception e4) {
                e = e4;
            }
        } else {
            String str8 = d7.q;
            wh.p.g(str2, "url");
            wh.p.g(d7, "asset");
            f5 f5Var6 = this.j;
            if (f5Var6 != null) {
                String str9 = this.m;
                wh.p.f(str9, "TAG");
                ((g5) f5Var6).c(str9, "openUrlUsingExternalBrowser");
            }
            if (this.x.get() == null) {
                return;
            }
            if (t6Var != null) {
                t6Var.g = "EX_NATIVE";
            }
            String strA2 = w2.a((Context) this.x.get(), this.l, str2, str8);
            if (strA2 != null) {
                t7 t7VarC = c(this);
                if (t7VarC == null) {
                    return;
                }
                O0 o1 = t7VarC.w;
                if (!this.D && o1 != null) {
                    o1.g();
                }
                if (wh.p.b(strA2, str8)) {
                    d7.a("TRACKER_EVENT_TYPE_FALLBACK_URL", a(d7), null, this.j);
                }
                l6.a(h6.f, t6Var, null, 12);
                return;
            }
            l6.a(h6.g, t6Var, 6, 8);
        }
    }

    public final Integer a(String str, D7 d7, t6 t6Var) {
        wh.p.g(str, "url");
        wh.p.g(d7, "asset");
        try {
            Context context = (Context) this.x.get();
            if (context == null) {
                return 7;
            }
            if (w2.a(str)) {
                f5 f5Var = this.j;
                if (f5Var != null) {
                    String str2 = this.m;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var).c(str2, "openUrlUsingEmbeddedBrowser");
                }
                InMobiAdActivity.l = null;
                s7 s7Var = this.L;
                if (s7Var == null) {
                    s7Var = new s7(this);
                    this.L = s7Var;
                }
                InMobiAdActivity.m = s7Var;
                Intent intent = new Intent(context, (Class<?>) InMobiAdActivity.class);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str);
                intent.putExtra("placementId", this.e);
                intent.putExtra("creativeId", getCreativeId());
                intent.putExtra("impressionId", getImpressionId());
                intent.putExtra("allowAutoRedirection", this.f);
                if (t6Var != null) {
                    intent.putExtra("lpTelemetryControlInfo", t6Var);
                }
                if (d7.i) {
                    intent.putExtra("supportLockScreen", true);
                }
                Kb.a.a(context, intent);
                return null;
            }
            return 10;
        } catch (Exception e) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String str3 = this.m;
                wh.p.f(str3, "TAG");
                ((g5) f5Var2).a(str3, "Error while opening Embedded Browser", e);
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return 9;
        }
    }
}
