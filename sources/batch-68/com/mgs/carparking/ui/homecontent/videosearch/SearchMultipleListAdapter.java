package com.mgs.carparking.ui.homecontent.videosearch;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import da.b;
import i9.m2;
import java.util.List;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;
import mj.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class SearchMultipleListAdapter<T extends e> extends BindingRecyclerViewAdapter<T> {
    public Context r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Activity f28s;

    public SearchMultipleListAdapter(Context context, Activity activity) {
        this.r = context;
        this.f28s = activity;
    }

    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public void f(ViewDataBinding viewDataBinding, int i, int i3, int i4, T t) {
        super.f(viewDataBinding, i, i3, i4, t);
        Object objA = t.a();
        if (!"TYPE_SEARCH_VIDEO_MOVIE".equals(objA) && !"TYPE_SEARCH_VIDEO_TV".equals(objA) && !"TYPE_SEARCH_VIDEO_VARIETY".equals(objA) && !"TYPE_SEARCH_VIDEO_COMIC".equals(objA) && "TYPE_HOME_VIDEO_ADS".equals(objA) && (t instanceof m2)) {
            FrameLayout frameLayout = (FrameLayout) viewDataBinding.getRoot().findViewById(R.id.layout_adView);
            if (AppApplication.adInfoEntry.getAd_position_20() != null && AppApplication.adInfoEntry.getAd_position_20().size() > 0 && AppApplication.adInfoEntry.getAd_position_20() != null && AppApplication.adInfoEntry.getAd_position_20().size() > 0) {
                b.u(this.f28s, frameLayout, AppApplication.adInfoEntry.getAd_position_20());
            }
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        super.onBindViewHolder(viewHolder, i, list);
    }
}
