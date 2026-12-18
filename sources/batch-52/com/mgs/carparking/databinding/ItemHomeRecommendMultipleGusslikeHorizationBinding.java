package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.widgets.rv.SV_RV_inner;
import p9.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class ItemHomeRecommendMultipleGusslikeHorizationBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final SV_RV_inner b;

    @NonNull
    public final TextView c;

    @Bindable
    public s d;

    public ItemHomeRecommendMultipleGusslikeHorizationBinding(Object obj, View view, int i, LinearLayout linearLayout, SV_RV_inner sV_RV_inner, TextView textView) {
        super(obj, view, i);
        this.a = linearLayout;
        this.b = sV_RV_inner;
        this.c = textView;
    }
}
