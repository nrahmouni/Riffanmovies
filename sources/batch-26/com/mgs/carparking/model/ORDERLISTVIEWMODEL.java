package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.OrderListEntry;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import da.c0;
import fg.u;
import i9.d2;
import i9.l;
import i9.l4;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ORDERLISTVIEWMODEL extends ToolbarViewModel<z8.a> {
    public ObservableField<Boolean> n;
    public ObservableField<Boolean> o;
    public ObservableArrayList<d2> p;
    public c<d2> q;
    public b r;

    public class a implements u<BaseResponse<List<OrderListEntry>>> {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<OrderListEntry>> baseResponse) {
            ORDERLISTVIEWMODEL.this.c();
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() == null) {
                    ORDERLISTVIEWMODEL.this.o.set(Boolean.TRUE);
                    ORDERLISTVIEWMODEL.this.n.set(Boolean.FALSE);
                } else {
                    if (baseResponse.getResult() == null || ((List) baseResponse.getResult()).size() <= 0) {
                        ORDERLISTVIEWMODEL.this.o.set(Boolean.TRUE);
                        ORDERLISTVIEWMODEL.this.n.set(Boolean.FALSE);
                        return;
                    }
                    ObservableField<Boolean> observableField = ORDERLISTVIEWMODEL.this.o;
                    Boolean bool = Boolean.FALSE;
                    observableField.set(bool);
                    ORDERLISTVIEWMODEL.this.n.set(bool);
                    ORDERLISTVIEWMODEL.this.p((List) baseResponse.getResult());
                }
            }
        }

        public void onError(Throwable th) {
            ORDERLISTVIEWMODEL.this.c();
            ORDERLISTVIEWMODEL.this.o.set(Boolean.FALSE);
            ORDERLISTVIEWMODEL.this.n.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            ORDERLISTVIEWMODEL.this.b(bVar);
        }
    }

    public void p(List<OrderListEntry> list) {
        for (int i = 0; i < list.size(); i++) {
            this.p.add(new d2(this, list.get(i)));
        }
    }

    public ORDERLISTVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        Boolean bool = Boolean.FALSE;
        this.n = new ObservableField<>(bool);
        this.o = new ObservableField<>(bool);
        this.p = new ObservableArrayList<>();
        this.q = c.c(7, R.layout.item_order_list);
        this.r = new b(new l4(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.str_order_list));
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void q() {
        j();
        ((z8.a) ((BaseViewModel) this).a).N().k(new c0()).e(new l()).e(new i9.c()).c(new a());
    }
}
