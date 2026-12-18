package com.mgs.carparking.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.widgets.CircularImageView;
import i9.l1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class ItemExtensionRecordBinding extends ViewDataBinding {

    @NonNull
    public final CircularImageView a;

    @Bindable
    public l1 b;

    public ItemExtensionRecordBinding(Object obj, View view, int i, CircularImageView circularImageView) {
        super(obj, view, i);
        this.a = circularImageView;
    }
}
