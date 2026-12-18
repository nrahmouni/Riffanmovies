package com.mgs.carparking.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.widgets.BannerView;
import p9.m0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class ItemHomeRecommendMultipleSlideBinding extends ViewDataBinding {

    @NonNull
    public final BannerView a;

    @Bindable
    public m0 b;

    public ItemHomeRecommendMultipleSlideBinding(Object obj, View view, int i, BannerView bannerView) {
        super(obj, view, i);
        this.a = bannerView;
    }
}
