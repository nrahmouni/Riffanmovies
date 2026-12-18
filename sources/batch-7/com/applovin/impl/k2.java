package com.applovin.impl;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class k2 extends BaseAdapter implements View.OnClickListener {
    public Context a;
    private List b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f45c = new HashMap();
    private a d;

    public interface a {
        void a(d2 d2Var, j2 j2Var);
    }

    public j2 a() {
        return null;
    }

    public void a(a aVar) {
        this.d = aVar;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    public abstract int b();

    public abstract List c(int i);

    public abstract int d(int i);

    public abstract j2 e(int i);

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    private d2 a(int i) {
        for (int i2 = 0; i2 < b(); i2++) {
            Integer num = (Integer) this.f45c.get(Integer.valueOf(i2));
            if (num != null) {
                if (i <= num.intValue() + d(i2)) {
                    return new d2(i2, i - (num.intValue() + 1));
                }
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public j2 getItem(int i) {
        return (j2) this.b.get(i);
    }

    public void c() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ga
            @Override // java.lang.Runnable
            public final void run() {
                this.a.notifyDataSetChanged();
            }
        });
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        int i;
        this.b = new ArrayList();
        int iB = b();
        this.f45c = new HashMap(iB);
        j2 j2VarA = a();
        if (j2VarA != null) {
            this.b.add(j2VarA);
            i = 1;
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < iB; i2++) {
            int iD = d(i2);
            if (iD != 0) {
                this.b.add(e(i2));
                this.b.addAll(c(i2));
                this.f45c.put(Integer.valueOf(i2), Integer.valueOf(i));
                i += iD + 1;
            }
        }
        this.b.add(new j4(""));
        super.notifyDataSetChanged();
    }

    public k2(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return getItem(i).m();
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        i2 i2Var;
        j2 item = getItem(i);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(item.j(), viewGroup, false);
            i2Var = new i2();
            i2Var.a = (TextView) view.findViewById(R.id.text1);
            i2Var.b = (TextView) view.findViewById(R.id.text2);
            i2Var.f30c = (ImageView) view.findViewById(com.applovin.sdk.R.id.imageView);
            i2Var.d = (ImageView) view.findViewById(com.applovin.sdk.R.id.detailImageView);
            view.setTag(i2Var);
            view.setOnClickListener(this);
            view.setBackground(a(view));
        } else {
            i2Var = (i2) view.getTag();
        }
        i2Var.a(i);
        i2Var.a(item);
        view.setEnabled(item.o());
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return j2.n();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return getItem(i).o();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i2 i2Var = (i2) view.getTag();
        j2 j2VarB = i2Var.b();
        d2 d2VarA = a(i2Var.a());
        a aVar = this.d;
        if (aVar != null && d2VarA != null) {
            aVar.a(d2VarA, j2VarB);
        }
    }

    private Drawable a(View view) {
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i0.a(com.applovin.sdk.R.color.applovin_sdk_highlightListItemColor, this.a));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], background);
        return stateListDrawable;
    }
}
