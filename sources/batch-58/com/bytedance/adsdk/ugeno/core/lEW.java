package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class lEW {
    private String Bc;
    private int Cc;
    private AnimatorSet EO = new AnimatorSet();
    public Paint IlO;
    private IlO MY;
    private View tV;
    private int vCE;

    public void IlO() {
        ArrayList arrayList = new ArrayList();
        List<IlO.IlO> listEO = this.MY.EO();
        if (listEO == null || listEO.size() <= 0) {
            return;
        }
        for (IlO.IlO ilO : listEO) {
            if (ilO != null) {
                ObjectAnimator objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(ilO.IlO());
                if (TextUtils.equals(ilO.Cc(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(ilO.Cc(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(ilO.Cc());
                }
                objectAnimator.setStartDelay(ilO.tV());
                objectAnimator.setTarget(this.tV);
                if (TextUtils.equals(ilO.Cc(), "backgroundColor")) {
                    objectAnimator.setIntValues((int) ilO.vCE(), (int) ilO.Bc());
                    Log.d("UGenAnimation", "playAnimation: from = " + ilO.vCE() + "; to=" + ilO.Bc());
                } else {
                    objectAnimator.setFloatValues(ilO.vCE(), ilO.Bc());
                }
                int iMY = (int) this.MY.MY();
                if (iMY != 0) {
                    objectAnimator.setRepeatCount(iMY);
                } else {
                    objectAnimator.setRepeatCount((int) ilO.MY());
                }
                if (TextUtils.equals(ilO.Cc(), "backgroundColor")) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strVCE = this.MY.vCE();
                if (TextUtils.isEmpty(strVCE)) {
                    strVCE = ilO.EO();
                }
                if (TextUtils.equals(strVCE, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (ilO.lEW() != null && ilO.lEW().length > 0) {
                    objectAnimator.setFloatValues(ilO.lEW());
                }
                if (TextUtils.equals(ilO.Cc(), "rotationX")) {
                    this.tV.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.lEW.1
                        @Override // java.lang.Runnable
                        public void run() {
                            lEW.this.tV.setPivotX(lEW.this.tV.getWidth() / 2.0f);
                            lEW.this.tV.setPivotY(lEW.this.tV.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(ilO.Cc(), "ripple")) {
                    this.Bc = ilO.NV();
                }
                String strDmF = ilO.DmF();
                strDmF.hashCode();
                switch (strDmF) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.MY.tV() != 0) {
            this.EO.setDuration(this.MY.tV());
        }
        this.EO.setStartDelay(this.MY.Cc());
        if (TextUtils.equals(this.MY.IlO(), "sequentially")) {
            this.EO.playSequentially(arrayList);
        } else {
            this.EO.playTogether(arrayList);
        }
        this.EO.start();
    }

    public void MY() {
        AnimatorSet animatorSet = this.EO;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public lEW(View view, IlO ilO) {
        this.tV = view;
        this.MY = ilO;
        Paint paint = new Paint();
        this.IlO = paint;
        paint.setAntiAlias(true);
    }

    public void IlO(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.Bc)) {
                return;
            }
            this.IlO.setColor(com.bytedance.adsdk.ugeno.Bc.IlO.IlO(this.Bc));
            this.IlO.setAlpha(90);
            ((ViewGroup) this.tV.getParent()).setClipChildren(true);
            int i = this.Cc;
            int i2 = this.vCE;
            canvas.drawCircle(i, i2, Math.min(i, i2) * 2 * iAnimation.getRipple(), this.IlO);
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }

    public void IlO(int i, int i2) {
        this.Cc = i / 2;
        this.vCE = i2 / 2;
    }
}
