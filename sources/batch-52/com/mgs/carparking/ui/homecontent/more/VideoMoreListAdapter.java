package com.mgs.carparking.ui.homecontent.more;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import f9.d;
import f9.e;
import java.util.List;
import o9.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class VideoMoreListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public a i;
    public List<RecommandVideosEntity> j;

    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == -1 ? new VideoMoreAdsViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_video_more_ads, viewGroup, false)) : new VideoMoreViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_video_more_list, viewGroup, false));
    }

    public void c(List<RecommandVideosEntity> list) {
        this.j = list;
    }

    public void d(a aVar) {
        this.i = aVar;
    }

    public int getItemCount() {
        if (e.a(this.j)) {
            return 0;
        }
        return this.j.size();
    }

    public int getItemViewType(int i) {
        return this.j.get(i) == null ? -1 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof d) {
            ((d) viewHolder).a(this.i, this.j.get(i), Integer.valueOf(i));
        }
    }
}
