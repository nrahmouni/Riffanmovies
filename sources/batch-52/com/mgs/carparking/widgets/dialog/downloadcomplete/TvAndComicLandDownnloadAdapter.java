package com.mgs.carparking.widgets.dialog.downloadcomplete;

import ak.o;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class TvAndComicLandDownnloadAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public List<VideoDownloadEntity> j;
    public final LayoutInflater k;
    public c l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TvAndComicLandDownnloadAdapter.this.l != null) {
                TvAndComicLandDownnloadAdapter.this.l.a(this.a);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public RelativeLayout b;
        public TextView c;
        public ImageView d;

        public b(View view) {
            super(view);
            this.b = (RelativeLayout) view.findViewById(R.id.rl_click);
            this.c = (TextView) view.findViewById(R.id.tv_name);
            this.d = (ImageView) view.findViewById(R.id.iv_is_play);
        }
    }

    public interface c {
        void a(int i);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        if (this.j.get(i).isCheck()) {
            bVar.c.setBackground(this.i.getResources().getDrawable(R.drawable.bg_home_search_tv_set_num_selector));
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.color_commen));
            bVar.d.setVisibility(0);
            Glide.with(this.i).load(Integer.valueOf(R.drawable.ic_video_is_play)).into(bVar.d);
        } else {
            bVar.c.setBackground(this.i.getResources().getDrawable(R.drawable.bg_tvcomic_land_num_normal));
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.color_text_commen1));
            bVar.d.setVisibility(8);
        }
        if (!o.b(this.j.get(i).getCollection() + "")) {
            bVar.c.setText(this.j.get(i).getCollection() + "");
        }
        bVar.b.setOnClickListener(new a(i));
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_pop_land_tv_set_num, viewGroup, false));
    }

    public void f(c cVar) {
        this.l = cVar;
    }

    public void g(List<VideoDownloadEntity> list, int i) {
        this.j = list;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == i2) {
                list.get(i2).setCheck(true);
            } else {
                list.get(i2).setCheck(false);
            }
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.j.size();
    }

    public TvAndComicLandDownnloadAdapter(Context context, List<VideoDownloadEntity> list) {
        this.i = context;
        this.j = list;
        this.k = LayoutInflater.from(context);
    }
}
