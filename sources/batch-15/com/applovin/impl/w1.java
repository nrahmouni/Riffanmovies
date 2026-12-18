package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class w1 extends q1 {
    public /* bridge */ /* synthetic */ void a(com.applovin.impl.adview.g gVar) {
        super.a(gVar);
    }

    public /* bridge */ /* synthetic */ void a(View view) {
        super.a(view);
    }

    public w1(com.applovin.impl.sdk.ad.b bVar, Activity activity, com.applovin.impl.sdk.k kVar) {
        super(bVar, activity, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0087 */
    /* JADX WARN: Code duplicated, block: B:20:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:23:0x0114 */
    /* JADX WARN: Code duplicated, block: B:25:0x012a */
    /* JADX WARN: Code duplicated, block: B:27:0x0132 */
    /* JADX WARN: Code duplicated, block: B:28:0x0136 */
    /* JADX WARN: Code duplicated, block: B:31:0x0145 */
    /* JADX WARN: Code duplicated, block: B:33:0x018a */
    /* JADX WARN: Code duplicated, block: B:35:0x0193 */
    /* JADX WARN: Code duplicated, block: B:37:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:40:0x01fc */
    /* JADX WARN: Code duplicated, block: B:42:0x0206 */
    /* JADX WARN: Code duplicated, block: B:45:0x0249 */
    /* JADX WARN: Code duplicated, block: B:48:0x0254 */
    /* JADX WARN: Code duplicated, block: B:49:0x025a */
    public void a(ImageView imageView, com.applovin.impl.adview.g gVar, com.applovin.impl.adview.l lVar, a aVar, ProgressBar progressBar, e0 e0Var, View view, View view2, AppLovinAdView appLovinAdView, com.applovin.impl.adview.k kVar, ImageView imageView2, ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams;
        b7 b7Var;
        int i;
        int i2;
        q7 q7VarM0;
        if (((q1) this).c.t0() == com.applovin.impl.sdk.ad.b.e.b) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 48);
        } else if (((q1) this).c.t0() == com.applovin.impl.sdk.ad.b.e.c) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        } else {
            if (((q1) this).c.t0() == com.applovin.impl.sdk.ad.b.e.d) {
                layoutParams = new FrameLayout.LayoutParams(-2, -1, 3);
            } else if (((q1) this).c.t0() == com.applovin.impl.sdk.ad.b.e.e) {
                layoutParams = new FrameLayout.LayoutParams(-2, -1, 5);
            } else {
                layoutParams = ((q1) this).e;
            }
            appLovinAdView.setLayoutParams(((q1) this).e);
            ((q1) this).d.addView(appLovinAdView);
            view2.setLayoutParams(((q1) this).e);
            ((q1) this).d.addView(view2);
            view.setLayoutParams(layoutParams);
            ((q1) this).d.addView(view);
            if (lVar != null) {
                q7VarM0 = ((q1) this).c.m0();
                LinearLayout linearLayout = new LinearLayout(((q1) this).b);
                linearLayout.setOrientation(1);
                linearLayout.setWeightSum(100.0f);
                linearLayout.setGravity(q7VarM0.e());
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                LinearLayout linearLayout2 = new LinearLayout(((q1) this).b);
                linearLayout2.setOrientation(0);
                linearLayout2.setWeightSum(100.0f);
                linearLayout2.setGravity(q7VarM0.e());
                ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, 0, q7VarM0.f());
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -1, q7VarM0.i());
                int iDpToPx = AppLovinSdkUtils.dpToPx(((q1) this).b, q7VarM0.g());
                layoutParams4.setMargins(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
                linearLayout2.addView(lVar, layoutParams4);
                linearLayout.addView(linearLayout2, layoutParams3);
                ((q1) this).d.addView(linearLayout, layoutParams2);
                if (q7VarM0.a() > 0.0f) {
                    lVar.setVisibility(4);
                    AppLovinSdkUtils.runOnUiThreadDelayed(new ke(lVar, q7VarM0.b()), a7.c(q7VarM0.a()));
                }
                if (q7VarM0.c() > 0.0f) {
                    AppLovinSdkUtils.runOnUiThreadDelayed(new le(lVar, q7VarM0.d()), a7.c(q7VarM0.c()));
                }
            }
            if (gVar != null) {
                if (((q1) this).c.O0()) {
                    i = 48;
                    i2 = 3;
                } else {
                    i = 48;
                    i2 = 5;
                }
                a(((q1) this).c.o(), i | i2, gVar);
            }
            if (imageView != null) {
                int iDpToPx2 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.h2)).intValue());
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iDpToPx2, iDpToPx2, ((Integer) ((q1) this).a.a(l4.j2)).intValue());
                int iDpToPx3 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.i2)).intValue());
                layoutParams5.setMargins(iDpToPx3, iDpToPx3, iDpToPx3, iDpToPx3);
                ((q1) this).d.addView(imageView, layoutParams5);
            }
            if (aVar != null) {
                ((q1) this).d.addView(aVar, ((q1) this).e);
            }
            if (e0Var != null) {
                int iDpToPx4 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.P1)).intValue());
                FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iDpToPx4, iDpToPx4, ((Integer) ((q1) this).a.a(l4.O1)).intValue());
                int iDpToPx5 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.N1)).intValue());
                layoutParams6.setMargins(iDpToPx5, iDpToPx5, iDpToPx5, iDpToPx5);
                ((q1) this).d.addView(e0Var, layoutParams6);
            }
            if (progressBar != null) {
                FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, 20, 80);
                layoutParams7.setMargins(0, 0, 0, ((Integer) ((q1) this).a.a(l4.m2)).intValue());
                ((q1) this).d.addView(progressBar, layoutParams7);
            }
            if (imageView2 != null) {
                b7Var = (b7) ((q1) this).c;
                if (b7Var.z1()) {
                    int iDpToPx6 = AppLovinSdkUtils.dpToPx(((q1) this).b, b7Var.t1().g());
                    int iDpToPx7 = AppLovinSdkUtils.dpToPx(((q1) this).b, b7Var.t1().d());
                    int iDpToPx8 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.y4)).intValue());
                    FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(iDpToPx6, iDpToPx7, 83);
                    layoutParams8.setMargins(iDpToPx8, iDpToPx8, iDpToPx8, iDpToPx8);
                    ((q1) this).d.addView(imageView2, layoutParams8);
                }
            }
            if (kVar != null) {
                ((q1) this).d.addView(kVar, ((q1) this).e);
            }
            if (viewGroup != null) {
                viewGroup.addView(((q1) this).d);
            } else {
                ((q1) this).b.setContentView(((q1) this).d);
            }
        }
        appLovinAdView.setLayoutParams(((q1) this).e);
        ((q1) this).d.addView(appLovinAdView);
        view2.setLayoutParams(((q1) this).e);
        ((q1) this).d.addView(view2);
        view.setLayoutParams(layoutParams);
        ((q1) this).d.addView(view);
        if (lVar != null) {
            q7VarM0 = ((q1) this).c.m0();
            LinearLayout linearLayout3 = new LinearLayout(((q1) this).b);
            linearLayout3.setOrientation(1);
            linearLayout3.setWeightSum(100.0f);
            linearLayout3.setGravity(q7VarM0.e());
            ViewGroup.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
            LinearLayout linearLayout4 = new LinearLayout(((q1) this).b);
            linearLayout4.setOrientation(0);
            linearLayout4.setWeightSum(100.0f);
            linearLayout4.setGravity(q7VarM0.e());
            ViewGroup.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, 0, q7VarM0.f());
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, -1, q7VarM0.i());
            int iDpToPx9 = AppLovinSdkUtils.dpToPx(((q1) this).b, q7VarM0.g());
            layoutParams11.setMargins(iDpToPx9, iDpToPx9, iDpToPx9, iDpToPx9);
            linearLayout4.addView(lVar, layoutParams11);
            linearLayout3.addView(linearLayout4, layoutParams10);
            ((q1) this).d.addView(linearLayout3, layoutParams9);
            if (q7VarM0.a() > 0.0f) {
                lVar.setVisibility(4);
                AppLovinSdkUtils.runOnUiThreadDelayed(new ke(lVar, q7VarM0.b()), a7.c(q7VarM0.a()));
            }
            if (q7VarM0.c() > 0.0f) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new le(lVar, q7VarM0.d()), a7.c(q7VarM0.c()));
            }
        }
        if (gVar != null) {
            if (((q1) this).c.O0()) {
                i = 48;
                i2 = 3;
            } else {
                i = 48;
                i2 = 5;
            }
            a(((q1) this).c.o(), i | i2, gVar);
        }
        if (imageView != null) {
            int iDpToPx10 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.h2)).intValue());
            FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(iDpToPx10, iDpToPx10, ((Integer) ((q1) this).a.a(l4.j2)).intValue());
            int iDpToPx11 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.i2)).intValue());
            layoutParams12.setMargins(iDpToPx11, iDpToPx11, iDpToPx11, iDpToPx11);
            ((q1) this).d.addView(imageView, layoutParams12);
        }
        if (aVar != null) {
            ((q1) this).d.addView(aVar, ((q1) this).e);
        }
        if (e0Var != null) {
            int iDpToPx12 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.P1)).intValue());
            FrameLayout.LayoutParams layoutParams13 = new FrameLayout.LayoutParams(iDpToPx12, iDpToPx12, ((Integer) ((q1) this).a.a(l4.O1)).intValue());
            int iDpToPx13 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.N1)).intValue());
            layoutParams13.setMargins(iDpToPx13, iDpToPx13, iDpToPx13, iDpToPx13);
            ((q1) this).d.addView(e0Var, layoutParams13);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams14 = new FrameLayout.LayoutParams(-1, 20, 80);
            layoutParams14.setMargins(0, 0, 0, ((Integer) ((q1) this).a.a(l4.m2)).intValue());
            ((q1) this).d.addView(progressBar, layoutParams14);
        }
        if (imageView2 != null) {
            b7Var = (b7) ((q1) this).c;
            if (b7Var.z1()) {
                int iDpToPx14 = AppLovinSdkUtils.dpToPx(((q1) this).b, b7Var.t1().g());
                int iDpToPx15 = AppLovinSdkUtils.dpToPx(((q1) this).b, b7Var.t1().d());
                int iDpToPx16 = AppLovinSdkUtils.dpToPx(((q1) this).b, ((Integer) ((q1) this).a.a(l4.y4)).intValue());
                FrameLayout.LayoutParams layoutParams15 = new FrameLayout.LayoutParams(iDpToPx14, iDpToPx15, 83);
                layoutParams15.setMargins(iDpToPx16, iDpToPx16, iDpToPx16, iDpToPx16);
                ((q1) this).d.addView(imageView2, layoutParams15);
            }
        }
        if (kVar != null) {
            ((q1) this).d.addView(kVar, ((q1) this).e);
        }
        if (viewGroup != null) {
            viewGroup.addView(((q1) this).d);
        } else {
            ((q1) this).b.setContentView(((q1) this).d);
        }
    }

    public void a(com.applovin.impl.adview.g gVar, com.applovin.impl.adview.k kVar, View view, ProgressBar progressBar) {
        if (view != null) {
            view.setVisibility(0);
        }
        r.a(((q1) this).d, view);
        if (gVar != null) {
            a(((q1) this).c.o(), (((q1) this).c.G0() ? 3 : 5) | 48, gVar);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 20, ((Boolean) ((q1) this).a.a(l4.u2)).booleanValue() ? 80 : 48);
            layoutParams.setMargins(0, 0, 0, ((Integer) ((q1) this).a.a(l4.v2)).intValue());
            ((q1) this).d.addView(progressBar, layoutParams);
        }
        if (kVar != null) {
            ((q1) this).d.addView(kVar, ((q1) this).e);
        }
    }
}
