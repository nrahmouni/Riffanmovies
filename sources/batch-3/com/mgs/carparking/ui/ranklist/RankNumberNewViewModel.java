package com.mgs.carparking.ui.ranklist;

import aa.p;
import ak.o;
import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RankTopicEntry;
import com.mgs.carparking.netbean.SpecialList;
import com.mgs.carparking.netbean.TopicPidList;
import da.c0;
import da.e;
import da.g;
import da.l0;
import fg.u;
import i9.c;
import i9.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RankNumberNewViewModel extends BaseViewModel<z8.a> {
    public SingleLiveEvent<List<SpecialList>> e;
    public SingleLiveEvent<List<TopicPidList>> f;
    public ObservableField<Boolean> g;
    public ObservableField<Boolean> h;
    public List<SpecialList> i;
    public List<TopicPidList> j;
    public b k;

    public class a implements u<BaseResponse<RankTopicEntry>> {
        public a() {
        }

        public void onError(Throwable th) {
            RankNumberNewViewModel.this.g.set(Boolean.FALSE);
            RankNumberNewViewModel.this.h.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            RankNumberNewViewModel.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<RankTopicEntry> baseResponse) {
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() != null && ((RankTopicEntry) baseResponse.getResult()).getTopic_list().size() > 0) {
                    ObservableField<Boolean> observableField = RankNumberNewViewModel.this.g;
                    Boolean bool = Boolean.FALSE;
                    observableField.set(bool);
                    RankNumberNewViewModel.this.h.set(bool);
                    g.h(true);
                    g.f("CACHE_RANK_TITLE_LIST", ((RankTopicEntry) baseResponse.getResult()).getTopic_list());
                    if (baseResponse.getResult() != null && ((RankTopicEntry) baseResponse.getResult()).getPid_list().size() > 0) {
                        g.f("CACHE_RANK_TV_AND_MOV_TITLE_LIST", ((RankTopicEntry) baseResponse.getResult()).getPid_list());
                        RankNumberNewViewModel.this.f.setValue(((RankTopicEntry) baseResponse.getResult()).getPid_list());
                    }
                    RankNumberNewViewModel.this.e.setValue(((RankTopicEntry) baseResponse.getResult()).getTopic_list());
                    return;
                }
                RankNumberNewViewModel.this.g.set(Boolean.FALSE);
                RankNumberNewViewModel.this.h.set(Boolean.TRUE);
            }
        }
    }

    public void p() {
        HashMap map = new HashMap();
        map.put("type_id", 1);
        ((z8.a) ((BaseViewModel) this).a).f(map).e(new l()).e(new c()).k(new c0()).c(new a());
    }

    public RankNumberNewViewModel(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = new SingleLiveEvent<>();
        this.f = new SingleLiveEvent<>();
        Boolean bool = Boolean.FALSE;
        this.g = new ObservableField<>(bool);
        this.h = new ObservableField<>(bool);
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new b(new p(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        if (!sj.b.a(getApplication())) {
            ak.p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        } else if (!e.q()) {
            this.h.set(Boolean.FALSE);
            this.g.set(Boolean.TRUE);
            p();
        }
    }

    public void o() {
        if (!o.b(l0.p())) {
            this.i = g.d("CACHE_RANK_TITLE_LIST", SpecialList.class);
            this.j = g.d("CACHE_RANK_TV_AND_MOV_TITLE_LIST", TopicPidList.class);
            if (!sj.b.a(BaseApplication.getInstance())) {
                List<SpecialList> list = this.i;
                if (list != null && list.size() > 0) {
                    g.h(false);
                    this.e.setValue(this.i);
                    List<TopicPidList> list2 = this.j;
                    if (list2 != null && list2.size() > 0) {
                        this.f.setValue(this.j);
                        return;
                    }
                    return;
                }
                this.g.set(Boolean.TRUE);
                p();
                return;
            }
            if (!g.b(l0.p())) {
                List<SpecialList> list3 = this.i;
                if (list3 != null && list3.size() > 0) {
                    g.h(false);
                    this.e.setValue(this.i);
                    List<TopicPidList> list4 = this.j;
                    if (list4 != null && list4.size() > 0) {
                        this.f.setValue(this.j);
                        return;
                    }
                    return;
                }
                this.g.set(Boolean.TRUE);
                p();
                return;
            }
            this.g.set(Boolean.TRUE);
            p();
            return;
        }
        this.g.set(Boolean.TRUE);
        p();
    }
}
