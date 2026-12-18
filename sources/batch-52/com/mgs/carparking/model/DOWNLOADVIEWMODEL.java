package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import i9.u;
import i9.v;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DOWNLOADVIEWMODEL extends ToolbarViewModel<z8.a> {
    public ObservableField<String> n;
    public ObservableField<String> o;
    public ObservableField<Boolean> p;
    public ObservableField<Boolean> q;
    public ObservableBoolean r;
    public ObservableBoolean s;
    public SingleLiveEvent<Void> t;
    public SingleLiveEvent<Void> u;
    public b v;
    public b w;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        if (this.r.get()) {
            this.n.set(r.a().getResources().getString(R.string.str_edit));
            this.r.set(false);
        } else {
            this.n.set(r.a().getResources().getString(R.string.text_cannel));
            this.r.set(true);
        }
        this.t.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        if (this.s.get()) {
            this.o.set(r.a().getResources().getString(R.string.str_edit));
            this.s.set(false);
        } else {
            this.o.set(r.a().getResources().getString(R.string.text_cannel));
            this.s.set(true);
        }
        this.u.call();
    }

    public DOWNLOADVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.n = new ObservableField<>(r.a().getResources().getString(R.string.str_edit));
        this.o = new ObservableField<>(r.a().getResources().getString(R.string.str_edit));
        this.p = new ObservableField<>(Boolean.TRUE);
        this.q = new ObservableField<>(Boolean.FALSE);
        this.r = new ObservableBoolean(false);
        this.s = new ObservableBoolean(false);
        this.t = new SingleLiveEvent<>();
        this.u = new SingleLiveEvent<>();
        this.v = new b(new u(this));
        this.w = new b(new v(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.text_mine_download));
    }
}
