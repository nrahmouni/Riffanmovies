package com.mgs.carparking.model;

import ak.o;
import ak.p;
import ak.r;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.ChannelTypeItemEntry;
import com.mgs.carparking.netbean.ChannnelFilterEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.ui.homecontent.videosearch.SearchContentVideoActivity;
import da.c0;
import fg.u;
import i9.d;
import i9.e;
import i9.f;
import i9.g;
import i9.h;
import i9.i;
import i9.j;
import i9.k;
import i9.l;
import i9.p0;
import i9.q0;
import i9.s0;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class CHANNELVIEWMODEL extends BaseViewModel<z8.a> {
    public c<q0> A;
    public ObservableList<s0> B;
    public c<s0> C;
    public ObservableList<s0> D;
    public c<s0> E;
    public ObservableList<s0> F;
    public c<s0> G;
    public ObservableList<s0> H;
    public c<s0> I;
    public oj.b J;
    public oj.b K;
    public oj.b L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64e;
    public int f;
    public ObservableField<String> g;
    public String h;
    public String i;
    public String j;
    public String k;
    public ObservableField<Boolean> l;
    public ObservableField<Boolean> m;
    public ObservableField<Boolean> n;
    public ObservableField<Boolean> o;
    public ObservableField<Boolean> p;
    public ObservableField<String> q;
    public SingleLiveEvent<Void> r;
    public SingleLiveEvent<Void> s;
    public SingleLiveEvent<Void> t;
    public SingleLiveEvent<Void> u;
    public SingleLiveEvent<Void> v;
    public SingleLiveEvent<Integer> w;
    public ObservableList<p0> x;
    public c<p0> y;
    public ObservableList<q0> z;

    public class a implements u<BaseResponse<List<ChannnelFilterEntry>>> {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<ChannnelFilterEntry>> baseResponse) {
            ObservableField<Boolean> observableField = CHANNELVIEWMODEL.this.m;
            Boolean bool = Boolean.FALSE;
            observableField.set(bool);
            CHANNELVIEWMODEL.this.n.set(bool);
            CHANNELVIEWMODEL.this.D((List) baseResponse.getResult());
        }

        public void onError(Throwable th) {
            CHANNELVIEWMODEL.this.n.set(Boolean.FALSE);
            CHANNELVIEWMODEL.this.m.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            CHANNELVIEWMODEL.this.b(bVar);
        }
    }

    public class b implements u<BaseResponse<List<RecommandVideosEntity>>> {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        public void onError(Throwable th) {
            ObservableField<Boolean> observableField = CHANNELVIEWMODEL.this.p;
            Boolean bool = Boolean.FALSE;
            observableField.set(bool);
            CHANNELVIEWMODEL.this.n.set(bool);
            CHANNELVIEWMODEL.this.m.set(Boolean.TRUE);
            CHANNELVIEWMODEL.this.o.set(bool);
        }

        public void onSubscribe(jg.b bVar) {
            CHANNELVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<RecommandVideosEntity>> baseResponse) {
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() != null) {
                    if (CHANNELVIEWMODEL.this.f64e == 1) {
                        CHANNELVIEWMODEL.this.x.clear();
                    }
                    if (this.a) {
                        CHANNELVIEWMODEL.this.r.call();
                    }
                    ObservableField<Boolean> observableField = CHANNELVIEWMODEL.this.o;
                    Boolean bool = Boolean.FALSE;
                    observableField.set(bool);
                    CHANNELVIEWMODEL.this.m.set(bool);
                    if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                        CHANNELVIEWMODEL.this.p.set(bool);
                        for (int i = 0; i < ((List) baseResponse.getResult()).size(); i++) {
                            CHANNELVIEWMODEL.this.x.add(new p0(CHANNELVIEWMODEL.this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)));
                        }
                    } else {
                        if (CHANNELVIEWMODEL.this.f64e == 1) {
                            CHANNELVIEWMODEL.this.o.set(bool);
                            CHANNELVIEWMODEL.this.p.set(Boolean.TRUE);
                        }
                        CHANNELVIEWMODEL.this.s.call();
                    }
                    CHANNELVIEWMODEL.x(CHANNELVIEWMODEL.this);
                    CHANNELVIEWMODEL.this.t.call();
                    return;
                }
                return;
            }
            CHANNELVIEWMODEL.this.r.call();
            CHANNELVIEWMODEL.this.p.set(Boolean.TRUE);
            ObservableField<Boolean> observableField2 = CHANNELVIEWMODEL.this.n;
            Boolean bool2 = Boolean.FALSE;
            observableField2.set(bool2);
            CHANNELVIEWMODEL.this.m.set(bool2);
            CHANNELVIEWMODEL.this.o.set(bool2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        startActivity(SearchContentVideoActivity.class);
    }

    public static /* synthetic */ int x(CHANNELVIEWMODEL channelviewmodel) {
        int i = channelviewmodel.f64e;
        channelviewmodel.f64e = i + 1;
        return i;
    }

    public void A(int i, String str) {
        if (((Boolean) this.l.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            if (i == i2 && !((Boolean) ((s0) this.F.get(i)).c.get()).booleanValue()) {
                ((s0) this.F.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((s0) this.F.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.text_video_type_all))) {
            this.j = "";
        } else {
            this.j = str;
        }
        this.p.set(Boolean.FALSE);
        this.x.clear();
        this.o.set(Boolean.TRUE);
        this.v.call();
        S(true);
    }

    public void B(int i, String str) {
        if (((Boolean) this.l.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.H.size(); i2++) {
            if (i == i2 && !((Boolean) ((s0) this.H.get(i)).c.get()).booleanValue()) {
                ((s0) this.H.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((s0) this.H.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.str_paixu))) {
            this.k = "";
        } else {
            this.k = str;
        }
        this.p.set(Boolean.FALSE);
        this.x.clear();
        this.o.set(Boolean.TRUE);
        this.v.call();
        S(true);
    }

    public void C(List<String> list) {
        this.D.clear();
        for (int i = 0; i < list.size(); i++) {
            this.D.add(new s0(this, list.get(i), i, 2));
        }
    }

    public void D(List<ChannnelFilterEntry> list) {
        this.z.clear();
        for (int i = 0; i < list.size(); i++) {
            ChannnelFilterEntry channnelFilterEntry = list.get(i);
            Log.i("wangyi", "数据为：" + channnelFilterEntry.getId() + "--" + channnelFilterEntry.getName() + "---" + this.f);
            if (channnelFilterEntry.getId() == this.f && channnelFilterEntry.getMsg() != null && channnelFilterEntry.getMsg().size() > 0) {
                for (int i2 = 0; i2 < channnelFilterEntry.getMsg().size(); i2++) {
                    if (((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getName().equals(VastAttributes.TYPE)) {
                        G(((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getData());
                    } else if (((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getName().equals("area")) {
                        C(((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getData());
                    } else if (((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getName().equals("year")) {
                        H(((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getData());
                    } else if (((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getName().equals("sort")) {
                        E(((ChannelTypeItemEntry) channnelFilterEntry.getMsg().get(i2)).getData());
                    }
                }
            }
        }
    }

    public void E(List<String> list) {
        this.H.clear();
        for (int i = 0; i < list.size(); i++) {
            this.H.add(new s0(this, list.get(i), i, 4));
        }
    }

    public String F() {
        String string;
        String str;
        String str2;
        int i = this.f;
        String string2 = "";
        if (i == 1) {
            string = r.a().getResources().getString(R.string.text_movie);
        } else if (i == 2) {
            string = r.a().getResources().getString(R.string.text_tv);
        } else if (i == 3) {
            string = r.a().getResources().getString(R.string.text_zongyi);
        } else {
            string = i == 4 ? r.a().getResources().getString(R.string.text_dongman) : "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        if (o.b(this.i)) {
            str = "";
        } else {
            str = " " + this.i;
        }
        sb.append(str);
        if (o.b(this.h)) {
            str2 = "";
        } else {
            str2 = " " + this.h;
        }
        sb.append(str2);
        if (!o.b(this.j)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" ");
            sb2.append(this.j);
            if (!o.b(this.k)) {
                string2 = " " + this.k;
            }
            sb2.append(string2);
            string2 = sb2.toString();
        }
        sb.append(string2);
        return sb.toString();
    }

    public void G(List<String> list) {
        this.B.clear();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (o.b(this.i)) {
                s0 s0Var = new s0(this, list.get(i2), i2, 1);
                if (i2 == 0) {
                    s0Var.c.set(Boolean.TRUE);
                }
                this.B.add(s0Var);
            } else if (list.get(i2).equals(this.i)) {
                s0 s0Var2 = new s0(this, list.get(i2), i2, 1);
                s0Var2.c.set(Boolean.TRUE);
                this.B.add(s0Var2);
                i = i2;
            } else {
                this.B.add(new s0(this, list.get(i2), i2, 1));
            }
        }
        this.w.setValue(Integer.valueOf(i));
    }

    public void H(List<String> list) {
        this.F.clear();
        for (int i = 0; i < list.size(); i++) {
            this.F.add(new s0(this, list.get(i), i, 3));
        }
    }

    public void R() {
        ((z8.a) this.a).m().k(new c0()).e(new l()).e(new i9.c()).c(new a());
    }

    public void S(boolean z) {
        if (z) {
            this.f64e = 1;
            this.l.set(Boolean.TRUE);
        }
        HashMap map = new HashMap();
        map.put("type_id", Integer.valueOf(this.f));
        map.put(VastAttributes.TYPE, this.i);
        map.put("area", this.h);
        map.put("year", this.j);
        map.put("sort", this.k);
        map.put("pn", Integer.valueOf(this.f64e));
        ((z8.a) this.a).B(map).k(new c0()).e(new l()).e(new i9.c()).c(new b(z));
    }

    public void y(int i, String str) {
        if (((Boolean) this.l.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            if (i == i2 && !((Boolean) ((s0) this.B.get(i)).c.get()).booleanValue()) {
                ((s0) this.B.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((s0) this.B.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.text_video_type_all))) {
            this.i = "";
        } else {
            this.i = str;
        }
        this.x.clear();
        this.p.set(Boolean.FALSE);
        this.o.set(Boolean.TRUE);
        this.v.call();
        S(true);
    }

    public void z(int i, String str) {
        if (((Boolean) this.l.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.D.size(); i2++) {
            if (i == i2 && !((Boolean) ((s0) this.D.get(i)).c.get()).booleanValue()) {
                ((s0) this.D.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((s0) this.D.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.text_video_type_all))) {
            this.h = "";
        } else {
            this.h = str;
        }
        this.p.set(Boolean.FALSE);
        this.x.clear();
        this.o.set(Boolean.TRUE);
        this.v.call();
        S(true);
    }

    public CHANNELVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.f64e = 1;
        this.f = 1;
        this.g = new ObservableField<>();
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        Boolean bool = Boolean.TRUE;
        this.l = new ObservableField<>(bool);
        Boolean bool2 = Boolean.FALSE;
        this.m = new ObservableField<>(bool2);
        this.n = new ObservableField<>(bool);
        this.o = new ObservableField<>(bool2);
        this.p = new ObservableField<>(bool2);
        this.q = new ObservableField<>("");
        this.r = new SingleLiveEvent<>();
        this.s = new SingleLiveEvent<>();
        this.t = new SingleLiveEvent<>();
        this.u = new SingleLiveEvent<>();
        this.v = new SingleLiveEvent<>();
        this.w = new SingleLiveEvent<>();
        this.x = new ObservableArrayList();
        this.y = c.d(new i9.b());
        this.z = new ObservableArrayList();
        this.A = c.d(new d());
        this.B = new ObservableArrayList();
        this.C = c.d(new e());
        this.D = new ObservableArrayList();
        this.E = c.d(new f());
        this.F = new ObservableArrayList();
        this.G = c.d(new g());
        this.H = new ObservableArrayList();
        this.I = c.d(new h());
        this.J = new oj.b(new i(this));
        this.K = new oj.b(new j(this));
        this.L = new oj.b(new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
            return;
        }
        if (!da.e.q()) {
            this.m.set(Boolean.FALSE);
            this.n.set(Boolean.TRUE);
            this.h = "";
            this.i = "";
            this.j = "";
            this.k = "";
            R();
            S(true);
        }
    }

    public void T(RecommandVideosEntity recommandVideosEntity) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", recommandVideosEntity.getId());
            startActivity(VideoPlayDetailActivity.class, bundle);
        }
    }
}
