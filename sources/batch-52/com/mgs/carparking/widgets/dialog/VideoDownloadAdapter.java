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

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class VideoDownloadAdapter extends RecyclerView.Adapter<b> {
    public Context i;
    public List<VideoBean> j;
    public final LayoutInflater k;
    public c l;
    public String m;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ b b;

        public a(int i, b bVar) {
            this.a = i;
            this.b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoDownloadAdapter.this.l != null) {
                VideoDownloadAdapter.this.l.a(this.a, this.b.c);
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
        bVar.c.setText(this.m + " " + this.j.get(i).getTitle());
        bVar.b.setOnClickListener(new a(i, bVar));
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.k.inflate(R.layout.item_pop_video_download, viewGroup, false));
    }

    public void f(c cVar) {
        this.l = cVar;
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

    public VideoDownloadAdapter(Context context, List<VideoBean> list, String str) {
        this.i = context;
        this.j = list;
        this.m = str;
        this.k = LayoutInflater.from(context);
    }
}
