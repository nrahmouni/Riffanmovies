package com.mgs.carparking.model;

import ak.o;
import ak.r;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import bk.c;
import com.mgs.carparking.netbean.HotNewSearchEntry;
import com.mgs.carparking.netbean.SearchExtendEntry;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.vungle.mediation.R;
import da.g;
import fg.u;
import i9.f2;
import i9.h2;
import i9.l;
import i9.q4;
import i9.r4;
import i9.s4;
import i9.t4;
import i9.u4;
import i9.v4;
import i9.w4;
import i9.x4;
import i9.y4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class SEARCHCONTENTVIDEOVIEWMODEL extends BaseViewModel<z8.a> {
    public b A;
    public b B;
    public b C;
    public b<String> D;
    public b E;
    public ObservableList<h2> F;
    public c<h2> G;
    public ObservableList<f2> H;
    public c<f2> I;
    public HotNewSearchEntry e;
    public ObservableField<String> f;
    public ObservableField<String> g;
    public ObservableBoolean h;
    public ObservableBoolean i;
    public ObservableBoolean j;
    public ObservableBoolean k;
    public ObservableField<Boolean> l;
    public ObservableField<Boolean> m;
    public ObservableField<String> n;
    public SingleLiveEvent<Void> o;
    public SingleLiveEvent<String> p;
    public SingleLiveEvent<Void> q;
    public SingleLiveEvent<String> r;
    public SingleLiveEvent<Boolean> s;
    public SingleLiveEvent<Boolean> t;
    public ObservableField<Boolean> u;
    public SingleLiveEvent<Void> v;
    public b w;
    public b x;
    public b y;
    public b z;

    public class a implements u<BaseResponse<List<SearchExtendEntry>>> {
        public final /* synthetic */ String a;

        public void onError(Throwable th) {
        }

        public a(String str) {
            this.a = str;
        }

        public void onSubscribe(jg.b bVar) {
            SEARCHCONTENTVIDEOVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<SearchExtendEntry>> baseResponse) {
            if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                SEARCHCONTENTVIDEOVIEWMODEL.this.m.set(Boolean.FALSE);
                SEARCHCONTENTVIDEOVIEWMODEL.this.H.clear();
                for (int i = 0; i < ((List) baseResponse.getResult()).size(); i++) {
                    SEARCHCONTENTVIDEOVIEWMODEL searchcontentvideoviewmodel = SEARCHCONTENTVIDEOVIEWMODEL.this;
                    searchcontentvideoviewmodel.H.add(new f2(searchcontentvideoviewmodel, ((SearchExtendEntry) ((List) baseResponse.getResult()).get(i)).getVod_name(), this.a));
                }
                return;
            }
            SEARCHCONTENTVIDEOVIEWMODEL.this.H.clear();
            SEARCHCONTENTVIDEOVIEWMODEL.this.m.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        if (((String) this.f.get()).equals(r.a().getResources().getString(R.string.text_cannel))) {
            d();
            return;
        }
        if (o.b((CharSequence) this.g.get())) {
            return;
        }
        this.n.set((String) this.g.get());
        this.q.call();
        this.p.setValue((String) this.g.get());
        this.r.setValue((String) this.g.get());
        this.o.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        if (o.b((CharSequence) this.g.get())) {
            return;
        }
        this.n.set((String) this.g.get());
        this.q.call();
        this.p.setValue((String) this.g.get());
        this.r.setValue((String) this.g.get());
        this.o.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        this.q.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        this.s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.s.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.t.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        if (this.e != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", this.e.getVod_id());
            startActivity(VideoPlayDetailActivity.class, bundle);
        }
    }

    public void E() {
        ArrayList arrayList = new ArrayList();
        List<HotNewSearchEntry> listD = g.d("CACHE_HOT_SEARCH", HotNewSearchEntry.class);
        if (listD == null || listD.size() <= 0) {
            return;
        }
        this.F.clear();
        for (HotNewSearchEntry hotNewSearchEntry : listD) {
            if (!o.b(hotNewSearchEntry.getPic())) {
                arrayList.add(hotNewSearchEntry);
            }
            this.F.add(new h2(this, hotNewSearchEntry));
        }
        this.v.call();
    }

    public void F(String str) {
        HashMap map = new HashMap();
        map.put("kw", str);
        ((z8.a) ((BaseViewModel) this).a).n(map).e(new l()).e(new i9.c()).c(new a(str));
    }

    public SEARCHCONTENTVIDEOVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.f = new ObservableField<>(r.a().getResources().getString(R.string.text_cannel));
        this.g = new ObservableField<>("");
        this.h = new ObservableBoolean(true);
        this.i = new ObservableBoolean();
        this.j = new ObservableBoolean(true);
        this.k = new ObservableBoolean(false);
        Boolean bool = Boolean.FALSE;
        this.l = new ObservableField<>(bool);
        this.m = new ObservableField<>(bool);
        this.n = new ObservableField<>("");
        this.o = new SingleLiveEvent<>();
        this.p = new SingleLiveEvent<>();
        this.q = new SingleLiveEvent<>();
        this.r = new SingleLiveEvent<>();
        this.s = new SingleLiveEvent<>();
        this.t = new SingleLiveEvent<>();
        this.u = new ObservableField<>(bool);
        this.v = new SingleLiveEvent<>();
        this.w = new b(new q4(this));
        this.x = new b(new r4(this));
        this.y = new b(new s4(this));
        this.z = new b(new t4(this));
        this.A = new b(new u4(this));
        this.B = new b(new v4(this));
        this.C = new b(new w4(this));
        this.D = new b<>(new x4(this));
        this.E = new b(new y4(this));
        this.F = new ObservableArrayList();
        this.G = c.c(7, R.layout.item_home_search_hot_search);
        this.H = new ObservableArrayList();
        this.I = c.c(7, R.layout.item_search_extend_list);
        this.i.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(String str) {
        if (o.b(str)) {
            this.k.set(false);
            this.j.set(true);
            this.n.set("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        d();
    }
}
