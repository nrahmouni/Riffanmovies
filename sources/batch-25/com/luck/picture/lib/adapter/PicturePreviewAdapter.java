package com.luck.picture.lib.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.adapter.holder.PreviewAudioHolder;
import com.luck.picture.lib.adapter.holder.PreviewVideoHolder;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import x7.b;
import x7.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class PicturePreviewAdapter extends RecyclerView.Adapter<BasePreviewHolder> {
    public List<LocalMedia> i;
    public BasePreviewHolder.a j;
    public final LinkedHashMap<Integer, BasePreviewHolder> k = new LinkedHashMap<>();

    @NonNull
    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public BasePreviewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 2) {
            int iA = b.a(viewGroup.getContext(), 8);
            if (iA == 0) {
                iA = R.layout.ps_preview_video;
            }
            return BasePreviewHolder.d(viewGroup, i, iA);
        }
        if (i == 3) {
            int iA2 = b.a(viewGroup.getContext(), 10);
            if (iA2 == 0) {
                iA2 = R.layout.ps_preview_audio;
            }
            return BasePreviewHolder.d(viewGroup, i, iA2);
        }
        int iA3 = b.a(viewGroup.getContext(), 7);
        if (iA3 == 0) {
            iA3 = R.layout.ps_preview_image;
        }
        return BasePreviewHolder.d(viewGroup, i, iA3);
    }

    public BasePreviewHolder c(int i) {
        return this.k.get(Integer.valueOf(i));
    }

    public LocalMedia d(int i) {
        if (i > this.i.size()) {
            return null;
        }
        return this.i.get(i);
    }

    public void destroy() {
        Iterator<Integer> it = this.k.keySet().iterator();
        while (it.hasNext()) {
            BasePreviewHolder basePreviewHolder = this.k.get(it.next());
            if (basePreviewHolder instanceof PreviewVideoHolder) {
                ((PreviewVideoHolder) basePreviewHolder).w();
            } else if (basePreviewHolder instanceof PreviewAudioHolder) {
                ((PreviewAudioHolder) basePreviewHolder).F();
            }
        }
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public void onBindViewHolder(@NonNull BasePreviewHolder basePreviewHolder, int i) {
        basePreviewHolder.l(this.j);
        LocalMedia localMediaD = d(i);
        this.k.put(Integer.valueOf(i), basePreviewHolder);
        basePreviewHolder.b(localMediaD, i);
    }

    public int getItemCount() {
        List<LocalMedia> list = this.i;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public int getItemViewType(int i) {
        if (d.i(this.i.get(i).q())) {
            return 2;
        }
        return d.d(this.i.get(i).q()) ? 3 : 1;
    }

    public void k(List<LocalMedia> list) {
        this.i = list;
    }

    public void l(BasePreviewHolder.a aVar) {
        this.j = aVar;
    }

    public boolean e(int i) {
        BasePreviewHolder basePreviewHolderC = c(i);
        if (basePreviewHolderC instanceof PreviewVideoHolder) {
            return ((PreviewVideoHolder) basePreviewHolderC).r();
        }
        return false;
    }

    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public void onViewAttachedToWindow(@NonNull BasePreviewHolder basePreviewHolder) {
        super.onViewAttachedToWindow(basePreviewHolder);
        basePreviewHolder.i();
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void onViewDetachedFromWindow(@NonNull BasePreviewHolder basePreviewHolder) {
        super.onViewDetachedFromWindow(basePreviewHolder);
        basePreviewHolder.j();
    }

    public void j(int i) {
        BasePreviewHolder basePreviewHolderC = c(i);
        if (basePreviewHolderC != null) {
            LocalMedia localMediaD = d(i);
            if (localMediaD.B() == 0 && localMediaD.o() == 0) {
                basePreviewHolderC.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else {
                basePreviewHolderC.g.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
    }

    public void m(int i) {
        BasePreviewHolder basePreviewHolderC = c(i);
        if (basePreviewHolderC instanceof PreviewVideoHolder) {
            PreviewVideoHolder previewVideoHolder = (PreviewVideoHolder) basePreviewHolderC;
            if (!previewVideoHolder.r()) {
                previewVideoHolder.i.setVisibility(0);
            }
        }
    }

    public void n(int i) {
        BasePreviewHolder basePreviewHolderC = c(i);
        if (basePreviewHolderC instanceof PreviewVideoHolder) {
            ((PreviewVideoHolder) basePreviewHolderC).x();
        }
    }
}
