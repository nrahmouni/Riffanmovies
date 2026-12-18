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
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.VideoBean;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class TvAndComicDownloadAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public List<VideoBean> j;
    public final LayoutInflater k;
    public c l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ b b;

        public a(int i, b bVar) {
            this.a = i;
            this.b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TvAndComicDownloadAdapter.this.l != null) {
                TvAndComicDownloadAdapter.this.l.a(this.a, this.b.f79d);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public RelativeLayout b;
        public ImageView c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public TextView f79d;

        public b(View view) {
            super(view);
            this.b = (RelativeLayout) view.findViewById(R.id.rl_click);
            this.f79d = (TextView) view.findViewById(R.id.tv_name);
            this.c = (ImageView) view.findViewById(R.id.iv_download);
        }
    }

    public interface c {
        void a(int i, TextView textView);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        if (this.j.get(i).isCheck()) {
            bVar.f79d.setBackground(this.i.getResources().getDrawable(R.drawable.bg_home_search_tv_set_num_selector));
            bVar.f79d.setTextColor(this.i.getResources().getColor(R.color.color_commen));
        } else {
            if (o.b(this.j.get(i).getVod_url())) {
                bVar.f79d.setTextColor(this.i.getResources().getColor(R.color.black));
            } else {
                bVar.f79d.setTextColor(this.i.getResources().getColor(R.color.color_999999));
            }
            bVar.f79d.setBackground(this.i.getResources().getDrawable(R.drawable.bg_home_search_tv_set_num));
        }
        if (this.j.get(i).isDownload()) {
            bVar.c.setVisibility(0);
            if (this.j.get(i).isCompleteDownload()) {
                bVar.c.setImageResource(R.drawable.ic_video_download_complete);
            } else {
                Glide.with(this.i).load(Integer.valueOf(R.drawable.ic_video_is_download)).into(bVar.c);
            }
        } else {
            bVar.c.setVisibility(8);
        }
        bVar.f79d.setText(this.j.get(i).getTitle());
        bVar.b.setOnClickListener(new a(i, bVar));
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_pop_tv_set_num_download, viewGroup, false));
    }

    public void f(c cVar) {
        this.l = cVar;
    }

    public void g(List<VideoBean> list, int i) {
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

    public void h(List<VideoBean> list, int i) {
        this.j = list;
        list.get(i).setDownload(false);
        notifyDataSetChanged();
    }

    public void i(List<VideoBean> list, int i) {
        this.j = list;
        list.get(i).setDownload(true);
        notifyDataSetChanged();
    }

    public TvAndComicDownloadAdapter(Context context, List<VideoBean> list) {
        this.i = context;
        this.j = list;
        this.k = LayoutInflater.from(context);
    }
}
