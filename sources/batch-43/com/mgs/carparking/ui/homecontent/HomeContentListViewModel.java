package com.mgs.carparking.ui.homecontent;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import bk.c;
import com.mgs.carparking.netbean.HomeVideoPageEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import fg.u;
import i9.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import n9.e0;
import n9.f;
import n9.g;
import n9.h;
import n9.i;
import n9.j;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class HomeContentListViewModel extends BaseViewModel<z8.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68e;
    public int f;
    public int g;
    public ObservableField<Boolean> h;
    public ObservableField<Boolean> i;
    public SingleLiveEvent<List<RecommandVideosEntity>> j;
    public SingleLiveEvent<Void> k;
    public SingleLiveEvent<Void> l;
    public SingleLiveEvent<Void> m;
    public SingleLiveEvent<RecommandVideosEntity> n;
    public ObservableList<e0> o;
    public c<e0> p;
    public b<e0> q;
    public b r;

    public class a implements u<BaseResponse<HomeVideoPageEntry>> {
        public final /* synthetic */ boolean a;

        public void onSubscribe(jg.b bVar) {
        }

        public a(boolean z) {
            this.a = z;
        }

        public void onError(Throwable th) {
            HomeContentListViewModel.this.m.call();
            HomeContentListViewModel.this.h.set(Boolean.FALSE);
            HomeContentListViewModel.this.i.set(Boolean.TRUE);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<HomeVideoPageEntry> baseResponse) {
            if (baseResponse.isOk()) {
                if (this.a) {
                    HomeContentListViewModel.this.k.call();
                }
                ObservableField<Boolean> observableField = HomeContentListViewModel.this.h;
                Boolean bool = Boolean.FALSE;
                observableField.set(bool);
                HomeContentListViewModel.this.i.set(bool);
                HomeContentListViewModel.this.f = ((HomeVideoPageEntry) baseResponse.getResult()).getPageNum() + 1;
                if (!((HomeVideoPageEntry) baseResponse.getResult()).isHasNextPage()) {
                    HomeContentListViewModel.this.l.call();
                }
                if (((HomeVideoPageEntry) baseResponse.getResult()).getList() != null && ((HomeVideoPageEntry) baseResponse.getResult()).getList().size() > 0) {
                    Iterator it = ((HomeVideoPageEntry) baseResponse.getResult()).getList().iterator();
                    while (it.hasNext()) {
                        HomeContentListViewModel.this.o.add(new e0(HomeContentListViewModel.this, (RecommandVideosEntity) it.next()));
                    }
                }
                HomeContentListViewModel.this.m.call();
            }
        }
    }

    public static /* synthetic */ void s(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(e0 e0Var) {
        if (e0Var == null) {
            return;
        }
        this.n.postValue(e0Var.b);
    }

    public void w(boolean z) {
        if (z) {
            this.f = 1;
            this.o.clear();
        }
        HashMap map = new HashMap();
        map.put("videoType", Integer.valueOf(this.f68e));
        map.put("curPage", Integer.valueOf(this.f));
        map.put("pageSize", Integer.valueOf(this.g));
        ((z8.a) this.a).U(map).e(new l()).e(new i9.c()).c(new a(z));
    }

    public void x() {
        HashMap map = new HashMap();
        map.put("videoType", Integer.valueOf(this.f68e));
        b(((z8.a) this.a).V(map).e(new l()).e(new i9.c()).l(new f(this), new g()));
    }

    public void y(int i) {
        this.f68e = i;
    }

    public HomeContentListViewModel(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.f68e = 0;
        this.f = 1;
        this.g = 20;
        this.h = new ObservableField<>(Boolean.TRUE);
        this.i = new ObservableField<>(Boolean.FALSE);
        this.j = new SingleLiveEvent<>();
        this.k = new SingleLiveEvent<>();
        this.l = new SingleLiveEvent<>();
        this.m = new SingleLiveEvent<>();
        this.n = new SingleLiveEvent<>();
        this.o = new ObservableArrayList();
        this.p = c.d(new h());
        this.q = new b<>(new i(this));
        this.r = new b(new j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(BaseResponse baseResponse) throws Exception {
        if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
            this.j.setValue((List) baseResponse.getResult());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        x();
        w(true);
    }
}
