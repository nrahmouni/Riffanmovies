package com.mgs.carparking.ui.mine.collection;

import ak.r;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.mgs.carparking.netbean.VideoCollectionBeanEntry;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.vungle.mediation.R;
import f9.d;
import w9.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class CollectionViewHolder extends RecyclerView.ViewHolder implements d<a, VideoCollectionBeanEntry, Integer>, View.OnClickListener {
    public View b;
    public a c;
    public Integer d;
    public RoundedImageView e;
    public ImageView f;
    public TextView g;
    public VideoCollectionBeanEntry h;

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void a(a aVar, VideoCollectionBeanEntry videoCollectionBeanEntry, Integer num) {
        this.c = aVar;
        this.d = num;
        if (videoCollectionBeanEntry != null) {
            this.h = videoCollectionBeanEntry;
            c(aVar, videoCollectionBeanEntry);
        }
    }

    public void c(a aVar, VideoCollectionBeanEntry videoCollectionBeanEntry) {
        if (videoCollectionBeanEntry == null) {
            return;
        }
        a aVar2 = this.c;
        if (aVar2 != null) {
            this.f.setVisibility(aVar2.b() ? 0 : 8);
        }
        this.f.setImageDrawable(this.c.g(String.valueOf(videoCollectionBeanEntry.getId())) ? ContextCompat.getDrawable(r.a(), R.drawable.ic_mine_history_selector) : ContextCompat.getDrawable(r.a(), R.drawable.ic_feedback_item_unselector));
        this.f.setOnClickListener(this);
        Glide.with(this.b.getContext()).load(videoCollectionBeanEntry.getVod_pic()).into(this.e);
        this.e.setOnClickListener(this);
        this.g.setText(videoCollectionBeanEntry.getVod_name());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        a aVar2;
        if (view == this.e && (aVar2 = this.c) != null) {
            aVar2.d(String.valueOf(this.h.getId()), this.d.intValue());
        }
        if (view != this.f || (aVar = this.c) == null) {
            return;
        }
        aVar.f(String.valueOf(this.h.getId()), this.d.intValue());
    }

    public CollectionViewHolder(View view) {
        super(view);
        this.b = view;
        this.e = (RoundedImageView) view.findViewById(R.id.item_img);
        this.f = (ImageView) view.findViewById(R.id.box_count);
        this.g = (TextView) view.findViewById(R.id.tv_name);
    }
}
