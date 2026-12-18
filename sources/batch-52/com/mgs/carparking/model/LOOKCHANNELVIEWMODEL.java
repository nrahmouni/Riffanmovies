package com.mgs.carparking.model;

import ak.o;
import ak.p;
import ak.r;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.ChannnelFilterEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.ui.homecontent.videosearch.SearchContentVideoActivity;
import da.c0;
import da.e;
import fg.u;
import i9.a2;
import i9.c2;
import i9.l;
import i9.l3;
import i9.m3;
import i9.n3;
import i9.o3;
import i9.p3;
import i9.q3;
import i9.r3;
import i9.s3;
import i9.t3;
import i9.u3;
import i9.y1;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class LOOKCHANNELVIEWMODEL extends BaseViewModel<z8.a> {
    public ObservableList<c2> A;
    public c<c2> B;
    public ObservableList<c2> C;
    public c<c2> D;
    public ObservableList<c2> E;
    public c<c2> F;
    public ObservableList<c2> G;
    public c<c2> H;
    public oj.b I;
    public oj.b J;
    public oj.b K;
    public oj.b L;
    public int e;
    public int f;
    public String g;
    public String h;
    public String i;
    public String j;
    public ObservableField<Boolean> k;
    public ObservableField<Boolean> l;
    public ObservableField<Boolean> m;
    public ObservableField<Boolean> n;
    public ObservableField<Boolean> o;
    public SingleLiveEvent<Void> p;
    public SingleLiveEvent<Void> q;
    public SingleLiveEvent<Void> r;
    public SingleLiveEvent<Void> s;
    public SingleLiveEvent<Void> t;
    public SingleLiveEvent<Integer> u;
    public SingleLiveEvent<Void> v;
    public ObservableList<y1> w;
    public c<y1> x;
    public ObservableList<a2> y;
    public c<a2> z;

    public class a implements u<BaseResponse<List<ChannnelFilterEntry>>> {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<ChannnelFilterEntry>> baseResponse) {
            ObservableField<Boolean> observableField = LOOKCHANNELVIEWMODEL.this.l;
            Boolean bool = Boolean.FALSE;
            observableField.set(bool);
            LOOKCHANNELVIEWMODEL.this.m.set(bool);
            if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() != 0) {
                LOOKCHANNELVIEWMODEL.this.F((List) baseResponse.getResult());
            } else {
                LOOKCHANNELVIEWMODEL.this.m.set(bool);
                LOOKCHANNELVIEWMODEL.this.l.set(Boolean.TRUE);
            }
        }

        public void onError(Throwable th) {
            LOOKCHANNELVIEWMODEL.this.m.set(Boolean.FALSE);
            LOOKCHANNELVIEWMODEL.this.l.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            LOOKCHANNELVIEWMODEL.this.b(bVar);
        }
    }

    public class b implements u<BaseResponse<List<RecommandVideosEntity>>> {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        public void onError(Throwable th) {
            ObservableField<Boolean> observableField = LOOKCHANNELVIEWMODEL.this.o;
            Boolean bool = Boolean.FALSE;
            observableField.set(bool);
            LOOKCHANNELVIEWMODEL.this.m.set(bool);
            LOOKCHANNELVIEWMODEL.this.l.set(Boolean.TRUE);
            LOOKCHANNELVIEWMODEL.this.n.set(bool);
        }

        public void onSubscribe(jg.b bVar) {
            LOOKCHANNELVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<RecommandVideosEntity>> baseResponse) {
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() != null) {
                    if (LOOKCHANNELVIEWMODEL.this.e == 1) {
                        LOOKCHANNELVIEWMODEL.this.w.clear();
                    }
                    if (this.a) {
                        LOOKCHANNELVIEWMODEL.this.p.call();
                    }
                    ObservableField<Boolean> observableField = LOOKCHANNELVIEWMODEL.this.n;
                    Boolean bool = Boolean.FALSE;
                    observableField.set(bool);
                    LOOKCHANNELVIEWMODEL.this.l.set(bool);
                    if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                        LOOKCHANNELVIEWMODEL.this.o.set(bool);
                        for (int i = 0; i < ((List) baseResponse.getResult()).size(); i++) {
                            LOOKCHANNELVIEWMODEL.this.w.add(new y1(LOOKCHANNELVIEWMODEL.this, (RecommandVideosEntity) ((List) baseResponse.getResult()).get(i)));
                        }
                    } else {
                        if (LOOKCHANNELVIEWMODEL.this.e == 1) {
                            LOOKCHANNELVIEWMODEL.this.n.set(bool);
                            LOOKCHANNELVIEWMODEL.this.o.set(Boolean.TRUE);
                        }
                        LOOKCHANNELVIEWMODEL.this.q.call();
                    }
                    LOOKCHANNELVIEWMODEL.y(LOOKCHANNELVIEWMODEL.this);
                    LOOKCHANNELVIEWMODEL.this.r.call();
                    return;
                }
                return;
            }
            LOOKCHANNELVIEWMODEL.this.p.call();
            LOOKCHANNELVIEWMODEL.this.o.set(Boolean.TRUE);
            ObservableField<Boolean> observableField2 = LOOKCHANNELVIEWMODEL.this.m;
            Boolean bool2 = Boolean.FALSE;
            observableField2.set(bool2);
            LOOKCHANNELVIEWMODEL.this.l.set(bool2);
            LOOKCHANNELVIEWMODEL.this.n.set(bool2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() {
        startActivity(SearchContentVideoActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        this.v.call();
    }

    public static /* synthetic */ int y(LOOKCHANNELVIEWMODEL lookchannelviewmodel) {
        int i = lookchannelviewmodel.e;
        lookchannelviewmodel.e = i + 1;
        return i;
    }

    public void A(int i, String str) {
        if (((Boolean) this.k.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.A.size(); i2++) {
            if (i == i2 && !((Boolean) ((c2) this.A.get(i)).c.get()).booleanValue()) {
                ((c2) this.A.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((c2) this.A.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.text_video_type_all))) {
            this.h = "";
        } else {
            this.h = str;
        }
        this.w.clear();
        this.o.set(Boolean.FALSE);
        this.n.set(Boolean.TRUE);
        this.t.call();
        V(true);
    }

    public void B(int i, String str) {
        if (((Boolean) this.k.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.C.size(); i2++) {
            if (i == i2 && !((Boolean) ((c2) this.C.get(i)).c.get()).booleanValue()) {
                ((c2) this.C.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((c2) this.C.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.text_video_type_all))) {
            this.g = "";
        } else {
            this.g = str;
        }
        this.o.set(Boolean.FALSE);
        this.w.clear();
        this.n.set(Boolean.TRUE);
        this.t.call();
        V(true);
    }

    public void C(int i, String str) {
        if (((Boolean) this.k.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            if (i == i2 && !((Boolean) ((c2) this.E.get(i)).c.get()).booleanValue()) {
                ((c2) this.E.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((c2) this.E.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.text_video_type_all))) {
            this.i = "";
        } else {
            this.i = str;
        }
        this.o.set(Boolean.FALSE);
        this.w.clear();
        this.n.set(Boolean.TRUE);
        this.t.call();
        V(true);
    }

    public void D(int i, String str) {
        if (((Boolean) this.k.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.G.size(); i2++) {
            if (i == i2 && !((Boolean) ((c2) this.G.get(i)).c.get()).booleanValue()) {
                ((c2) this.G.get(i)).c.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((c2) this.G.get(i2)).c.set(Boolean.FALSE);
            }
        }
        if (str.equals(r.a().getResources().getString(R.string.str_paixu))) {
            this.j = "";
        } else {
            this.j = str;
        }
        this.o.set(Boolean.FALSE);
        this.w.clear();
        this.n.set(Boolean.TRUE);
        this.t.call();
        V(true);
    }

    public void E(List<String> list) {
        this.C.clear();
        for (int i = 0; i < list.size(); i++) {
            this.C.add(new c2(this, list.get(i), i, 2));
        }
    }

    public void F(List<ChannnelFilterEntry> list) {
        this.y.clear();
        for (int i = 0; i < list.size(); i++) {
            ChannnelFilterEntry channnelFilterEntry = list.get(i);
            this.y.add(new a2(this, channnelFilterEntry, i, this.f));
            if (i == 0) {
                this.f = channnelFilterEntry.getId();
                this.n.set(Boolean.TRUE);
                V(true);
                if (channnelFilterEntry.getMsg() != null && channnelFilterEntry.getMsg().size() > 0) {
                    for (int i2 = 0; i2 < channnelFilterEntry.getMsg().size(); i2++) {
                        if (channnelFilterEntry.getMsg().get(i2).getName().equals("type")) {
                            I(channnelFilterEntry.getMsg().get(i2).getData());
                        } else if (channnelFilterEntry.getMsg().get(i2).getName().equals("audio_lang")) {
                            E(channnelFilterEntry.getMsg().get(i2).getData());
                        } else if (channnelFilterEntry.getMsg().get(i2).getName().equals("year")) {
                            J(channnelFilterEntry.getMsg().get(i2).getData());
                        } else if (channnelFilterEntry.getMsg().get(i2).getName().equals("sort")) {
                            G(channnelFilterEntry.getMsg().get(i2).getData());
                        }
                    }
                }
            }
        }
    }

    public void G(List<String> list) {
        this.G.clear();
        for (int i = 0; i < list.size(); i++) {
            this.G.add(new c2(this, list.get(i), i, 4));
        }
    }

    public String H() {
        String string;
        String str;
        String str2;
        String str3;
        int i = this.f;
        String str4 = "";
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
        if (o.b(this.h)) {
            str = "";
        } else {
            str = " " + this.h;
        }
        sb.append(str);
        if (o.b(this.g)) {
            str2 = "";
        } else {
            str2 = " " + this.g;
        }
        sb.append(str2);
        if (o.b(this.i)) {
            str3 = "";
        } else {
            str3 = " " + this.i;
        }
        sb.append(str3);
        if (!o.b(this.j)) {
            str4 = " " + this.j;
        }
        sb.append(str4);
        return sb.toString();
    }

    public void I(List<String> list) {
        this.A.clear();
        for (int i = 0; i < list.size(); i++) {
            this.A.add(new c2(this, list.get(i), i, 1));
        }
    }

    public void J(List<String> list) {
        this.E.clear();
        for (int i = 0; i < list.size(); i++) {
            this.E.add(new c2(this, list.get(i), i, 3));
        }
    }

    public void U() {
        ((z8.a) ((BaseViewModel) this).a).m().k(new c0()).e(new l()).e(new i9.c()).c(new a());
    }

    public void V(boolean z) {
        if (z) {
            this.e = 1;
            this.k.set(Boolean.TRUE);
        }
        HashMap map = new HashMap();
        map.put("type_id", Integer.valueOf(this.f));
        map.put("type", this.h);
        map.put("audio_lang", this.g);
        map.put("year", this.i);
        map.put("sort", this.j);
        map.put("pn", Integer.valueOf(this.e));
        ((z8.a) ((BaseViewModel) this).a).B(map).k(new c0()).e(new l()).e(new i9.c()).c(new b(z));
    }

    public void z(int i, ChannnelFilterEntry channnelFilterEntry) {
        if (((Boolean) this.k.get()).booleanValue()) {
            return;
        }
        for (int i2 = 0; i2 < this.y.size(); i2++) {
            if (i == i2 && !((Boolean) ((a2) this.y.get(i)).d.get()).booleanValue()) {
                ((a2) this.y.get(i)).d.set(Boolean.TRUE);
            } else if (i == i2) {
                return;
            } else {
                ((a2) this.y.get(i2)).d.set(Boolean.FALSE);
            }
        }
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.f = channnelFilterEntry.getId();
        if (channnelFilterEntry.getMsg() != null && channnelFilterEntry.getMsg().size() > 0) {
            for (int i3 = 0; i3 < channnelFilterEntry.getMsg().size(); i3++) {
                if (channnelFilterEntry.getMsg().get(i3).getName().equals("type")) {
                    I(channnelFilterEntry.getMsg().get(i3).getData());
                } else if (channnelFilterEntry.getMsg().get(i3).getName().equals("audio_lang")) {
                    E(channnelFilterEntry.getMsg().get(i3).getData());
                } else if (channnelFilterEntry.getMsg().get(i3).getName().equals("year")) {
                    J(channnelFilterEntry.getMsg().get(i3).getData());
                } else if (channnelFilterEntry.getMsg().get(i3).getName().equals("sort")) {
                    G(channnelFilterEntry.getMsg().get(i3).getData());
                }
            }
        }
        this.o.set(Boolean.FALSE);
        this.n.set(Boolean.TRUE);
        this.t.call();
        V(true);
    }

    public LOOKCHANNELVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = 1;
        this.f = 1;
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        Boolean bool = Boolean.TRUE;
        this.k = new ObservableField<>(bool);
        Boolean bool2 = Boolean.FALSE;
        this.l = new ObservableField<>(bool2);
        this.m = new ObservableField<>(bool);
        this.n = new ObservableField<>(bool2);
        this.o = new ObservableField<>(bool2);
        this.p = new SingleLiveEvent<>();
        this.q = new SingleLiveEvent<>();
        this.r = new SingleLiveEvent<>();
        this.s = new SingleLiveEvent<>();
        this.t = new SingleLiveEvent<>();
        this.u = new SingleLiveEvent<>();
        this.v = new SingleLiveEvent<>();
        this.w = new ObservableArrayList();
        this.x = c.d(new l3());
        this.y = new ObservableArrayList();
        this.z = c.d(new m3());
        this.A = new ObservableArrayList();
        this.B = c.d(new n3());
        this.C = new ObservableArrayList();
        this.D = c.d(new o3());
        this.E = new ObservableArrayList();
        this.F = c.d(new p3());
        this.G = new ObservableArrayList();
        this.H = c.d(new q3());
        this.I = new oj.b(new r3(this));
        this.J = new oj.b(new s3(this));
        this.K = new oj.b(new t3(this));
        this.L = new oj.b(new u3(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
            return;
        }
        if (!e.q()) {
            this.l.set(Boolean.FALSE);
            this.m.set(Boolean.TRUE);
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = "";
            U();
        }
    }

    public void W(RecommandVideosEntity recommandVideosEntity) {
        if (!e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", recommandVideosEntity.getId());
            startActivity(VideoPlayDetailActivity.class, bundle);
        }
    }
}
