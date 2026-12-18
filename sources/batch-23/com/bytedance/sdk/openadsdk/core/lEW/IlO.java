package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.tl;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class IlO extends com.bytedance.sdk.openadsdk.core.Cc.EO {
    public int Bc;
    public TTDislikeDialogAbstract Cc;
    public int DmF;
    public com.bytedance.sdk.openadsdk.core.model.oeT EO;
    public boolean EV;
    private com.bytedance.sdk.openadsdk.tV.Bc IlO;
    public Context MY;
    public boolean NV;
    public int lEW;
    public String rp;
    public com.bytedance.sdk.openadsdk.EO.EO tV;
    public String vCE;

    public IlO(@NonNull Context context) {
        super(context);
        this.vCE = "embeded_ad";
        this.NV = true;
        this.EV = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void IlO() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.Cc;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.EO.EO eo = this.tV;
        if (eo != null) {
            eo.IlO();
        } else {
            TTDelegateActivity.IlO(this.EO, null);
        }
    }

    public abstract void IlO(View view, int i, com.bytedance.sdk.openadsdk.core.model.bWL bwl);

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public String getDescription() {
        if (TextUtils.isEmpty(this.EO.dm())) {
            return !TextUtils.isEmpty(this.EO.gm()) ? this.EO.gm() : "";
        }
        return this.EO.dm();
    }

    public String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.EO;
        if (oet == null) {
            return "";
        }
        if (oet.VH() == null || TextUtils.isEmpty(this.EO.VH().MY())) {
            return !TextUtils.isEmpty(this.EO.hL()) ? this.EO.hL() : "";
        }
        return this.EO.VH().MY();
    }

    public float getRealHeight() {
        return BS.EO(this.MY, this.lEW);
    }

    public float getRealWidth() {
        return BS.EO(this.MY, this.Bc);
    }

    public String getTitle() {
        if (this.EO.VH() != null && !TextUtils.isEmpty(this.EO.VH().MY())) {
            return this.EO.VH().MY();
        }
        if (TextUtils.isEmpty(this.EO.hL())) {
            return !TextUtils.isEmpty(this.EO.dm()) ? this.EO.dm() : "";
        }
        return this.EO.hL();
    }

    public com.bytedance.sdk.openadsdk.core.rp.MY.vCE getVideoView() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce;
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.EO;
        if (oet != null && this.MY != null) {
            if (com.bytedance.sdk.openadsdk.core.model.oeT.Cc(oet)) {
                try {
                    vce = new com.bytedance.sdk.openadsdk.core.rp.MY.vCE(this.MY, this.EO, this.vCE, true, false, this.IlO);
                    vce.setVideoCacheUrl(this.rp);
                    vce.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.rp.MY.vCE.MY() { // from class: com.bytedance.sdk.openadsdk.core.lEW.IlO.2
                        public void IlO(boolean z, long j, long j2, long j3, boolean z2) {
                        }
                    });
                    vce.setIsAutoPlay(this.NV);
                    vce.IlO(this.EV, "bannerGetVideoView");
                } catch (Throwable unused) {
                    vce = null;
                }
            } else {
                vce = null;
            }
            if (com.bytedance.sdk.openadsdk.core.model.oeT.Cc(this.EO) && vce != null && vce.IlO(0L, true, false)) {
                return vce;
            }
        }
        return null;
    }

    public void setDislikeInner(tl tlVar) {
        if (tlVar instanceof com.bytedance.sdk.openadsdk.EO.EO) {
            this.tV = (com.bytedance.sdk.openadsdk.EO.EO) tlVar;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.oeT oet;
        if (tTDislikeDialogAbstract != null && (oet = this.EO) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(oet.KT(), this.EO.cJK());
        }
        this.Cc = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public IlO(@NonNull Context context, String str) {
        super(context);
        this.vCE = "embeded_ad";
        this.NV = true;
        this.EV = true;
        this.rp = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void IlO(View view, boolean z) {
        com.bytedance.sdk.openadsdk.core.MY.MY my;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.MY;
            com.bytedance.sdk.openadsdk.core.model.oeT oet = this.EO;
            String str = this.vCE;
            my = new com.bytedance.sdk.openadsdk.core.MY.IlO(context, oet, str, zLG.IlO(str));
        } else {
            Context context2 = this.MY;
            com.bytedance.sdk.openadsdk.core.model.oeT oet2 = this.EO;
            String str2 = this.vCE;
            my = new com.bytedance.sdk.openadsdk.core.MY.MY(context2, oet2, str2, zLG.IlO(str2));
        }
        view.setOnTouchListener(my);
        view.setOnClickListener(my);
        my.IlO(new MY() { // from class: com.bytedance.sdk.openadsdk.core.lEW.IlO.1
            public void IlO(View view2, int i, com.bytedance.sdk.openadsdk.core.model.bWL bwl) {
                IlO.this.IlO(view2, i, bwl);
            }
        });
    }

    public void IlO(int i) {
        this.EV = com.bytedance.sdk.openadsdk.core.cl.tV().MY(String.valueOf(this.DmF));
        int iMY = com.bytedance.sdk.openadsdk.core.cl.tV().MY(i);
        if (3 == iMY) {
            this.NV = false;
            return;
        }
        int iEO = com.bytedance.sdk.component.utils.xF.EO(com.bytedance.sdk.openadsdk.core.cl.IlO());
        if (1 != iMY || !zLG.tV(iEO)) {
            if (2 == iMY) {
                if (zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO)) {
                    this.NV = true;
                    return;
                }
                return;
            }
            if (5 != iMY) {
                return;
            }
            if (!zLG.tV(iEO) && !zLG.vCE(iEO)) {
                return;
            }
        }
        this.NV = true;
    }

    public void IlO(View view) {
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.EO;
        if (oet == null || oet.fdM() == null || view == null) {
            return;
        }
        IlO(view, this.EO.lMM() == 1 && this.NV);
    }
}
