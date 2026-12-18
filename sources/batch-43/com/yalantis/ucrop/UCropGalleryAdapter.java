package com.yalantis.ucrop;

import android.graphics.ColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import nc.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class UCropGalleryAdapter extends RecyclerView.Adapter<ViewHolder> {
    public final List<String> i;
    public int j;
    public b k;

    public class a implements View.OnClickListener {
        public final /* synthetic */ ViewHolder a;

        public a(ViewHolder viewHolder) {
            this.a = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UCropGalleryAdapter.this.k != null) {
                UCropGalleryAdapter.this.k.a(this.a.getAbsoluteAdapterPosition(), view);
            }
        }
    }

    public interface b {
        void a(int i, View view);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView b;
        public View c;

        public ViewHolder(View view) {
            super(view);
            this.b = (ImageView) view.findViewById(R.id.iv_photo);
            this.c = view.findViewById(R.id.view_current_select);
        }
    }

    public int d() {
        return this.j;
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        ColorFilter colorFilterCreateBlendModeColorFilterCompat;
        String str = this.i.get(i);
        c cVar = nc.b.a;
        if (cVar != null) {
            cVar.a(((RecyclerView.ViewHolder) viewHolder).itemView.getContext(), str, viewHolder.b);
        }
        if (this.j == i) {
            viewHolder.c.setVisibility(0);
            colorFilterCreateBlendModeColorFilterCompat = BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(((RecyclerView.ViewHolder) viewHolder).itemView.getContext(), R.color.ucrop_color_80), BlendModeCompat.SRC_ATOP);
        } else {
            colorFilterCreateBlendModeColorFilterCompat = BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(((RecyclerView.ViewHolder) viewHolder).itemView.getContext(), R.color.ucrop_color_20), BlendModeCompat.SRC_ATOP);
            viewHolder.c.setVisibility(8);
        }
        viewHolder.b.setColorFilter(colorFilterCreateBlendModeColorFilterCompat);
        ((RecyclerView.ViewHolder) viewHolder).itemView.setOnClickListener(new a(viewHolder));
    }

    public void g(int i) {
        this.j = i;
    }

    public int getItemCount() {
        List<String> list = this.i;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void h(b bVar) {
        this.k = bVar;
    }

    public UCropGalleryAdapter(List<String> list) {
        this.i = list;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ucrop_gallery_adapter_item, viewGroup, false));
    }
}
