package com.mgs.carparking.model;

import ak.p;
import ak.r;
import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.db.SpecialCollectionDao;
import com.mgs.carparking.dbtable.SpecialCollectionEntry;
import com.mgs.carparking.netbean.CollectionVideoEntry;
import com.mgs.carparking.netbean.RankVideoEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import da.c0;
import da.e;
import fg.u;
import i9.j5;
import i9.k5;
import i9.l;
import i9.l5;
import i9.m5;
import i9.w2;
import j9.a0;
import java.util.HashMap;
import java.util.Iterator;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class SPECIALDETAILNEWVIEWMODEL extends BaseViewModel<z8.a> {
    public int e;
    public int f;
    public ObservableField<String> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<String> j;
    public ObservableField<Drawable> k;
    public ObservableField<Boolean> l;
    public ObservableField<Boolean> m;
    public ObservableField<Boolean> n;
    public ObservableField<Boolean> o;
    public SingleLiveEvent<Void> p;
    public SingleLiveEvent<Integer> q;
    public SingleLiveEvent<Void> r;
    public SingleLiveEvent<Void> s;
    public SingleLiveEvent<Void> t;
    public ObservableList<w2> u;
    public c<w2> v;
    public oj.b w;
    public oj.b x;
    public oj.b y;

    public class a implements u<BaseResponse<RankVideoEntry>> {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        public void onError(Throwable th) {
            SPECIALDETAILNEWVIEWMODEL.this.t.call();
            ObservableField<Boolean> observableField = SPECIALDETAILNEWVIEWMODEL.this.o;
            Boolean bool = Boolean.FALSE;
            observableField.set(bool);
            SPECIALDETAILNEWVIEWMODEL.this.n.set(bool);
            SPECIALDETAILNEWVIEWMODEL.this.m.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            SPECIALDETAILNEWVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<RankVideoEntry> baseResponse) {
            if (baseResponse.isOk()) {
                ObservableField<Boolean> observableField = SPECIALDETAILNEWVIEWMODEL.this.n;
                Boolean bool = Boolean.FALSE;
                observableField.set(bool);
                SPECIALDETAILNEWVIEWMODEL.this.m.set(bool);
                if (this.a) {
                    SPECIALDETAILNEWVIEWMODEL.this.u.clear();
                    SPECIALDETAILNEWVIEWMODEL.this.r.call();
                }
                SPECIALDETAILNEWVIEWMODEL.r(SPECIALDETAILNEWVIEWMODEL.this);
                if (baseResponse.getResult() != null) {
                    if (SpecialCollectionDao.getInstance().isExist(((RankVideoEntry) baseResponse.getResult()).getId())) {
                        SPECIALDETAILNEWVIEWMODEL.this.l.set(Boolean.TRUE);
                        SPECIALDETAILNEWVIEWMODEL.this.k.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_special_collection));
                    } else {
                        SPECIALDETAILNEWVIEWMODEL.this.l.set(bool);
                        SPECIALDETAILNEWVIEWMODEL.this.k.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_special_uncollection));
                    }
                    if (SPECIALDETAILNEWVIEWMODEL.this.e == 2) {
                        SPECIALDETAILNEWVIEWMODEL.this.g.set(((RankVideoEntry) baseResponse.getResult()).getName());
                        SPECIALDETAILNEWVIEWMODEL.this.h.set(((RankVideoEntry) baseResponse.getResult()).getIcon());
                        SPECIALDETAILNEWVIEWMODEL.this.i.set(((RankVideoEntry) baseResponse.getResult()).getContent());
                        SPECIALDETAILNEWVIEWMODEL.this.j.set(((RankVideoEntry) baseResponse.getResult()).getUser_num() + "人已经收藏");
                    }
                    if (((RankVideoEntry) baseResponse.getResult()).getVod_list() != null && ((RankVideoEntry) baseResponse.getResult()).getVod_list().size() > 0) {
                        Iterator<RecommandVideosEntity> it = ((RankVideoEntry) baseResponse.getResult()).getVod_list().iterator();
                        while (it.hasNext()) {
                            SPECIALDETAILNEWVIEWMODEL.this.u.add(new w2(SPECIALDETAILNEWVIEWMODEL.this, it.next()));
                        }
                    } else {
                        if (SPECIALDETAILNEWVIEWMODEL.this.e == 2) {
                            SPECIALDETAILNEWVIEWMODEL.this.o.set(Boolean.TRUE);
                        }
                        if (SPECIALDETAILNEWVIEWMODEL.this.e >= 2) {
                            SPECIALDETAILNEWVIEWMODEL.this.s.call();
                        }
                    }
                    SPECIALDETAILNEWVIEWMODEL.this.t.call();
                }
            }
        }
    }

    public class b implements u<BaseResponse<CollectionVideoEntry>> {
        public void onError(Throwable th) {
        }

        public b() {
        }

        public void onSubscribe(jg.b bVar) {
            SPECIALDETAILNEWVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<CollectionVideoEntry> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                SpecialCollectionEntry specialCollectionEntry = new SpecialCollectionEntry();
                specialCollectionEntry.setId(((CollectionVideoEntry) baseResponse.getResult()).getTopic_id());
                SpecialCollectionDao.getInstance().insert(specialCollectionEntry);
            }
        }
    }

    public static /* synthetic */ int r(SPECIALDETAILNEWVIEWMODEL specialdetailnewviewmodel) {
        int i = specialdetailnewviewmodel.e;
        specialdetailnewviewmodel.e = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        if (((Boolean) this.l.get()).booleanValue()) {
            p.b("请至我的页面取消收藏");
            return;
        }
        this.l.set(Boolean.TRUE);
        this.q.setValue(1);
        this.k.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_special_collection));
    }

    public void x(int i, boolean z) {
        if (z) {
            this.e = 1;
        }
        HashMap map = new HashMap();
        map.put("topic_id", Integer.valueOf(i));
        map.put("pn", Integer.valueOf(this.e));
        ((z8.a) ((BaseViewModel) this).a).o(map).k(new c0()).e(new l()).e(new i9.c()).c(new a(z));
    }

    public void z(int i) {
        HashMap map = new HashMap();
        map.put("topic_id", Integer.valueOf(i));
        ((z8.a) ((BaseViewModel) this).a).e(map).e(new l()).e(new i9.c()).c(new b());
    }

    public SPECIALDETAILNEWVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = 1;
        this.f = 0;
        this.g = new ObservableField<>();
        this.h = new ObservableField<>();
        this.i = new ObservableField<>();
        this.j = new ObservableField<>();
        this.k = new ObservableField<>();
        this.l = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.m = new ObservableField<>(bool);
        this.n = new ObservableField<>(Boolean.TRUE);
        this.o = new ObservableField<>(bool);
        this.p = new SingleLiveEvent<>();
        this.q = new SingleLiveEvent<>();
        this.r = new SingleLiveEvent<>();
        this.s = new SingleLiveEvent<>();
        this.t = new SingleLiveEvent<>();
        this.u = new ObservableArrayList();
        this.v = c.d(new j5());
        this.w = new oj.b(new k5(this));
        this.x = new oj.b(new l5(this));
        this.y = new oj.b(new m5(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        } else if (!e.q()) {
            this.m.set(Boolean.FALSE);
            this.n.set(Boolean.TRUE);
            this.p.call();
        }
    }

    public void y(RecommandVideosEntity recommandVideosEntity) {
        if (!e.q()) {
            if (this.f == 1) {
                nj.a.a().b(new a0(recommandVideosEntity.getId()));
                d();
            } else {
                Bundle bundle = new Bundle();
                bundle.putInt("id", recommandVideosEntity.getId());
                startActivity(VideoPlayDetailActivity.class, bundle);
            }
        }
    }
}
