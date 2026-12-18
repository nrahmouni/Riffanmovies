package u9;

import ak.d;
import ak.k;
import ak.o;
import ak.r;
import android.util.Log;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.db.VideoAdLookDao;
import com.mgs.carparking.db.VideoStayTimeDao;
import com.mgs.carparking.netbean.AdInfoEntry;
import com.mgs.carparking.netbean.ShortVideoSysConfEntry;
import da.c0;
import da.e;
import da.l0;
import fg.u;
import i9.l;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import lg.g;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.http.BaseResponse;

/* JADX INFO: compiled from: SplashImp.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c {
    public t9.a a;

    /* JADX INFO: compiled from: SplashImp.java */
    public class a implements u<BaseResponse<List<ShortVideoSysConfEntry>>> {
        public void onSubscribe(jg.b bVar) {
        }

        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<ShortVideoSysConfEntry>> baseResponse) {
            Log.e("conftime", "conf完成:" + System.currentTimeMillis());
            Log.e("conftime", "resp.isOk():" + baseResponse.getCode());
            if (!baseResponse.isOk()) {
                if (c.this.a != null) {
                    c.this.a.isConf(false);
                    return;
                }
                return;
            }
            Log.e("conftime", "resp.getResult()" + baseResponse.getResult().size());
            if (baseResponse.getResult() == null || baseResponse.getResult().size() <= 0) {
                k.h(r.a()).i("key_vip_online_audit", false);
            } else {
                ShortVideoSysConfEntry shortVideoSysConfEntry = null;
                for (int i = 0; i < baseResponse.getResult().size(); i++) {
                    if (30000 == baseResponse.getResult().get(i).getVersion()) {
                        shortVideoSysConfEntry = baseResponse.getResult().get(i);
                    }
                }
                if (shortVideoSysConfEntry == null || !e.t(shortVideoSysConfEntry.getChannel(), e.f(BaseApplication.getInstance()))) {
                    k.h(r.a()).i("key_vip_online_audit", false);
                } else {
                    k.h(r.a()).i("key_vip_online_audit", true);
                }
            }
            if (c.this.a != null) {
                c.this.a.isConf(true);
            }
        }

        public void onError(Throwable th) {
            Log.e("conftime", "conf完成:" + th.toString());
            if (c.this.a != null) {
                c.this.a.isConf(false);
            }
        }
    }

    /* JADX INFO: compiled from: SplashImp.java */
    public class b implements u<BaseResponse<AdInfoEntry>> {
        public void onSubscribe(jg.b bVar) {
        }

        public b() {
        }

        public void onError(Throwable th) {
            if (c.this.a != null) {
                c.this.a.setAdInfo(null);
            }
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<AdInfoEntry> baseResponse) {
            if (!baseResponse.isOk()) {
                if (c.this.a != null) {
                    c.this.a.setAdInfo(null);
                }
            } else if (c.this.a != null) {
                c.this.a.setAdInfo(baseResponse.getResult());
            }
        }
    }

    public static /* synthetic */ void g(Throwable th) throws Exception {
    }

    public void e() {
        Log.e("conftime", "conf开始:" + System.currentTimeMillis());
        HashMap map = new HashMap();
        map.put("conf_key", "conf_key1");
        u8.a.a().R(map).e(new l()).e(new i9.c()).k(new c0()).c(new a());
    }

    public final void h() {
        HashMap map = new HashMap();
        if (e.j() == 5) {
            map.put("cgl", e.l());
        }
        u8.a.a().c(map).e(new l()).e(new i9.c()).l(new g() { // from class: u9.a
            public final void accept(Object obj) throws Exception {
                c.f((BaseResponse) obj);
            }
        }, new g() { // from class: u9.b
            public final void accept(Object obj) throws Exception {
                c.g((Throwable) obj);
            }
        });
    }

    public c(t9.a aVar) {
        this.a = aVar;
        AdNumShowDao.getInstance().insertHistory();
        da.c.h(false);
        h();
        if (l0.s() > 0) {
            if (System.currentTimeMillis() - l0.s() > 604800000) {
                l0.m0(1);
            } else {
                l0.m0(0);
            }
        }
        l0.v0(System.currentTimeMillis());
        if (o.b(l0.t())) {
            l0.w0(d.c());
        }
        if (!l0.t().equals(d.c())) {
            l0.o0(0);
            l0.I0(0);
            l0.w0(d.c());
            VideoStayTimeDao.getInstance().clearHistory();
            l0.c1(0L);
            l0.y0(0);
            l0.H0(0);
            l0.L0(0);
            l0.g0(0);
            AdNumShowDao.getInstance().update();
            VideoAdLookDao.getInstance().clearHistory();
        }
        try {
            if (!o.b(l0.r()) && System.currentTimeMillis() - d.a(l0.r()) > 86400000) {
                if (o.b(l0.H())) {
                    l0.P0(1);
                } else if (!l0.H().equals(d.c())) {
                    l0.P0(1);
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void f(BaseResponse baseResponse) throws Exception {
        if (baseResponse.isOk()) {
            da.g.f("CACHE_HOME_TITLE_LIST", (List) baseResponse.getResult());
        }
    }

    public void d() {
        u8.a.a().F().e(new l()).e(new i9.c()).k(new c0()).c(new b());
    }
}
