package com.mgs.carparking.widgets.cardbanner.adapter;

import android.view.View;
import android.widget.TextView;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.unity3d.ads.R;
import wh.p;

/* JADX INFO: compiled from: ViewHolder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ViewHolder extends BannerViewHolder {
    public RoundedImageView b;
    public TextView c;
    public TextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolder(View view) {
        super(view);
        p.g(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.item_img);
        p.e(viewFindViewById, "null cannot be cast to non-null type com.mgs.carparking.widgets.cardbanner.view.RoundedImageView");
        this.b = (RoundedImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.main_text);
        p.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.subtitle_text);
        p.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.d = (TextView) viewFindViewById3;
    }

    public final TextView b() {
        return this.c;
    }

    public final RoundedImageView c() {
        return this.b;
    }

    public final TextView d() {
        return this.d;
    }
}
