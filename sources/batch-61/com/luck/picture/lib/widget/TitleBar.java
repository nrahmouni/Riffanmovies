package com.luck.picture.lib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.TitleBarStyle;
import l8.e;
import l8.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class TitleBar extends RelativeLayout implements View.OnClickListener {
    public RelativeLayout a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public MarqueeTextView e;
    public TextView f;
    public View g;
    public View h;
    public PictureSelectionConfig i;
    public View j;
    public RelativeLayout k;
    public a l;

    public static class a {
        public void a() {
            throw null;
        }

        public void b(View view) {
        }

        public void c() {
        }
    }

    public TitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    public void a() {
    }

    public void d() {
        if (this.i.K) {
            this.j.getLayoutParams().height = e.i(getContext());
        }
        TitleBarStyle titleBarStyleD = PictureSelectionConfig.S0.d();
        int iF = titleBarStyleD.f();
        if (q.b(iF)) {
            this.k.getLayoutParams().height = iF;
        } else {
            this.k.getLayoutParams().height = e.a(getContext(), 48.0f);
        }
        if (this.g != null) {
            if (titleBarStyleD.q()) {
                this.g.setVisibility(0);
                if (q.c(titleBarStyleD.g())) {
                    this.g.setBackgroundColor(titleBarStyleD.g());
                }
            } else {
                this.g.setVisibility(8);
            }
        }
        int iE = titleBarStyleD.e();
        if (q.c(iE)) {
            setBackgroundColor(iE);
        }
        int iN = titleBarStyleD.n();
        if (q.c(iN)) {
            this.b.setImageResource(iN);
        }
        String strL = titleBarStyleD.l();
        if (q.f(strL)) {
            this.e.setText(strL);
        }
        int iP = titleBarStyleD.p();
        if (q.b(iP)) {
            this.e.setTextSize(iP);
        }
        int iO = titleBarStyleD.o();
        if (q.c(iO)) {
            this.e.setTextColor(iO);
        }
        if (this.i.o0) {
            this.c.setImageResource(R$drawable.ps_ic_trans_1px);
        } else {
            int iM = titleBarStyleD.m();
            if (q.c(iM)) {
                this.c.setImageResource(iM);
            }
        }
        int iD = titleBarStyleD.d();
        if (q.c(iD)) {
            this.a.setBackgroundResource(iD);
        }
        if (titleBarStyleD.r()) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            int iH = titleBarStyleD.h();
            if (q.c(iH)) {
                this.f.setBackgroundResource(iH);
            }
            String strI = titleBarStyleD.i();
            if (q.f(strI)) {
                this.f.setText(strI);
            }
            int iJ = titleBarStyleD.j();
            if (q.c(iJ)) {
                this.f.setTextColor(iJ);
            }
            int iK = titleBarStyleD.k();
            if (q.b(iK)) {
                this.f.setTextSize(iK);
            }
        }
        int iA = titleBarStyleD.a();
        if (q.c(iA)) {
            this.d.setBackgroundResource(iA);
        } else {
            this.d.setBackgroundResource(R$drawable.ps_ic_delete);
        }
    }

    public ImageView getImageArrow() {
        return this.c;
    }

    public ImageView getImageDelete() {
        return this.d;
    }

    public View getTitleBarLine() {
        return this.g;
    }

    public TextView getTitleCancelView() {
        return this.f;
    }

    public String getTitleText() {
        return this.e.getText().toString();
    }

    public void setOnTitleBarListener(a aVar) {
        this.l = aVar;
    }

    public void setTitle(String str) {
        this.e.setText(str);
    }

    public TitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }

    public void b() {
        LayoutInflater.from(getContext()).inflate(R.layout.ps_title_bar, this);
    }

    public void c() {
        Context context;
        int i;
        b();
        setClickable(true);
        setFocusable(true);
        this.i = PictureSelectionConfig.c();
        this.j = findViewById(R$id.top_status_bar);
        this.k = (RelativeLayout) findViewById(R$id.rl_title_bar);
        this.b = (ImageView) findViewById(R$id.ps_iv_left_back);
        this.a = (RelativeLayout) findViewById(R$id.ps_rl_album_bg);
        this.d = (ImageView) findViewById(R$id.ps_iv_delete);
        this.h = findViewById(R$id.ps_rl_album_click);
        this.e = (MarqueeTextView) findViewById(R$id.ps_tv_title);
        this.c = (ImageView) findViewById(R$id.ps_iv_arrow);
        this.f = (TextView) findViewById(R$id.ps_tv_cancel);
        this.g = findViewById(R$id.title_bar_line);
        this.b.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.h.setOnClickListener(this);
        setBackgroundColor(ContextCompat.getColor(getContext(), R$color.ps_color_grey));
        a();
        if (TextUtils.isEmpty(this.i.c0)) {
            if (this.i.a == x7.e.b()) {
                context = getContext();
                i = R.string.ps_all_audio;
            } else {
                context = getContext();
                i = R.string.ps_camera_roll;
            }
            setTitle(context.getString(i));
            return;
        }
        setTitle(this.i.c0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        int id = view.getId();
        if (id != R$id.ps_iv_left_back && id != R$id.ps_tv_cancel) {
            if (id != R$id.ps_rl_album_bg && id != R$id.ps_rl_album_click) {
                if (id == R$id.rl_title_bar && (aVar = this.l) != null) {
                    aVar.c();
                    return;
                }
                return;
            }
            a aVar2 = this.l;
            if (aVar2 != null) {
                aVar2.b(this);
                return;
            }
            return;
        }
        a aVar3 = this.l;
        if (aVar3 != null) {
            aVar3.a();
        }
    }
}
