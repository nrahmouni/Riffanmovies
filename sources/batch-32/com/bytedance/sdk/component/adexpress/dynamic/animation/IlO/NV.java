package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class NV extends tV {
    private float Cc;
    private IlO tV;
    private float vCE;

    public class IlO {
        private View MY;

        public IlO(View view) {
            this.MY = view;
        }

        public void IlO(int i) {
            if (!"top".equals(((tV) NV.this).MY.IlO())) {
                ViewGroup.LayoutParams layoutParams = this.MY.getLayoutParams();
                layoutParams.height = i;
                this.MY.setLayoutParams(layoutParams);
                this.MY.requestLayout();
                return;
            }
            if (((tV) NV.this).EO instanceof ViewGroup) {
                for (int i2 = 0; i2 < ((ViewGroup) ((tV) NV.this).EO).getChildCount(); i2++) {
                    ((ViewGroup) ((tV) NV.this).EO).getChildAt(i2).setTranslationY(i - NV.this.Cc);
                }
            }
            NV nv = NV.this;
            ((tV) nv).EO.setTranslationY(nv.Cc - i);
        }
    }

    public List<ObjectAnimator> IlO() {
        int i;
        String str;
        View view = ((tV) this).EO;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc)) {
            ((tV) this).EO = (View) ((tV) this).EO.getParent();
        }
        ((tV) this).EO.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(((tV) this).EO, "alpha", 0.0f, 1.0f).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        this.tV = new IlO(((tV) this).EO);
        final int i2 = ((tV) this).EO.getLayoutParams().height;
        this.Cc = i2;
        this.vCE = ((tV) this).EO.getLayoutParams().width;
        if ("left".equals(((tV) this).MY.IlO()) || "right".equals(((tV) this).MY.IlO())) {
            i = (int) this.vCE;
            str = "width";
        } else {
            str = "height";
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.tV, str, 0, i).setDuration((int) (((tV) this).MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        arrayList.add(IlO(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.NV.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                NV.this.tV.IlO(i2);
            }
        });
        return arrayList;
    }

    public NV(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }
}
