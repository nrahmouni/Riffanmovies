package com.mgs.carparking.databinding;

import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.libutils.statusbar.StatusBarHeightView;
import com.mgs.carparking.model.SPIELVIEWMODEL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class FragmentSpielBinding extends ViewDataBinding {

    @NonNull
    public final StatusBarHeightView a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final ProgressBar c;

    @NonNull
    public final WebView d;

    @Bindable
    public SPIELVIEWMODEL e;

    public FragmentSpielBinding(Object obj, View view, int i, StatusBarHeightView statusBarHeightView, ImageView imageView, ProgressBar progressBar, WebView webView) {
        super(obj, view, i);
        this.a = statusBarHeightView;
        this.b = imageView;
        this.c = progressBar;
        this.d = webView;
    }
}
