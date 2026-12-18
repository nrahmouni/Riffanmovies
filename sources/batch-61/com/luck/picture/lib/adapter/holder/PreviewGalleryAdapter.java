package com.luck.picture.lib.adapter.holder;

import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.SelectMainStyle;
import java.util.ArrayList;
import java.util.List;
import l8.q;
import z7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PreviewGalleryAdapter extends RecyclerView.Adapter<e> {
    public final List<LocalMedia> i;
    public final boolean j;
    public c k;
    public d l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ e a;
        public final /* synthetic */ LocalMedia b;

        public a(e eVar, LocalMedia localMedia) {
            this.a = eVar;
            this.b = localMedia;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PreviewGalleryAdapter.this.k != null) {
                PreviewGalleryAdapter.this.k.a(this.a.getAbsoluteAdapterPosition(), this.b, view);
            }
        }
    }

    public class b implements View.OnLongClickListener {
        public final /* synthetic */ e a;

        public b(e eVar) {
            this.a = eVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (PreviewGalleryAdapter.this.l == null) {
                return true;
            }
            PreviewGalleryAdapter.this.l.a(this.a, this.a.getAbsoluteAdapterPosition(), view);
            return true;
        }
    }

    public interface c {
        void a(int i, LocalMedia localMedia, View view);
    }

    public interface d {
        void a(RecyclerView.ViewHolder viewHolder, int i, View view);
    }

    public final int f(LocalMedia localMedia) {
        for (int i = 0; i < this.i.size(); i++) {
            LocalMedia localMedia2 = this.i.get(i);
            if (TextUtils.equals(localMedia2.u(), localMedia.u()) || localMedia2.p() == localMedia.p()) {
                return i;
            }
        }
        return -1;
    }

    public int h() {
        for (int i = 0; i < this.i.size(); i++) {
            if (this.i.get(i).C()) {
                return i;
            }
        }
        return -1;
    }

    public static class e extends RecyclerView.ViewHolder {
        public ImageView b;
        public ImageView c;
        public ImageView d;
        public View e;

        public e(View view) {
            super(view);
            this.b = (ImageView) view.findViewById(R$id.ivImage);
            this.c = (ImageView) view.findViewById(R$id.ivPlay);
            this.d = (ImageView) view.findViewById(R$id.ivEditor);
            this.e = view.findViewById(R$id.viewBorder);
            SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
            if (q.c(selectMainStyleC.l())) {
                this.d.setImageResource(selectMainStyleC.l());
            }
            if (q.c(selectMainStyleC.o())) {
                this.e.setBackgroundResource(selectMainStyleC.o());
            }
            int iP = selectMainStyleC.p();
            if (q.b(iP)) {
                view.setLayoutParams(new RelativeLayout.LayoutParams(iP, iP));
            }
        }
    }

    public void clear() {
        this.i.clear();
    }

    public List<LocalMedia> g() {
        return this.i;
    }

    public int getItemCount() {
        return this.i.size();
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public void onBindViewHolder(@NonNull e eVar, int i) {
        LocalMedia localMedia = this.i.get(i);
        ColorFilter colorFilterG = q.g(((RecyclerView.ViewHolder) eVar).itemView.getContext(), localMedia.G() ? R$color.ps_color_half_white : R$color.ps_color_transparent);
        if (localMedia.C() && localMedia.G()) {
            eVar.e.setVisibility(0);
        } else {
            eVar.e.setVisibility(localMedia.C() ? 0 : 8);
        }
        String strU = localMedia.u();
        if (!localMedia.F() || TextUtils.isEmpty(localMedia.k())) {
            eVar.d.setVisibility(8);
        } else {
            strU = localMedia.k();
            eVar.d.setVisibility(0);
        }
        eVar.b.setColorFilter(colorFilterG);
        f fVar = PictureSelectionConfig.J0;
        if (fVar != null) {
            fVar.f(((RecyclerView.ViewHolder) eVar).itemView.getContext(), strU, eVar.b);
        }
        eVar.c.setVisibility(x7.d.i(localMedia.q()) ? 0 : 8);
        ((RecyclerView.ViewHolder) eVar).itemView.setOnClickListener(new a(eVar, localMedia));
        ((RecyclerView.ViewHolder) eVar).itemView.setOnLongClickListener(new b(eVar));
    }

    public void m(c cVar) {
        this.k = cVar;
    }

    public void n(d dVar) {
        this.l = dVar;
    }

    public PreviewGalleryAdapter(boolean z, List<LocalMedia> list) {
        this.j = z;
        this.i = new ArrayList(list);
        for (int i = 0; i < this.i.size(); i++) {
            LocalMedia localMedia = this.i.get(i);
            localMedia.e0(false);
            localMedia.O(false);
        }
    }

    public void e(LocalMedia localMedia) {
        int iH = h();
        if (iH != -1) {
            this.i.get(iH).O(false);
            notifyItemChanged(iH);
        }
        if (this.j && this.i.contains(localMedia)) {
            int iF = f(localMedia);
            LocalMedia localMedia2 = this.i.get(iF);
            localMedia2.e0(false);
            localMedia2.O(true);
            notifyItemChanged(iF);
            return;
        }
        localMedia.O(true);
        this.i.add(localMedia);
        notifyItemChanged(this.i.size() - 1);
    }

    public void i(LocalMedia localMedia) {
        int iH = h();
        if (iH != -1) {
            this.i.get(iH).O(false);
            notifyItemChanged(iH);
        }
        int iF = f(localMedia);
        if (iF != -1) {
            this.i.get(iF).O(true);
            notifyItemChanged(iF);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        int iA = x7.b.a(viewGroup.getContext(), 9);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (iA == 0) {
            iA = R.layout.ps_preview_gallery_item;
        }
        return new e(layoutInflaterFrom.inflate(iA, viewGroup, false));
    }

    public void l(LocalMedia localMedia) {
        int iF = f(localMedia);
        if (iF != -1) {
            if (this.j) {
                this.i.get(iF).e0(true);
                notifyItemChanged(iF);
            } else {
                this.i.remove(iF);
                notifyItemRemoved(iF);
            }
        }
    }
}
