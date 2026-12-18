package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class PopLayoutVideoCommentItemBinding extends ViewDataBinding {

    @NonNull
    public final TextView a;

    @Bindable
    public VIDEOPLAYDETAILVIEWMODEL b;

    public abstract void a(@Nullable VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel);

    public PopLayoutVideoCommentItemBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.a = textView;
    }
}
