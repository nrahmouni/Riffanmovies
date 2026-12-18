package com.mgs.carparking.ui.homecontent.videodetail;

import android.content.Context;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import java.util.List;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class VarietyAdapter extends BindingRecyclerViewAdapter {
    public Context r;

    public VarietyAdapter(Context context) {
        this.r = context;
    }

    public void f(ViewDataBinding viewDataBinding, int i, int i2, int i3, Object obj) {
        super.f(viewDataBinding, i, i2, i3, obj);
        Glide.with(this.r).load(Integer.valueOf(R.drawable.ic_video_is_play)).into((ImageView) viewDataBinding.getRoot().findViewById(R.id.iv_is_play));
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        super.onBindViewHolder(viewHolder, i, list);
    }
}
