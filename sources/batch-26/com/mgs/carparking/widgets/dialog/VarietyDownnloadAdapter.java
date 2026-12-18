package com.mgs.carparking.widgets.dialog;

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

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class VarietyDownnloadAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public List<VideoBean> j;
    public final LayoutInflater k;
    public String l;
    public c m;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ b b;

        public a(int i, b bVar) {
            this.a = i;
            this.b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VarietyDownnloadAdapter.this.m != null) {
                VarietyDownnloadAdapter.this.m.a(this.a, this.b.c);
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
            this.d = (ImageView) view.findViewById(R.id.iv_download);
        }
    }

    public interface c {
        void a(int i, TextView textView);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        if (this.j.get(i).isCheck()) {
            bVar.c.setBackground(this.i.getResources().getDrawable(R.drawable.bg_home_search_tv_set_num_selector));
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.color_commen));
        } else {
            bVar.c.setBackground(this.i.getResources().getDrawable(R.drawable.bg_home_search_tv_set_num));
            bVar.c.setTextColor(this.i.getResources().getColor(R.color.color_999999));
        }
        if (this.j.get(i).isDownload()) {
            bVar.d.setVisibility(0);
            if (this.j.get(i).isCompleteDownload()) {
                bVar.d.setImageResource(R.drawable.ic_video_download_complete);
            } else {
                Glide.with(this.i).load(Integer.valueOf(R.drawable.ic_video_is_download)).into(bVar.d);
            }
        } else {
            bVar.d.setVisibility(8);
        }
        bVar.c.setText(this.j.get(i).getTitle());
        bVar.b.setOnClickListener(new a(i, bVar));
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_pop_variety_download, viewGroup, false));
    }

    public void f(c cVar) {
        this.m = cVar;
    }

    public void g(List<VideoBean> list, int i) {
        this.j = list;
        list.get(i).setDownload(false);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.j.size();
    }

    public void h(List<VideoBean> list, int i) {
        this.j = list;
        list.get(i).setDownload(true);
        notifyDataSetChanged();
    }

    public VarietyDownnloadAdapter(Context context, List<VideoBean> list, String str) {
        this.i = context;
        this.j = list;
        this.l = str;
        this.k = LayoutInflater.from(context);
    }
}
