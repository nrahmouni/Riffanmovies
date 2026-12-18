package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.db.VideoDownloadDao;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import da.g0;
import da.x;
import i9.c1;
import i9.o;
import i9.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.goldze.mvvmhabit.base.BaseViewModel;
import oj.b;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DOWNLOADCOMPLETEVIEWMODEL extends BaseViewModel<z8.a> {
    public ObservableField<String> e;
    public ObservableField<String> f;
    public ObservableBoolean g;
    public ObservableField<String> h;
    public ObservableField<Boolean> i;
    public ObservableArrayList<c1> j;
    public ObservableArrayList<c1> k;
    public c<c1> l;
    public b m;
    public b n;

    public class a implements x.b {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            Log.i("wangyi", InitializationStatus.SUCCESS);
            VideoDownloadDao.getInstance().deleteHistory(this.a);
            if (DOWNLOADCOMPLETEVIEWMODEL.this.k.size() == 0) {
                DOWNLOADCOMPLETEVIEWMODEL.this.i.set(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        if (!((String) this.h.get()).equals(getApplication().getResources().getString(R.string.text_all_select))) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                ((c1) it.next()).b.set(Boolean.FALSE);
                this.j.clear();
            }
            this.h.set(getApplication().getResources().getString(R.string.text_all_select));
            return;
        }
        for (c1 c1Var : this.k) {
            c1Var.b.set(Boolean.TRUE);
            this.j.add(c1Var);
        }
        this.h.set(getApplication().getResources().getString(R.string.text_unall_select));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        Iterator it = this.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            c1 c1Var = (c1) it.next();
            this.k.remove(c1Var);
            if (c1Var.d.size() > 1) {
                for (int i = 0; i < c1Var.d.size(); i++) {
                    o(((VideoDownloadEntity) c1Var.d.get(i)).getStreamid());
                }
            } else {
                o(((VideoDownloadEntity) c1Var.d.get(0)).getStreamid());
            }
        }
        if (this.k.size() == 0) {
            this.g.set(false);
        }
    }

    @RequiresApi(api = RendererCapabilities.ADAPTIVE_SUPPORT_MASK)
    public void n(List<VideoDownloadEntity> list) {
        this.i.set(Boolean.FALSE);
        for (int i = 0; i < list.size(); i++) {
            for (int size = list.size() - 1; size > i; size--) {
                if (list.get(i).getStreamid().equals(list.get(size).getStreamid())) {
                    list.remove(size);
                }
            }
        }
        ArrayList<VideoDownloadEntity> arrayList = new ArrayList();
        this.k.clear();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).getComplete() == 1) {
                arrayList.add(list.get(i2));
            }
        }
        if (arrayList.size() > 0) {
            HashMap map = new HashMap();
            for (VideoDownloadEntity videoDownloadEntity : arrayList) {
                List arrayList2 = (List) map.get(Integer.valueOf(videoDownloadEntity.getId()));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(Integer.valueOf(videoDownloadEntity.getId()), arrayList2);
                }
                arrayList2.add(videoDownloadEntity);
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                this.k.add(new c1(this, (List) ((Map.Entry) it.next()).getValue()));
            }
        }
    }

    public void o(String str) {
        String str2 = "http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + str + "&type=5";
        Log.i("wangyi", "删除链接为：" + str2);
        x.a(str2, new a(str));
    }

    public DOWNLOADCOMPLETEVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = new ObservableField<>();
        this.f = new ObservableField<>();
        this.g = new ObservableBoolean(false);
        this.h = new ObservableField<>(getApplication().getResources().getString(R.string.text_all_select));
        this.i = new ObservableField<>(Boolean.TRUE);
        this.j = new ObservableArrayList<>();
        this.k = new ObservableArrayList<>();
        this.l = c.c(7, R.layout.item_downnload_complete_video);
        this.m = new b(new o(this));
        this.n = new b(new p(this));
        this.e.set(r.a().getResources().getString(R.string.text_use_space) + g0.b(application) + "，");
        this.f.set(r.a().getResources().getString(R.string.text_unuse_space, g0.c(application)));
    }
}
