package com.luck.picture.lib.adapter.holder;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import j8.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class PreviewImageHolder extends BasePreviewHolder {

    public class a implements j {
        public a() {
        }

        @Override // j8.j
        public void a(View view, float f, float f2) {
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewImageHolder.this).h;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class b implements View.OnLongClickListener {
        public final /* synthetic */ LocalMedia a;

        public b(LocalMedia localMedia) {
            this.a = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewImageHolder.this).h;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public void c(View view) {
    }

    public void f(LocalMedia localMedia, int i, int i2) {
        if (PictureSelectionConfig.J0 != null) {
            String strD = localMedia.d();
            if (i == -1 && i2 == -1) {
                PictureSelectionConfig.J0.a(((RecyclerView.ViewHolder) this).itemView.getContext(), strD, ((BasePreviewHolder) this).g);
            } else {
                PictureSelectionConfig.J0.c(((RecyclerView.ViewHolder) this).itemView.getContext(), ((BasePreviewHolder) this).g, strD, i, i2);
            }
        }
    }

    public void g() {
        ((BasePreviewHolder) this).g.setOnViewTapListener(new a());
    }

    public void h(LocalMedia localMedia) {
        ((BasePreviewHolder) this).g.setOnLongClickListener(new b(localMedia));
    }

    public PreviewImageHolder(@NonNull View view) {
        super(view);
    }
}
