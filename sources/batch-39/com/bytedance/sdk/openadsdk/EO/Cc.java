package com.bytedance.sdk.openadsdk.EO;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Cc extends com.bytedance.sdk.openadsdk.core.Cc.Cc implements View.OnClickListener, NV.EO {
    private final int Bc;
    private FilterWord Cc;
    private final NV tV;
    private StateListDrawable vCE;
    public static FilterWord IlO = new FilterWord("100:1", "GOOD");
    public static FilterWord MY = new FilterWord("100:2", "NOT_BAD");
    public static FilterWord EO = new FilterWord("100:3", "BAD");

    private void IlO(int i) {
        if (i == 1) {
            this.Cc = IlO;
        } else if (i == 2) {
            this.Cc = MY;
        } else {
            if (i != 3) {
                return;
            }
            this.Cc = EO;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/EO/Cc;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
        safedk_Cc_onClick_35bbe79e05f3e9833d9a3b753ee3dcfb(view);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void MY() {
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew = new com.bytedance.sdk.openadsdk.core.Cc.lEW(getContext());
        lew.setTextSize(this.tV.DmF() ? 40 : 30);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.setMargins(0, BS.MY(getContext(), 12.0f), 0, BS.MY(getContext(), this.tV.DmF() ? 8.0f : 4.0f));
        addView(lew, layoutParams);
        IlO ilO = new IlO(getContext());
        ilO.setTextSize(this.tV.DmF() ? 17 : 12);
        ilO.setTextColor(-16777216);
        ilO.setMaxLines(1);
        ilO.setSingleLine();
        ilO.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, BS.MY(getContext(), 12.0f));
        addView(ilO, layoutParams2);
        int i = this.Bc;
        if (i == 1) {
            lew.setText("😍");
            ilO.setText(pP.IlO(getContext(), "tt_good"));
        } else if (i == 2) {
            ilO.setText(pP.IlO(getContext(), "tt_not_bad"));
            lew.setText("😐");
        } else {
            if (i != 3) {
                return;
            }
            ilO.setText(pP.IlO(getContext(), "tt_bad"));
            lew.setText("😡");
        }
    }

    public Cc(@NonNull Context context, int i, NV nv) {
        super(context);
        this.Bc = i;
        this.tV = nv;
        if (nv != null) {
            nv.IlO(this);
        }
        IlO(i);
        IlO();
        MY();
    }

    public void safedk_Cc_onClick_35bbe79e05f3e9833d9a3b753ee3dcfb(View p0) {
        if (isSelected()) {
            this.tV.IlO(NV.IlO);
        } else {
            this.tV.IlO(this.Cc);
        }
    }

    private void IlO() {
        if (this.vCE == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(BS.MY(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(BS.MY(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius(BS.MY(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.vCE = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
            this.vCE.addState(new int[0], gradientDrawable);
        }
        setBackground(this.vCE);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    public void IlO(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord == null || (filterWord2 = this.Cc) == null) {
            return;
        }
        setSelected(filterWord.equals(filterWord2));
    }
}
