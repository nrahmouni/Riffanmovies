package com.bytedance.sdk.component.DmF;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class tV extends EO {
    private long Bc = -1L;
    private final vCE Cc;
    private float DmF;
    private final long EO;
    private final View.OnTouchListener IlO;
    private final int MY;
    private String NV;
    private float lEW;
    private final Context tV;
    private View.OnTouchListener vCE;

    private boolean IlO(long j) {
        long j2 = this.Bc;
        if (j2 == -1) {
            this.Bc = j;
            return false;
        }
        int i = this.MY;
        if (i == 1) {
            if (j - j2 <= this.EO) {
                return true;
            }
            this.Bc = j;
            return false;
        }
        if (i == 2) {
            if (j - j2 <= this.EO) {
                this.Bc = j;
                return true;
            }
            this.Bc = j;
        }
        return false;
    }

    public tV(Context context, View.OnTouchListener onTouchListener, int i, long j, vCE vce) {
        this.tV = context;
        this.IlO = onTouchListener;
        this.MY = i;
        this.EO = j;
        this.Cc = vce;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action != 0) {
            if (action == 1 && IlO(x, y, this.lEW, this.DmF, this.tV)) {
                if (IlO(SystemClock.elapsedRealtime())) {
                    motionEvent.setAction(3);
                    IlO(1, x, y);
                } else {
                    IlO(0, x, y);
                }
            }
        } else {
            this.lEW = x;
            this.DmF = y;
        }
        View.OnTouchListener onTouchListener = this.IlO;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener2 = this.vCE;
        if (onTouchListener2 != null) {
            onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private void IlO(int i, float f, float f2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_interceptor", i);
            jSONObject2.put("click_x", f);
            jSONObject2.put("click_y", f2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("lp_click_type", this.MY);
            jSONObject3.put("lp_click_interval", this.EO);
            jSONObject2.put("pag_json_data", jSONObject3.toString());
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Throwable th) {
            oeT.IlO("LpClickIntervalTouchListener", "sendLpClickInterceptEvent", th);
        }
        if (com.bytedance.sdk.component.DmF.IlO.IlO.IlO().MY() != null) {
            com.bytedance.sdk.component.DmF.IlO.MY MY = com.bytedance.sdk.component.DmF.IlO.IlO.IlO().MY();
            vCE vce = this.Cc;
            MY.IlO(vce != null ? vce.getMaterialMeta() : null, this.NV, "click_interval_intercept", jSONObject);
        }
    }

    public void IlO(String str) {
        this.NV = str;
    }

    public void IlO(View.OnTouchListener onTouchListener) {
        this.vCE = onTouchListener;
    }
}
