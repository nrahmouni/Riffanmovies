package com.mgs.carparking.ui.toolbar;

import ak.r;
import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.vungle.mediation.R;
import me.goldze.mvvmhabit.base.BaseViewModel;
import oj.b;
import sj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ToolbarViewModel<M extends a> extends BaseViewModel<M> {
    public ObservableField<String> e;
    public ObservableField<String> f;
    public ObservableField<String> g;
    public ObservableBoolean h;
    public ObservableBoolean i;
    public ObservableField<Drawable> j;
    public b k;
    public b l;
    public ToolbarViewModel m;

    public ToolbarViewModel(@NonNull Application application) {
        super(application);
        this.e = new ObservableField<>("");
        this.f = new ObservableField<>("");
        this.g = new ObservableField<>(r.a().getResources().getString(R.string.str_edit));
        this.h = new ObservableBoolean(false);
        this.i = new ObservableBoolean(true);
        this.j = new ObservableField<>();
        this.k = new b(new ba.a(this));
        this.l = new b(new ba.b(this));
        this.m = this;
    }

    public void m() {
    }

    public void l() {
        g();
    }

    public ToolbarViewModel(@NonNull Application application, M m) {
        super(application, m);
        this.e = new ObservableField<>("");
        this.f = new ObservableField<>("");
        this.g = new ObservableField<>(r.a().getResources().getString(R.string.str_edit));
        this.h = new ObservableBoolean(false);
        this.i = new ObservableBoolean(true);
        this.j = new ObservableField<>();
        this.k = new b(new ba.a(this));
        this.l = new b(new ba.b(this));
        this.m = this;
    }
}
