package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import com.mgs.carparking.ui.web.WebActivity;
import com.safedk.android.utils.Logger;
import da.l0;
import da.y;
import i9.a5;
import i9.b5;
import i9.c5;
import i9.d5;
import i9.g5;
import i9.h5;
import i9.i5;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class SETTINGVIEWMODEL extends ToolbarViewModel<z8.a> {
    public SingleLiveEvent<Boolean> A;
    public SingleLiveEvent<Boolean> B;
    public b C;
    public b D;
    public b E;
    public b F;
    public ObservableField<String> n;
    public SingleLiveEvent<Void> o;
    public SingleLiveEvent<Void> p;
    public ObservableField<String> q;
    public SingleLiveEvent<Void> r;
    public SingleLiveEvent<Void> s;
    public ObservableField<Boolean> t;
    public b u;
    public b v;
    public b w;
    public b x;
    public b y;
    public b z;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.p.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        Bundle bundle = new Bundle();
        bundle.putString("web_title", r.a().getResources().getString(R.string.text_mine_privacy));
        bundle.putString("web_url", l0.Y());
        startActivity(WebActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.esmoviecine.movie_es"));
        intent.setPackage("com.android.vending");
        intent.addFlags(268435456);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getApplication(), intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        this.A.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        this.A.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.B.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.B.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.o.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.r.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        this.s.call();
    }

    public SETTINGVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.n = new ObservableField<>();
        this.o = new SingleLiveEvent<>();
        this.p = new SingleLiveEvent<>();
        this.q = new ObservableField<>();
        this.r = new SingleLiveEvent<>();
        this.s = new SingleLiveEvent<>();
        Boolean bool = Boolean.FALSE;
        this.t = new ObservableField<>(bool);
        this.u = new b(new oj.a() { // from class: i9.z4
            public final void call() {
                this.a.x();
            }
        });
        this.v = new b(new a5(this));
        this.w = new b(new b5(this));
        this.x = new b(new c5(this));
        this.y = new b(new d5(this));
        this.z = new b(new oj.a() { // from class: i9.e5
            public final void call() {
                this.a.C();
            }
        });
        this.A = new SingleLiveEvent<>();
        this.B = new SingleLiveEvent<>();
        this.C = new b(new oj.a() { // from class: i9.f5
            public final void call() {
                this.a.D();
            }
        });
        this.D = new b(new g5(this));
        this.E = new b(new h5(this));
        this.F = new b(new i5(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.text_mine_setting));
        this.n.set(r.a().getResources().getString(R.string.str_now_version) + " " + y.a(application));
        if (l0.z() > 0) {
            this.t.set(Boolean.TRUE);
        } else {
            this.t.set(bool);
        }
    }
}
