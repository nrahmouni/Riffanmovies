package com.mgs.carparking.ui.homecontent.recommend;

import ak.p;
import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import da.g;
import fg.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import mj.e;
import p9.c0;
import p9.g0;
import p9.h;
import p9.k0;
import p9.l;
import p9.m;
import p9.m0;
import p9.q0;
import p9.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class HomeRecommendMultipleListViewModel extends BaseViewModel<z8.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f71e;
    public int f;
    public int g;
    public int h;
    public ObservableField<Boolean> i;
    public ObservableField<Boolean> j;
    public List<RecommandVideosEntity> k;
    public SingleLiveEvent<Void> l;
    public SingleLiveEvent<Void> m;
    public SingleLiveEvent<Void> n;
    public SingleLiveEvent<RecommandVideosEntity> o;
    public SingleLiveEvent<Void> p;
    public List<HomeMultipleEntry> q;
    public ObservableList<e> r;
    public bk.c<e> s;
    public oj.b t;

    public class a implements bk.d<e> {
        public a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(bk.c cVar, int i, e eVar) {
            String strValueOf = String.valueOf(eVar.a());
            if (strValueOf.equals("TYPE_HOME_VIDEO_SLIDE")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_slide);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_HOT")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_hot);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_NEW")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_new);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_ADS")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_ads);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_HISTORY")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_category);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_MULTIPLE")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_multiple);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_GUSSLIKE")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_gusslike);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_GUSSLIKE_TITLE")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_gusslike_title);
            } else if (strValueOf.equals("TYPE_HOME_VIDEO_GUSSLIKE_HORIZATION")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_gusslike_horization);
            } else if (strValueOf.equals("TYPE_HOME_VIDEO_SPECIAL_LIST")) {
                cVar.f(7, R.layout.item_recommend_multiple_special_list);
            }
        }
    }

    public class b implements u<BaseResponse<List<RecommandVideosEntity>>> {
        public b() {
        }

        public void onError(Throwable th) {
            HomeRecommendMultipleListViewModel.this.n.call();
        }

        public void onSubscribe(jg.b bVar) {
            HomeRecommendMultipleListViewModel.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<RecommandVideosEntity>> baseResponse) {
            if (baseResponse.isOk()) {
                HomeRecommendMultipleListViewModel.o(HomeRecommendMultipleListViewModel.this);
                if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                    for (int i = 0; i < ((List) baseResponse.getResult()).size(); i++) {
                        HomeRecommendMultipleListViewModel.this.r.add(new l(HomeRecommendMultipleListViewModel.this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i), "TYPE_HOME_VIDEO_GUSSLIKE"));
                    }
                } else if (HomeRecommendMultipleListViewModel.this.f > 2) {
                    HomeRecommendMultipleListViewModel.this.m.call();
                }
                HomeRecommendMultipleListViewModel.this.n.call();
                return;
            }
            HomeRecommendMultipleListViewModel.this.n.call();
        }
    }

    public class c implements u<BaseResponse<List<HomeMultipleEntry>>> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;

        public c(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public void onSubscribe(jg.b bVar) {
            HomeRecommendMultipleListViewModel.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<HomeMultipleEntry>> baseResponse) {
            if (baseResponse.isOk() && ((List) baseResponse.getResult()).size() > 0) {
                if (this.a) {
                    HomeRecommendMultipleListViewModel.this.r.clear();
                    HomeRecommendMultipleListViewModel.this.l.call();
                }
                ObservableField<Boolean> observableField = HomeRecommendMultipleListViewModel.this.i;
                Boolean bool = Boolean.FALSE;
                observableField.set(bool);
                HomeRecommendMultipleListViewModel.this.j.set(bool);
                HomeRecommendMultipleListViewModel.this.t((List) baseResponse.getResult(), false);
                g.f("CACHE_RECOMMEND_LIST", (List) baseResponse.getResult());
                return;
            }
            HomeRecommendMultipleListViewModel.this.i.set(Boolean.FALSE);
            HomeRecommendMultipleListViewModel.this.j.set(Boolean.TRUE);
        }

        public void onError(Throwable th) {
            if (!sj.b.a(BaseApplication.getInstance())) {
                p.b(r.a().getResources().getString(R.string.text_toast_nonet));
            }
            HomeRecommendMultipleListViewModel.this.l.call();
            if (HomeRecommendMultipleListViewModel.this.q.size() == 0 && this.b) {
                HomeRecommendMultipleListViewModel.this.i.set(Boolean.FALSE);
                HomeRecommendMultipleListViewModel.this.j.set(Boolean.TRUE);
            }
        }
    }

    public class d implements u<BaseResponse<List<RecommandVideosEntity>>> {
        public final /* synthetic */ ObservableList a;
        public final /* synthetic */ k0 b;
        public final /* synthetic */ int c;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public d(ObservableList observableList, k0 k0Var, int i) {
            this.a = observableList;
            this.b = k0Var;
            this.c = i;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<RecommandVideosEntity>> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                this.a.clear();
                for (int i = 0; i < ((List) baseResponse.getResult()).size(); i++) {
                    if (i == ((List) baseResponse.getResult()).size() - 1) {
                        this.b.c = this.b.c + ((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getId();
                    } else {
                        this.b.c = this.b.c + ((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getId() + ",";
                    }
                    this.a.add(new c0(HomeRecommendMultipleListViewModel.this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i), this.c));
                }
            }
        }
    }

    public static /* synthetic */ int o(HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel) {
        int i = homeRecommendMultipleListViewModel.f;
        homeRecommendMultipleListViewModel.f = i + 1;
        return i;
    }

    public void r(k0 k0Var, int i, ObservableList<c0> observableList, String str, int i2) {
        HashMap map = new HashMap();
        map.put("topic_id", Integer.valueOf(i));
        map.put("psize", 6);
        map.put("not_vod_ids", str);
        ((z8.a) this.a).w(map).e(new i9.l()).e(new i9.c()).c(new d(observableList, k0Var, i2));
    }

    public void s() {
        this.p.call();
    }

    public void t(List<HomeMultipleEntry> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getType() == 1 && list.get(i).getBlock_list() != null && list.get(i).getBlock_list().size() > 0) {
                arrayList.add(new m0(this, list.get(i).getBlock_list(), list.get(i).getModule_id(), z, "TYPE_HOME_VIDEO_SLIDE"));
            } else if (list.get(i).getType() == 6) {
                arrayList.add(new p9.u(this, list.get(i), "TYPE_HOME_VIDEO_HOT"));
            } else if (list.get(i).getType() == 7) {
                arrayList.add(new k0(this, list.get(i), "TYPE_HOME_VIDEO_NEW"));
            } else if (list.get(i).getType() == 8) {
                arrayList.add(new g0(this, list.get(i), "TYPE_HOME_VIDEO_MULTIPLE"));
            } else if (list.get(i).getType() == 9) {
                arrayList.add(new p9.p(this, list.get(i), "TYPE_HOME_VIDEO_HISTORY"));
            } else if (list.get(i).getType() == 11) {
                arrayList.add(new s(this, list.get(i), "TYPE_HOME_VIDEO_GUSSLIKE_HORIZATION"));
            } else if (list.get(i).getType() == 10 && list.get(i).getBlock_list() != null && list.get(i).getBlock_list().size() > 0) {
                arrayList.add(new q0(this, list.get(i), "TYPE_HOME_VIDEO_SPECIAL_LIST"));
            }
            if (i == 1 && AppApplication.adInfoEntry.getAd_position_15() != null && AppApplication.adInfoEntry.getAd_position_15().size() > 0) {
                arrayList.add(new k0(this, list.get(i), "TYPE_HOME_VIDEO_ADS"));
            }
        }
        arrayList.add(new m(this, "TYPE_HOME_VIDEO_GUSSLIKE_TITLE"));
        this.r.addAll(arrayList);
        this.h = this.r.size();
        if (z) {
            return;
        }
        x(true);
    }

    public void v() {
        List<HomeMultipleEntry> listD = g.d("CACHE_RECOMMEND_LIST", HomeMultipleEntry.class);
        this.q = listD;
        if (listD != null && listD.size() > 0) {
            this.i.set(Boolean.FALSE);
            t(this.q, true);
        }
        w(true, true);
    }

    public void w(boolean z, boolean z2) {
        HashMap map = new HashMap();
        map.put("channel_id", Integer.valueOf(this.f71e));
        map.put("psize", 100);
        map.put("pn", 1);
        if (da.e.j() == 8) {
            map.put("cgi", da.e.l());
        }
        ((z8.a) this.a).j(map).k(new da.c0()).e(new i9.l()).e(new i9.c()).c(new c(z, z2));
    }

    public void x(boolean z) {
        if (z) {
            this.f = 1;
        }
        HashMap map = new HashMap();
        map.put("pn", Integer.valueOf(this.f));
        ((z8.a) this.a).q(map).k(new da.c0()).e(new i9.l()).e(new i9.c()).c(new b());
    }

    public void y(int i) {
        this.f71e = i;
    }

    public HomeRecommendMultipleListViewModel(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.f71e = 0;
        this.f = 1;
        this.g = 10;
        this.h = 0;
        this.i = new ObservableField<>(Boolean.TRUE);
        this.j = new ObservableField<>(Boolean.FALSE);
        this.k = new ArrayList();
        this.l = new SingleLiveEvent<>();
        this.m = new SingleLiveEvent<>();
        this.n = new SingleLiveEvent<>();
        this.o = new SingleLiveEvent<>();
        this.p = new SingleLiveEvent<>();
        this.q = new ArrayList();
        this.r = new ObservableArrayList();
        this.s = bk.c.d(new a());
        this.t = new oj.b(new h(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        } else if (!da.e.q()) {
            this.j.set(Boolean.FALSE);
            this.i.set(Boolean.TRUE);
            this.r.clear();
            w(true, true);
        }
    }
}
