package com.mgs.carparking.widgets.tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.esmoviecine.movie_es.R;
import da.e;
import j9.s;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class TabLayout extends LinearLayout implements View.OnClickListener {
    public ArrayList<b> a;
    public a b;
    public View c;
    public int d;

    public interface a {
        void onTabClick(b bVar);
    }

    public class c extends LinearLayout {
        public ImageView a;
        public TextView b;

        public c(Context context) {
            super(context);
            a();
        }

        public void setUpData(b bVar) {
            this.a.setBackgroundResource(bVar.a);
            this.b.setText(bVar.b);
        }

        public final void a() {
            LayoutInflater.from(getContext()).inflate(R.layout.widget_tab_view, (ViewGroup) this, true);
            setOrientation(1);
            setGravity(81);
            this.a = (ImageView) findViewById(R.id.mTabImg);
            this.b = (TextView) findViewById(R.id.mTabLabel);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    public final void c() {
        setOrientation(0);
    }

    public static class b {
        public int a;
        public String b;
        public int c;
        public int d;
        public int e;
        public Class<? extends va.a> f;

        public b(int i, String str, int i2, int i3, Class<? extends va.a> cls, int i4) {
            this.a = i;
            this.b = str;
            this.e = i2;
            this.c = i3;
            this.f = cls;
            this.d = i4;
        }
    }

    public c a(int i) {
        if (i >= this.d || i < 0) {
            return null;
        }
        return (c) getChildAt(i);
    }

    public void b(ArrayList<b> arrayList, a aVar) {
        this.a = arrayList;
        this.b = aVar;
        if (arrayList == null || arrayList.size() <= 0) {
            throw new IllegalArgumentException("tabs can't be empty");
        }
        this.d = arrayList.size();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.gravity = 81;
        layoutParams.weight = 1.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            c cVar = new c(getContext());
            cVar.setTag(arrayList.get(i));
            cVar.setUpData(arrayList.get(i));
            cVar.setOnClickListener(this);
            addView(cVar, layoutParams);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            if (this.c == view) {
                if (e.q() && ((b) view.getTag()).d == 0) {
                    nj.a.a().b(new s());
                    return;
                }
                return;
            }
            this.b.onTabClick((b) view.getTag());
            view.setSelected(true);
            View view2 = this.c;
            if (view2 != null) {
                view2.setSelected(false);
            }
            this.c = view;
        }
    }

    public void setCurrentTab(int i) {
        if (i >= this.d || i < 0) {
            return;
        }
        onClick(getChildAt(i));
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }
}
