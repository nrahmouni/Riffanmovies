package com.mgs.carparking.model;

import ak.r;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.netbean.DownloadInfoEntry;
import da.d0;
import da.g0;
import da.k;
import da.x;
import i9.g1;
import i9.h1;
import i9.i1;
import i9.j1;
import j9.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Response;

/* JADX INFO: compiled from: ITEMDOWNLOADINGVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends mj.c<DOWNLOADVIDEOVIEWMODEL> {
    public ObservableField<Boolean> b;
    public d0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f65d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f66e;
    public List<DownloadInfoEntry> f;
    public c g;
    public DOWNLOADVIDEOVIEWMODEL h;
    public DownloadInfoEntry i;
    public List<VideoDownloadEntity> j;
    public ObservableField<String> k;
    public ObservableField<String> l;
    public ObservableField<String> m;
    public ObservableField<String> n;
    public ObservableField<Integer> o;
    public ObservableField<String> p;
    public ObservableField<String> q;
    public ObservableField<Integer> r;
    public String s;
    public oj.b t;
    public oj.b u;
    public oj.b v;
    public oj.b w;

    /* JADX INFO: renamed from: com.mgs.carparking.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ITEMDOWNLOADINGVIEWMODEL.java */
    public class C0010a implements x.b {

        /* JADX INFO: renamed from: com.mgs.carparking.model.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ITEMDOWNLOADINGVIEWMODEL.java */
        public class RunnableC0011a implements Runnable {
            public RunnableC0011a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c.b();
                a aVar = a.this;
                aVar.f65d.removeCallbacks(aVar.g);
                nj.a.a().b(new l());
            }
        }

        public C0010a() {
        }

        @Override // da.x.b
        public void a(IOException iOException) {
            Log.i("wangyi", "get fail：" + iOException.toString());
        }

        @Override // da.x.b
        public void b(Response response) {
            Log.i("wangyi", response.body().toString());
            a.this.f65d.postDelayed(new RunnableC0011a(), 500L);
        }
    }

    /* JADX INFO: compiled from: ITEMDOWNLOADINGVIEWMODEL.java */
    public class b implements x.b {
        public b() {
        }

        @Override // da.x.b
        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        @Override // da.x.b
        public void b(Response response) {
            try {
                a.this.f66e = response.body().string();
                a aVar = a.this;
                Handler handler = aVar.f65d;
                if (handler != null) {
                    handler.removeCallbacks(aVar.g);
                    a aVar2 = a.this;
                    aVar2.f65d.postDelayed(aVar2.g, 500L);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: ITEMDOWNLOADINGVIEWMODEL.java */
    public class c implements Runnable {

        /* JADX INFO: renamed from: com.mgs.carparking.model.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ITEMDOWNLOADINGVIEWMODEL.java */
        public class C0012a extends v5.a<List<DownloadInfoEntry>> {
            public C0012a() {
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.d(a.this.f66e, DownloadInfoEntry.class)) {
                a aVar = a.this;
                aVar.f = (List) k.c(aVar.f66e, new C0012a().getType());
                Log.i("wangyi", "进入了23332" + a.this.f66e.toString());
                if (a.this.f.size() <= 0) {
                    a.this.c.b();
                    return;
                }
                for (int i = 0; i < a.this.f.size(); i++) {
                    if (((DownloadInfoEntry) a.this.f.get(i)).getDownload_status() == 2 && ((DownloadInfoEntry) a.this.f.get(i)).getResource().equals(a.this.s)) {
                        a aVar2 = a.this;
                        aVar2.q.set(g0.a(((DownloadInfoEntry) aVar2.f.get(i)).getDownload_size()));
                        a aVar3 = a.this;
                        aVar3.o.set(Integer.valueOf(((DownloadInfoEntry) aVar3.f.get(i)).getDownload_percent()));
                        a.this.p.set(g0.a(((DownloadInfoEntry) a.this.f.get(i)).getDownload_rate()) + "/s");
                    } else if (((DownloadInfoEntry) a.this.f.get(i)).getDownload_status() == 5 && ((DownloadInfoEntry) a.this.f.get(i)).getResource().equals(a.this.s)) {
                        a.this.r.set(5);
                        a.this.n.set(r.a().getResources().getString(R.string.str_download_tfail));
                    }
                    if (((DownloadInfoEntry) a.this.f.get(i)).getResource().equals(a.this.s) && ((DownloadInfoEntry) a.this.f.get(i)).getDownload_status() == 4) {
                        Log.i("wangyi", "进入了22");
                        a.this.c.b();
                        nj.a.a().b(new l());
                    }
                }
            }
        }
    }

    public a(@NonNull DOWNLOADVIDEOVIEWMODEL downloadvideoviewmodel, DownloadInfoEntry downloadInfoEntry, List<VideoDownloadEntity> list, boolean z) {
        super(downloadvideoviewmodel);
        this.b = new ObservableField<>(Boolean.FALSE);
        this.c = new d0();
        this.f65d = new Handler();
        this.f = new ArrayList();
        this.g = new c();
        this.k = new ObservableField<>("");
        this.l = new ObservableField<>("");
        this.m = new ObservableField<>("");
        this.n = new ObservableField<>("");
        this.o = new ObservableField<>();
        this.p = new ObservableField<>("");
        this.q = new ObservableField<>("");
        this.r = new ObservableField<>(0);
        this.s = "";
        this.t = new oj.b(new g1(this));
        this.u = new oj.b(new h1());
        this.v = new oj.b(new i1(this));
        this.w = new oj.b(new j1(this));
        this.h = downloadvideoviewmodel;
        this.i = downloadInfoEntry;
        this.j = list;
        if (downloadInfoEntry.getDownload_status() == 2) {
            this.r.set(2);
            this.n.set(r.a().getResources().getString(R.string.str_downloading));
        } else if (downloadInfoEntry.getDownload_status() == 3) {
            this.r.set(3);
            this.n.set(r.a().getResources().getString(R.string.str_pauseing));
        } else if (downloadInfoEntry.getDownload_status() == 1) {
            this.r.set(1);
            this.n.set(r.a().getResources().getString(R.string.str_stoping));
        } else if (downloadInfoEntry.getDownload_status() == 5) {
            this.r.set(5);
            this.n.set(r.a().getResources().getString(R.string.str_download_fail));
        }
        this.o.set(Integer.valueOf(downloadInfoEntry.getDownload_percent()));
        this.p.set(g0.a(downloadInfoEntry.getDownload_rate()) + "/s");
        this.q.set(g0.a(downloadInfoEntry.getDownload_size()));
        for (int i = 0; i < list.size(); i++) {
            if (downloadInfoEntry.getResource().equals(list.get(i).getStreamid())) {
                this.k.set(list.get(i).getCoverUrl());
                this.l.set(list.get(i).getComplete_name());
                this.m.set(list.get(i).getOrginal_url());
            }
        }
        if (downloadInfoEntry.getDownload_status() == 2) {
            this.s = downloadInfoEntry.getResource();
            this.c.c(2000L, new d0.b() { // from class: i9.k1
                @Override // da.d0.b
                public final void a(long j) {
                    this.a.p(j);
                }
            });
        }
    }

    public static /* synthetic */ void m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        if (this.h.e.get()) {
            ObservableField<Boolean> observableField = this.b;
            observableField.set(Boolean.valueOf(!((Boolean) observableField.get()).booleanValue()));
            if (!((Boolean) this.b.get()).booleanValue()) {
                this.h.t.remove(this);
                this.h.f.set(r.a().getResources().getString(R.string.text_all_select));
            } else {
                this.h.t.add(this);
                if (this.h.u.size() == this.h.t.size()) {
                    this.h.f.set(r.a().getResources().getString(R.string.text_unall_select));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.n.set(r.a().getResources().getString(R.string.str_downloading));
        this.r.set(2);
        this.i.setDownload_status(2);
        k("http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + this.i.getResource() + "&type=3", 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        if (AppApplication.port <= 0 || this.h.e.get()) {
            return;
        }
        if (((Integer) this.r.get()).intValue() != 2 && ((Integer) this.r.get()).intValue() != 1) {
            this.n.set(r.a().getResources().getString(R.string.str_downloading));
            this.r.set(2);
            this.i.setDownload_status(2);
            k("http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + this.i.getResource() + "&type=3", 2);
            return;
        }
        this.n.set(r.a().getResources().getString(R.string.str_pauseing));
        this.r.set(3);
        this.i.setDownload_status(3);
        ObservableField<Integer> observableField = this.o;
        observableField.set((Integer) observableField.get());
        k("http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + this.i.getResource() + "&type=4", 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(long j) {
        j("http://127.0.0.1:" + AppApplication.port + "/control?msg=download_info");
    }

    public void j(String str) {
        Log.i("wangyi", "下载链接为：" + str);
        x.a(str, new b());
    }

    public void k(String str, int i) {
        Log.i("wangyi", "downloadurl：" + str);
        x.a(str, new C0010a());
    }
}
