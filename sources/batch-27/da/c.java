package da;

import android.util.Log;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.db.SpecialCollectionDao;
import com.mgs.carparking.db.VideoCollectionDao;
import com.mgs.carparking.dbtable.SpecialCollectionEntry;
import com.mgs.carparking.dbtable.VideoCollectionEntry;
import com.mgs.carparking.netbean.AdInfoEntry;
import com.mgs.carparking.netbean.AdSysConfEntry;
import com.mgs.carparking.netbean.UrgeMoreEntry;
import com.mgs.carparking.netbean.UserDeviceEntity;
import java.io.IOException;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.http.BaseResponse;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import okhttp3.Response;

/* JADX INFO: compiled from: ApiRequestUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c {

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class a implements fg.u<BaseResponse<String>> {
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
        }

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class b implements x.b {
        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            Log.i("wangyi", "get成功：");
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class d implements fg.u<BaseResponse<String>> {
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
        }

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class e implements fg.u<BaseResponse<UserDeviceEntity>> {
        public void onSubscribe(jg.b bVar) {
        }

        public void onError(Throwable th) {
            Log.i("wangyi", "错误为：" + th.toString());
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<UserDeviceEntity> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                if (((UserDeviceEntity) baseResponse.getResult()).getUser_info() != null) {
                    l0.b1(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getSvip_validity());
                    l0.Y0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().is_svip());
                    l0.X0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getUser_id());
                    l0.U0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getToken());
                    l0.F0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getLogin_type());
                    if (((UserDeviceEntity) baseResponse.getResult()).getUser_info().is_vip() == 1) {
                        l0.A0(true);
                    } else {
                        l0.A0(false);
                    }
                    if (ak.o.b(l0.r()) && !ak.o.b(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getCreate_time())) {
                        l0.u0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getCreate_time());
                        try {
                            if (System.currentTimeMillis() - ak.d.a(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getCreate_time()) > 86400000) {
                                l0.P0(1);
                            } else {
                                l0.P0(0);
                            }
                        } catch (ParseException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                if (((UserDeviceEntity) baseResponse.getResult()).getSys_conf() != null) {
                    if (((UserDeviceEntity) baseResponse.getResult()).getSys_conf() != null && ((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_conf() != null) {
                        AppApplication.apiList = ((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_conf();
                        AppApplication.ex_tab_name = ((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getEx_tab_name();
                        ak.k.h(ak.r.a()).n("CACHE_DOMAIN_LIST", ((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_conf());
                        nj.a.a().b(new j9.h());
                    }
                    if (!ak.o.b(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2()) && !l0.o().equals(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2())) {
                        l0.q0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2());
                        RetrofitUrlManager.getInstance().setGlobalDomain(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2());
                    }
                    if (!ak.o.c(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getExternal_h5_url())) {
                        l0.S0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getExternal_h5_url());
                    }
                    if (!ak.o.c(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getUser_h5_url())) {
                        l0.J0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getUser_h5_url());
                    }
                    l0.N0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getShare_content());
                    l0.D0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().is_projection());
                    l0.e1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getWebsite());
                    l0.G0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getMax_view_num());
                    l0.k0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getAd_view_time() * 1000);
                    l0.d0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getShow_ad_time() * 1000);
                    l0.T0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getToday_view_ad());
                    l0.e0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getAd_download_num());
                    if (!ak.o.b(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getHide_ad())) {
                        l0.j0(Integer.parseInt(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getHide_ad()));
                    }
                    l0.x0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getFeedback_tags());
                    if (!ak.o.b(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getVod_feedback_tags())) {
                        l0.d1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getVod_feedback_tags());
                    }
                    if (((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getShow_open_screen_ad_time() > 0) {
                        l0.f1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getShow_open_screen_ad_time());
                    }
                    l0.g1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getPrivacy_url());
                    l0.s0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getCustomer_service_url());
                    l0.K0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getIos_p_card_list());
                }
                c.e(1);
                c.d(2);
            }
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class f implements fg.u<BaseResponse<List<VideoCollectionEntry>>> {
        public final /* synthetic */ int a;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public f(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<VideoCollectionEntry>> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0 && this.a == 1) {
                VideoCollectionDao.getInstance().clearHistory();
                Iterator it = ((List) baseResponse.getResult()).iterator();
                while (it.hasNext()) {
                    VideoCollectionDao.getInstance().insert((VideoCollectionEntry) it.next());
                }
            }
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class g implements fg.u<BaseResponse<List<SpecialCollectionEntry>>> {
        public final /* synthetic */ int a;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public g(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<SpecialCollectionEntry>> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0 && this.a == 2) {
                SpecialCollectionDao.getInstance().clearHistory();
                Iterator it = ((List) baseResponse.getResult()).iterator();
                while (it.hasNext()) {
                    SpecialCollectionDao.getInstance().insert((SpecialCollectionEntry) it.next());
                }
            }
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class h implements fg.u<BaseResponse<String>> {
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
        }

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class i implements fg.u<BaseResponse<AdInfoEntry>> {
        public final /* synthetic */ boolean a;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public i(boolean z) {
            this.a = z;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<AdInfoEntry> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                ak.k.h(ak.r.a()).l(baseResponse.getResult());
                AppApplication.adInfoEntry = (AdInfoEntry) baseResponse.getResult();
                c.i(this.a, false);
            }
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class j implements fg.u<BaseResponse<String>> {
        public final /* synthetic */ boolean a;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public j(boolean z) {
            this.a = z;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                l0.M0((String) baseResponse.getResult());
                if (this.a) {
                    AppApplication.loadP2pSdk();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class k implements fg.u<BaseResponse<AdSysConfEntry>> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;

        public void onSubscribe(jg.b bVar) {
        }

        public k(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<AdSysConfEntry> baseResponse) {
            Log.e("conftime", "AppApplicationconf结束:" + System.currentTimeMillis());
            if (!baseResponse.isOk() || baseResponse.getResult() == null) {
                if (this.a) {
                    AppApplication.loadAdConf(l0.b(), l0.c(), l0.a());
                    return;
                }
                return;
            }
            if (this.a) {
                AppApplication.loadAdConf(((AdSysConfEntry) baseResponse.getResult()).getSdk_4(), ((AdSysConfEntry) baseResponse.getResult()).getSdk_2(), ((AdSysConfEntry) baseResponse.getResult()).getSdk_2_key());
            } else if (!this.b && (!l0.b().equals(((AdSysConfEntry) baseResponse.getResult()).getSdk_4()) || !l0.c().equals(((AdSysConfEntry) baseResponse.getResult()).getSdk_2()))) {
                AppApplication.loadAdConf(((AdSysConfEntry) baseResponse.getResult()).getSdk_4(), ((AdSysConfEntry) baseResponse.getResult()).getSdk_2(), ((AdSysConfEntry) baseResponse.getResult()).getSdk_2_key());
            }
            l0.b0(((AdSysConfEntry) baseResponse.getResult()).getSdk_4());
            l0.c0(((AdSysConfEntry) baseResponse.getResult()).getSdk_2());
            l0.a0(((AdSysConfEntry) baseResponse.getResult()).getSdk_2_key());
        }

        public void onError(Throwable th) {
            if (this.a) {
                AppApplication.loadAdConf(l0.b(), l0.c(), l0.a());
            }
        }
    }

    /* JADX INFO: renamed from: da.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApiRequestUtil.java */
    public class C0001c implements fg.u<BaseResponse<UrgeMoreEntry>> {
        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<UrgeMoreEntry> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                ak.p.b(((UrgeMoreEntry) baseResponse.getResult()).getMsg());
            }
        }
    }

    public static void b(String str) {
        HashMap map = new HashMap();
        map.put("type", 5);
        map.put("content", str);
        u8.a.a().s(map).e(new i9.l()).e(new i9.c()).c(new d());
    }

    public static void c(int i2, int i3, int i5, int i6, int i8, int i10, int i11, int i12) {
        HashMap map = new HashMap();
        map.put("log_type", Integer.valueOf(i2));
        map.put("ad_type", Integer.valueOf(i3));
        map.put("ad_source_id", Integer.valueOf(i5));
        map.put("ad_position", Integer.valueOf(i6));
        map.put("ad_id", Integer.valueOf(i8));
        map.put("is_success", Integer.valueOf(i10));
        map.put("vod_id", Integer.valueOf(i11));
        map.put("collection", Integer.valueOf(i12));
        u8.a.a().i(map).e(new i9.l()).e(new i9.c()).c(new a());
    }

    public static void d(int i2) {
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(i2));
        if (da.e.j() == 18) {
            map.put("uvgl", da.e.l());
        }
        u8.a.a().d(map).e(new i9.l()).e(new i9.c()).c(new g(i2));
    }

    public static void e(int i2) {
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(i2));
        if (da.e.j() == 18) {
            map.put("uvgl", da.e.l());
        }
        u8.a.a().J(map).e(new i9.l()).e(new i9.c()).c(new f(i2));
    }

    public static void f(String str) {
        HashMap map = new HashMap();
        map.put("invited_by", str);
        map.put("is_install", da.e.p() ? "1" : "0");
        u8.a.a().G(map).k(new c0()).e(new i9.l()).e(new i9.c()).c(new e());
    }

    public static void g(int i2) {
        x.a("http://127.0.0.1:" + AppApplication.port + "/control?msg=net_info&nettype=" + i2, new b());
    }

    public static void h(boolean z) {
        HashMap map = new HashMap();
        map.put("conf_key", "p2p_config");
        u8.a.a().g(map).e(new i9.l()).e(new i9.c()).k(new c0()).c(new j(z));
    }

    public static void i(boolean z, boolean z2) {
        Log.e("conftime", "AppApplicationconf开始:" + System.currentTimeMillis());
        HashMap map = new HashMap();
        map.put("conf_key", "ad_appid");
        u8.a.a().O(map).e(new i9.l()).e(new i9.c()).k(new c0()).c(new k(z, z2));
    }

    public static void j(String str, int i2, int i3, int i5, int i6, int i8) {
        HashMap map = new HashMap();
        map.put("tj_code", str);
        map.put("type", Integer.valueOf(i2));
        map.put("data_id", Integer.valueOf(i3));
        map.put("data_pid", Integer.valueOf(i5));
        map.put("user_id", l0.Q() + "");
        map.put("vod_id", Integer.valueOf(i6));
        map.put("user_id", Integer.valueOf(i8));
        u8.a.a().x(map).e(new i9.l()).e(new i9.c()).c(new h());
    }

    public static void k(int i2) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        u8.a.a().C(map).e(new i9.l()).e(new i9.c()).c(new C0001c());
    }

    public static void a(boolean z) {
        u8.a.a().F().e(new i9.l()).e(new i9.c()).k(new c0()).c(new i(z));
    }
}
