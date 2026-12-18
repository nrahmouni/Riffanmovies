package com.bytedance.sdk.openadsdk.core.rp.MY;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.cL.Bc;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.cl;
import com.bytedance.sdk.openadsdk.core.widget.es;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.EV;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class tV extends Cc {
    private View AK;
    private final Rect BO;
    private TextView BS;
    private ImageView DM;
    private TextView Dxv;
    private final cl ED;
    private SeekBar Ea;
    private ImageView HSR;
    private int HTA;
    private int Hg;
    private final vSq Jz;
    private View KC;
    private float KT;
    private float OW;
    private final View.OnTouchListener PTq;
    private int Tx;
    private float VH;
    private final int aa;
    private float cJK;
    private int dm;
    private TextView fdM;
    private TextView gQ;
    private final int gm;
    private ImageView hL;
    private int ii;
    private TextView mmj;
    private boolean nm;
    private int pFe;
    private ImageView quf;
    private ColorStateList qvT;
    private final Rect qz;
    private TextView ssS;
    private final Rect tN;
    private ColorStateList tU;
    private final Rect tf;
    private float ts;
    private final Rect uI;
    private TextView uvo;
    private boolean wD;
    private View zLG;
    private ColorStateList zTS;

    public void Cc() {
        this.Jz.removeMessages(1);
        this.Jz.sendMessageDelayed(this.Jz.obtainMessage(1), 2000L);
    }

    public void EV() {
        IlO(true, false);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void IlO(Object obj, WeakReference weakReference, boolean z) {
        IlO((oeT) obj, (WeakReference<Context>) weakReference, z);
    }

    public void MY(boolean z) {
        int i = NV() ? this.aa : ((Cc) this).cl;
        int iMY = NV() ? this.gm : ((Cc) this).cL;
        if (((Cc) this).xF <= 0 || ((Cc) this).es <= 0 || i <= 0) {
            return;
        }
        if (!AXM() && !NV() && (((Cc) this).kBB & 8) != 8) {
            iMY = BS.MY(((Cc) this).tl, 228.0f);
        }
        int i2 = ((Cc) this).es;
        int i3 = ((Cc) this).xF;
        int i4 = (int) (i3 * ((i * 1.0f) / i2));
        if (i4 > iMY) {
            i = (int) (i2 * ((iMY * 1.0f) / i3));
        } else {
            iMY = i4;
        }
        if (!z && !NV()) {
            i = ((Cc) this).cl;
            iMY = ((Cc) this).cL;
        }
        ((Cc) this).tV.IlO(i, iMY);
    }

    private void pP() {
        DisplayMetrics displayMetrics = ((Cc) this).tl.getResources().getDisplayMetrics();
        TextView textView = this.fdM;
        if (textView != null) {
            this.VH = textView.getTextSize();
            this.fdM.setTextSize(2, 14.0f);
            ColorStateList textColors = this.fdM.getTextColors();
            this.zTS = textColors;
            if (textColors != null) {
                this.fdM.setTextColor(-1);
            }
            this.KT = this.fdM.getAlpha();
            this.fdM.setAlpha(0.85f);
            this.fdM.setShadowLayer(0.0f, BS.MY(((Cc) this).tl, 0.5f), BS.MY(((Cc) this).tl, 0.5f), pP.Bc(((Cc) this).tl, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.fdM.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.uI.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                BS.IlO(this.fdM, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.uI.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.uI.bottom);
            }
        }
        TextView textView2 = this.Dxv;
        if (textView2 != null) {
            this.cJK = textView2.getTextSize();
            this.Dxv.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.Dxv.getTextColors();
            this.tU = textColors2;
            if (textColors2 != null) {
                this.Dxv.setTextColor(-1);
            }
            this.OW = this.Dxv.getAlpha();
            this.Dxv.setAlpha(0.85f);
            this.Dxv.setShadowLayer(0.0f, BS.MY(((Cc) this).tl, 0.5f), BS.MY(((Cc) this).tl, 0.5f), pP.Bc(((Cc) this).tl, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.Dxv.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.tf.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.Dxv;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.tf;
                BS.IlO(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.hL;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.tN.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.hL;
                Rect rect2 = this.tN;
                BS.IlO(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.tN.bottom);
            }
        }
        ImageView imageView3 = this.hL;
        if (imageView3 != null) {
            imageView3.setImageDrawable(pP.EO(((Cc) this).tl, "tt_shrink_fullscreen"));
        }
        TextView textView4 = this.ssS;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.qvT = textColors3;
            if (textColors3 != null) {
                this.ssS.setTextColor(-1);
            }
            this.ts = this.ssS.getAlpha();
            this.ssS.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.ssS.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.BO.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.ssS;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.tf;
                BS.IlO(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.zLG;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.dm = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.zLG.setLayoutParams(layoutParams5);
            this.zLG.setBackgroundResource(pP.tV(((Cc) this).tl, "tt_shadow_fullscreen_top"));
        }
        MY(false, true);
    }

    private void tl() {
        TextView textView = this.fdM;
        if (textView != null) {
            textView.setTextSize(0, this.VH);
            ColorStateList colorStateList = this.zTS;
            if (colorStateList != null) {
                this.fdM.setTextColor(colorStateList);
            }
            this.fdM.setAlpha(this.KT);
            this.fdM.setShadowLayer(BS.MY(((Cc) this).tl, 1.0f), 0.0f, 0.0f, pP.Bc(((Cc) this).tl, "tt_72000000"));
            TextView textView2 = this.fdM;
            Rect rect = this.uI;
            BS.IlO(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.Dxv;
        if (textView3 != null) {
            textView3.setTextSize(0, this.cJK);
            ColorStateList colorStateList2 = this.tU;
            if (colorStateList2 != null) {
                this.Dxv.setTextColor(colorStateList2);
            }
            this.Dxv.setAlpha(this.OW);
            this.Dxv.setShadowLayer(BS.MY(((Cc) this).tl, 1.0f), 0.0f, 0.0f, pP.Bc(((Cc) this).tl, "tt_72000000"));
            TextView textView4 = this.Dxv;
            Rect rect2 = this.tf;
            BS.IlO(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.hL;
        if (imageView != null) {
            Rect rect3 = this.tN;
            BS.IlO(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.hL;
        if (imageView2 != null) {
            imageView2.setImageDrawable(pP.EO(((Cc) this).tl, "tt_enlarge_video"));
        }
        TextView textView5 = this.ssS;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.qvT;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.ssS.setAlpha(this.ts);
            TextView textView6 = this.ssS;
            Rect rect4 = this.tf;
            BS.IlO(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.zLG;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.dm;
            this.zLG.setLayoutParams(layoutParams);
            this.zLG.setBackground(EV.IlO(((Cc) this).tl, "tt_video_black_desc_gradient"));
        }
        MY(false, true);
    }

    public void Bc() {
        oeT oet;
        BS.vCE(((Cc) this).vCE);
        BS.vCE(((Cc) this).Bc);
        BS.Cc(this.AK);
        if (((Cc) this).lEW != null && (oet = ((Cc) this).pP) != null && oet.fdM() != null && ((Cc) this).pP.fdM().NV() != null) {
            BS.vCE(((Cc) this).lEW);
            Bc.IlO().IlO(((Cc) this).pP.fdM().NV(), ((Cc) this).pP.fdM().EO(), ((Cc) this).pP.fdM().MY(), ((Cc) this).lEW, ((Cc) this).pP);
        }
        if (((Cc) this).Cc.getVisibility() == 0) {
            BS.IlO((View) ((Cc) this).Cc, 8);
        }
    }

    public void DmF() {
        this.Ea.setProgress(0);
        this.Ea.setSecondaryProgress(0);
        this.Dxv.setText(pP.IlO(((Cc) this).tl, "tt_00_00"));
        this.fdM.setText(pP.IlO(((Cc) this).tl, "tt_00_00"));
        tV(8);
        if (kBB()) {
            ((Cc) this).tV.setVisibility(8);
        }
        ImageView imageView = ((Cc) this).lEW;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        tV(8);
        BS.IlO(this.KC, 8);
        BS.IlO(((Cc) this).NV, 8);
        BS.IlO((View) ((Cc) this).EV, 8);
        BS.IlO(((Cc) this).rp, 8);
        BS.IlO((View) ((Cc) this).hp, 8);
        BS.IlO((View) ((Cc) this).bWL, 8);
        BS.IlO((View) ((Cc) this).ea, 8);
        es esVar = ((Cc) this).OOq;
        if (esVar != null) {
            esVar.IlO(true);
        }
    }

    public void EO(boolean z) {
        TextView textView = this.BS;
        if (textView != null) {
            BS.IlO((View) textView, (!((Cc) this).AXM && z) ? 0 : 8);
        }
    }

    public boolean NV() {
        return this.wD;
    }

    public void lEW() {
        BS.Cc(((Cc) this).vCE);
        BS.Cc(this.AK);
    }

    public void vCE() {
        this.Jz.removeMessages(1);
    }

    public tV(Context context, ViewGroup viewGroup, boolean z, int i, oeT oet, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo, boolean z2) {
        super(context, viewGroup, z, i, oet, eo, z2);
        this.Jz = new vSq(this);
        this.wD = false;
        this.nm = false;
        this.ii = 0;
        this.HTA = 0;
        this.Tx = 0;
        this.pFe = 0;
        this.Hg = 0;
        this.qz = new Rect();
        this.BO = new Rect();
        this.dm = 0;
        this.PTq = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.tV.7
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/tV$7;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
                return safedk_tV$7_onTouch_18ad7258a08c982294deeb75efc448a1(view, motionEvent);
            }

            @SuppressLint({"ClickableViewAccessibility"})
            public boolean safedk_tV$7_onTouch_18ad7258a08c982294deeb75efc448a1(View p0, MotionEvent p1) {
                int actionMasked = p1.getActionMasked();
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        p0.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    p0.getParent().requestDisallowInterceptTouchEvent(true);
                }
                return false;
            }
        };
        this.uI = new Rect();
        this.tf = new Rect();
        this.tN = new Rect();
        ((Cc) this).tl = com.bytedance.sdk.openadsdk.core.cl.IlO().getApplicationContext();
        tV(z2);
        ((Cc) this).EO = viewGroup;
        ((Cc) this).AXM = z;
        cl clVar = new cl(this);
        this.ED = clVar;
        clVar.IlO(((Cc) this).AXM);
        DisplayMetrics displayMetrics = ((Cc) this).tl.getResources().getDisplayMetrics();
        this.gm = displayMetrics.widthPixels;
        this.aa = displayMetrics.heightPixels;
        ((Cc) this).kBB = i;
        ((Cc) this).dY = eo;
        ((Cc) this).pP = oet;
        tV(8);
        IlO(context, ((Cc) this).EO);
        tV();
        rp();
    }

    public void IlO(Context context, View view) {
        super.IlO(context, view);
        this.mmj = (TextView) view.findViewById(zPa.LT);
        this.DM = (ImageView) view.findViewById(zPa.CQo);
        this.zLG = view.findViewById(zPa.Fv);
        this.HSR = (ImageView) view.findViewById(zPa.ct);
        this.BS = (TextView) view.findViewById(zPa.qyG);
        this.ssS = (TextView) view.findViewById(zPa.NI);
        this.gQ = (TextView) view.findViewById(zPa.TU);
        this.AK = view.findViewById(zPa.QfH);
        this.quf = (ImageView) view.findViewById(zPa.Os);
        TextView textView = (TextView) view.findViewById(zPa.KS);
        this.uvo = textView;
        textView.setText(pP.IlO(context, "tt_video_retry_des_txt"));
        this.Ea = (SeekBar) view.findViewById(zPa.IK);
        this.Dxv = (TextView) view.findViewById(zPa.Ct);
        this.fdM = (TextView) view.findViewById(zPa.XfO);
        this.KC = view.findViewById(zPa.BK);
        this.hL = (ImageView) view.findViewById(zPa.hHv);
        ((Cc) this).DmF = view.findViewById(zPa.NST);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void tV() {
        int i;
        super.tV();
        this.ED.IlO(((Cc) this).EO);
        ImageView imageView = this.DM;
        int i2 = 8;
        if (!((Cc) this).AXM && (((Cc) this).kBB & 1) != 1) {
            i = 0;
        } else {
            i = 8;
        }
        BS.IlO((View) imageView, i);
        this.DM.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.tV.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/tV$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_tV$1_onClick_d7662920186af562988b7d2ca99f429c(view);
            }

            public void safedk_tV$1_onClick_d7662920186af562988b7d2ca99f429c(View p0) {
                if (tV.this.zPa()) {
                    tV tVVar = tV.this;
                    ((Cc) tVVar).wPn.EO(tVVar, p0);
                }
            }
        });
        TextView textView = this.mmj;
        if (!((Cc) this).AXM || (((Cc) this).kBB & 2) == 2) {
            i2 = 0;
        }
        BS.IlO((View) textView, i2);
        this.mmj.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.tV.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/tV$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_tV$2_onClick_51fcc8e19bdc570254848844db16573b(view);
            }

            public void safedk_tV$2_onClick_51fcc8e19bdc570254848844db16573b(View p0) {
                if (tV.this.zPa()) {
                    tV tVVar = tV.this;
                    ((Cc) tVVar).wPn.tV(tVVar, p0);
                }
            }
        });
        this.HSR.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.tV.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/tV$3;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_tV$3_onClick_6ca54a44813c64e6138883383db298e2(view);
            }

            public void safedk_tV$3_onClick_6ca54a44813c64e6138883383db298e2(View p0) {
                if (tV.this.zPa()) {
                    tV tVVar = tV.this;
                    ((Cc) tVVar).wPn.Cc(tVVar, p0);
                }
            }
        });
        this.quf.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.tV.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/tV$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_tV$4_onClick_d56ee43ca1d05a52c728f61af8018c23(view);
            }

            public void safedk_tV$4_onClick_d56ee43ca1d05a52c728f61af8018c23(View p0) {
                tV.this.MY(false, true);
                tV.this.lEW();
                tV.this.Bc();
                tV.this.zPa();
            }
        });
        this.hL.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.tV.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/tV$5;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_tV$5_onClick_1a99aad3f8d1dba848742ff9859bd9b2(view);
            }

            public void safedk_tV$5_onClick_1a99aad3f8d1dba848742ff9859bd9b2(View p0) {
                if (tV.this.zPa()) {
                    tV tVVar = tV.this;
                    ((Cc) tVVar).wPn.MY(tVVar, p0);
                }
            }
        });
        this.Ea.setThumbOffset(0);
        this.Ea.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.tV.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                if (tV.this.zPa()) {
                    tV tVVar = tV.this;
                    ((Cc) tVVar).wPn.IlO(tVVar, i3, z);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!tV.this.wD && ((Cc) tV.this).tl != null) {
                    seekBar.setThumb(EV.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), "tt_seek_thumb_press"));
                }
                if (tV.this.zPa()) {
                    seekBar.setThumbOffset(0);
                    tV tVVar = tV.this;
                    ((Cc) tVVar).wPn.MY(tVVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!tV.this.wD && ((Cc) tV.this).tl != null) {
                    seekBar.setThumb(EV.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), "tt_seek_thumb_normal"));
                }
                if (tV.this.zPa()) {
                    seekBar.setThumbOffset(0);
                    tV tVVar = tV.this;
                    ((Cc) tVVar).wPn.IlO(tVVar, seekBar.getProgress());
                }
            }
        });
        this.Ea.setOnTouchListener(this.PTq);
    }

    private void Cc(boolean z) {
        if (z) {
            pP();
        } else {
            tl();
        }
    }

    public void MY(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = ((Cc) this).EO) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.wD = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((Cc) this).EO.getLayoutParams();
        marginLayoutParams.width = this.Tx;
        marginLayoutParams.height = this.pFe;
        marginLayoutParams.leftMargin = this.HTA;
        marginLayoutParams.topMargin = this.ii;
        ((Cc) this).EO.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.Hg);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.qz;
            BS.IlO(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        MY(true);
        this.hL.setImageDrawable(pP.EO(((Cc) this).tl, "tt_enlarge_video"));
        this.Ea.setThumb(EV.IlO(((Cc) this).tl, "tt_seek_thumb_normal"));
        this.Ea.setThumbOffset(0);
        com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(((Cc) this).EO, true);
        Cc(this.wD);
        BS.IlO(this.zLG, 8);
        if ((((Cc) this).kBB & 2) == 2) {
            BS.IlO((View) this.mmj, 0);
        }
    }

    public void IlO(String str) {
        TextView textView = this.BS;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.ssS;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    public void IlO(int i) {
        View view = this.KC;
        if (view == null || view.getVisibility() != 0) {
            this.Ea.setProgress(i);
        }
    }

    public void IlO(long j, long j2) {
        this.Dxv.setText(com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j2));
        this.fdM.setText(com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j));
        this.Ea.setProgress(com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j, j2));
    }

    public void IlO() {
        IlO(false, ((Cc) this).AXM);
        es();
    }

    public void IlO(long j) {
        this.fdM.setText(com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void IlO(oeT oet, WeakReference<Context> weakReference, boolean z) {
        String strGm;
        String strIlO;
        oeT oet2;
        if (oet == null) {
            return;
        }
        IlO(((Cc) this).EO, com.bytedance.sdk.openadsdk.core.cl.IlO());
        IlO(false, ((Cc) this).AXM);
        BS.IlO(((Cc) this).NV, 0);
        BS.IlO((View) ((Cc) this).EV, 0);
        BS.IlO(((Cc) this).rp, 0);
        if (((Cc) this).EV != null && (oet2 = ((Cc) this).pP) != null && oet2.fdM() != null && ((Cc) this).pP.fdM().NV() != null) {
            Bc.IlO().IlO(((Cc) this).pP.fdM().NV(), ((Cc) this).pP.fdM().EO(), ((Cc) this).pP.fdM().MY(), ((Cc) this).EV, ((Cc) this).pP);
        }
        if (!TextUtils.isEmpty(oet.hL())) {
            strGm = oet.hL();
        } else if (!TextUtils.isEmpty(oet.dm())) {
            strGm = oet.dm();
        } else {
            strGm = !TextUtils.isEmpty(oet.gm()) ? oet.gm() : "";
        }
        oeT oet3 = ((Cc) this).pP;
        if (oet3 != null && oet3.HTA() != null && ((Cc) this).pP.HTA().IlO() != null) {
            BS.IlO((View) ((Cc) this).hp, 0);
            BS.IlO((View) ((Cc) this).bWL, 4);
            if (((Cc) this).hp != null) {
                Bc.IlO().IlO(((Cc) this).pP.HTA(), ((Cc) this).hp, oet);
                ((Cc) this).hp.setOnClickListener(((Cc) this).lMM);
                ((Cc) this).hp.setOnTouchListener(((Cc) this).lMM);
            }
        } else if (!TextUtils.isEmpty(strGm)) {
            BS.IlO((View) ((Cc) this).hp, 4);
            BS.IlO((View) ((Cc) this).bWL, 0);
            TextView textView = ((Cc) this).bWL;
            if (textView != null) {
                textView.setText(strGm.substring(0, 1));
                ((Cc) this).bWL.setOnClickListener(((Cc) this).lMM);
                ((Cc) this).bWL.setOnTouchListener(((Cc) this).lMM);
            }
        }
        if (((Cc) this).ea != null && !TextUtils.isEmpty(strGm)) {
            ((Cc) this).ea.setText(strGm);
        }
        BS.IlO((View) ((Cc) this).ea, 0);
        BS.IlO((View) ((Cc) this).zPa, 0);
        int iJz = oet.Jz();
        if (iJz == 4) {
            strIlO = pP.IlO(((Cc) this).tl, "tt_video_download_apk");
        } else if (iJz != 5) {
            strIlO = pP.IlO(((Cc) this).tl, "tt_video_mobile_go_detail");
        } else {
            strIlO = pP.IlO(((Cc) this).tl, "tt_video_dial_phone");
        }
        TextView textView2 = ((Cc) this).zPa;
        if (textView2 != null) {
            textView2.setText(strIlO);
            ((Cc) this).zPa.setOnClickListener(((Cc) this).lMM);
            ((Cc) this).zPa.setOnTouchListener(((Cc) this).lMM);
        }
    }

    public boolean MY(int i) {
        SeekBar seekBar = this.Ea;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    public void IlO(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (((Cc) this).EO.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.wD = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((Cc) this).EO.getLayoutParams();
            this.HTA = marginLayoutParams.leftMargin;
            this.ii = marginLayoutParams.topMargin;
            this.Tx = marginLayoutParams.width;
            this.pFe = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            ((Cc) this).EO.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.Hg = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.qz.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                BS.IlO(viewGroup, 0, 0, 0, 0);
            }
            MY(true);
            this.hL.setImageDrawable(pP.EO(((Cc) this).tl, "tt_shrink_video"));
            this.Ea.setThumb(EV.IlO(((Cc) this).tl, "tt_seek_thumb_fullscreen_selector"));
            this.Ea.setThumbOffset(0);
            com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(((Cc) this).EO, false);
            Cc(this.wD);
            BS.IlO(this.zLG, 8);
            if (!((Cc) this).AXM) {
                BS.IlO((View) this.DM, 8);
                BS.IlO((View) this.mmj, 8);
            } else if ((((Cc) this).kBB & 1) == 1) {
                BS.IlO((View) this.DM, 8);
            }
        }
    }

    public void IlO(Message message) {
        if (message.what != 1) {
            return;
        }
        EV();
    }

    public void IlO(boolean z, boolean z2, boolean z3) {
        BS.IlO(this.KC, 0);
        if (this.wD) {
            BS.IlO(this.zLG, 0);
            BS.IlO((View) this.ssS, 0);
        } else if (z3) {
            BS.IlO(this.zLG, 8);
        }
        BS.IlO((View) ((Cc) this).Cc, (!z || ((Cc) this).vCE.getVisibility() == 0) ? 8 : 0);
        if (!((Cc) this).AXM && !this.wD) {
            if ((((Cc) this).kBB & 1) != 1 && !z3) {
                BS.IlO((View) this.DM, 0);
            }
            BS.IlO((View) this.mmj, z3 ? 8 : 0);
        }
        BS.IlO((View) this.Dxv, 0);
        BS.IlO((View) this.fdM, 0);
        BS.IlO((View) this.Ea, 0);
    }

    public void IlO(boolean z, boolean z2) {
        BS.IlO(this.KC, 8);
        BS.IlO(this.zLG, 8);
        BS.IlO((View) ((Cc) this).Cc, 8);
        if (!((Cc) this).AXM && !this.wD) {
            BS.IlO((View) this.DM, 8);
            if ((((Cc) this).kBB & 2) != 2) {
                BS.IlO((View) this.mmj, 8);
            }
        } else if ((((Cc) this).kBB & 1) == 1) {
            BS.IlO((View) this.DM, 8);
        }
        if (z2) {
            BS.IlO((View) this.DM, 8);
            BS.IlO((View) this.mmj, 8);
        }
        EO(false);
    }

    public void IlO(View view, boolean z) {
        if (NV()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            oeT oet = ((Cc) this).pP;
            if (oet != null && !TextUtils.isEmpty(oet.dm())) {
                IlO(((Cc) this).pP.dm());
            }
            this.gQ.setText(str);
        } else {
            IlO("");
            this.gQ.setText("");
        }
        if (((Cc) this).oc) {
            return;
        }
        EO(((Cc) this).AXM && !this.wD);
        if (zPa()) {
            ((Cc) this).wPn.IlO(this, view, true, ((Cc) this).vCE.getVisibility() != 0);
        }
    }
}
