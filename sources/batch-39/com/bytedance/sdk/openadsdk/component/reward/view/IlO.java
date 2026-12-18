package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.lEW.IlO {
    private float IlO;
    private int bWL;
    private View cL;
    private View cl;
    private int ea;
    private FrameLayout es;
    private boolean hp;
    private com.bytedance.sdk.openadsdk.core.MY.Cc xF;
    private int zPa;

    public void IlO(View view, int i, bWL bwl) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void Bc() {
        com.bytedance.sdk.openadsdk.bWL.MY my = new com.bytedance.sdk.openadsdk.bWL.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = my;
        MY(my);
        tV();
        vCE();
    }

    private void Cc() {
        com.bytedance.sdk.openadsdk.bWL.EO eo = new com.bytedance.sdk.openadsdk.bWL.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = eo;
        MY(eo);
        tV();
        vCE();
    }

    private void DmF() {
        com.bytedance.sdk.openadsdk.bWL.vCE vce = new com.bytedance.sdk.openadsdk.bWL.vCE(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = vce;
        MY(vce);
        tV();
        vCE();
    }

    private void EO() {
        com.bytedance.sdk.openadsdk.bWL.IlO ilO = new com.bytedance.sdk.openadsdk.bWL.IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = ilO;
        MY(ilO);
        tV();
        vCE();
    }

    private void EV() {
        View cc2 = new com.bytedance.sdk.openadsdk.bWL.Cc(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = cc2;
        MY(cc2);
        this.es = (FrameLayout) this.cl.findViewById(zPa.Aw);
        ImageView imageView = (ImageView) this.cl.findViewById(zPa.uF);
        TextView textView = (TextView) this.cl.findViewById(zPa.eDn);
        View viewFindViewById = this.cl.findViewById(520093739);
        IlO(this.es, imageView);
        textView.setText(getDescription());
        EO(this.es);
        EO(imageView);
        EO(textView);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.IlO.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/IlO$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_IlO$2_onClick_94b3e2de807c33dd66f7d8fcc6092885(view);
            }

            public void safedk_IlO$2_onClick_94b3e2de807c33dd66f7d8fcc6092885(View p0) {
                try {
                    TTWebsiteActivity.IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) IlO.this).MY, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) IlO.this).EO, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) IlO.this).vCE);
                } catch (Throwable th) {
                    oeT.EO("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void MY() {
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc = BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, this.bWL);
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).lEW = BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, this.ea);
        int i = (int) (this.IlO * 1000.0f);
        if (this.zPa == 1) {
            if (i == 666) {
                Cc();
                return;
            }
            if (i == 1000) {
                EO();
                return;
            }
            if (i == 1500) {
                EV();
                return;
            } else if (i == 1777) {
                hp();
                return;
            } else {
                IlO(0.562f);
                rp();
                return;
            }
        }
        if (i == 562) {
            DmF();
            return;
        }
        if (i == 666) {
            Bc();
            return;
        }
        if (i == 1000) {
            EO();
        } else if (i == 1500) {
            lEW();
        } else {
            IlO(1.777f);
            NV();
        }
    }

    private void NV() {
        com.bytedance.sdk.openadsdk.bWL.lEW lew = new com.bytedance.sdk.openadsdk.bWL.lEW(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = lew;
        MY(lew);
        tV();
    }

    private float getHeightDp() {
        return BS.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, BS.EV(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY));
    }

    private float getWidthDp() {
        return BS.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, BS.rp(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY));
    }

    private void hp() {
        com.bytedance.sdk.openadsdk.bWL.DmF dmF = new com.bytedance.sdk.openadsdk.bWL.DmF(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = dmF;
        MY(dmF);
        tV();
        vCE();
    }

    private void lEW() {
        com.bytedance.sdk.openadsdk.bWL.tV tVVar = new com.bytedance.sdk.openadsdk.bWL.tV(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = tVVar;
        MY(tVVar);
        tV();
    }

    private void rp() {
        com.bytedance.sdk.openadsdk.bWL.Bc bc = new com.bytedance.sdk.openadsdk.bWL.Bc(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        this.cl = bc;
        MY(bc);
        tV();
    }

    private void tV() {
        this.es = (FrameLayout) this.cl.findViewById(zPa.Aw);
        ImageView imageView = (ImageView) this.cl.findViewById(zPa.La);
        com.bytedance.sdk.openadsdk.core.widget.zPa zpa = (com.bytedance.sdk.openadsdk.core.widget.zPa) this.cl.findViewById(zPa.OW);
        TextView textView = (TextView) this.cl.findViewById(zPa.eeU);
        TextView textView2 = (TextView) this.cl.findViewById(zPa.tf);
        View viewFindViewById = this.cl.findViewById(520093739);
        if (!TextUtils.isEmpty(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.aa())) {
            textView2.setText(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.aa());
        }
        IlO(this.es, imageView);
        if (((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.HTA() != null && !TextUtils.isEmpty(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.HTA().IlO())) {
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.HTA().IlO(), ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.HTA().MY(), ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.HTA().EO(), zpa, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO);
        }
        textView.setText(getTitle());
        EO(this.es);
        EO(imageView);
        EO(zpa);
        EO(textView);
        EO(textView2);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.IlO.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/IlO$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_IlO$1_onClick_62373f381634410d15db62fef8371fff(view);
            }

            public void safedk_IlO$1_onClick_62373f381634410d15db62fef8371fff(View p0) {
                try {
                    TTWebsiteActivity.IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) IlO.this).MY, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) IlO.this).EO, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) IlO.this).vCE);
                } catch (Throwable th) {
                    oeT.EO("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void vCE() {
        TextView textView = (TextView) this.cl.findViewById(zPa.BES);
        if (textView != null) {
            textView.setText(getDescription());
            EO(textView);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, float f, int i, int i2, int i3) {
        this.IlO = f;
        this.zPa = i;
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO = oet;
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).vCE = "fullscreen_interstitial_ad";
        this.bWL = i2;
        this.ea = i3;
        IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).DmF);
        MY();
    }

    public FrameLayout getVideoContainer() {
        return this.es;
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.MY.Cc cc2) {
        this.xF = cc2;
    }

    public void setIsMute(boolean z) {
        this.hp = z;
        View view = this.cL;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE)) {
            ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) view).IlO(z, "interactionStyle");
        }
    }

    public IlO(@NonNull Context context, String str) {
        super(context, str);
        this.zPa = 1;
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY = context;
    }

    private void EO(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.MY.MY ilO = this.xF;
        if (ilO == null) {
            Context context = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY;
            com.bytedance.sdk.openadsdk.core.model.oeT oet = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO;
            String str = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).vCE;
            ilO = new com.bytedance.sdk.openadsdk.core.MY.IlO(context, oet, str, zLG.IlO(str));
            ilO.IlO(IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY));
        }
        view.setOnTouchListener(ilO);
        view.setOnClickListener(ilO);
    }

    private void IlO(FrameLayout frameLayout, ImageView imageView) {
        com.bytedance.sdk.openadsdk.core.model.oeT oet = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO;
        if (oet == null) {
            return;
        }
        boolean zCc = com.bytedance.sdk.openadsdk.core.model.oeT.Cc(oet);
        if (((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.fdM() != null && zCc) {
            BS.IlO(imageView, 8);
            BS.IlO(frameLayout, 0);
        } else {
            IlO(imageView);
            BS.IlO(imageView, 0);
            BS.IlO(frameLayout, 8);
        }
    }

    private void IlO(ImageView imageView) {
        List listHg;
        com.bytedance.sdk.openadsdk.core.model.zPa zpa;
        com.bytedance.sdk.openadsdk.core.model.oeT oet = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO;
        if (oet == null || (listHg = oet.Hg()) == null || listHg.size() <= 0 || (zpa = (com.bytedance.sdk.openadsdk.core.model.zPa) listHg.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.DmF.tV.IlO(zpa).EO(1).IlO(com.bytedance.sdk.openadsdk.DmF.EO.IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO, zpa.IlO(), imageView));
    }

    private void MY(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, Context context) {
        if (oet != null && oet.Jz() == 4) {
            return new com.bytedance.sdk.openadsdk.es.IlO.IlO.tV(context, oet, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).vCE);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072 */
    private void IlO(float f) {
        float fMin;
        float fMax;
        int iMax;
        int iMax2;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.zPa == 2) {
            fMin = Math.max(heightDp, widthDp);
            fMax = Math.min(heightDp, widthDp);
        } else {
            fMin = Math.min(heightDp, widthDp);
            fMax = Math.max(heightDp, widthDp);
        }
        if (this.zPa != 2 && BS.EO((Activity) ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY)) {
            fMax -= BS.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, BS.IlO());
        }
        int i = 20;
        int i2 = 0;
        if (this.zPa != 2) {
            if (f == 0.0f || f == 100.0f) {
                iMax2 = 0;
                iMax = 0;
                i = 0;
            } else {
                iMax2 = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                iMax = 20;
                i2 = 20;
                i = iMax2;
            }
        } else if (f == 0.0f || f == 100.0f) {
            iMax2 = 0;
            iMax = 0;
            i = 0;
        } else {
            iMax = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * f)) / 2.0f, 0.0f);
            i2 = iMax;
            iMax2 = 20;
        }
        ((Activity) ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY).getWindow().getDecorView().setPadding(BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, i2), BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, i), BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, iMax), BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, iMax2));
    }
}
