package com.mgs.carparking.ui.ranklist;

import aa.f;
import ak.p;
import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import bk.c;
import bk.d;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.db.VideoLookHistoryDao;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.netbean.RankVideoEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.vungle.mediation.R;
import da.c0;
import da.g;
import fg.u;
import i9.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import mj.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class RankContentListViewModel extends BaseViewModel<z8.a> {
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ObservableField<Boolean> j;
    public ObservableField<Boolean> k;
    public ObservableField<Boolean> l;
    public SingleLiveEvent<Void> m;
    public SingleLiveEvent<Void> n;
    public SingleLiveEvent<Void> o;
    public SingleLiveEvent<Void> p;
    public SingleLiveEvent<RecommandVideosEntity> q;
    public List<RecommandVideosEntity> r;
    public VideoLookHistoryEntry s;
    public ObservableList<e> t;
    public c<e> u;
    public oj.b v;

    public class a implements d<e> {
        public a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(c cVar, int i, e eVar) {
            String strValueOf = String.valueOf(eVar.a());
            if (strValueOf.equals("TYPE_RANK_VIDEO_NEXT")) {
                cVar.f(7, R.layout.item_rank_content_multiple_next);
            } else if (strValueOf.equals("TYPE_HOME_VIDEO_ADS")) {
                cVar.f(7, R.layout.item_home_recommend_multiple_ads);
            }
        }
    }

    public class b implements u<BaseResponse<RankVideoEntry>> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;

        public b(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public void onError(Throwable th) {
            if (RankContentListViewModel.this.f == 1) {
                RankContentListViewModel.this.n.call();
            }
            RankContentListViewModel.this.p.call();
            if (RankContentListViewModel.this.f == 1 && RankContentListViewModel.this.r.size() == 0 && this.b) {
                ObservableField<Boolean> observableField = RankContentListViewModel.this.j;
                Boolean bool = Boolean.FALSE;
                observableField.set(bool);
                RankContentListViewModel.this.l.set(Boolean.TRUE);
                RankContentListViewModel.this.k.set(bool);
            }
        }

        public void onSubscribe(jg.b bVar) {
            RankContentListViewModel.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<RankVideoEntry> baseResponse) {
            if (baseResponse.isOk()) {
                if (this.a) {
                    RankContentListViewModel.this.t.clear();
                    RankContentListViewModel.this.n.call();
                }
                RankContentListViewModel.o(RankContentListViewModel.this);
                if (baseResponse.getResult() != null) {
                    if (((RankVideoEntry) baseResponse.getResult()).getVod_list() != null && ((RankVideoEntry) baseResponse.getResult()).getVod_list().size() > 0) {
                        ObservableField<Boolean> observableField = RankContentListViewModel.this.j;
                        Boolean bool = Boolean.FALSE;
                        observableField.set(bool);
                        RankContentListViewModel.this.l.set(bool);
                        RankContentListViewModel.this.k.set(bool);
                        RankContentListViewModel.this.r(((RankVideoEntry) baseResponse.getResult()).getVod_list(), this.a);
                        if (RankContentListViewModel.this.f == 2) {
                            g.e();
                            g.f("CACHE_RANK_MODEL_LIST_" + RankContentListViewModel.this.e, ((RankVideoEntry) baseResponse.getResult()).getVod_list());
                        }
                    } else {
                        if (RankContentListViewModel.this.f == 2) {
                            RankContentListViewModel.this.k.set(Boolean.TRUE);
                            ObservableField<Boolean> observableField2 = RankContentListViewModel.this.j;
                            Boolean bool2 = Boolean.FALSE;
                            observableField2.set(bool2);
                            RankContentListViewModel.this.l.set(bool2);
                        }
                        if (RankContentListViewModel.this.f >= 2) {
                            RankContentListViewModel.this.o.call();
                        }
                    }
                    RankContentListViewModel.this.p.call();
                    return;
                }
                ObservableField<Boolean> observableField3 = RankContentListViewModel.this.j;
                Boolean bool3 = Boolean.FALSE;
                observableField3.set(bool3);
                RankContentListViewModel.this.l.set(Boolean.TRUE);
                RankContentListViewModel.this.k.set(bool3);
            }
        }
    }

    public static /* synthetic */ int o(RankContentListViewModel rankContentListViewModel) {
        int i = rankContentListViewModel.f;
        rankContentListViewModel.f = i + 1;
        return i;
    }

    public void r(List<RecommandVideosEntity> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            this.h = 0;
        }
        for (int i = 0; i < list.size(); i++) {
            this.h++;
            ArrayList arrayListQueryItemHistory = VideoLookHistoryDao.getInstance().queryItemHistory(list.get(i).getId());
            if (arrayListQueryItemHistory == null || arrayListQueryItemHistory.size() <= 0) {
                this.s = null;
            } else {
                this.s = (VideoLookHistoryEntry) arrayListQueryItemHistory.get(0);
            }
            arrayList.add(new f(this, list.get(i), "TYPE_RANK_VIDEO_NEXT", this.f - 1, i, list.size(), this.s));
            if (this.h == 8 && AppApplication.adInfoEntry.getAd_position_24() != null && AppApplication.adInfoEntry.getAd_position_24().size() > 0) {
                arrayList.add(new aa.d(this, list, "TYPE_HOME_VIDEO_ADS"));
            }
        }
        this.t.addAll(arrayList);
    }

    public void t() {
        List<RecommandVideosEntity> listD = g.d("CACHE_RANK_MODEL_LIST_" + this.e, RecommandVideosEntity.class);
        this.r = listD;
        if (listD == null || listD.size() <= 0) {
            u(true, true);
            return;
        }
        if (g.c() && sj.b.a(BaseApplication.getInstance())) {
            u(true, true);
            return;
        }
        this.f = 2;
        this.j.set(Boolean.FALSE);
        r(this.r, true);
    }

    public void u(boolean z, boolean z2) {
        if (z) {
            this.f = 1;
        }
        HashMap map = new HashMap();
        map.put("pn", Integer.valueOf(this.f));
        map.put("topic_id", Integer.valueOf(this.e));
        map.put("pid", Integer.valueOf(this.i));
        ((z8.a) ((BaseViewModel) this).a).K(map).e(new l()).e(new i9.c()).k(new c0()).c(new b(z, z2));
    }

    public void v(int i, int i2) {
        this.i = i;
        this.e = i2;
    }

    public RankContentListViewModel(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = 1;
        this.f = 1;
        this.g = 20;
        this.h = 0;
        this.i = 0;
        this.j = new ObservableField<>(Boolean.TRUE);
        Boolean bool = Boolean.FALSE;
        this.k = new ObservableField<>(bool);
        this.l = new ObservableField<>(bool);
        this.m = new SingleLiveEvent<>();
        this.n = new SingleLiveEvent<>();
        this.o = new SingleLiveEvent<>();
        this.p = new SingleLiveEvent<>();
        this.q = new SingleLiveEvent<>();
        this.r = new ArrayList();
        this.t = new ObservableArrayList();
        this.u = c.d(new a());
        this.v = new oj.b(new aa.l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        } else if (!da.e.q()) {
            this.l.set(Boolean.FALSE);
            this.j.set(Boolean.TRUE);
            u(true, true);
        }
    }
}
