package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ea extends com.bytedance.sdk.openadsdk.core.Cc.EO implements com.bytedance.sdk.openadsdk.EO.NV.MY {
    private final com.bytedance.sdk.openadsdk.EO.NV Bc;
    private String Cc;
    private IlO EO;
    private View IlO;
    private oeT MY;
    private Context tV;
    private boolean vCE;

    public interface IlO {
        void IlO(View view);

        void IlO(FilterWord filterWord);

        void MY(View view);
    }

    public ea(@NonNull Context context, @NonNull oeT oet) {
        this(context.getApplicationContext());
        this.MY = oet;
        this.tV = context;
        tV();
        Cc();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void Cc() {
        com.bytedance.sdk.openadsdk.EO.NV nv;
        oeT oet = this.MY;
        if (oet == null || (nv = this.Bc) == null) {
            return;
        }
        nv.IlO(oet.cJK());
    }

    private void IlO(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ea.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/ea$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_ea$1_onClick_0dab63b904faa1188c423409aaed79f4(view);
            }

            public void safedk_ea$1_onClick_0dab63b904faa1188c423409aaed79f4(View p0) {
                if (ea.this.Bc != null) {
                    ea.this.Bc.Cc();
                } else {
                    ea.this.MY();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.IlO = new com.bytedance.sdk.openadsdk.EO.DmF(context, this.Bc);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = BS.MY(getContext(), 20.0f);
        layoutParams.rightMargin = BS.MY(getContext(), 20.0f);
        this.IlO.setLayoutParams(layoutParams);
        this.IlO.setClickable(true);
        Cc();
    }

    private void tV() {
        this.Bc.IlO(this.MY.KT());
        this.Bc.IlO(this);
    }

    private com.bytedance.sdk.openadsdk.EO.rp.IlO vCE() {
        return new com.bytedance.sdk.openadsdk.EO.rp.IlO() { // from class: com.bytedance.sdk.openadsdk.common.ea.2
            public void IlO() {
                ea.this.setVisibility(8);
            }

            public void EO() {
                ea.this.setVisibility(0);
            }

            public void IlO(int i, FilterWord filterWord, String str) {
                ea.this.Bc.EO(str);
                ea.this.setVisibility(0);
            }

            public void MY() {
                ea.this.setVisibility(0);
            }
        };
    }

    public void EO() {
        Context context = this.tV;
        if (context instanceof Activity) {
            boolean z = !((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.EO.rp rpVar = new com.bytedance.sdk.openadsdk.EO.rp(this.tV, this.Bc);
            rpVar.IlO(vCE());
            rpVar.IlO(this.MY.KT(), this.MY.eDn().toString());
            rpVar.IlO(this.Cc);
            if (!z || rpVar.isShowing()) {
                return;
            }
            rpVar.show();
        }
    }

    public void MY() {
        setVisibility(8);
        this.vCE = false;
        IlO ilO = this.EO;
        if (ilO != null) {
            ilO.MY(this);
        }
    }

    public void setCallback(IlO ilO) {
        this.EO = ilO;
    }

    public void setDislikeSource(String str) {
        this.Cc = str;
        this.Bc.MY(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.EO.NV nv = this.Bc;
        if (nv != null) {
            nv.IlO();
        }
    }

    public ea(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ea(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ea(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.vCE = false;
        this.Bc = new com.bytedance.sdk.openadsdk.EO.NV();
        IlO(context, attributeSet);
    }

    public void IlO() {
        if (this.IlO.getParent() == null) {
            addView(this.IlO);
        }
        setVisibility(0);
        this.vCE = true;
        IlO ilO = this.EO;
        if (ilO != null) {
            ilO.IlO(this);
        }
    }

    public void IlO(int i) {
        if (com.bytedance.sdk.openadsdk.EO.NV.MY == i) {
            FilterWord filterWordMY = this.Bc.MY();
            if (filterWordMY == null || com.bytedance.sdk.openadsdk.EO.NV.IlO.equals(filterWordMY)) {
                return;
            }
            IlO ilO = this.EO;
            if (ilO != null) {
                try {
                    ilO.IlO(filterWordMY);
                } catch (Throwable unused) {
                }
            }
            MY();
            return;
        }
        if (com.bytedance.sdk.openadsdk.EO.NV.EO == i) {
            MY();
        } else if (com.bytedance.sdk.openadsdk.EO.NV.Cc == i) {
            EO();
        }
    }
}
