package com.mgs.carparking.widgets.cardbanner.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import io.bidmachine.ads.networks.gam_dynamic.GAMConfig;
import java.util.List;
import na.b;
import oa.a;
import wh.p;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class CardAdapter extends RecyclerView.Adapter<BannerViewHolder> {
    public final Context i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f30j;
    public final int k;
    public final int l;
    public List<b> m;
    public int n;
    public a o;
    public int p;
    public int q;
    public pa.a r;

    public CardAdapter(Context context, int i, int i3, int i4) {
        p.g(context, GAMConfig.KEY_CONTEXT);
        this.i = context;
        this.f30j = i;
        this.k = i3;
        this.l = i4;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onBindViewHolder(BannerViewHolder bannerViewHolder, int i) {
        int size;
        a aVar;
        p.g(bannerViewHolder, "holder");
        View view = ((RecyclerView.ViewHolder) bannerViewHolder).itemView;
        List<b> list = this.m;
        if (list != null) {
            p.d(list);
            size = list.size();
        } else {
            size = this.n;
        }
        view.setTag(R.id.key_position, Integer.valueOf(i % size));
        ((RecyclerView.ViewHolder) bannerViewHolder).itemView.setTag(R.id.key_item, Integer.valueOf(i));
        View view2 = ((RecyclerView.ViewHolder) bannerViewHolder).itemView;
        int i3 = this.l;
        view2.setPadding(i3, 0, i3, 0);
        ((RecyclerView.ViewHolder) bannerViewHolder).itemView.setLayoutParams(new ViewGroup.LayoutParams(this.f30j - (this.k * 2), -1));
        if (this.n != 0 && (aVar = this.o) != null) {
            p.d(aVar);
            aVar.a(bannerViewHolder, i % this.n);
            return;
        }
        ViewHolder viewHolder = (ViewHolder) bannerViewHolder;
        TextView textViewB = viewHolder.b();
        List<b> list2 = this.m;
        p.d(list2);
        List<b> list3 = this.m;
        p.d(list3);
        textViewB.setText(list2.get(i % list3.size()).b());
        viewHolder.b().setTextSize(this.p);
        TextView textViewD = viewHolder.d();
        List<b> list4 = this.m;
        p.d(list4);
        List<b> list5 = this.m;
        p.d(list5);
        textViewD.setText(list4.get(i % list5.size()).c());
        viewHolder.d().setTextSize(this.q);
        pa.a aVar2 = this.r;
        if (aVar2 != null) {
            p.d(aVar2);
            Context context = this.i;
            RoundedImageView roundedImageViewC = viewHolder.c();
            List<b> list6 = this.m;
            p.d(list6);
            List<b> list7 = this.m;
            p.d(list7);
            aVar2.a(context, roundedImageViewC, list6.get(i % list7.size()).a());
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public BannerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        a aVar;
        p.g(viewGroup, "parent");
        if (this.n != 0 && (aVar = this.o) != null) {
            p.d(aVar);
            return aVar.b(viewGroup, i);
        }
        View viewInflate = LayoutInflater.from(this.i).inflate(R.layout.banner_item, viewGroup, false);
        p.f(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }

    public final void e(a aVar) {
        this.o = aVar;
    }

    public final void f(pa.a aVar) {
        this.r = aVar;
    }

    public final void g(int i) {
        this.n = i;
    }

    public int getItemCount() {
        if (this.n == 0 && this.m == null) {
            return 0;
        }
        List<b> list = this.m;
        if (list != null) {
            p.d(list);
            if (list.size() == 0) {
                return 0;
            }
        }
        return Integer.MAX_VALUE;
    }

    public final void h(List<b> list) {
        this.m = list;
    }

    public final void i(int i, int i3) {
        this.p = i;
        this.q = i3;
    }
}
