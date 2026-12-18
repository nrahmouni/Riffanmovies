package com.mgs.carparking.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.model.CATEGORYVIEWMODEL;
import com.mgs.carparking.widgets.viewpager.SuperViewPager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class FragmentCategoryBinding extends ViewDataBinding {

    @NonNull
    public final TabLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final SuperViewPager c;

    @Bindable
    public CATEGORYVIEWMODEL d;

    public FragmentCategoryBinding(Object obj, View view, int i, TabLayout tabLayout, View view2, SuperViewPager superViewPager) {
        super(obj, view, i);
        this.a = tabLayout;
        this.b = view2;
        this.c = superViewPager;
    }
}
