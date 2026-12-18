package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.db.VideoDownloadDao;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import da.x;
import i9.f1;
import i9.m;
import i9.n;
import j9.k;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import oj.b;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DOWNLOADCOMPLETESECONDVIEWMODEL extends ToolbarViewModel<z8.a> {
    public ObservableBoolean n;
    public ObservableArrayList<f1> o;
    public ObservableField<String> p;
    public ObservableArrayList<f1> q;
    public c<f1> r;
    public b s;
    public b t;

    public class a implements x.b {
        public a() {
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            Log.i("wangyi", "Success");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        for (f1 f1Var : this.o) {
            this.q.remove(f1Var);
            p("http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + f1Var.d.getStreamid() + "&type=5");
            VideoDownloadDao.getInstance().deleteHistory(f1Var.d);
        }
        nj.a.a().b(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        if (!((String) this.p.get()).equals(getApplication().getResources().getString(R.string.text_all_select))) {
            Iterator it = this.q.iterator();
            while (it.hasNext()) {
                ((f1) it.next()).f.set(Boolean.FALSE);
                this.o.clear();
            }
            this.p.set(getApplication().getResources().getString(R.string.text_all_select));
            return;
        }
        for (f1 f1Var : this.q) {
            f1Var.f.set(Boolean.TRUE);
            this.o.add(f1Var);
        }
        this.p.set(getApplication().getResources().getString(R.string.text_unall_select));
    }

    public void p(String str) {
        Log.i("wangyi", "下载链接为：" + str);
        x.a(str, new a());
    }

    public void q(List<VideoDownloadEntity> list) {
        ((ToolbarViewModel) this).f.set(list.get(0).getName());
        for (int i = 0; i < list.size(); i++) {
            this.q.add(new f1(this, list.get(i), list));
        }
    }

    public DOWNLOADCOMPLETESECONDVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.n = new ObservableBoolean(false);
        this.o = new ObservableArrayList<>();
        this.p = new ObservableField<>(getApplication().getResources().getString(R.string.text_all_select));
        this.q = new ObservableArrayList<>();
        this.r = c.c(7, R.layout.item_download_complete_second);
        this.s = new b(new m(this));
        this.t = new b(new n(this));
        ((ToolbarViewModel) this).h.set(true);
    }

    public void m() {
        super.m();
        if (this.n.get()) {
            ((ToolbarViewModel) this).g.set(r.a().getResources().getString(R.string.text_delete));
            this.n.set(false);
            this.o.clear();
            Iterator it = this.q.iterator();
            while (it.hasNext()) {
                ((f1) it.next()).f.set(Boolean.FALSE);
            }
            return;
        }
        ((ToolbarViewModel) this).g.set(r.a().getResources().getString(R.string.text_cannel));
        this.n.set(true);
    }
}
