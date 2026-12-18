package com.luck.picture.lib.adapter.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;
import l8.c;
import l8.e;
import l8.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class BasePreviewHolder extends RecyclerView.ViewHolder {
    public final int b;
    public final int c;
    public final int d;
    public LocalMedia e;
    public final PictureSelectionConfig f;
    public PhotoView g;
    public a h;

    public interface a {
        void a(LocalMedia localMedia);

        void b(String str);

        void onBackPressed();
    }

    public abstract void c(View view);

    public abstract void f(LocalMedia localMedia, int i, int i2);

    public abstract void g();

    public abstract void h(LocalMedia localMedia);

    public void i() {
    }

    public void j() {
    }

    public void b(LocalMedia localMedia, int i) {
        this.e = localMedia;
        int[] iArrE = e(localMedia);
        int[] iArrB = c.b(iArrE[0], iArrE[1]);
        f(localMedia, iArrB[0], iArrB[1]);
        m(localMedia);
        k(localMedia);
        g();
        h(localMedia);
    }

    public void l(a aVar) {
        this.h = aVar;
    }

    public void m(LocalMedia localMedia) {
        if (this.f.L || this.b >= this.c || localMedia.B() <= 0 || localMedia.o() <= 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.g.getLayoutParams();
        layoutParams.width = this.b;
        layoutParams.height = this.d;
        layoutParams.gravity = 17;
    }

    public BasePreviewHolder(@NonNull View view) {
        super(view);
        this.f = PictureSelectionConfig.c();
        this.b = e.e(view.getContext());
        this.c = e.g(view.getContext());
        this.d = e.d(view.getContext());
        this.g = (PhotoView) view.findViewById(R.id.preview_image);
        c(view);
    }

    public static BasePreviewHolder d(ViewGroup viewGroup, int i, int i2) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
        if (i == 2) {
            return new PreviewVideoHolder(viewInflate);
        }
        if (i == 3) {
            return new PreviewAudioHolder(viewInflate);
        }
        return new PreviewImageHolder(viewInflate);
    }

    public int[] e(LocalMedia localMedia) {
        if (localMedia.E() && localMedia.i() > 0 && localMedia.h() > 0) {
            return new int[]{localMedia.i(), localMedia.h()};
        }
        return new int[]{localMedia.B(), localMedia.o()};
    }

    public void k(LocalMedia localMedia) {
        if (j.n(localMedia.B(), localMedia.o())) {
            this.g.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            this.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }
}
