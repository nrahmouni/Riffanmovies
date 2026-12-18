package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.ExtensionShareEntry;
import com.mgs.carparking.ui.mine.share.ExtensionRecordActivity;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import da.c0;
import fg.u;
import i9.c;
import i9.l;
import i9.z;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EXTENSIONSHAREVIEWMODEL extends ToolbarViewModel<z8.a> {
    public SingleLiveEvent<ExtensionShareEntry> n;
    public SingleLiveEvent<Void> o;
    public ObservableField<String> p;
    public ObservableField<String> q;
    public ObservableField<String> r;
    public ObservableField<String> s;
    public b t;

    public class a implements u<BaseResponse<ExtensionShareEntry>> {
        public a() {
        }

        @Override // fg.u
        public void onError(Throwable th) {
            EXTENSIONSHAREVIEWMODEL.this.c();
        }

        @Override // fg.u
        public void onSubscribe(jg.b bVar) {
            EXTENSIONSHAREVIEWMODEL.this.b(bVar);
        }

        @Override // fg.u
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<ExtensionShareEntry> baseResponse) {
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() != null) {
                    EXTENSIONSHAREVIEWMODEL.this.c();
                    EXTENSIONSHAREVIEWMODEL.this.n.setValue((ExtensionShareEntry) baseResponse.getResult());
                    EXTENSIONSHAREVIEWMODEL.this.q.set(r.a().getResources().getString(R.string.str_my_code) + ((ExtensionShareEntry) baseResponse.getResult()).getInvited_by());
                    EXTENSIONSHAREVIEWMODEL.this.r.set(r.a().getResources().getString(R.string.str_sharenum, ((ExtensionShareEntry) baseResponse.getResult()).getInvited_count() + " "));
                    return;
                }
                EXTENSIONSHAREVIEWMODEL.this.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.o.call();
    }

    public EXTENSIONSHAREVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.n = new SingleLiveEvent<>();
        this.o = new SingleLiveEvent<>();
        this.p = new ObservableField<>();
        this.q = new ObservableField<>();
        this.r = new ObservableField<>();
        this.s = new ObservableField<>();
        this.t = new b(new z(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.str_mine_extension));
        ((ToolbarViewModel) this).h.set(true);
        ((ToolbarViewModel) this).g.set(r.a().getResources().getString(R.string.str_extension_histroy));
    }

    public void m() {
        super.m();
        startActivity(ExtensionRecordActivity.class);
    }

    public void p() {
        j();
        ((z8.a) ((BaseViewModel) this).a).M().k(new c0()).e(new l()).e(new c()).c(new a());
    }
}
