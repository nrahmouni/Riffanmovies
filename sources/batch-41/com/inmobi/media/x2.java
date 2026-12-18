package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x2 {
    public final Ya a;
    public final boolean b;
    public final boolean c;
    public final f5 d;

    public final void a(Nd nd) {
        Handler handler;
        wh.p.g(nd, "insets");
        ViewGroup viewGroup = (ViewGroup) this.a.getRootView().findViewById(65534);
        if (viewGroup == null || (handler = viewGroup.getHandler()) == null) {
            return;
        }
        handler.post(new z6.g7(this, viewGroup, nd));
    }

    public x2(Ya ya, boolean z, boolean z2, f5 f5Var) {
        wh.p.g(ya, "renderView");
        this.a = ya;
        this.b = z;
        this.c = z2;
        this.d = f5Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0097 */
    /* JADX WARN: Code duplicated, block: B:27:0x009b */
    public static final void a(x2 x2Var, ViewGroup viewGroup, Nd nd) {
        f5 f5Var;
        ih.s sVar;
        wh.p.g(x2Var, "this$0");
        wh.p.g(nd, "$insets");
        Pair pairA = x2Var.a();
        View.OnClickListener onClickListener = (View.OnClickListener) pairA.component1();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) pairA.component2();
        Object obj = null;
        if (x2Var.b) {
            if ((viewGroup != null ? viewGroup.findViewById(65532) : null) != null) {
                f5 f5Var2 = x2Var.d;
                if (f5Var2 != null) {
                    ((g5) f5Var2).c("CloseButtonHandler", "Close button already present, not adding again");
                }
            } else {
                Context context = x2Var.a.getContext();
                wh.p.f(context, "getContext(...)");
                View t3Var = new t3(context, (byte) 0, x2Var.d);
                t3Var.setId(65532);
                t3Var.setOnClickListener(onClickListener);
                x2Var.a.getViewableAd().a(t3Var, FriendlyObstructionPurpose.CLOSE_AD);
                if (viewGroup != null) {
                    viewGroup.addView(t3Var, layoutParams);
                }
                layoutParams.setMargins(0, nd.b, nd.c, 0);
            }
        } else {
            View viewFindViewById = x2Var.a.getRootView().findViewById(65532);
            if (viewFindViewById != null) {
                x2Var.a.getViewableAd().a(viewFindViewById);
                ViewParent parent = viewFindViewById.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(viewFindViewById);
                    sVar = ih.s.a;
                } else {
                    sVar = null;
                }
                if (sVar == null) {
                    f5Var = x2Var.d;
                    if (f5Var != null) {
                        ((g5) f5Var).c("CloseButtonHandler", "Close button not present, not removing");
                        ih.s sVar2 = ih.s.a;
                    }
                }
            } else {
                f5Var = x2Var.d;
                if (f5Var != null) {
                    ((g5) f5Var).c("CloseButtonHandler", "Close button not present, not removing");
                    ih.s sVar3 = ih.s.a;
                }
            }
        }
        if (x2Var.c) {
            if ((viewGroup != null ? viewGroup.findViewById(65531) : null) != null) {
                f5 f5Var3 = x2Var.d;
                if (f5Var3 != null) {
                    ((g5) f5Var3).c("CloseButtonHandler", "Close region already present, not adding again");
                    return;
                }
                return;
            }
            Context context2 = x2Var.a.getContext();
            wh.p.f(context2, "getContext(...)");
            View t3Var2 = new t3(context2, (byte) 1, x2Var.d);
            t3Var2.setId(65531);
            t3Var2.setOnClickListener(onClickListener);
            x2Var.a.getViewableAd().a(t3Var2, FriendlyObstructionPurpose.CLOSE_AD);
            if (viewGroup != null) {
                viewGroup.addView(t3Var2, layoutParams);
            }
            layoutParams.setMargins(0, nd.b, nd.c, 0);
            return;
        }
        View viewFindViewById2 = x2Var.a.getRootView().findViewById(65531);
        if (viewFindViewById2 != null) {
            x2Var.a.getViewableAd().a(viewFindViewById2);
            ViewParent parent2 = viewFindViewById2.getParent();
            ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(viewFindViewById2);
                obj = ih.s.a;
            }
            if (obj != null) {
                return;
            }
        }
        f5 f5Var4 = x2Var.d;
        if (f5Var4 != null) {
            ((g5) f5Var4).c("CloseButtonHandler", "Close region not present, not removing");
            ih.s sVar4 = ih.s.a;
        }
    }

    public final Pair a() {
        float f = N3.d().c;
        z6.f7 f7Var = new z6.f7(this);
        int i = (int) (50 * f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(11);
        return ih.i.a(f7Var, layoutParams);
    }

    public static final void a(x2 x2Var, View view) {
        wh.p.g(x2Var, "this$0");
        try {
            x2Var.a.a();
        } catch (Exception unused) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }
}
