package com.mgs.carparking.ui.homecontent;

import ak.o;
import ak.p;
import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.netbean.HomeTitleEntry;
import com.mgs.carparking.netbean.HotNewSearchEntry;
import com.mgs.carparking.netbean.MineUserInfo;
import com.mgs.carparking.ui.homecontent.videosearch.SearchContentVideoActivity;
import com.mgs.carparking.ui.mine.DownloadActivity;
import com.mgs.carparking.ui.mine.HistoryActivity;
import com.unity3d.ads.R;
import da.c0;
import da.e;
import da.g;
import da.l0;
import fg.u;
import i9.c;
import i9.l;
import j9.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import n9.a0;
import n9.b0;
import n9.v;
import n9.w;
import n9.x;
import n9.y;
import n9.z;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class HomePageViewModel extends BaseViewModel<z8.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<Boolean> f12e;
    public ObservableField<Boolean> f;
    public ObservableField<Boolean> g;
    public SingleLiveEvent<List<HomeTitleEntry>> h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SingleLiveEvent<List<HotNewSearchEntry>> f13i;
    public SingleLiveEvent<Void> j;
    public List<HomeTitleEntry> k;
    public b l;
    public b m;
    public b n;
    public b o;
    public b p;

    public class a implements u<BaseResponse<MineUserInfo>> {
        public void onError(Throwable th) {
        }

        public a() {
        }

        public void onSubscribe(jg.b bVar) {
            HomePageViewModel.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<MineUserInfo> baseResponse) {
            String str;
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                if (((MineUserInfo) baseResponse.getResult()).getHas_feedback() == 1) {
                    nj.a.a().c(new n(true));
                } else {
                    nj.a.a().c(new n(false));
                }
                if (((MineUserInfo) baseResponse.getResult()).is_vip() == 1) {
                    l0.A0(true);
                } else {
                    l0.A0(false);
                }
                if (((MineUserInfo) baseResponse.getResult()).getAge_list() != null && ((MineUserInfo) baseResponse.getResult()).getAge_list().size() > 0) {
                    g.f("CACHE_AGE_LIST", ((MineUserInfo) baseResponse.getResult()).getAge_list());
                }
                l0.E0(((MineUserInfo) baseResponse.getResult()).is_update());
                if (((MineUserInfo) baseResponse.getResult()).is_update() == 1) {
                    if (((MineUserInfo) baseResponse.getResult()).getSex() == 0) {
                        str = "2";
                    } else if (((MineUserInfo) baseResponse.getResult()).getSex() == 1) {
                        str = "1";
                    } else {
                        str = "";
                    }
                    l0.O0(str);
                    l0.l0(((MineUserInfo) baseResponse.getResult()).getBirthday());
                }
            }
        }
    }

    public static /* synthetic */ void y(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.j.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        startActivity(DownloadActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        startActivity(HistoryActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th) throws Exception {
        if (this.k.size() == 0) {
            this.f12e.set(Boolean.FALSE);
            ObservableField<Boolean> observableField = this.g;
            Boolean bool = Boolean.TRUE;
            observableField.set(bool);
            this.f.set(bool);
            return;
        }
        ObservableField<Boolean> observableField2 = this.f12e;
        Boolean bool2 = Boolean.FALSE;
        observableField2.set(bool2);
        this.g.set(bool2);
        this.f.set(bool2);
        this.h.setValue(this.k);
    }

    public void E() {
        List<HomeTitleEntry> listD = g.d("CACHE_HOME_TITLE_LIST", HomeTitleEntry.class);
        this.k = listD;
        if (listD == null || listD.size() <= 0) {
            this.f12e.set(Boolean.TRUE);
            F();
            return;
        }
        ObservableField<Boolean> observableField = this.g;
        Boolean bool = Boolean.FALSE;
        observableField.set(bool);
        this.f.set(bool);
        this.h.setValue(this.k);
    }

    public void F() {
        HashMap map = new HashMap();
        if (e.j() == 5) {
            map.put("cgl", e.l());
        }
        ((z8.a) ((BaseViewModel) this).a).c(map).k(new c0()).e(new l()).e(new c()).l(new b0(this), new n9.c0(this));
    }

    public void G() {
        b(((z8.a) ((BaseViewModel) this).a).E().e(new l()).e(new c()).l(new n9.u(this), new v()));
    }

    public void H() {
        ((z8.a) ((BaseViewModel) this).a).b(new HashMap()).e(new l()).e(new c()).c(new a());
    }

    public HomePageViewModel(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        Boolean bool = Boolean.FALSE;
        this.f12e = new ObservableField<>(bool);
        this.f = new ObservableField<>(bool);
        this.g = new ObservableField<>(Boolean.TRUE);
        this.h = new SingleLiveEvent<>();
        this.f13i = new SingleLiveEvent<>();
        this.j = new SingleLiveEvent<>();
        this.k = new ArrayList();
        this.l = new b(new w(this));
        this.m = new b(new x(this));
        this.n = new b(new y(this));
        this.o = new b(new z(this));
        this.p = new b(new a0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
            return;
        }
        if (!e.q()) {
            this.f12e.set(Boolean.TRUE);
            this.f.set(Boolean.FALSE);
            if (o.b(l0.O())) {
                da.c.f("");
            }
            if (o.b(l0.G())) {
                da.c.h(true);
            }
            F();
            G();
            H();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(BaseResponse baseResponse) throws Exception {
        if (baseResponse.isOk() && baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
            ObservableField<Boolean> observableField = this.f12e;
            Boolean bool = Boolean.FALSE;
            observableField.set(bool);
            this.g.set(bool);
            this.f.set(bool);
            this.h.setValue((List) baseResponse.getResult());
            g.f("CACHE_HOME_TITLE_LIST", (List) baseResponse.getResult());
            return;
        }
        this.f12e.set(Boolean.FALSE);
        ObservableField<Boolean> observableField2 = this.g;
        Boolean bool2 = Boolean.TRUE;
        observableField2.set(bool2);
        this.f.set(bool2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(BaseResponse baseResponse) throws Exception {
        if (baseResponse.isOk()) {
            g.f("CACHE_HOT_SEARCH", (List) baseResponse.getResult());
            this.f13i.setValue((List) baseResponse.getResult());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        if (!e.q()) {
            startActivity(SearchContentVideoActivity.class);
        }
    }
}
