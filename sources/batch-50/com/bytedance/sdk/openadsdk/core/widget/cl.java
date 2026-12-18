package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class cl {
    private int Bc;
    private float Cc;
    private boolean EV;
    private final IlO IlO;
    private float tV;
    private int vCE;
    private final boolean MY = false;
    private boolean EO = false;
    private boolean lEW = true;
    private boolean DmF = false;
    private final View.OnTouchListener NV = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cl.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/cl$1;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
            return safedk_cl$1_onTouch_2c11741aa7205295734f5fb634fb10ea(view, motionEvent);
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public boolean safedk_cl$1_onTouch_2c11741aa7205295734f5fb634fb10ea(View p0, MotionEvent p1) {
            if (cl.this.IlO.vAh()) {
                return !cl.this.EO;
            }
            float x = p1.getX();
            float y = p1.getY();
            int action = p1.getAction();
            if (action == 0) {
                cl clVar = cl.this;
                clVar.EV = clVar.IlO(p1);
                cl.this.tV = x;
                cl.this.Cc = y;
                cl.this.vCE = (int) x;
                cl.this.Bc = (int) y;
                cl.this.lEW = true;
                if (cl.this.IlO != null && cl.this.EO) {
                    cl.this.IlO.IlO(p0, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - cl.this.vCE) > 20.0f || Math.abs(y - cl.this.Bc) > 20.0f) {
                    cl.this.lEW = false;
                }
                cl.this.lEW = true;
                cl.this.DmF = false;
                cl.this.tV = 0.0f;
                cl.this.Cc = 0.0f;
                cl.this.vCE = 0;
                if (cl.this.IlO != null) {
                    cl.this.IlO.IlO(p0, cl.this.lEW);
                }
                cl.this.EV = false;
            } else if (action == 3) {
                cl.this.EV = false;
            }
            return !cl.this.EO;
        }
    };

    public interface IlO {
        void IlO(View view, boolean z);

        boolean vAh();
    }

    public cl(IlO ilO) {
        this.IlO = ilO;
    }

    public void IlO(View view) {
        if (view != null) {
            view.setOnTouchListener(this.NV);
        }
    }

    public void IlO(boolean z) {
        this.EO = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IlO(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iEO = BS.EO(com.bytedance.sdk.openadsdk.core.cl.IlO().getApplicationContext());
        int iCc = BS.Cc(com.bytedance.sdk.openadsdk.core.cl.IlO().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = iEO;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = iCc;
        return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
    }
}
