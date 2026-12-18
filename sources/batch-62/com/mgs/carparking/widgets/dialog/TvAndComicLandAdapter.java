package com.mgs.carparking.widgets.dialog;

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
import com.mgs.carparking.netbean.VideoBean;
import com.unity3d.ads.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class TvAndComicLandAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f26i;
    public List<VideoBean> j;
    public final LayoutInflater k;
    public c l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i2) {
            this.a = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (o.b(((VideoBean) TvAndComicLandAdapter.this.j.get(this.a)).getVod_url()) || TvAndComicLandAdapter.this.l == null) {
                return;
            }
            TvAndComicLandAdapter.this.l.a(this.a);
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
        void a(int i2);
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i2) {
        if (this.j.get(i2).isCheck()) {
            bVar.c.setBackground(this.f26i.getResources().getDrawable(R.drawable.bg_home_search_tv_set_num_selector));
            bVar.c.setTextColor(this.f26i.getResources().getColor(R.color.color_commen));
            bVar.d.setVisibility(0);
            Glide.with(this.f26i).load(Integer.valueOf(R.drawable.ic_video_is_play)).into(bVar.d);
        } else {
            bVar.c.setBackground(this.f26i.getResources().getDrawable(R.drawable.bg_tvcomic_land_num_normal));
            if (o.b(this.j.get(i2).getVod_url())) {
                bVar.c.setTextColor(this.f26i.getResources().getColor(R.color.color_666666));
            } else {
                bVar.c.setTextColor(this.f26i.getResources().getColor(R.color.color_text_commen1));
            }
            bVar.d.setVisibility(8);
        }
        bVar.c.setText(this.j.get(i2).getTitle());
        bVar.b.setOnClickListener(new a(i2));
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new b(this.k.inflate(R.layout.item_pop_land_tv_set_num, viewGroup, false));
    }

    public void g(c cVar) {
        this.l = cVar;
    }

    public int getItemCount() {
        return this.j.size();
    }

    public void h(List<VideoBean> list, int i2) {
        this.j = list;
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (i2 == i4) {
                list.get(i4).setCheck(true);
            } else {
                list.get(i4).setCheck(false);
            }
        }
        notifyDataSetChanged();
    }

    public TvAndComicLandAdapter(Context context, List<VideoBean> list) {
        this.f26i = context;
        this.j = list;
        this.k = LayoutInflater.from(context);
    }
}
