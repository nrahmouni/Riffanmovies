package com.mgs.carparking.model;

import ak.o;
import ak.p;
import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RegisterEntity;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import da.c;
import da.e;
import da.l0;
import fg.u;
import i9.l;
import i9.m4;
import i9.n4;
import i9.o4;
import i9.p4;
import j9.c0;
import java.util.HashMap;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class REGISTERVIEWMODEL extends ToolbarViewModel<z8.a> {
    public SingleLiveEvent<Void> n;
    public SingleLiveEvent<Void> o;
    public ObservableField<String> p;
    public ObservableField<String> q;
    public ObservableField<String> r;
    public SingleLiveEvent<Void> s;
    public b t;
    public b u;
    public b v;
    public b w;

    public class a implements u<BaseResponse<RegisterEntity>> {
        public void onSubscribe(jg.b bVar) {
        }

        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<RegisterEntity> baseResponse) {
            REGISTERVIEWMODEL.this.c();
            if (!baseResponse.isOk()) {
                p.b(baseResponse.getMessage());
                return;
            }
            if (baseResponse.getResult() != null) {
                if (((RegisterEntity) baseResponse.getResult()).getUser_id() > 0) {
                    l0.X0(((RegisterEntity) baseResponse.getResult()).getUser_id());
                }
                if (!o.b(((RegisterEntity) baseResponse.getResult()).getAccount())) {
                    l0.Z0(((RegisterEntity) baseResponse.getResult()).getAccount());
                }
                if (!o.b(((RegisterEntity) baseResponse.getResult()).getNickname())) {
                    l0.a1(((RegisterEntity) baseResponse.getResult()).getNickname());
                }
                if (!o.b(((RegisterEntity) baseResponse.getResult()).getHead_img())) {
                    l0.W0(((RegisterEntity) baseResponse.getResult()).getHead_img());
                }
                if (!o.b(((RegisterEntity) baseResponse.getResult()).getToken())) {
                    l0.U0(((RegisterEntity) baseResponse.getResult()).getToken());
                }
                l0.F0(1);
                l0.u0("");
                c.f("");
                nj.a.a().b(new c0());
                REGISTERVIEWMODEL.this.d();
            }
        }

        public void onError(Throwable th) {
            REGISTERVIEWMODEL.this.c();
            p.b(r.a().getResources().getString(R.string.str_register_fail));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        this.n.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.o.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.s.call();
    }

    public void v() {
        if (o.b((CharSequence) this.p.get())) {
            p.b(r.a().getResources().getString(R.string.str_login_no_account));
            return;
        }
        if (o.b((CharSequence) this.q.get()) || o.b((CharSequence) this.r.get())) {
            p.b(r.a().getResources().getString(R.string.str_login_no_password));
            return;
        }
        if (((String) this.p.get()).length() < 6) {
            p.b(r.a().getResources().getString(R.string.str_login_account_not6));
            return;
        }
        if (((String) this.q.get()).length() < 6) {
            p.b(r.a().getResources().getString(R.string.str_login_password_not6));
            return;
        }
        if (!e.s((String) this.p.get())) {
            p.b(r.a().getResources().getString(R.string.str_login_account_type_err));
            return;
        }
        if (!e.s((String) this.q.get())) {
            p.b(r.a().getResources().getString(R.string.str_login_password_type_err));
            return;
        }
        if (!((String) this.q.get()).equals(this.r.get())) {
            p.b(r.a().getResources().getString(R.string.str_login_password_err_two));
            return;
        }
        j();
        HashMap map = new HashMap();
        map.put("account", ((String) this.p.get()).trim());
        map.put("password", ((String) this.q.get()).trim());
        ((z8.a) ((BaseViewModel) this).a).z(map).k(new da.c0()).e(new l()).e(new i9.c()).c(new a());
    }

    public REGISTERVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.n = new SingleLiveEvent<>();
        this.o = new SingleLiveEvent<>();
        this.p = new ObservableField<>("");
        this.q = new ObservableField<>("");
        this.r = new ObservableField<>("");
        this.s = new SingleLiveEvent<>();
        this.t = new b(new m4(this));
        this.u = new b(new n4(this));
        this.v = new b(new o4(this));
        this.w = new b(new p4(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.text_register_register));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        d();
    }
}
