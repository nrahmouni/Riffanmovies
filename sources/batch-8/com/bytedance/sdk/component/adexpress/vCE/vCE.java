package com.bytedance.sdk.component.adexpress.vCE;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class vCE extends vAh {
    private AXM IlO;

    @Override // com.bytedance.sdk.component.adexpress.vCE.vAh, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.vCE.vAh, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void IlO(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        AXM axm = new AXM(context, com.bytedance.sdk.component.adexpress.EO.IlO.EO(context), i, i2, i3, jSONObject);
        this.IlO = axm;
        addView(axm);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.IlO.setLayoutParams(layoutParams);
    }

    public AXM getShakeView() {
        return this.IlO;
    }

    public void setShakeText(String str) {
        if (this.IlO == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.IlO.setShakeText("");
        } else {
            this.IlO.setShakeText(str);
        }
    }

    public vCE(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        IlO(context, i, i2, i3, jSONObject);
    }
}
