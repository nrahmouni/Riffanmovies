package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.TitleBarStyle;
import l8.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class PreviewTitleBar extends TitleBar {
    public PreviewTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreviewTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void d() {
        super.d();
        TitleBarStyle titleBarStyleD = PictureSelectionConfig.S0.d();
        if (q.c(titleBarStyleD.b())) {
            setBackgroundColor(titleBarStyleD.b());
        } else if (q.b(titleBarStyleD.e())) {
            setBackgroundColor(titleBarStyleD.e());
        }
        if (q.c(titleBarStyleD.c())) {
            ((TitleBar) this).b.setImageResource(titleBarStyleD.c());
        }
        ((TitleBar) this).a.setOnClickListener(null);
        ((TitleBar) this).h.setOnClickListener(null);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((TitleBar) this).a.getLayoutParams();
        layoutParams.removeRule(17);
        layoutParams.addRule(14);
        ((TitleBar) this).a.setBackgroundResource(R.drawable.ps_ic_trans_1px);
        ((TitleBar) this).f.setVisibility(8);
        ((TitleBar) this).c.setVisibility(8);
        ((TitleBar) this).h.setVisibility(8);
    }
}
