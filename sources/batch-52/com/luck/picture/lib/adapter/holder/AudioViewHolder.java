package com.luck.picture.lib.adapter.holder;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.SelectMainStyle;
import l8.d;
import l8.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class AudioViewHolder extends BaseRecyclerMediaHolder {
    public final TextView m;

    public void i(String str) {
        ((BaseRecyclerMediaHolder) this).b.setImageResource(R.drawable.ps_audio_placeholder);
    }

    public AudioViewHolder(@NonNull View view, PictureSelectionConfig pictureSelectionConfig) {
        super(view, pictureSelectionConfig);
        TextView textView = (TextView) view.findViewById(R.id.tv_duration);
        this.m = textView;
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        int iG = selectMainStyleC.g();
        if (q.c(iG)) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(iG, 0, 0, 0);
        }
        int iJ = selectMainStyleC.j();
        if (q.b(iJ)) {
            textView.setTextSize(iJ);
        }
        int i = selectMainStyleC.i();
        if (q.c(i)) {
            textView.setTextColor(i);
        }
        int iF = selectMainStyleC.f();
        if (q.c(iF)) {
            textView.setBackgroundResource(iF);
        }
        int[] iArrH = selectMainStyleC.h();
        if (q.a(iArrH) && (textView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) textView.getLayoutParams()).removeRule(12);
            for (int i2 : iArrH) {
                ((RelativeLayout.LayoutParams) this.m.getLayoutParams()).addRule(i2);
            }
        }
    }

    public void e(LocalMedia localMedia, int i) {
        super.e(localMedia, i);
        this.m.setText(d.b(localMedia.m()));
    }
}
