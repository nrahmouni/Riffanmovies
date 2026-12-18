package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.widgets.cardbanner.view.StraightImageView;
import i9.h2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class ItemHomeSearchHotSearchBinding extends ViewDataBinding {

    @NonNull
    public final StraightImageView a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    @Bindable
    public h2 e;

    public ItemHomeSearchHotSearchBinding(Object obj, View view, int i, StraightImageView straightImageView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.a = straightImageView;
        this.b = linearLayout;
        this.c = textView;
        this.d = textView2;
    }
}
