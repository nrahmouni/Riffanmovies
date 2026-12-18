package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListAdapter;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import com.mgs.carparking.widgets.FeedRootRecyclerView;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class FragmentHomeRecommendMultipleListBinding extends ViewDataBinding {

    @NonNull
    public final WaterDropHeader a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final FeedRootRecyclerView d;

    @NonNull
    public final TextView e;

    @Bindable
    public HomeRecommendMultipleListViewModel f;

    @Bindable
    public HomeRecommendMultipleListAdapter g;

    public FragmentHomeRecommendMultipleListBinding(Object obj, View view, int i, WaterDropHeader waterDropHeader, ImageView imageView, SmartRefreshLayout smartRefreshLayout, FeedRootRecyclerView feedRootRecyclerView, TextView textView) {
        super(obj, view, i);
        this.a = waterDropHeader;
        this.b = imageView;
        this.c = smartRefreshLayout;
        this.d = feedRootRecyclerView;
        this.e = textView;
    }
}
