package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.ui.homecontent.HomeContentListViewModel;
import com.mgs.carparking.util.DotView;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.mgs.carparking.widgets.cardbanner.CardBanner;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class FragmentHomeContentListBinding extends ViewDataBinding {

    @NonNull
    public final DotView a;

    @NonNull
    public final WaterDropHeader b;

    @NonNull
    public final CardBanner c;

    @NonNull
    public final ImageView d;

    @NonNull
    public final SmartRefreshLayout e;

    @NonNull
    public final RecyclerView f;

    @NonNull
    public final TextView g;

    @Bindable
    public HomeContentListViewModel h;

    public FragmentHomeContentListBinding(Object obj, View view, int i, DotView dotView, WaterDropHeader waterDropHeader, CardBanner cardBanner, ImageView imageView, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i);
        this.a = dotView;
        this.b = waterDropHeader;
        this.c = cardBanner;
        this.d = imageView;
        this.e = smartRefreshLayout;
        this.f = recyclerView;
        this.g = textView;
    }
}
