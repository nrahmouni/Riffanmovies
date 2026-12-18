package com.luck.picture.lib.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import c8.q;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import j8.j;
import z7.g;
import z7.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PreviewVideoHolder extends BasePreviewHolder {
    public ImageView i;
    public ProgressBar j;
    public View k;
    public boolean l;
    public final q m;

    public class a implements j {
        public a() {
        }

        public void a(View view, float f, float f2) {
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewVideoHolder.this).h;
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
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewVideoHolder.this).h;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewVideoHolder previewVideoHolder = PreviewVideoHolder.this;
            if (((BasePreviewHolder) previewVideoHolder).f.F0) {
                previewVideoHolder.q();
            } else {
                previewVideoHolder.x();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewVideoHolder previewVideoHolder = PreviewVideoHolder.this;
            if (((BasePreviewHolder) previewVideoHolder).f.F0) {
                previewVideoHolder.q();
                return;
            }
            BasePreviewHolder.a aVar = ((BasePreviewHolder) previewVideoHolder).h;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class e implements q {
        public e() {
        }

        public void a() {
            PreviewVideoHolder.this.v();
        }

        public void b() {
            PreviewVideoHolder.this.u();
        }

        public void onPlayerError() {
            PreviewVideoHolder.this.u();
        }
    }

    public void c(View view) {
    }

    public final void u() {
        this.l = false;
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        ((BasePreviewHolder) this).g.setVisibility(0);
        this.k.setVisibility(8);
        BasePreviewHolder.a aVar = ((BasePreviewHolder) this).h;
        if (aVar != null) {
            aVar.b(null);
        }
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

    public void i() {
        k kVar = PictureSelectionConfig.R0;
        if (kVar != null) {
            kVar.d(this.k);
            PictureSelectionConfig.R0.h(this.m);
        }
    }

    public void j() {
        k kVar = PictureSelectionConfig.R0;
        if (kVar != null) {
            kVar.i(this.k);
            PictureSelectionConfig.R0.a(this.m);
        }
        u();
    }

    public final void q() {
        if (!this.l) {
            x();
        } else if (r()) {
            s();
        } else {
            t();
        }
    }

    public boolean r() {
        k kVar = PictureSelectionConfig.R0;
        return kVar != null && kVar.e(this.k);
    }

    public final void s() {
        this.i.setVisibility(0);
        k kVar = PictureSelectionConfig.R0;
        if (kVar != null) {
            kVar.j(this.k);
        }
    }

    public final void t() {
        this.i.setVisibility(8);
        k kVar = PictureSelectionConfig.R0;
        if (kVar != null) {
            kVar.g(this.k);
        }
    }

    public final void v() {
        this.j.setVisibility(8);
        this.i.setVisibility(8);
        ((BasePreviewHolder) this).g.setVisibility(8);
        this.k.setVisibility(0);
    }

    public void w() {
        k kVar = PictureSelectionConfig.R0;
        if (kVar != null) {
            kVar.a(this.m);
            PictureSelectionConfig.R0.b(this.k);
        }
    }

    public void x() {
        if (this.k == null) {
            throw new NullPointerException("VideoPlayer cannot be empty,Please implement " + k.class);
        }
        if (PictureSelectionConfig.R0 != null) {
            this.j.setVisibility(0);
            this.i.setVisibility(8);
            ((BasePreviewHolder) this).h.b(((BasePreviewHolder) this).e.n());
            this.l = true;
            PictureSelectionConfig.R0.c(this.k, ((BasePreviewHolder) this).e);
        }
    }

    public PreviewVideoHolder(@NonNull View view) {
        int i;
        super(view);
        this.l = false;
        this.m = new e();
        this.i = (ImageView) view.findViewById(R$id.iv_play_video);
        this.j = (ProgressBar) view.findViewById(R$id.progress);
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        ImageView imageView = this.i;
        if (pictureSelectionConfigC.L) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        if (PictureSelectionConfig.R0 == null) {
            PictureSelectionConfig.R0 = new g();
        }
        View viewF = PictureSelectionConfig.R0.f(view.getContext());
        this.k = viewF;
        if (viewF != null) {
            if (viewF.getLayoutParams() == null) {
                this.k.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.indexOfChild(this.k) != -1) {
                viewGroup.removeView(this.k);
            }
            viewGroup.addView(this.k, 0);
            this.k.setVisibility(8);
            return;
        }
        throw new NullPointerException("onCreateVideoPlayer cannot be empty,Please implement " + k.class);
    }

    public void b(LocalMedia localMedia, int i) {
        super.b(localMedia, i);
        m(localMedia);
        this.i.setOnClickListener(new c());
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new d());
    }

    public void m(LocalMedia localMedia) {
        super.m(localMedia);
        if (!((BasePreviewHolder) this).f.L && ((BasePreviewHolder) this).b < ((BasePreviewHolder) this).c) {
            ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = ((BasePreviewHolder) this).b;
                layoutParams2.height = ((BasePreviewHolder) this).d;
                layoutParams2.gravity = 17;
                return;
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams3.width = ((BasePreviewHolder) this).b;
                layoutParams3.height = ((BasePreviewHolder) this).d;
                layoutParams3.addRule(13);
                return;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams4.width = ((BasePreviewHolder) this).b;
                layoutParams4.height = ((BasePreviewHolder) this).d;
                layoutParams4.gravity = 17;
                return;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams5).width = ((BasePreviewHolder) this).b;
                ((ViewGroup.MarginLayoutParams) layoutParams5).height = ((BasePreviewHolder) this).d;
                layoutParams5.topToTop = 0;
                layoutParams5.bottomToBottom = 0;
            }
        }
    }
}
