package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Cc extends tV {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003d */
    public List<ObjectAnimator> IlO() {
        byte b;
        ArrayList arrayList = new ArrayList();
        switch (((tV) this).MY.AXM()) {
            case "both":
                b = 0;
                break;
            case "none":
                b = 3;
                break;
            case "forwards":
                b = 1;
                break;
            case "backwards":
                b = 2;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            IlO(arrayList);
        } else if (b == 1) {
            tV(arrayList);
        } else if (b != 2) {
            EO(arrayList);
        } else {
            MY(arrayList);
        }
        return arrayList;
    }

    public Cc(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }

    private void EO(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((tV) this).MY.xF())).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.Cc.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ((tV) Cc.this).EO.setTranslationY(0.0f);
            }
        });
        list.add(IlO(duration));
    }

    private void MY(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((tV) this).MY.xF())).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.Cc.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ((tV) Cc.this).EO.setTranslationY(0.0f);
            }
        });
        list.add(IlO(duration));
    }

    private void tV(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((tV) this).MY.xF())).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        list.add(IlO(duration));
    }

    private void IlO(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((tV) this).MY.xF())).setDuration(((int) (((tV) this).MY.NV() * 1000.0d)) / 2);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO = ((tV) this).MY;
        ilO.vCE(ilO.ea() * 2);
        list.add(IlO(duration));
    }
}
