package com.mgs.carparking.util;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.esmoviecine.movie_es.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ScrollTextView extends LinearLayout {
    public TextView a;
    public TextView b;
    public Handler c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public Runnable i;
    public List<String> j;
    public int k;
    public int l;
    public boolean m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollTextView scrollTextView = ScrollTextView.this;
            scrollTextView.d = !scrollTextView.d;
            if (ScrollTextView.this.k == ScrollTextView.this.j.size() - 1) {
                ScrollTextView.this.k = 0;
            }
            if (ScrollTextView.this.d) {
                ScrollTextView.this.a.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.f(ScrollTextView.this)));
                ScrollTextView.this.b.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.this.k));
            } else {
                ScrollTextView.this.b.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.f(ScrollTextView.this)));
                ScrollTextView.this.a.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.this.k));
            }
            ScrollTextView scrollTextView2 = ScrollTextView.this;
            scrollTextView2.e = scrollTextView2.d ? 0 : ScrollTextView.this.l;
            ScrollTextView scrollTextView3 = ScrollTextView.this;
            scrollTextView3.f = scrollTextView3.d ? -ScrollTextView.this.l : 0;
            ObjectAnimator.ofFloat(ScrollTextView.this.a, "translationY", ScrollTextView.this.e, ScrollTextView.this.f).setDuration(300L).start();
            ScrollTextView scrollTextView4 = ScrollTextView.this;
            scrollTextView4.g = scrollTextView4.d ? ScrollTextView.this.l : 0;
            ScrollTextView scrollTextView5 = ScrollTextView.this;
            scrollTextView5.h = scrollTextView5.d ? 0 : -ScrollTextView.this.l;
            ObjectAnimator.ofFloat(ScrollTextView.this.b, "translationY", ScrollTextView.this.g, ScrollTextView.this.h).setDuration(300L).start();
            ScrollTextView.this.c.postDelayed(ScrollTextView.this.i, 3000L);
        }
    }

    public ScrollTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = false;
        this.k = 0;
        this.l = 100;
        this.m = false;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.widget_scroll_text_layout, this);
        this.a = (TextView) viewInflate.findViewById(R.id.tv_banner1);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_banner2);
        this.c = new Handler();
        this.i = new a();
    }

    public static /* synthetic */ int f(ScrollTextView scrollTextView) {
        int i = scrollTextView.k;
        scrollTextView.k = i + 1;
        return i;
    }

    public List<String> getList() {
        return this.j;
    }

    public void setList(List<String> list) {
        this.j = list;
        if (list.size() > 1) {
            list.add(list.get(0));
        }
    }

    public void t() {
        this.a.setText(this.j.get(0));
        if (this.j.size() <= 1) {
            this.m = false;
        } else {
            if (this.m) {
                return;
            }
            this.m = true;
            this.c.postDelayed(this.i, 3000L);
        }
    }

    public void u() {
        this.c.removeCallbacks(this.i);
        this.m = false;
    }
}
