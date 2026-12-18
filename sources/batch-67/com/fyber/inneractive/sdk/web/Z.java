package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class Z implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f259a;
    public float b;
    public float c;
    public final float d;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/web/Z;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        CreativeInfoManager.onViewTouched("com.inneractive", view, motionEvent);
        return safedk_Z_onTouch_de0598ffeedb2d3e5e2babfbbffc5548(view, motionEvent);
    }

    public boolean safedk_Z_onTouch_de0598ffeedb2d3e5e2babfbbffc5548(View p0, MotionEvent p1) {
        if (this.f259a != null) {
            if (p1.getActionMasked() == 0) {
                ((AbstractC0041i) this.f259a).i();
                this.b = p1.getX();
                this.c = p1.getY();
            } else if (p1.getActionMasked() == 3) {
                ((AbstractC0041i) this.f259a).i();
                this.c = -1.0f;
                this.b = -1.0f;
            } else if (p1.getActionMasked() == 1) {
                float f = this.b;
                if (f >= 0.0f && this.c >= 0.0f) {
                    float fRound = Math.round(Math.abs(f - p1.getX()));
                    float fRound2 = Math.round(Math.abs(this.c - p1.getY()));
                    float f2 = this.d;
                    if (fRound < f2 && fRound2 < f2) {
                        AbstractC0041i abstractC0041i = (AbstractC0041i) this.f259a;
                        abstractC0041i.getClass();
                        IAlog.a("IAWebViewController onClicked()", new Object[0]);
                        if (abstractC0041i.l != null) {
                            IAlog.e("Native click detected in time. Processing pending click", new Object[0]);
                            abstractC0041i.l.d();
                            RunnableC0036d runnableC0036d = abstractC0041i.m;
                            if (runnableC0036d != null) {
                                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnableC0036d);
                            }
                            abstractC0041i.l = null;
                            abstractC0041i.i();
                        } else {
                            if (abstractC0041i.n != null) {
                                com.fyber.inneractive.sdk.util.r.b.postDelayed(abstractC0041i.n, IAConfigManager.O.u.b.a("click_timeout", 1000, 1000));
                            }
                            abstractC0041i.j = true;
                        }
                    }
                    this.b = -1.0f;
                    this.c = -1.0f;
                }
            }
        }
        return false;
    }

    public Z(Y y, Context context) {
        this.f259a = y;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
