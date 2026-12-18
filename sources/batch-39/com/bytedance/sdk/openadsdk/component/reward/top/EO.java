package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EO extends View implements IlO<EO> {
    private IlO<EO> IlO;

    public EO(Context context) {
        this(context, null);
    }

    public EO IlO(@NonNull oeT oet) {
        if (this.IlO != null) {
            return this;
        }
        TopLayoutDislike2 topLayoutDislike2Load = new TopLayoutDislike2(getContext()).load(oet);
        this.IlO = topLayoutDislike2Load;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            IlO(topLayoutDislike2Load, (ViewGroup) parent);
        }
        return this;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public EO(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void clickSkip() {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void clickSound(String str) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.clickSound(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public View getCloseButton() {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            return ilO.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Object obj = this.IlO;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setListener(MY my) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setListener(my);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setShowDislike(boolean z) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setShowDislike(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setShowSkip(boolean z) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setShowSkip(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setShowSound(boolean z) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setShowSound(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setSkipEnable(boolean z) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setSkipEnable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setSkipInvisiable() {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setSkipText(CharSequence charSequence) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setSoundMute(boolean z) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void showCloseButton() {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void showCountDownText() {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.IlO
    public void showSkipButton() {
        IlO<EO> ilO = this.IlO;
        if (ilO != null) {
            ilO.showSkipButton();
        }
    }

    public EO(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void IlO(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
        if (view != null) {
            view.setId(zPa.pS);
        }
    }
}
