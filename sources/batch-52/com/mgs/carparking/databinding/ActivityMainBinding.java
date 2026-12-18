package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.model.MAINVIEWMODEL;
import com.mgs.carparking.widgets.tab.TabLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class ActivityMainBinding extends ViewDataBinding {

    @NonNull
    public final ImageView a;

    @NonNull
    public final FrameLayout b;

    @NonNull
    public final TabLayout c;

    @Bindable
    public MAINVIEWMODEL d;

    public ActivityMainBinding(Object obj, View view, int i, ImageView imageView, FrameLayout frameLayout, TabLayout tabLayout) {
        super(obj, view, i);
        this.a = imageView;
        this.b = frameLayout;
        this.c = tabLayout;
    }
}
