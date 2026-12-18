package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.model.EXTENSIONRECORDVIEWMODEL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class ActivityExtensionRecordBinding extends ViewDataBinding {

    @NonNull
    public final ActionbarBackBinding a;

    @NonNull
    public final TextView b;

    @Bindable
    public EXTENSIONRECORDVIEWMODEL c;

    public ActivityExtensionRecordBinding(Object obj, View view, int i, ActionbarBackBinding actionbarBackBinding, TextView textView) {
        super(obj, view, i);
        this.a = actionbarBackBinding;
        this.b = textView;
    }
}
