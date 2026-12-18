package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.ExtensionRecordEntry;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import da.c0;
import fg.u;
import i9.l;
import i9.l1;
import i9.y;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EXTENSIONRECORDVIEWMODEL extends ToolbarViewModel<z8.a> {
    public ObservableField<Boolean> n;
    public ObservableField<Boolean> o;
    public ObservableArrayList<l1> p;
    public c<l1> q;
    public b r;

    public class a implements u<BaseResponse<ExtensionRecordEntry>> {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<ExtensionRecordEntry> baseResponse) {
            EXTENSIONRECORDVIEWMODEL.this.c();
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() == null) {
                    EXTENSIONRECORDVIEWMODEL.this.o.set(Boolean.TRUE);
                    EXTENSIONRECORDVIEWMODEL.this.n.set(Boolean.FALSE);
                } else {
                    if (((ExtensionRecordEntry) baseResponse.getResult()).getInvited_list() == null || ((ExtensionRecordEntry) baseResponse.getResult()).getInvited_list().size() <= 0) {
                        EXTENSIONRECORDVIEWMODEL.this.o.set(Boolean.TRUE);
                        EXTENSIONRECORDVIEWMODEL.this.n.set(Boolean.FALSE);
                        return;
                    }
                    ObservableField<Boolean> observableField = EXTENSIONRECORDVIEWMODEL.this.o;
                    Boolean bool = Boolean.FALSE;
                    observableField.set(bool);
                    EXTENSIONRECORDVIEWMODEL.this.n.set(bool);
                    EXTENSIONRECORDVIEWMODEL.this.p(((ExtensionRecordEntry) baseResponse.getResult()).getInvited_list());
                }
            }
        }

        public void onError(Throwable th) {
            EXTENSIONRECORDVIEWMODEL.this.c();
            EXTENSIONRECORDVIEWMODEL.this.o.set(Boolean.FALSE);
            EXTENSIONRECORDVIEWMODEL.this.n.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            EXTENSIONRECORDVIEWMODEL.this.b(bVar);
        }
    }

    public void p(List<ExtensionRecordEntry.InvitedList> list) {
        for (int i = 0; i < list.size(); i++) {
            this.p.add(new l1(this, list.get(i)));
        }
    }

    public EXTENSIONRECORDVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        Boolean bool = Boolean.FALSE;
        this.n = new ObservableField<>(bool);
        this.o = new ObservableField<>(bool);
        this.p = new ObservableArrayList<>();
        this.q = c.c(7, R.layout.item_extension_record);
        this.r = new b(new y(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.str_extension_histroy));
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void q() {
        j();
        ((z8.a) ((BaseViewModel) this).a).p().k(new c0()).e(new l()).e(new i9.c()).c(new a());
    }
}
