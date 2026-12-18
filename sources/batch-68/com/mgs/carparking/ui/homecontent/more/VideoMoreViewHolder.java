package com.mgs.carparking.ui.homecontent.more;

import ak.o;
import ak.r;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import da.e;
import f9.d;
import o9.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class VideoMoreViewHolder extends RecyclerView.ViewHolder implements d<a, RecommandVideosEntity, Integer>, View.OnClickListener {
    public View b;
    public a c;
    public Integer d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f26j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public RoundedImageView n;
    public RecommandVideosEntity o;
    public Drawable p;
    public String q;
    public String r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f27s;
    public String t;
    public String u;

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void a(a aVar, RecommandVideosEntity recommandVideosEntity, Integer num) {
        this.c = aVar;
        this.d = num;
        this.o = recommandVideosEntity;
        if (recommandVideosEntity != null) {
            c(aVar, recommandVideosEntity);
        }
    }

    public void c(a aVar, RecommandVideosEntity recommandVideosEntity) {
        if (recommandVideosEntity == null) {
            return;
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.p = ContextCompat.getDrawable(((RecyclerView.ViewHolder) this).itemView.getContext(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.p = ContextCompat.getDrawable(((RecyclerView.ViewHolder) this).itemView.getContext(), R.drawable.ic_video_high_score);
        }
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!o.b(recommandVideosEntity.getVod_douban_score())) {
                this.e.setText(e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.l.setText(recommandVideosEntity.getCollection_new_title() + "");
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.l.setText(recommandVideosEntity.getVod_total() + r.a().getResources().getString(R.string.text_colections));
        } else {
            this.l.setText(r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (o.b(recommandVideosEntity.getVod_director())) {
            this.q = r.a().getResources().getString(R.string.text_director) + "：" + r.a().getResources().getString(R.string.text_unknow);
        } else {
            this.q = r.a().getResources().getString(R.string.text_director) + "：" + recommandVideosEntity.getVod_director();
        }
        if (o.b(recommandVideosEntity.getVod_actor())) {
            this.r = r.a().getResources().getString(R.string.text_actor) + "：" + r.a().getResources().getString(R.string.text_unknow);
        } else {
            this.r = r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor();
        }
        if (o.b(recommandVideosEntity.getVod_year())) {
            this.t = r.a().getResources().getString(R.string.text_unknow);
        } else {
            this.t = recommandVideosEntity.getVod_year();
        }
        if (o.b(recommandVideosEntity.getVod_tag())) {
            this.u = r.a().getResources().getString(R.string.text_unknow);
        } else {
            this.u = recommandVideosEntity.getVod_tag();
        }
        Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).load(recommandVideosEntity.getVod_pic()).into(this.n);
        this.m.setVisibility(recommandVideosEntity.getIcon_type() == 0 ? 8 : 0);
        this.m.setBackground(this.p);
        this.f.setText(recommandVideosEntity.getVod_name());
        this.f26j.setText(this.u);
        this.k.setText(this.r);
        this.i.setText(this.f27s);
        this.h.setText(this.t);
        this.l.setVisibility(recommandVideosEntity.getType_pid() != 1 ? 0 : 8);
        this.e.setVisibility(recommandVideosEntity.getType_pid() != 1 ? 8 : 0);
        this.g.setText(this.q);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.onClick(this.o);
        }
    }

    public VideoMoreViewHolder(View view) {
        super(view);
        this.q = "";
        this.r = "";
        this.f27s = "";
        this.t = "";
        this.u = "";
        this.b = view;
        this.m = (ImageView) view.findViewById(R.id.iv_cover);
        this.n = (RoundedImageView) view.findViewById(R.id.item_img);
        this.e = (TextView) view.findViewById(R.id.tv_score);
        this.f = (TextView) view.findViewById(R.id.tv_vod_name);
        this.h = (TextView) view.findViewById(R.id.tv_year);
        this.i = (TextView) view.findViewById(R.id.tv_area);
        this.k = (TextView) view.findViewById(R.id.tv_actor);
        this.l = (TextView) view.findViewById(R.id.tv_num);
        this.f26j = (TextView) view.findViewById(R.id.tv_tag);
        this.g = (TextView) view.findViewById(R.id.tv_director);
        this.b.setOnClickListener(this);
    }
}
