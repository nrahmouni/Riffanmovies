package com.mgs.carparking.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.model.DOWNLOADCOMPLETESECONDVIEWMODEL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class ActivityDownloadCompleteSecondBinding extends ViewDataBinding {

    @NonNull
    public final ActionbarBackBinding a;

    @Bindable
    public DOWNLOADCOMPLETESECONDVIEWMODEL b;

    public ActivityDownloadCompleteSecondBinding(Object obj, View view, int i, ActionbarBackBinding actionbarBackBinding) {
        super(obj, view, i);
        this.a = actionbarBackBinding;
    }
}
