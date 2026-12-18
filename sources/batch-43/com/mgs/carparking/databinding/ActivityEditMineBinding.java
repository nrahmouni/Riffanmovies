package com.mgs.carparking.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.model.EDITMINEVIEWMODEL;
import com.mgs.carparking.widgets.CircularImageView;
import com.mgs.carparking.widgets.ClearableEditText;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class ActivityEditMineBinding extends ViewDataBinding {

    @NonNull
    public final ActionbarBackBinding a;

    @NonNull
    public final ClearableEditText b;

    @NonNull
    public final ClearableEditText c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ClearableEditText f42d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CircularImageView f43e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;

    @Bindable
    public EDITMINEVIEWMODEL j;

    public ActivityEditMineBinding(Object obj, View view, int i, ActionbarBackBinding actionbarBackBinding, ClearableEditText clearableEditText, ClearableEditText clearableEditText2, ClearableEditText clearableEditText3, CircularImageView circularImageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.a = actionbarBackBinding;
        this.b = clearableEditText;
        this.c = clearableEditText2;
        this.f42d = clearableEditText3;
        this.f43e = circularImageView;
        this.f = textView;
        this.g = textView2;
        this.h = textView3;
        this.i = textView4;
    }
}
