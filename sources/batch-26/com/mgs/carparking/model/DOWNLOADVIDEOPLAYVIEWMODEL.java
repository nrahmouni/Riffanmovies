package com.mgs.carparking.model;

import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import me.goldze.mvvmhabit.base.BaseViewModel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DOWNLOADVIDEOPLAYVIEWMODEL extends BaseViewModel<z8.a> {
    public ObservableField<Drawable> e;
    public ObservableField<Boolean> f;

    public DOWNLOADVIDEOPLAYVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = new ObservableField<>();
        this.f = new ObservableField<>(Boolean.FALSE);
    }
}
