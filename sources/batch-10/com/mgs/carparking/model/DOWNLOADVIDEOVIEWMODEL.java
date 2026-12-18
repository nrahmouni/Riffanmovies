package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import android.app.Dialog;
import android.util.Log;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.databinding.DialogVideoDeleteBinding;
import com.mgs.carparking.db.VideoDownloadDao;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.netbean.DownloadInfoEntry;
import com.mgs.carparking.ui.mine.DownloadVideoActivity;
import com.mgs.carparking.ui.mine.DownloadingAdapter;
import da.d0;
import da.g0;
import da.x;
import i9.c1;
import i9.q;
import i9.s;
import i9.t;
import j9.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import oj.b;
import okhttp3.Response;
import sa.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DOWNLOADVIDEOVIEWMODEL extends BaseViewModel<z8.a> {
    public ObservableBoolean e;
    public ObservableField<String> f;
    public List<VideoDownloadEntity> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public boolean j;
    public ObservableField<Boolean> k;
    public ObservableField<Boolean> l;
    public d0 m;
    public Dialog n;
    public DialogVideoDeleteBinding o;
    public DownloadVideoActivity p;
    public c1 q;
    public com.mgs.carparking.model.a r;
    public boolean s;
    public ObservableArrayList<com.mgs.carparking.model.a> t;
    public ObservableArrayList<com.mgs.carparking.model.a> u;
    public c<com.mgs.carparking.model.a> v;
    public b w;
    public b x;
    public b y;
    public b z;

    public class a implements x.b {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            Log.i("wangyi", "Success");
            if (DOWNLOADVIDEOVIEWMODEL.this.s) {
                VideoDownloadDao.getInstance().deleteHistory(this.a);
            } else {
                VideoDownloadDao.getInstance().deleteHistory(this.a);
            }
            if (DOWNLOADVIDEOVIEWMODEL.this.u.size() == 0) {
                DOWNLOADVIDEOVIEWMODEL.this.k.set(Boolean.TRUE);
                DOWNLOADVIDEOVIEWMODEL.this.l.set(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        this.n.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.n.dismiss();
        if (this.s) {
            q(((VideoDownloadEntity) this.q.d.get(0)).getStreamid());
        } else {
            this.u.remove(this.r);
            q(this.r.i.getResource());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        if (!((String) this.f.get()).equals(r.a().getResources().getString(R.string.text_all_select))) {
            Iterator it = this.u.iterator();
            while (it.hasNext()) {
                ((com.mgs.carparking.model.a) it.next()).b.set(Boolean.FALSE);
                this.t.clear();
            }
            this.f.set(r.a().getResources().getString(R.string.text_all_select));
            return;
        }
        for (com.mgs.carparking.model.a aVar : this.u) {
            aVar.b.set(Boolean.TRUE);
            this.t.add(aVar);
        }
        this.f.set(r.a().getResources().getString(R.string.text_unall_select));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        for (com.mgs.carparking.model.a aVar : this.t) {
            this.u.remove(aVar);
            d0 d0Var = aVar.c;
            if (d0Var != null) {
                d0Var.b();
                aVar.c = null;
            }
            q(aVar.i.getResource());
        }
        if (this.u.size() == 0) {
            this.e.set(false);
        }
    }

    public void delete(com.mgs.carparking.model.a aVar) {
        this.r = aVar;
        this.s = false;
        if (this.n == null) {
            this.n = h.a(this.p.getContext(), this.o.getRoot(), true);
        }
        this.n.show();
    }

    public void onDestroy() {
        if (this.u.size() > 0) {
            for (int i = 0; i < this.u.size(); i++) {
                ((com.mgs.carparking.model.a) this.u.get(i)).c.b();
                ((com.mgs.carparking.model.a) this.u.get(i)).d.removeCallbacks(((com.mgs.carparking.model.a) this.u.get(i)).g);
            }
        }
        super.onDestroy();
    }

    public void q(String str) {
        String str2 = "http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + str + "&type=5";
        Log.i("wangyi", "删除链接为：" + str2);
        x.a(str2, new a(str));
    }

    public DOWNLOADVIDEOVIEWMODEL(@NonNull Application application, z8.a aVar, d0 d0Var, DownloadVideoActivity downloadVideoActivity) {
        super(application, aVar);
        this.e = new ObservableBoolean(false);
        this.f = new ObservableField<>(r.a().getResources().getString(R.string.text_all_select));
        this.g = new ArrayList();
        this.h = new ObservableField<>();
        this.i = new ObservableField<>();
        this.j = true;
        Boolean bool = Boolean.FALSE;
        this.k = new ObservableField<>(bool);
        this.l = new ObservableField<>(bool);
        this.s = false;
        this.t = new ObservableArrayList<>();
        this.u = new ObservableArrayList<>();
        this.v = c.c(7, R.layout.item_downnloading_video);
        this.w = new b(new q(this));
        this.x = new b(new i9.r(this));
        this.y = new b(new s(this));
        this.z = new b(new t(this));
        this.m = d0Var;
        this.p = downloadVideoActivity;
        DialogVideoDeleteBinding dialogVideoDeleteBinding = (DialogVideoDeleteBinding) DataBindingUtil.inflate(LayoutInflater.from(r.a()), R.layout.dialog_video_delete, null, false);
        this.o = dialogVideoDeleteBinding;
        dialogVideoDeleteBinding.a(this);
        this.h.set(r.a().getResources().getString(R.string.text_use_space) + g0.b(application) + "，");
        this.i.set(r.a().getResources().getString(R.string.text_unuse_space, g0.c(application)));
        this.g = VideoDownloadDao.getInstance().queryHistory();
        Log.i("wangyi", "下载的数据为：" + this.g.toString());
        if (this.g.size() > 0) {
            this.k.set(bool);
            this.l.set(Boolean.TRUE);
        } else {
            this.l.set(bool);
            this.k.set(Boolean.TRUE);
        }
    }

    public void p(List<DownloadInfoEntry> list, DownloadingAdapter downloadingAdapter) {
        boolean z;
        if (list.size() > 0 && this.g.size() > 0) {
            if (this.j) {
                this.m.b();
                if (this.u.size() > 0) {
                    for (int i = 0; i < this.u.size(); i++) {
                        ((com.mgs.carparking.model.a) this.u.get(i)).c.b();
                        ((com.mgs.carparking.model.a) this.u.get(i)).d.removeCallbacks(((com.mgs.carparking.model.a) this.u.get(i)).g);
                    }
                }
                if (this.u.size() > 0) {
                    z = false;
                } else {
                    z = true;
                }
                int i2 = 0;
                boolean z2 = false;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (list.get(i3).getDownload_percent() < 100) {
                        if (!z && i2 < this.u.size()) {
                            this.u.set(i2, new com.mgs.carparking.model.a(this, list.get(i3), this.g, false));
                            i2++;
                        } else {
                            this.u.add(new com.mgs.carparking.model.a(this, list.get(i3), this.g, false));
                        }
                    } else {
                        for (int i4 = 0; i4 < this.g.size(); i4++) {
                            if (list.get(i3).getResource().equals(this.g.get(i4).getStreamid())) {
                                VideoDownloadDao.getInstance().updateHistory(1, this.g.get(i4).getStreamid(), list.get(i3).getDownload_size());
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        this.g = VideoDownloadDao.getInstance().queryHistory();
                        nj.a.a().b(new j(this.g));
                    }
                }
                if (!z) {
                    while (i2 < this.u.size()) {
                        this.u.remove(i2);
                        i2++;
                    }
                }
                if (this.u.size() == 0) {
                    this.k.set(Boolean.TRUE);
                    this.l.set(Boolean.FALSE);
                    this.m.b();
                }
            }
        } else {
            this.l.set(Boolean.FALSE);
            this.k.set(Boolean.TRUE);
            this.m.b();
            this.m = null;
            VideoDownloadDao.getInstance().clearHistory();
        }
        this.j = false;
    }
}
