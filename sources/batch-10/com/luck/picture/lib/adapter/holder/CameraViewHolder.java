package com.luck.picture.lib.adapter.holder;

import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.SelectMainStyle;
import l8.q;
import x7.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class CameraViewHolder extends BaseRecyclerMediaHolder {
    public CameraViewHolder(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.tvCamera);
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        int iA = selectMainStyleC.a();
        if (q.c(iA)) {
            textView.setBackgroundColor(iA);
        }
        int iB = selectMainStyleC.b();
        if (q.c(iB)) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, iB, 0, 0);
        }
        String strC = selectMainStyleC.c();
        if (q.f(strC)) {
            textView.setText(strC);
        } else if (PictureSelectionConfig.c().a == e.b()) {
            textView.setText(view.getContext().getString(R.string.ps_tape));
        }
        int iE = selectMainStyleC.e();
        if (q.b(iE)) {
            textView.setTextSize(iE);
        }
        int iD = selectMainStyleC.d();
        if (q.c(iD)) {
            textView.setTextColor(iD);
        }
    }
}
