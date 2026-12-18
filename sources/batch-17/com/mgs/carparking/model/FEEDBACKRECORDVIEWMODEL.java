package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import bk.c;
import bk.d;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.FeedbackRecordEntry;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import fg.u;
import i9.a0;
import i9.b0;
import i9.l;
import i9.o1;
import j9.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import mj.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class FEEDBACKRECORDVIEWMODEL extends ToolbarViewModel<z8.a> {
    public ObservableField<Boolean> n;
    public ObservableField<Boolean> o;
    public ObservableField<Boolean> p;
    public SingleLiveEvent<String> q;
    public ObservableList<e> r;
    public c<e> s;
    public oj.b t;
    public oj.b u;

    public class a implements d<e> {
        public a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(c cVar, int i, e eVar) {
            String strValueOf = String.valueOf(eVar.a());
            if (strValueOf.equals("TYPE_FEEDBACK_FIRST")) {
                cVar.f(7, R.layout.item_feedback_record_first);
            } else if (strValueOf.equals("TYPE_FEEDBACK_NEXT")) {
                cVar.f(7, R.layout.item_feedback_record);
            }
        }
    }

    public class b implements u<BaseResponse<List<FeedbackRecordEntry>>> {
        public b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<FeedbackRecordEntry>> baseResponse) {
            FEEDBACKRECORDVIEWMODEL.this.c();
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() == null || ((List) baseResponse.getResult()).size() <= 0) {
                    FEEDBACKRECORDVIEWMODEL.this.o.set(Boolean.TRUE);
                    ObservableField<Boolean> observableField = FEEDBACKRECORDVIEWMODEL.this.n;
                    Boolean bool = Boolean.FALSE;
                    observableField.set(bool);
                    FEEDBACKRECORDVIEWMODEL.this.p.set(bool);
                    return;
                }
                ObservableField<Boolean> observableField2 = FEEDBACKRECORDVIEWMODEL.this.o;
                Boolean bool2 = Boolean.FALSE;
                observableField2.set(bool2);
                FEEDBACKRECORDVIEWMODEL.this.n.set(bool2);
                FEEDBACKRECORDVIEWMODEL.this.p.set(Boolean.TRUE);
                FEEDBACKRECORDVIEWMODEL.this.q((List) baseResponse.getResult());
            }
        }

        public void onError(Throwable th) {
            FEEDBACKRECORDVIEWMODEL.this.c();
            ObservableField<Boolean> observableField = FEEDBACKRECORDVIEWMODEL.this.o;
            Boolean bool = Boolean.FALSE;
            observableField.set(bool);
            FEEDBACKRECORDVIEWMODEL.this.n.set(Boolean.TRUE);
            FEEDBACKRECORDVIEWMODEL.this.p.set(bool);
        }

        public void onSubscribe(jg.b bVar) {
            FEEDBACKRECORDVIEWMODEL.this.b(bVar);
        }
    }

    public void q(List<FeedbackRecordEntry> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new o1(this, list.get(i), "TYPE_FEEDBACK_NEXT", i));
        }
        this.r.addAll(arrayList);
    }

    public FEEDBACKRECORDVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        Boolean bool = Boolean.FALSE;
        this.n = new ObservableField<>(bool);
        this.o = new ObservableField<>(bool);
        this.p = new ObservableField<>(bool);
        this.q = new SingleLiveEvent<>();
        this.r = new ObservableArrayList();
        this.s = c.d(new a());
        this.t = new oj.b(new a0(this));
        this.u = new oj.b(new b0(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.str_feedback_histroy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        d();
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void r() {
        nj.a.a().c(new n(false));
        j();
        ((z8.a) ((BaseViewModel) this).a).Q(new HashMap()).e(new l()).e(new i9.c()).c(new b());
    }
}
