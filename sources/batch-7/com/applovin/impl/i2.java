package com.applovin.impl;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class i2 {
    public TextView a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f30c;
    public ImageView d;
    private j2 e;
    private int f;

    public void a(int i) {
        this.f = i;
    }

    public int a() {
        return this.f;
    }

    public j2 b() {
        return this.e;
    }

    public void a(j2 j2Var) {
        this.e = j2Var;
        this.a.setText(j2Var.k());
        this.a.setTextColor(j2Var.l());
        if (this.b != null) {
            if (!TextUtils.isEmpty(j2Var.f())) {
                this.b.setTypeface(null, 0);
                this.b.setVisibility(0);
                this.b.setText(j2Var.f());
                this.b.setTextColor(j2Var.g());
                if (j2Var.p()) {
                    this.b.setTypeface(null, 1);
                }
            } else {
                this.b.setVisibility(8);
            }
        }
        if (this.f30c != null) {
            if (j2Var.h() > 0) {
                this.f30c.setImageResource(j2Var.h());
                this.f30c.setColorFilter(j2Var.i());
                this.f30c.setVisibility(0);
            } else {
                this.f30c.setVisibility(8);
            }
        }
        if (this.d != null) {
            if (j2Var.d() > 0) {
                this.d.setImageResource(j2Var.d());
                this.d.setColorFilter(j2Var.e());
                this.d.setVisibility(0);
                return;
            }
            this.d.setVisibility(8);
        }
    }
}
