package com.mgs.carparking.model;

import ak.p;
import ak.r;
import android.app.Application;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableList;
import bk.c;
import bk.d;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VideoBean;
import da.c0;
import fg.u;
import i9.j0;
import i9.k0;
import i9.k2;
import i9.l;
import i9.l0;
import i9.m0;
import i9.m2;
import i9.n0;
import i9.p2;
import i9.t2;
import i9.w1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import mj.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class HOMECONTENTSEARCHLISTVIEWMODEL extends BaseViewModel<z8.a> {
    public int e;
    public ObservableBoolean f;
    public ObservableBoolean g;
    public ObservableBoolean h;
    public ObservableBoolean i;
    public SingleLiveEvent<Void> j;
    public SingleLiveEvent<Void> k;
    public SingleLiveEvent<Void> l;
    public SingleLiveEvent<Void> m;
    public SingleLiveEvent<Void> n;
    public SingleLiveEvent<RecommandVideosEntity> o;
    public SingleLiveEvent<VideoBean> p;
    public SingleLiveEvent<RecommandVideosEntity> q;
    public SingleLiveEvent<RecommandVideosEntity> r;
    public ObservableList<e> s;
    public c<e> t;
    public ObservableList<w1> u;
    public c<w1> v;
    public oj.b w;
    public oj.b x;
    public oj.b y;

    public class a implements d<e> {
        public a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(c cVar, int i, e eVar) {
            String strValueOf = String.valueOf(eVar.a());
            if (strValueOf.equals("TYPE_SEARCH_VIDEO_MOVIE")) {
                cVar.f(7, R.layout.item_home_content_search_movie);
                return;
            }
            if (strValueOf.equals("TYPE_SEARCH_VIDEO_TV")) {
                cVar.f(7, R.layout.item_home_content_search_tv);
                return;
            }
            if (strValueOf.equals("TYPE_SEARCH_VIDEO_VARIETY")) {
                cVar.f(7, R.layout.item_home_content_search_variety);
            } else if (strValueOf.equals("TYPE_SEARCH_VIDEO_COMIC")) {
                cVar.f(7, R.layout.item_home_content_search_comic);
            } else if (strValueOf.equals("TYPE_HOME_VIDEO_ADS")) {
                cVar.f(7, R.layout.item_video_search_ads);
            }
        }
    }

    public class b implements u<BaseResponse<List<e>>> {
        public b() {
        }

        @Override // fg.u
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<e>> baseResponse) {
            HOMECONTENTSEARCHLISTVIEWMODEL.this.g.set(false);
            HOMECONTENTSEARCHLISTVIEWMODEL.this.h.set(false);
            if (baseResponse.getResult() == null || ((List) baseResponse.getResult()).size() <= 0) {
                HOMECONTENTSEARCHLISTVIEWMODEL.this.l.call();
                if (HOMECONTENTSEARCHLISTVIEWMODEL.this.e == 2) {
                    HOMECONTENTSEARCHLISTVIEWMODEL.this.f.set(true);
                } else {
                    HOMECONTENTSEARCHLISTVIEWMODEL.this.f.set(false);
                }
            } else {
                HOMECONTENTSEARCHLISTVIEWMODEL.this.f.set(false);
                HOMECONTENTSEARCHLISTVIEWMODEL.this.s.addAll((Collection) baseResponse.getResult());
                if (HOMECONTENTSEARCHLISTVIEWMODEL.this.s.size() <= 4 && ((List) baseResponse.getResult()).size() < 20) {
                    HOMECONTENTSEARCHLISTVIEWMODEL.this.i.set(true);
                }
            }
            HOMECONTENTSEARCHLISTVIEWMODEL.this.m.call();
        }

        @Override // fg.u
        public void onError(Throwable th) {
            Log.i("wangyi", "失败数据为：" + th.toString());
            HOMECONTENTSEARCHLISTVIEWMODEL.this.s.clear();
            HOMECONTENTSEARCHLISTVIEWMODEL.this.f.set(false);
            HOMECONTENTSEARCHLISTVIEWMODEL.this.g.set(true);
            HOMECONTENTSEARCHLISTVIEWMODEL.this.h.set(false);
        }

        @Override // fg.u
        public void onSubscribe(jg.b bVar) {
            HOMECONTENTSEARCHLISTVIEWMODEL.this.b(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ BaseResponse s(boolean z, String str, BaseResponse baseResponse) throws Exception {
        BaseResponse baseResponse2 = new BaseResponse();
        if (baseResponse.isOk()) {
            if (z) {
                this.s.clear();
                this.k.call();
            }
            ArrayList arrayList = new ArrayList();
            if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                for (int i = 0; i < ((List) baseResponse.getResult()).size(); i++) {
                    if (i == 2 && AppApplication.adInfoEntry.getAd_position_20() != null && AppApplication.adInfoEntry.getAd_position_20().size() > 0 && AppApplication.adInfoEntry.getAd_position_20() != null && AppApplication.adInfoEntry.getAd_position_20().size() > 0) {
                        arrayList.add(new m2(this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(0), "TYPE_HOME_VIDEO_ADS", str));
                    }
                    if (((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getType_pid() == 1) {
                        arrayList.add(new m2(this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i), "TYPE_SEARCH_VIDEO_MOVIE", str));
                    } else if (((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getType_pid() == 2) {
                        arrayList.add(new p2(this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i), "TYPE_SEARCH_VIDEO_TV", str));
                    } else if (((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getType_pid() == 3) {
                        arrayList.add(new t2(this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i), "TYPE_SEARCH_VIDEO_VARIETY", str));
                    } else if (((RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)).getType_pid() == 4) {
                        arrayList.add(new k2(this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i), "TYPE_SEARCH_VIDEO_COMIC", str));
                    }
                }
            }
            this.e++;
            baseResponse2.setResult(arrayList);
        }
        return baseResponse2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        this.j.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.i.set(false);
    }

    public void x(boolean z, int i, String str) {
        if (this.e == 2 && !this.i.get()) {
            this.i.set(true);
        }
        if (z) {
            this.e = 1;
        }
        HashMap map = new HashMap();
        map.put("kw", str);
        if (i != 0) {
            map.put("type_pid", Integer.valueOf(i));
        }
        map.put("pn", Integer.valueOf(this.e));
        if (da.e.j() == 15) {
            map.put("sr", da.e.l());
        }
        ((z8.a) ((BaseViewModel) this).a).k(map).k(new c0()).e(new l()).e(new i9.c()).h(new j0(this, z, str)).c(new b());
    }

    public HOMECONTENTSEARCHLISTVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = 1;
        this.f = new ObservableBoolean(false);
        this.g = new ObservableBoolean(false);
        this.h = new ObservableBoolean(true);
        this.i = new ObservableBoolean(false);
        this.j = new SingleLiveEvent<>();
        this.k = new SingleLiveEvent<>();
        this.l = new SingleLiveEvent<>();
        this.m = new SingleLiveEvent<>();
        this.n = new SingleLiveEvent<>();
        this.o = new SingleLiveEvent<>();
        this.p = new SingleLiveEvent<>();
        this.q = new SingleLiveEvent<>();
        this.r = new SingleLiveEvent<>();
        this.s = new ObservableArrayList();
        this.t = c.d(new a());
        this.u = new ObservableArrayList();
        this.v = c.d(new k0());
        this.w = new oj.b(new l0(this));
        this.x = new oj.b(new m0(this));
        this.y = new oj.b(new n0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        } else if (!da.e.q()) {
            this.g.set(false);
            this.h.set(true);
            this.n.call();
        }
    }
}
