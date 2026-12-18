package com.mgs.carparking.ui.mine.collection;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.VideoCollectionBeanEntry;
import f9.d;
import f9.e;
import java.util.List;
import w9.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class CollectionListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public a i;
    public List<VideoCollectionBeanEntry> j;

    public void c(List<VideoCollectionBeanEntry> list) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof d) {
            ((d) viewHolder).a(this.i, this.j.get(i), Integer.valueOf(i));
        }
    }

    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new CollectionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_collection, viewGroup, false));
    }
}
