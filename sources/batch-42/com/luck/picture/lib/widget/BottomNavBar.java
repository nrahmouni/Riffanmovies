package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.BottomNavBarStyle;
import l8.e;
import l8.k;
import l8.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class BottomNavBar extends RelativeLayout implements View.OnClickListener {
    public TextView a;
    public TextView b;
    public CheckBox c;
    public PictureSelectionConfig d;
    public b e;

    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            BottomNavBar bottomNavBar = BottomNavBar.this;
            bottomNavBar.d.S = z;
            bottomNavBar.c.setChecked(BottomNavBar.this.d.S);
            b bVar = BottomNavBar.this.e;
            if (bVar != null) {
                bVar.a();
                if (z && g8.a.l() == 0) {
                    BottomNavBar.this.e.c();
                }
            }
        }
    }

    public static class b {
        public void a() {
            throw null;
        }

        public void b() {
        }

        public void c() {
        }

        public void d() {
        }
    }

    public BottomNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    public void c() {
    }

    public final void b() {
        if (!this.d.x0) {
            this.c.setText(getContext().getString(R.string.ps_default_original_image));
            return;
        }
        long jY = 0;
        for (int i = 0; i < g8.a.l(); i++) {
            jY += ((LocalMedia) g8.a.n().get(i)).y();
        }
        if (jY <= 0) {
            this.c.setText(getContext().getString(R.string.ps_default_original_image));
        } else {
            this.c.setText(getContext().getString(R.string.ps_original_image, k.e(jY)));
        }
    }

    public void f() {
        if (this.d.c) {
            setVisibility(8);
            return;
        }
        BottomNavBarStyle bottomNavBarStyleB = PictureSelectionConfig.S0.b();
        if (this.d.x0) {
            this.c.setVisibility(0);
            int iF = bottomNavBarStyleB.f();
            if (q.c(iF)) {
                this.c.setButtonDrawable(iF);
            }
            String strG = bottomNavBarStyleB.g();
            if (q.f(strG)) {
                this.c.setText(strG);
            }
            int i = bottomNavBarStyleB.i();
            if (q.b(i)) {
                this.c.setTextSize(i);
            }
            int iH = bottomNavBarStyleB.h();
            if (q.c(iH)) {
                this.c.setTextColor(iH);
            }
        }
        int iE = bottomNavBarStyleB.e();
        if (q.b(iE)) {
            getLayoutParams().height = iE;
        } else {
            getLayoutParams().height = e.a(getContext(), 46.0f);
        }
        int iD = bottomNavBarStyleB.d();
        if (q.c(iD)) {
            setBackgroundColor(iD);
        }
        int iL = bottomNavBarStyleB.l();
        if (q.c(iL)) {
            this.a.setTextColor(iL);
        }
        int iM = bottomNavBarStyleB.m();
        if (q.b(iM)) {
            this.a.setTextSize(iM);
        }
        String strK = bottomNavBarStyleB.k();
        if (q.f(strK)) {
            this.a.setText(strK);
        }
        String strA = bottomNavBarStyleB.a();
        if (q.f(strA)) {
            this.b.setText(strA);
        }
        int iC = bottomNavBarStyleB.c();
        if (q.b(iC)) {
            this.b.setTextSize(iC);
        }
        int iB = bottomNavBarStyleB.b();
        if (q.c(iB)) {
            this.b.setTextColor(iB);
        }
        int iF2 = bottomNavBarStyleB.f();
        if (q.c(iF2)) {
            this.c.setButtonDrawable(iF2);
        }
        String strG2 = bottomNavBarStyleB.g();
        if (q.f(strG2)) {
            this.c.setText(strG2);
        }
        int i2 = bottomNavBarStyleB.i();
        if (q.b(i2)) {
            this.c.setTextSize(i2);
        }
        int iH2 = bottomNavBarStyleB.h();
        if (q.c(iH2)) {
            this.c.setTextColor(iH2);
        }
    }

    public void g() {
        this.c.setChecked(this.d.S);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.e != null && view.getId() == R.id.ps_tv_preview) {
            this.e.d();
        }
    }

    public void setOnBottomNavBarListener(b bVar) {
        this.e = bVar;
    }

    public BottomNavBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e();
    }

    public void d() {
        View.inflate(getContext(), R.layout.ps_bottom_nav_bar, this);
    }

    public void e() {
        d();
        setClickable(true);
        setFocusable(true);
        this.d = PictureSelectionConfig.c();
        this.a = (TextView) findViewById(R.id.ps_tv_preview);
        this.b = (TextView) findViewById(R.id.ps_tv_editor);
        this.c = (CheckBox) findViewById(R.id.cb_original);
        this.a.setOnClickListener(this);
        this.b.setVisibility(8);
        setBackgroundColor(ContextCompat.getColor(getContext(), R.color.ps_color_grey));
        this.c.setChecked(this.d.S);
        this.c.setOnCheckedChangeListener(new a());
        c();
    }

    public void h() {
        b();
        BottomNavBarStyle bottomNavBarStyleB = PictureSelectionConfig.S0.b();
        if (g8.a.l() > 0) {
            this.a.setEnabled(true);
            int iO = bottomNavBarStyleB.o();
            if (q.c(iO)) {
                this.a.setTextColor(iO);
            } else {
                this.a.setTextColor(ContextCompat.getColor(getContext(), R.color.ps_color_fa632d));
            }
            String strN = bottomNavBarStyleB.n();
            if (q.f(strN)) {
                if (q.d(strN)) {
                    this.a.setText(String.format(strN, Integer.valueOf(g8.a.l())));
                    return;
                } else {
                    this.a.setText(strN);
                    return;
                }
            }
            this.a.setText(getContext().getString(R.string.ps_preview_num, Integer.valueOf(g8.a.l())));
            return;
        }
        this.a.setEnabled(false);
        int iL = bottomNavBarStyleB.l();
        if (q.c(iL)) {
            this.a.setTextColor(iL);
        } else {
            this.a.setTextColor(ContextCompat.getColor(getContext(), R.color.ps_color_9b));
        }
        String strK = bottomNavBarStyleB.k();
        if (q.f(strK)) {
            this.a.setText(strK);
        } else {
            this.a.setText(getContext().getString(R.string.ps_preview));
        }
    }
}
