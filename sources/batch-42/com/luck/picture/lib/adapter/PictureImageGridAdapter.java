package com.luck.picture.lib.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import x7.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class PictureImageGridAdapter extends RecyclerView.Adapter<BaseRecyclerMediaHolder> {
    public boolean i;
    public ArrayList<LocalMedia> j = new ArrayList<>();
    public final PictureSelectionConfig k;
    public final Context l;
    public b m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PictureImageGridAdapter.this.m != null) {
                PictureImageGridAdapter.this.m.b();
            }
        }
    }

    public interface b {
        int a(View view, int i, LocalMedia localMedia);

        void b();

        void c(View view, int i, LocalMedia localMedia);

        void d(View view, int i);
    }

    public final int e(int i) {
        if (i == 1) {
            return R.layout.ps_item_grid_camera;
        }
        if (i == 3) {
            int iA = x7.b.a(this.l, 4);
            return iA != 0 ? iA : R.layout.ps_item_grid_video;
        }
        if (i != 4) {
            int iA2 = x7.b.a(this.l, 3);
            return iA2 != 0 ? iA2 : R.layout.ps_item_grid_image;
        }
        int iA3 = x7.b.a(this.l, 5);
        return iA3 != 0 ? iA3 : R.layout.ps_item_grid_audio;
    }

    public ArrayList<LocalMedia> d() {
        return this.j;
    }

    public boolean f() {
        return this.j.size() == 0;
    }

    public boolean g() {
        return this.i;
    }

    public int getItemCount() {
        return this.i ? this.j.size() + 1 : this.j.size();
    }

    public int getItemViewType(int i) {
        boolean z = this.i;
        if (z && i == 0) {
            return 1;
        }
        if (z) {
            i--;
        }
        String strQ = this.j.get(i).q();
        if (d.i(strQ)) {
            return 3;
        }
        return d.d(strQ) ? 4 : 2;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void k(ArrayList<LocalMedia> arrayList) {
        if (arrayList != null) {
            this.j = arrayList;
            notifyDataSetChanged();
        }
    }

    public void l(boolean z) {
        this.i = z;
    }

    public void m(b bVar) {
        this.m = bVar;
    }

    public PictureImageGridAdapter(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.k = pictureSelectionConfig;
        this.l = context;
    }

    public void h(int i) {
        notifyItemChanged(i);
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void onBindViewHolder(BaseRecyclerMediaHolder baseRecyclerMediaHolder, int i) {
        if (getItemViewType(i) == 1) {
            ((RecyclerView.ViewHolder) baseRecyclerMediaHolder).itemView.setOnClickListener(new a());
            return;
        }
        if (this.i) {
            i--;
        }
        baseRecyclerMediaHolder.e(this.j.get(i), i);
        baseRecyclerMediaHolder.l(this.m);
    }

    @NonNull
    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public BaseRecyclerMediaHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return BaseRecyclerMediaHolder.g(viewGroup, i, e(i), this.k);
    }
}
