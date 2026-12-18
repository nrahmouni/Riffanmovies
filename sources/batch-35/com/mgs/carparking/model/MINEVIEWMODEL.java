package com.mgs.carparking.model;

import ak.d;
import ak.k;
import ak.o;
import ak.r;
import android.app.Application;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mbridge.msdk.playercommon.VideoNativePlayer;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.MineUserInfo;
import com.mgs.carparking.netbean.UserDeviceEntity;
import com.mgs.carparking.ui.login.LoginActivity;
import com.mgs.carparking.ui.mine.DownloadActivity;
import com.mgs.carparking.ui.mine.EditMineActivity;
import com.mgs.carparking.ui.mine.HistoryActivity;
import com.mgs.carparking.ui.mine.OrderListActivity;
import com.mgs.carparking.ui.mine.SettingActivity;
import com.mgs.carparking.ui.mine.collection.CollectionActivity;
import com.mgs.carparking.ui.mine.feedback.FeedbackActivity;
import com.mgs.carparking.ui.mine.share.ExtensionShareActivity;
import com.mgs.carparking.ui.web.GameActivity;
import com.mgs.carparking.ui.web.WebActivity;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.mediation.R;
import da.c;
import da.c0;
import da.e;
import da.l0;
import fg.u;
import i9.a4;
import i9.b4;
import i9.c4;
import i9.d4;
import i9.e4;
import i9.f4;
import i9.g4;
import i9.h4;
import i9.i4;
import i9.j4;
import i9.k4;
import i9.l;
import i9.x3;
import i9.y3;
import i9.z3;
import java.text.ParseException;
import java.util.HashMap;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MINEVIEWMODEL extends BaseViewModel<z8.a> {
    public oj.b A;
    public oj.b B;
    public oj.b C;
    public oj.b D;
    public oj.b E;
    public oj.b F;
    public oj.b G;
    public oj.b H;
    public ObservableField<Boolean> e;
    public ObservableField<Boolean> f;
    public ObservableField<Boolean> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<String> j;
    public ObservableField<Boolean> k;
    public SingleLiveEvent<Void> l;
    public SingleLiveEvent<Void> m;
    public SingleLiveEvent<Void> n;
    public SingleLiveEvent<Void> o;
    public ObservableField<Boolean> p;
    public ObservableField<String> q;
    public ObservableField<String> r;
    public ObservableField<String> s;
    public SingleLiveEvent<Void> t;
    public oj.b u;
    public oj.b v;
    public oj.b w;
    public oj.b x;
    public oj.b y;
    public oj.b z;

    public class a implements u<BaseResponse<MineUserInfo>> {
        public a() {
        }

        public void onError(Throwable th) {
            MINEVIEWMODEL.this.c();
        }

        public void onSubscribe(jg.b bVar) {
            MINEVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<MineUserInfo> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                ObservableField<String> observableField = MINEVIEWMODEL.this.q;
                Resources resources = r.a().getResources();
                StringBuilder sb = new StringBuilder();
                sb.append(((MineUserInfo) baseResponse.getResult()).getInvited_count());
                String str = "";
                sb.append("");
                observableField.set(resources.getString(R.string.str_sharenum, sb.toString()));
                if (((MineUserInfo) baseResponse.getResult()).is_vip() == 0) {
                    MINEVIEWMODEL.this.r.set(r.a().getResources().getString(R.string.str_mine_share_tips1));
                } else {
                    MINEVIEWMODEL.this.r.set(r.a().getResources().getString(R.string.str_mine_no_ad_time) + d.b(Long.valueOf(((MineUserInfo) baseResponse.getResult()).getVip_validity() * 1000)));
                }
                l0.b1(((MineUserInfo) baseResponse.getResult()).getSvip_validity());
                if (((MineUserInfo) baseResponse.getResult()).is_svip() == 1) {
                    MINEVIEWMODEL.this.j.set(r.a().getResources().getString(R.string.str_expires_on) + d.b(Long.valueOf(((MineUserInfo) baseResponse.getResult()).getSvip_validity() * 1000)));
                    ObservableField<Boolean> observableField2 = MINEVIEWMODEL.this.g;
                    Boolean bool = Boolean.TRUE;
                    observableField2.set(bool);
                    MINEVIEWMODEL.this.f.set(bool);
                } else if (((MineUserInfo) baseResponse.getResult()).is_vip() == 1) {
                    MINEVIEWMODEL.this.j.set(r.a().getResources().getString(R.string.str_expires_on) + d.b(Long.valueOf(((MineUserInfo) baseResponse.getResult()).getVip_validity() * 1000)));
                    ObservableField<Boolean> observableField3 = MINEVIEWMODEL.this.g;
                    Boolean bool2 = Boolean.TRUE;
                    observableField3.set(bool2);
                    MINEVIEWMODEL.this.f.set(bool2);
                } else {
                    MINEVIEWMODEL.this.j.set(r.a().getResources().getString(R.string.str_not_opened));
                    ObservableField<Boolean> observableField4 = MINEVIEWMODEL.this.g;
                    Boolean bool3 = Boolean.FALSE;
                    observableField4.set(bool3);
                    MINEVIEWMODEL.this.f.set(bool3);
                }
                if (((MineUserInfo) baseResponse.getResult()).is_vip() == 1) {
                    l0.A0(true);
                } else {
                    l0.A0(false);
                }
                l0.Y0(((MineUserInfo) baseResponse.getResult()).is_svip());
                l0.V0(((MineUserInfo) baseResponse.getResult()).is_update());
                if (((MineUserInfo) baseResponse.getResult()).is_update() == 1) {
                    if (((MineUserInfo) baseResponse.getResult()).getSex() == 0) {
                        str = "2";
                    } else if (((MineUserInfo) baseResponse.getResult()).getSex() == 1) {
                        str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                    }
                    l0.O0(str);
                    l0.l0(((MineUserInfo) baseResponse.getResult()).getBirthday());
                }
            }
        }
    }

    public class b implements u<BaseResponse<UserDeviceEntity>> {
        public final /* synthetic */ String a;

        public void onSubscribe(jg.b bVar) {
        }

        public b(String str) {
            this.a = str;
        }

        public void onError(Throwable th) {
            Log.i("wangyi", "错误为：" + th.toString());
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<UserDeviceEntity> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                if (((UserDeviceEntity) baseResponse.getResult()).getUser_info() != null) {
                    l0.b1(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getSvip_validity());
                    l0.Y0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().is_vip());
                    l0.X0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getUser_id());
                    l0.U0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getToken());
                    l0.F0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getLogin_type());
                    if (o.b(l0.r()) && !o.b(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getCreate_time())) {
                        l0.u0(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getCreate_time());
                        try {
                            if (System.currentTimeMillis() - d.a(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getCreate_time()) > 86400000) {
                                l0.P0(1);
                            } else {
                                l0.P0(0);
                            }
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }
                    try {
                        if (System.currentTimeMillis() - d.a(((UserDeviceEntity) baseResponse.getResult()).getUser_info().getCreate_time()) > 86400000) {
                            l0.i0(1);
                        }
                    } catch (ParseException e2) {
                        e2.printStackTrace();
                    }
                }
                MINEVIEWMODEL.this.P();
                if (((UserDeviceEntity) baseResponse.getResult()).getSys_conf() != null) {
                    if (((UserDeviceEntity) baseResponse.getResult()).getSys_conf() != null && ((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_conf() != null) {
                        AppApplication.apiList = ((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_conf();
                        k.h(r.a()).n("CACHE_DOMAIN_LIST", ((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_conf());
                    }
                    if (!o.b(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2()) && !l0.o().equals(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2())) {
                        l0.q0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2());
                        RetrofitUrlManager.getInstance().setGlobalDomain(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getApi_url2());
                    }
                    l0.D0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().is_projection());
                    l0.e1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getWebsite());
                    l0.G0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getMax_view_num());
                    l0.k0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getAd_view_time() * VideoNativePlayer.INTERVAL_TIME_PLAY_TIME_CD_THREAD);
                    l0.d0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getShow_ad_time() * VideoNativePlayer.INTERVAL_TIME_PLAY_TIME_CD_THREAD);
                    l0.T0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getToday_view_ad());
                    l0.e0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getAd_download_num());
                    if (!o.b(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getHide_ad())) {
                        l0.j0(Integer.parseInt(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getHide_ad()));
                    }
                    l0.x0(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getFeedback_tags());
                    if (!o.b(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getVod_feedback_tags())) {
                        l0.d1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getVod_feedback_tags());
                    }
                    if (((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getShow_open_screen_ad_time() > 0) {
                        l0.f1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getShow_open_screen_ad_time());
                    }
                    l0.g1(((UserDeviceEntity) baseResponse.getResult()).getSys_conf().getPrivacy_url());
                    c.e(1);
                    c.d(2);
                    if (!TextUtils.isEmpty(this.a) && this.a.equals("logout")) {
                        c.a(true);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        startActivity(DownloadActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        startActivity(ExtensionShareActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        this.t.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        startActivity(LoginActivity.class);
    }

    public static /* synthetic */ void F() {
        e.c(l0.Q() + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        startActivity(EditMineActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        Bundle bundle = new Bundle();
        bundle.putString("web_url", l0.E() + "?vod_id=0&collection=0");
        bundle.putString("web_title", r.a().getResources().getString(R.string.str_vipweb_title));
        startActivity(WebActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        Bundle bundle = new Bundle();
        bundle.putInt("flag", 2);
        startActivity(FeedbackActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        startActivity(HistoryActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        startActivity(OrderListActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        startActivity(CollectionActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        startActivity(SettingActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        this.m.call();
    }

    public void A(String str) {
        HashMap map = new HashMap();
        if (!str.equals("logout")) {
            map.put("invited_by", str);
        }
        map.put("is_install", e.p() ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
        u8.a.a().G(map).k(new c0()).e(new l()).e(new i9.c()).c(new b(str));
    }

    public void P() {
        ((z8.a) ((BaseViewModel) this).a).b(new HashMap()).k(new c0()).e(new l()).e(new i9.c()).c(new a());
    }

    public MINEVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        Boolean bool = Boolean.FALSE;
        this.e = new ObservableField<>(bool);
        this.f = new ObservableField<>(bool);
        this.g = new ObservableField<>(bool);
        this.h = new ObservableField<>();
        this.i = new ObservableField<>();
        this.j = new ObservableField<>();
        this.k = new ObservableField<>(bool);
        this.l = new SingleLiveEvent<>();
        this.m = new SingleLiveEvent<>();
        this.n = new SingleLiveEvent<>();
        this.o = new SingleLiveEvent<>();
        this.p = new ObservableField<>(bool);
        this.q = new ObservableField<>(r.a().getResources().getString(R.string.str_sharenum, "0"));
        this.r = new ObservableField<>(r.a().getResources().getString(R.string.str_mine_share_tips1));
        this.s = new ObservableField<>("分享可得终身免广告特权>");
        this.t = new SingleLiveEvent<>();
        this.u = new oj.b(new x3(this));
        this.v = new oj.b(new g4(this));
        this.w = new oj.b(new h4(this));
        this.x = new oj.b(new i4(this));
        this.y = new oj.b(new j4(this));
        this.z = new oj.b(new k4(this));
        this.A = new oj.b(new y3(this));
        this.B = new oj.b(new z3(this));
        this.C = new oj.b(new a4(this));
        this.D = new oj.b(new b4(this));
        this.E = new oj.b(new c4(this));
        this.F = new oj.b(new d4(this));
        this.G = new oj.b(new e4());
        this.H = new oj.b(new f4(this));
        if (l0.z() > 0) {
            this.e.set(Boolean.TRUE);
        } else {
            this.e.set(bool);
        }
        this.h.set(l0.S());
        this.i.set(r.a().getResources().getString(R.string.str_oferta) + " (ID:" + l0.Q() + ")");
        if (l0.T() != 0 && l0.R() == 1) {
            this.j.set(r.a().getResources().getString(R.string.str_expires_on) + d.b(Long.valueOf(l0.T() * 1000)));
            this.g.set(Boolean.TRUE);
        } else {
            this.j.set(r.a().getResources().getString(R.string.str_not_opened));
            this.g.set(bool);
        }
        this.f.set(Boolean.valueOf(l0.R() == 1));
        this.l.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        if (!o.c(l0.D()) && !l0.D().equals("none")) {
            startActivity(GameActivity.class);
        }
    }
}
