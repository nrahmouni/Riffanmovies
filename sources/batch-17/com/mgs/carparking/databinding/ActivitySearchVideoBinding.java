package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.model.SEARCHCONTENTVIDEOVIEWMODEL;
import com.mgs.carparking.widgets.ClearableEditText;
import com.mgs.carparking.widgets.FlowLayout2;
import com.mgs.carparking.widgets.MaxLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class ActivitySearchVideoBinding extends ViewDataBinding {

    @NonNull
    public final ClearableEditText a;

    @NonNull
    public final FlowLayout2 b;

    @NonNull
    public final MaxLayout c;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final TabLayout e;

    @NonNull
    public final ViewPager f;

    @Bindable
    public SEARCHCONTENTVIDEOVIEWMODEL g;

    public ActivitySearchVideoBinding(Object obj, View view, int i, ClearableEditText clearableEditText, FlowLayout2 flowLayout2, MaxLayout maxLayout, LinearLayout linearLayout, TabLayout tabLayout, ViewPager viewPager) {
        super(obj, view, i);
        this.a = clearableEditText;
        this.b = flowLayout2;
        this.c = maxLayout;
        this.d = linearLayout;
        this.e = tabLayout;
        this.f = viewPager;
    }
}
