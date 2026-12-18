package com.luck.picture.lib.adapter.holder;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.SelectMainStyle;
import l8.j;
import l8.q;
import x7.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ImageViewHolder extends BaseRecyclerMediaHolder {
    public final ImageView m;
    public final TextView n;

    public ImageViewHolder(View view, PictureSelectionConfig pictureSelectionConfig) {
        super(view, pictureSelectionConfig);
        this.n = (TextView) view.findViewById(R.id.tv_media_tag);
        ImageView imageView = (ImageView) view.findViewById(R.id.ivEditor);
        this.m = imageView;
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        int iL = selectMainStyleC.l();
        if (q.c(iL)) {
            imageView.setImageResource(iL);
        }
        int[] iArrK = selectMainStyleC.k();
        if (q.a(iArrK) && (imageView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) imageView.getLayoutParams()).removeRule(12);
            for (int i : iArrK) {
                ((RelativeLayout.LayoutParams) this.m.getLayoutParams()).addRule(i);
            }
        }
        int[] iArrV = selectMainStyleC.v();
        if (q.a(iArrV) && (this.n.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) this.n.getLayoutParams()).removeRule(21);
            ((RelativeLayout.LayoutParams) this.n.getLayoutParams()).removeRule(12);
            for (int i2 : iArrV) {
                ((RelativeLayout.LayoutParams) this.n.getLayoutParams()).addRule(i2);
            }
        }
        int iU = selectMainStyleC.u();
        if (q.c(iU)) {
            this.n.setBackgroundResource(iU);
        }
        int iX = selectMainStyleC.x();
        if (q.b(iX)) {
            this.n.setTextSize(iX);
        }
        int iW = selectMainStyleC.w();
        if (q.c(iW)) {
            this.n.setTextColor(iW);
        }
    }

    public void e(LocalMedia localMedia, int i) {
        super.e(localMedia, i);
        if (localMedia.F() && localMedia.E()) {
            this.m.setVisibility(0);
        } else {
            this.m.setVisibility(8);
        }
        this.n.setVisibility(0);
        if (d.f(localMedia.q())) {
            this.n.setText(((BaseRecyclerMediaHolder) this).e.getString(R.string.ps_gif_tag));
            return;
        }
        if (d.j(localMedia.q())) {
            this.n.setText(((BaseRecyclerMediaHolder) this).e.getString(R.string.ps_webp_tag));
        } else if (j.n(localMedia.B(), localMedia.o())) {
            this.n.setText(((BaseRecyclerMediaHolder) this).e.getString(R.string.ps_long_chart));
        } else {
            this.n.setVisibility(8);
        }
    }
}
