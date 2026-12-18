package com.mgs.carparking.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.model.HISTORYVIEWMODEL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class ActivityHistoryBinding extends ViewDataBinding {

    @NonNull
    public final ActionbarBackBinding a;

    @NonNull
    public final RecyclerView b;

    @Bindable
    public HISTORYVIEWMODEL c;

    public ActivityHistoryBinding(Object obj, View view, int i, ActionbarBackBinding actionbarBackBinding, RecyclerView recyclerView) {
        super(obj, view, i);
        this.a = actionbarBackBinding;
        this.b = recyclerView;
    }
}
