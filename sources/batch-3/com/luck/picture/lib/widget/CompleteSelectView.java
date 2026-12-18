package com.luck.picture.lib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import c8.c0;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.BottomNavBarStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import l8.q;
import l8.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CompleteSelectView extends LinearLayout {
    public TextView a;
    public TextView b;
    public Animation c;
    public PictureSelectionConfig d;

    public CompleteSelectView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public void c() {
        k8.a aVar = PictureSelectionConfig.S0;
        SelectMainStyle selectMainStyleC = aVar.c();
        if (q.c(selectMainStyleC.I())) {
            setBackgroundResource(selectMainStyleC.I());
        }
        String strJ = selectMainStyleC.J();
        if (q.f(strJ)) {
            if (q.e(strJ)) {
                this.b.setText(String.format(strJ, Integer.valueOf(g8.a.l()), Integer.valueOf(this.d.k)));
            } else {
                this.b.setText(strJ);
            }
        }
        int iL = selectMainStyleC.L();
        if (q.b(iL)) {
            this.b.setTextSize(iL);
        }
        int iK = selectMainStyleC.K();
        if (q.c(iK)) {
            this.b.setTextColor(iK);
        }
        BottomNavBarStyle bottomNavBarStyleB = aVar.b();
        if (bottomNavBarStyleB.s()) {
            int iP = bottomNavBarStyleB.p();
            if (q.c(iP)) {
                this.a.setBackgroundResource(iP);
            }
            int iR = bottomNavBarStyleB.r();
            if (q.b(iR)) {
                this.a.setTextSize(iR);
            }
            int iQ = bottomNavBarStyleB.q();
            if (q.c(iQ)) {
                this.a.setTextColor(iQ);
            }
        }
    }

    public void setSelectedChange(boolean z) {
        k8.a aVar = PictureSelectionConfig.S0;
        SelectMainStyle selectMainStyleC = aVar.c();
        if (g8.a.l() <= 0) {
            if (z && selectMainStyleC.R()) {
                setEnabled(true);
                int iH = selectMainStyleC.H();
                if (q.c(iH)) {
                    setBackgroundResource(iH);
                } else {
                    setBackgroundResource(R.drawable.ps_ic_trans_1px);
                }
                int iN = selectMainStyleC.N();
                if (q.c(iN)) {
                    this.b.setTextColor(iN);
                } else {
                    this.b.setTextColor(ContextCompat.getColor(getContext(), R.color.ps_color_9b));
                }
            } else {
                setEnabled(this.d.N);
                int I = selectMainStyleC.I();
                if (q.c(I)) {
                    setBackgroundResource(I);
                } else {
                    setBackgroundResource(R.drawable.ps_ic_trans_1px);
                }
                int iK = selectMainStyleC.K();
                if (q.c(iK)) {
                    this.b.setTextColor(iK);
                } else {
                    this.b.setTextColor(ContextCompat.getColor(getContext(), R.color.ps_color_9b));
                }
            }
            this.a.setVisibility(8);
            String strJ = selectMainStyleC.J();
            if (!q.f(strJ)) {
                this.b.setText(getContext().getString(R.string.ps_please_select));
            } else if (q.e(strJ)) {
                this.b.setText(String.format(strJ, Integer.valueOf(g8.a.l()), Integer.valueOf(this.d.k)));
            } else {
                this.b.setText(strJ);
            }
            int iL = selectMainStyleC.L();
            if (q.b(iL)) {
                this.b.setTextSize(iL);
                return;
            }
            return;
        }
        setEnabled(true);
        int iH2 = selectMainStyleC.H();
        if (q.c(iH2)) {
            setBackgroundResource(iH2);
        } else {
            setBackgroundResource(R.drawable.ps_ic_trans_1px);
        }
        String strM = selectMainStyleC.M();
        if (!q.f(strM)) {
            this.b.setText(getContext().getString(R.string.ps_completed));
        } else if (q.e(strM)) {
            this.b.setText(String.format(strM, Integer.valueOf(g8.a.l()), Integer.valueOf(this.d.k)));
        } else {
            this.b.setText(strM);
        }
        int iO = selectMainStyleC.O();
        if (q.b(iO)) {
            this.b.setTextSize(iO);
        }
        int iN2 = selectMainStyleC.N();
        if (q.c(iN2)) {
            this.b.setTextColor(iN2);
        } else {
            this.b.setTextColor(ContextCompat.getColor(getContext(), R.color.ps_color_fa632d));
        }
        if (!aVar.b().s()) {
            this.a.setVisibility(8);
            return;
        }
        if (this.a.getVisibility() == 8 || this.a.getVisibility() == 4) {
            this.a.setVisibility(0);
        }
        if (TextUtils.equals(s.g(Integer.valueOf(g8.a.l())), this.a.getText())) {
            return;
        }
        this.a.setText(s.g(Integer.valueOf(g8.a.l())));
        c0 c0Var = PictureSelectionConfig.n1;
        if (c0Var != null) {
            c0Var.a(this.a);
        } else {
            this.a.startAnimation(this.c);
        }
    }

    public CompleteSelectView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }

    public void a() {
        LayoutInflater.from(getContext()).inflate(R.layout.ps_complete_selected_layout, this);
    }

    public final void b() {
        a();
        setOrientation(0);
        this.a = (TextView) findViewById(R.id.ps_tv_select_num);
        this.b = (TextView) findViewById(R.id.ps_tv_complete);
        setGravity(16);
        this.c = AnimationUtils.loadAnimation(getContext(), R.anim.ps_anim_modal_in);
        this.d = PictureSelectionConfig.c();
    }
}
