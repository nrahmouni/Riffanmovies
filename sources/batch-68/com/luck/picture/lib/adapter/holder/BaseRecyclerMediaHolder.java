package com.luck.picture.lib.adapter.holder;

import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import c8.h;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.SelectMainStyle;
import l8.q;
import l8.s;
import z7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class BaseRecyclerMediaHolder extends RecyclerView.ViewHolder {
    public ImageView b;
    public TextView c;
    public View d;
    public Context e;
    public PictureSelectionConfig f;
    public boolean g;
    public boolean h;
    public ColorFilter i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorFilter f10j;
    public ColorFilter k;
    public PictureImageGridAdapter.b l;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseRecyclerMediaHolder.this.d.performClick();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ int b;

        public b(LocalMedia localMedia, int i) {
            this.a = localMedia;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iA;
            h hVar;
            if (this.a.H() || BaseRecyclerMediaHolder.this.l == null || (iA = BaseRecyclerMediaHolder.this.l.a(BaseRecyclerMediaHolder.this.c, this.b, this.a)) == -1) {
                return;
            }
            if (iA == 0) {
                BaseRecyclerMediaHolder baseRecyclerMediaHolder = BaseRecyclerMediaHolder.this;
                if (baseRecyclerMediaHolder.f.A0) {
                    h hVar2 = PictureSelectionConfig.m1;
                    if (hVar2 != null) {
                        hVar2.a(baseRecyclerMediaHolder.b, true);
                    } else {
                        l8.b.b(baseRecyclerMediaHolder.b);
                    }
                }
            } else if (iA == 1) {
                BaseRecyclerMediaHolder baseRecyclerMediaHolder2 = BaseRecyclerMediaHolder.this;
                if (baseRecyclerMediaHolder2.f.A0 && (hVar = PictureSelectionConfig.m1) != null) {
                    hVar.a(baseRecyclerMediaHolder2.b, false);
                }
            }
            BaseRecyclerMediaHolder baseRecyclerMediaHolder3 = BaseRecyclerMediaHolder.this;
            baseRecyclerMediaHolder3.k(baseRecyclerMediaHolder3.h(this.a));
        }
    }

    public class c implements View.OnLongClickListener {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (BaseRecyclerMediaHolder.this.l == null) {
                return false;
            }
            BaseRecyclerMediaHolder.this.l.d(view, this.a);
            return false;
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ int b;

        public d(LocalMedia localMedia, int i) {
            this.a = localMedia;
            this.b = i;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0046 */
        /* JADX WARN: Code duplicated, block: B:21:0x0052 */
        /* JADX WARN: Code duplicated, block: B:26:0x005f */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PictureSelectionConfig pictureSelectionConfig;
            if (this.a.H() || BaseRecyclerMediaHolder.this.l == null) {
                return;
            }
            boolean z = true;
            if ((!x7.d.h(this.a.q()) || !BaseRecyclerMediaHolder.this.f.H) && !BaseRecyclerMediaHolder.this.f.c) {
                if (x7.d.i(this.a.q())) {
                    PictureSelectionConfig pictureSelectionConfig2 = BaseRecyclerMediaHolder.this.f;
                    if (!pictureSelectionConfig2.I && pictureSelectionConfig2.j != 1) {
                        if (x7.d.d(this.a.q())) {
                            pictureSelectionConfig = BaseRecyclerMediaHolder.this.f;
                            if (!pictureSelectionConfig.J && pictureSelectionConfig.j != 1) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    }
                } else if (x7.d.d(this.a.q())) {
                    pictureSelectionConfig = BaseRecyclerMediaHolder.this.f;
                    if (!pictureSelectionConfig.J) {
                        z = false;
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                BaseRecyclerMediaHolder.this.l.c(BaseRecyclerMediaHolder.this.c, this.b, this.a);
            } else {
                BaseRecyclerMediaHolder.this.d.performClick();
            }
        }
    }

    public BaseRecyclerMediaHolder(@NonNull View view) {
        super(view);
    }

    public BaseRecyclerMediaHolder(@NonNull View view, PictureSelectionConfig pictureSelectionConfig) {
        int i;
        super(view);
        this.f = pictureSelectionConfig;
        Context context = view.getContext();
        this.e = context;
        this.i = q.g(context, R.color.ps_color_20);
        this.f10j = q.g(this.e, R.color.ps_color_80);
        this.k = q.g(this.e, R.color.ps_color_half_white);
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        this.g = selectMainStyleC.W();
        this.b = (ImageView) view.findViewById(R.id.ivPicture);
        this.c = (TextView) view.findViewById(R.id.tvCheck);
        this.d = view.findViewById(R.id.btnCheck);
        boolean z = true;
        if (pictureSelectionConfig.j == 1 && pictureSelectionConfig.c) {
            this.c.setVisibility(8);
            this.d.setVisibility(8);
        } else {
            this.c.setVisibility(0);
            this.d.setVisibility(0);
        }
        if (pictureSelectionConfig.c || ((i = pictureSelectionConfig.j) != 1 && i != 2)) {
            z = false;
        }
        this.h = z;
        int iT = selectMainStyleC.t();
        if (q.b(iT)) {
            this.c.setTextSize(iT);
        }
        int iS = selectMainStyleC.s();
        if (q.c(iS)) {
            this.c.setTextColor(iS);
        }
        int iG = selectMainStyleC.G();
        if (q.c(iG)) {
            this.c.setBackgroundResource(iG);
        }
        int[] iArrR = selectMainStyleC.r();
        if (q.a(iArrR)) {
            if (this.c.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).removeRule(21);
                for (int i3 : iArrR) {
                    ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).addRule(i3);
                }
            }
            if (this.d.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.d.getLayoutParams()).removeRule(21);
                for (int i4 : iArrR) {
                    ((RelativeLayout.LayoutParams) this.d.getLayoutParams()).addRule(i4);
                }
            }
            int iQ = selectMainStyleC.q();
            if (q.b(iQ)) {
                ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
                layoutParams.width = iQ;
                layoutParams.height = iQ;
            }
        }
    }

    public void i(String str) {
        f fVar = PictureSelectionConfig.J0;
        if (fVar != null) {
            fVar.f(this.b.getContext(), str, this.b);
        }
    }

    public final void j(LocalMedia localMedia) {
        this.c.setText("");
        for (int i = 0; i < g8.a.l(); i++) {
            LocalMedia localMedia2 = (LocalMedia) g8.a.n().get(i);
            if (TextUtils.equals(localMedia2.u(), localMedia.u()) || localMedia2.p() == localMedia.p()) {
                localMedia.j0(localMedia2.r());
                localMedia2.o0(localMedia.v());
                this.c.setText(s.g(Integer.valueOf(localMedia.r())));
            }
        }
    }

    public final void k(boolean z) {
        if (this.c.isSelected() != z) {
            this.c.setSelected(z);
        }
        if (this.f.c) {
            this.b.setColorFilter(this.i);
        } else {
            this.b.setColorFilter(z ? this.f10j : this.i);
        }
    }

    public void l(PictureImageGridAdapter.b bVar) {
        this.l = bVar;
    }

    public static BaseRecyclerMediaHolder g(ViewGroup viewGroup, int i, int i3, PictureSelectionConfig pictureSelectionConfig) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i3, viewGroup, false);
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return new ImageViewHolder(viewInflate, pictureSelectionConfig);
                }
                return new AudioViewHolder(viewInflate, pictureSelectionConfig);
            }
            return new VideoViewHolder(viewInflate, pictureSelectionConfig);
        }
        return new CameraViewHolder(viewInflate);
    }

    public void e(LocalMedia localMedia, int i) {
        localMedia.m = getAbsoluteAdapterPosition();
        k(h(localMedia));
        if (this.g) {
            j(localMedia);
        }
        if (this.h && this.f.g0) {
            f(localMedia);
        }
        String strU = localMedia.u();
        if (localMedia.F()) {
            strU = localMedia.k();
        }
        i(strU);
        this.c.setOnClickListener(new a());
        this.d.setOnClickListener(new b(localMedia, i));
        ((RecyclerView.ViewHolder) this).itemView.setOnLongClickListener(new c(i));
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new d(localMedia, i));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025 */
    /* JADX WARN: Code duplicated, block: B:39:0x0077 */
    public final void f(LocalMedia localMedia) {
        boolean z;
        if (g8.a.l() > 0 && !g8.a.n().contains(localMedia)) {
            PictureSelectionConfig pictureSelectionConfig = this.f;
            int i = Integer.MAX_VALUE;
            if (pictureSelectionConfig.P) {
                if (pictureSelectionConfig.j == 1) {
                    z = false;
                } else {
                    z = false;
                }
            } else if (x7.d.i(g8.a.o())) {
                PictureSelectionConfig pictureSelectionConfig2 = this.f;
                if (pictureSelectionConfig2.j != 1) {
                    int i3 = pictureSelectionConfig2.m;
                    if (i3 > 0) {
                        i = i3;
                    } else {
                        i = pictureSelectionConfig2.k;
                    }
                }
                if (g8.a.l() == i || x7.d.h(localMedia.q())) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                PictureSelectionConfig pictureSelectionConfig3 = this.f;
                if (pictureSelectionConfig3.j != 1) {
                    i = pictureSelectionConfig3.k;
                }
                if (g8.a.l() == i || x7.d.i(localMedia.q())) {
                    z = true;
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            this.b.setColorFilter(this.k);
            localMedia.h0(true);
        } else {
            localMedia.h0(false);
        }
    }

    public final boolean h(LocalMedia localMedia) {
        LocalMedia localMediaF;
        boolean zContains = g8.a.n().contains(localMedia);
        if (zContains && (localMediaF = localMedia.f()) != null && localMediaF.F()) {
            localMedia.Z(localMediaF.k());
            localMedia.Y(!TextUtils.isEmpty(localMediaF.k()));
            localMedia.c0(localMediaF.F());
        }
        return zContains;
    }
}
