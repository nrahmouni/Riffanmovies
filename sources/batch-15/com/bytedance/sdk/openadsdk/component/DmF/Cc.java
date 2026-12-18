package com.bytedance.sdk.openadsdk.component.DmF;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ea;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Cc extends EO {
    public IlO hp;

    public interface IlO {
        void IlO(View view, int i);
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public com.bytedance.sdk.openadsdk.core.Cc.tV getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public com.bytedance.sdk.openadsdk.core.Cc.lEW getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public ea getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public View getUserInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void IlO(Context context, oeT oet) {
        com.bytedance.sdk.openadsdk.core.lEW.Cc cc = new com.bytedance.sdk.openadsdk.core.lEW.Cc(context);
        com.bytedance.sdk.openadsdk.core.lEW.tV.IlO().EO(cc);
        cc.IlO(oet, new com.bytedance.sdk.openadsdk.core.lEW.Cc.MY() { // from class: com.bytedance.sdk.openadsdk.component.DmF.Cc.1
            public View IlO() {
                Bc bc = Cc.this.lEW;
                if (bc != null) {
                    return bc.getTopDislike();
                }
                return null;
            }

            public void IlO(int i, int i2) {
            }

            public void i_() {
            }

            public View MY() {
                return Cc.this;
            }

            public void IlO(View view, int i) {
                IlO ilO = Cc.this.hp;
                if (ilO != null) {
                    ilO.IlO(view, i);
                }
            }
        }, "open_ad");
        addView(cc, new ViewGroup.LayoutParams(-1, -1));
        cc.xF();
        int iMY = BS.MY(context, 9.0f);
        int iMY2 = BS.MY(context, 10.0f);
        this.tV = PAGLogoView.createPAGLogoViewByMaterial(context, oet);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, BS.MY(context, 14.0f));
        layoutParams.leftMargin = iMY2;
        layoutParams.bottomMargin = iMY2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.tV, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.EO eo = new com.bytedance.sdk.openadsdk.core.widget.EO(context);
        this.rp = eo;
        eo.setPadding(iMY, 0, iMY, 0);
        this.rp.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(BS.MY(context, 32.0f), BS.MY(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, iMY2, iMY2);
        addView(this.rp, layoutParams2);
        View view = this.lEW;
        if (view != null) {
            addView(view);
        }
    }

    public void setRenderListener(IlO ilO) {
        this.hp = ilO;
    }

    public Cc(Context context, oeT oet) {
        super(context);
        IlO(context, oet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.hp = null;
    }
}
