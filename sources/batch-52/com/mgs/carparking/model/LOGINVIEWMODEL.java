package com.mgs.carparking.model;

import ak.o;
import ak.p;
import ak.r;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.LoginUserEntity;
import com.mgs.carparking.ui.login.RegisterActivity;
import com.mgs.carparking.ui.mine.feedback.FeedbackActivity;
import com.mgs.carparking.ui.web.WebActivity;
import da.c;
import da.l0;
import fg.u;
import i9.f3;
import i9.g3;
import i9.h3;
import i9.i3;
import i9.j3;
import i9.k3;
import i9.l;
import j9.c0;
import java.util.HashMap;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class LOGINVIEWMODEL extends BaseViewModel<z8.a> {
    public ObservableField<String> e;
    public ObservableField<String> f;
    public SingleLiveEvent<Void> g;
    public b h;
    public b i;
    public b j;
    public b k;
    public b l;
    public b m;

    public class a implements u<BaseResponse<LoginUserEntity>> {
        public void onSubscribe(jg.b bVar) {
        }

        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<LoginUserEntity> baseResponse) {
            LOGINVIEWMODEL.this.c();
            if (!baseResponse.isOk()) {
                p.b(baseResponse.getMessage());
                return;
            }
            if (baseResponse.getResult() != null) {
                if (((LoginUserEntity) baseResponse.getResult()).getUser_id() > 0) {
                    l0.X0(((LoginUserEntity) baseResponse.getResult()).getUser_id());
                }
                if (!o.b(((LoginUserEntity) baseResponse.getResult()).getAccount())) {
                    l0.Z0(((LoginUserEntity) baseResponse.getResult()).getAccount());
                }
                if (!o.b(((LoginUserEntity) baseResponse.getResult()).getNickname())) {
                    l0.a1(((LoginUserEntity) baseResponse.getResult()).getNickname());
                }
                l0.b1(((LoginUserEntity) baseResponse.getResult()).getSvip_validity());
                l0.Y0(((LoginUserEntity) baseResponse.getResult()).is_svip());
                if (!o.b(((LoginUserEntity) baseResponse.getResult()).getHead_img())) {
                    l0.W0(((LoginUserEntity) baseResponse.getResult()).getHead_img());
                }
                if (!o.b(((LoginUserEntity) baseResponse.getResult()).getToken())) {
                    l0.U0(((LoginUserEntity) baseResponse.getResult()).getToken());
                }
                l0.F0(1);
                l0.u0("");
                c.f("");
                nj.a.a().b(new c0());
                p.b(baseResponse.getMessage());
                LOGINVIEWMODEL.this.d();
            }
        }

        public void onError(Throwable th) {
            LOGINVIEWMODEL.this.c();
            p.b(r.a().getResources().getString(R.string.str_login_fail));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.g.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        startActivity(RegisterActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        Bundle bundle = new Bundle();
        bundle.putInt("flag", 3);
        startActivity(FeedbackActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        Bundle bundle = new Bundle();
        bundle.putString("web_title", r.a().getResources().getString(R.string.text_mine_privacy));
        bundle.putString("web_url", l0.Y());
        startActivity(WebActivity.class, bundle);
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void w() {
        if (o.b((CharSequence) this.e.get())) {
            p.b(r.a().getResources().getString(R.string.str_login_no_account));
            return;
        }
        if (o.b((CharSequence) this.f.get())) {
            p.b(r.a().getResources().getString(R.string.str_login_no_password));
            return;
        }
        j();
        HashMap map = new HashMap();
        map.put("account", ((String) this.e.get()).trim());
        map.put("password", ((String) this.f.get()).trim());
        ((z8.a) ((BaseViewModel) this).a).r(map).k(new da.c0()).e(new l()).e(new i9.c()).c(new a());
    }

    public LOGINVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = new ObservableField<>("");
        this.f = new ObservableField<>("");
        this.g = new SingleLiveEvent<>();
        this.h = new b(new f3(this));
        this.i = new b(new g3(this));
        this.j = new b(new h3(this));
        this.k = new b(new i3(this));
        this.l = new b(new j3(this));
        this.m = new b(new k3(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        d();
    }
}
