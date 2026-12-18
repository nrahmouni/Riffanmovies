package chuangyuan.ycj.videolibrary.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import chuangyuan.ycj.videolibrary.R$color;
import chuangyuan.ycj.videolibrary.R$layout;
import java.util.List;

/* JADX INFO: compiled from: SwitchAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<String> f105a;
    public Context b;
    public int c;
    public LayoutInflater d;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public String getItem(int i) {
        return this.f105a.get(i);
    }

    public int b() {
        return this.c;
    }

    public void c(int i) {
        this.c = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f105a.size();
    }

    @Override // android.widget.Adapter
    @SuppressLint({"ViewHolder"})
    public View getView(int i, View view, ViewGroup viewGroup) {
        AppCompatTextView appCompatTextView = view == null ? (AppCompatTextView) this.d.inflate(R$layout.simple_exo_belowview_item, viewGroup, false) : (AppCompatTextView) view;
        appCompatTextView.setText(this.f105a.get(i));
        if (i == this.c) {
            appCompatTextView.setTextColor(ContextCompat.getColor(this.b, R$color.simple_exo_color_switch_item));
        } else {
            appCompatTextView.setTextColor(ContextCompat.getColor(this.b, R.color.white));
        }
        return appCompatTextView;
    }

    public d(@NonNull Context context, @NonNull List<String> list) {
        this.f105a = list;
        this.b = context;
        this.d = LayoutInflater.from(context);
    }
}
