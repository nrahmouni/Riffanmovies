package com.mgs.carparking.ui.homecontent.more;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import da.b;
import f9.d;
import o9.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class VideoMoreAdsViewHolder extends RecyclerView.ViewHolder implements d<a, Object, Integer>, View.OnClickListener {
    public View b;
    public a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f69d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f70e;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // f9.d
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void a(a aVar, Object obj, Integer num) {
        this.c = aVar;
        this.f69d = num;
        c(aVar, obj);
    }

    public void c(a aVar, Object obj) {
        if (AppApplication.adInfoEntry.getAd_position_17() == null || AppApplication.adInfoEntry.getAd_position_17().size() <= 0 || AppApplication.adInfoEntry.getAd_position_17() == null || AppApplication.adInfoEntry.getAd_position_17().size() <= 0) {
            return;
        }
        b.q((Activity) this.b.getContext(), this.f70e, AppApplication.adInfoEntry.getAd_position_17());
    }

    public VideoMoreAdsViewHolder(View view) {
        super(view);
        this.b = view;
        this.f70e = (FrameLayout) view.findViewById(R.id.layout_adView);
        this.b.setOnClickListener(this);
    }
}
