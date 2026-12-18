package com.mgs.carparking.ui.homecontent;

import ak.p;
import ak.r;
import android.app.Application;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import da.c0;
import da.g;
import fg.u;
import i9.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import mj.e;
import n9.a1;
import n9.c1;
import n9.g1;
import n9.j0;
import n9.m0;
import n9.o;
import n9.s0;
import n9.y0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class HomeContentMultipleListViewModel extends BaseViewModel<z8.a> {
    public int e;
    public int f;
    public ObservableField<Boolean> g;
    public ObservableField<Boolean> h;
    public SingleLiveEvent<Void> i;
    public SingleLiveEvent<Void> j;
    public SingleLiveEvent<Void> k;
    public SingleLiveEvent<RecommandVideosEntity> l;
    public SingleLiveEvent<Void> m;
    public List<HomeMultipleEntry> n;
    public ObservableList<e> o;
    public bk.c<e> p;
    public oj.b q;

    public class a implements bk.d<e> {
        public a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(bk.c cVar, int i, e eVar) {
            String strValueOf = String.valueOf(eVar.a());
            if (strValueOf.equals("TYPE_HOME_VIDEO_SLIDE")) {
                cVar.f(7, R.layout.item_home_content_multiple_slide);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_HOT")) {
                cVar.f(7, R.layout.item_home_content_multiple_hot);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_NEW")) {
                cVar.f(7, R.layout.item_home_content_multiple_new);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_ADS")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_ads);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_HISTORY")) {
                cVar.f(7, R.layout.item_home_content_multiple_category);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_CATEGORY_LIST")) {
                cVar.f(7, R.layout.item_home_content_multiple_category_list);
                return;
            }
            if (strValueOf.equals("TYPE_HOME_VIDEO_GALLERY")) {
                cVar.f(7, R.layout.item_home_content_multiple_gallery);
            } else if (strValueOf.equals("TYPE_HOME_VIDEO_NO_TITLE")) {
                cVar.f(7, R.layout.item_home_content_multiple_no_title);
            } else if (strValueOf.equals("TYPE_HOME_VIDEO_SPECIAL_LIST")) {
                cVar.f(7, R.layout.item_home_content_multiple_special_list);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Handler a;

        public b(Handler handler) {
            this.a = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeContentMultipleListViewModel.this.g.set(Boolean.FALSE);
            HomeContentMultipleListViewModel homeContentMultipleListViewModel = HomeContentMultipleListViewModel.this;
            homeContentMultipleListViewModel.t(homeContentMultipleListViewModel.n, true);
            HomeContentMultipleListViewModel.this.w(true, true);
            this.a.removeCallbacksAndMessages(null);
        }
    }

    public class c implements u<BaseResponse<List<HomeMultipleEntry>>> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;

        public c(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public void onError(Throwable th) {
            if (HomeContentMultipleListViewModel.this.f == 1) {
                HomeContentMultipleListViewModel.this.i.call();
            }
            if (HomeContentMultipleListViewModel.this.f == 1 && HomeContentMultipleListViewModel.this.n.size() > 0 && this.b) {
                HomeContentMultipleListViewModel.this.f = 2;
            }
            HomeContentMultipleListViewModel.this.k.call();
            if (HomeContentMultipleListViewModel.this.f == 1 && HomeContentMultipleListViewModel.this.n.size() == 0 && HomeContentMultipleListViewModel.this.o.size() == 0) {
                HomeContentMultipleListViewModel.this.g.set(Boolean.FALSE);
                HomeContentMultipleListViewModel.this.h.set(Boolean.TRUE);
            }
        }

        public void onSubscribe(jg.b bVar) {
            HomeContentMultipleListViewModel.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<HomeMultipleEntry>> baseResponse) {
            if (baseResponse.isOk()) {
                if (this.a) {
                    HomeContentMultipleListViewModel.this.o.clear();
                    HomeContentMultipleListViewModel.this.i.call();
                }
                ObservableField<Boolean> observableField = HomeContentMultipleListViewModel.this.g;
                Boolean bool = Boolean.FALSE;
                observableField.set(bool);
                HomeContentMultipleListViewModel.this.h.set(bool);
                HomeContentMultipleListViewModel.q(HomeContentMultipleListViewModel.this);
                if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                    HomeContentMultipleListViewModel.this.t((List) baseResponse.getResult(), false);
                    if (HomeContentMultipleListViewModel.this.f == 2) {
                        g.f("CACHE_HOME_MODEL_LIST_" + HomeContentMultipleListViewModel.this.e, (List) baseResponse.getResult());
                    }
                } else {
                    if (HomeContentMultipleListViewModel.this.f == 2) {
                        HomeContentMultipleListViewModel.this.h.set(Boolean.TRUE);
                        HomeContentMultipleListViewModel.this.g.set(bool);
                    }
                    if (HomeContentMultipleListViewModel.this.f >= 2) {
                        HomeContentMultipleListViewModel.this.j.call();
                    }
                }
                HomeContentMultipleListViewModel.this.k.call();
            }
        }
    }

    public class d implements u<BaseResponse<List<RecommandVideosEntity>>> {
        public final /* synthetic */ ObservableList a;
        public final /* synthetic */ y0 b;
        public final /* synthetic */ int c;

        public void onError(Throwable th) {
        }

        public d(ObservableList observableList, y0 y0Var, int i) {
            this.a = observableList;
            this.b = y0Var;
            this.c = i;
        }

        public void onSubscribe(jg.b bVar) {
            HomeContentMultipleListViewModel.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<RecommandVideosEntity>> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                this.a.clear();
                this.b.c = "";
                for (int i = 0; i < ((List) baseResponse.getResult()).size(); i++) {
                    if (i == ((List) baseResponse.getResult()).size() - 1) {
                        this.b.c = this.b.c + ((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getId();
                    } else {
                        this.b.c = this.b.c + ((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getId() + ",";
                    }
                    this.a.add(new s0(HomeContentMultipleListViewModel.this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i), this.c));
                }
            }
        }
    }

    public static /* synthetic */ int q(HomeContentMultipleListViewModel homeContentMultipleListViewModel) {
        int i = homeContentMultipleListViewModel.f;
        homeContentMultipleListViewModel.f = i + 1;
        return i;
    }

    public void s(y0 y0Var, int i, ObservableList<s0> observableList, String str, int i2) {
        HashMap map = new HashMap();
        map.put("topic_id", Integer.valueOf(i));
        map.put("psize", 6);
        map.put("not_vod_ids", str);
        ((z8.a) ((BaseViewModel) this).a).w(map).k(new c0()).e(new l()).e(new i9.c()).c(new d(observableList, y0Var, i2));
    }

    public void t(List<HomeMultipleEntry> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getType() == 1 && list.get(i).getBlock_list() != null && list.get(i).getBlock_list().size() > 0) {
                arrayList.add(new c1(this, list.get(i).getBlock_list(), list.get(i).getModule_id(), z, "TYPE_HOME_VIDEO_SLIDE"));
            } else if (list.get(i).getType() == 10 && list.get(i).getBlock_list() != null && list.get(i).getBlock_list().size() > 0) {
                arrayList.add(new g1(this, list.get(i), "TYPE_HOME_VIDEO_SPECIAL_LIST", this.e));
            } else if (list.get(i).getType() == 7 && list.get(i).is_title() == 0) {
                arrayList.add(new a1(this, list.get(i), "TYPE_HOME_VIDEO_NO_TITLE"));
            } else if (list.get(i).getType() == 6) {
                arrayList.add(new m0(this, list.get(i), "TYPE_HOME_VIDEO_HOT"));
            } else if (list.get(i).getType() == 7 && list.get(i).is_title() == 1) {
                arrayList.add(new y0(this, list.get(i), "TYPE_HOME_VIDEO_NEW"));
            } else if (list.get(i).getType() == 9) {
                arrayList.add(new j0(this, list.get(i), "TYPE_HOME_VIDEO_HISTORY"));
            }
            if (i == 1 && AppApplication.adInfoEntry.getAd_position_15() != null && AppApplication.adInfoEntry.getAd_position_15().size() > 0) {
                arrayList.add(new m0(this, list.get(i), "TYPE_HOME_VIDEO_ADS"));
            }
        }
        this.o.addAll(arrayList);
    }

    public void v(Handler handler) {
        List<HomeMultipleEntry> listD = g.d("CACHE_HOME_MODEL_LIST_" + this.e, HomeMultipleEntry.class);
        this.n = listD;
        if (listD == null || listD.size() <= 0) {
            w(true, false);
        } else {
            this.f = 2;
            handler.postDelayed(new b(handler), 500L);
        }
    }

    public void w(boolean z, boolean z2) {
        if (z) {
            this.f = 1;
        }
        HashMap map = new HashMap();
        map.put("channel_id", Integer.valueOf(this.e));
        map.put("pn", Integer.valueOf(this.f));
        if (da.e.j() == 8) {
            map.put("cgi", da.e.l());
        }
        ((z8.a) ((BaseViewModel) this).a).j(map).k(new c0()).e(new l()).e(new i9.c()).c(new c(z, z2));
    }

    public void x(int i) {
        this.e = i;
    }

    public HomeContentMultipleListViewModel(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = 0;
        this.f = 1;
        this.g = new ObservableField<>(Boolean.TRUE);
        this.h = new ObservableField<>(Boolean.FALSE);
        this.i = new SingleLiveEvent<>();
        this.j = new SingleLiveEvent<>();
        this.k = new SingleLiveEvent<>();
        this.l = new SingleLiveEvent<>();
        this.m = new SingleLiveEvent<>();
        this.n = new ArrayList();
        this.o = new ObservableArrayList();
        this.p = bk.c.d(new a());
        this.q = new oj.b(new o(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        } else if (!da.e.q()) {
            this.o.clear();
            this.h.set(Boolean.FALSE);
            this.g.set(Boolean.TRUE);
            w(true, false);
        }
    }
}
