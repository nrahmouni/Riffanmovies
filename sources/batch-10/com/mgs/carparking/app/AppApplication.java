package com.mgs.carparking.app;

import ak.k;
import ak.o;
import ak.r;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.support.multidex.MultiDex;
import android.text.TextUtils;
import android.util.Log;
import com.esmoviecine.movie_es.R;
import com.facebook.appevents.AppEventsLogger;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrors;
import com.jiagu.sdk.pp_hlsProtected;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.UdpDataSource;
import com.mgs.carparking.netbean.AdInfoEntry;
import com.mgs.carparking.netbean.ApiconfEntry;
import com.pp.hls;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wangxiong.sdk.WxSDK;
import com.wangxiong.sdk.callBack.InitSdkCallback;
import da.g;
import da.l0;
import da.x;
import j9.q;
import j9.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.crash.CaocConfig;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AppApplication extends BaseApplication {
    public static int port;
    public long b = System.currentTimeMillis();
    public static AdInfoEntry adInfoEntry = new AdInfoEntry();
    public static List<ApiconfEntry> apiList = new ArrayList();
    public static String ex_tab_name = "Promotion";
    public static int bannerIndex = 0;
    public static String clipStr = "";

    public class a implements ja.a.b {
        public a() {
        }

        public void a() {
            Log.i("wangyi", "应用处于前台");
            if (l0.X() > 0) {
                if (System.currentTimeMillis() - AppApplication.this.b > l0.X() * AdapterErrors.ADAPTER_ERROR_INTERNAL) {
                    nj.a.a().b(new t());
                }
            } else if (System.currentTimeMillis() - AppApplication.this.b > 60000) {
                nj.a.a().b(new t());
            }
            if (g.a(l0.y())) {
                g.g();
                nj.a.a().b(new q());
            }
        }

        public void b() {
            Log.i("wangyi", "应用处于后台");
            AppApplication.this.b = System.currentTimeMillis();
            g.g();
        }
    }

    public class b extends Thread {
        public b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            AppApplication.this.getGAID();
        }
    }

    public class c implements InitSdkCallback {
        public void onInitFailed(int i, String str) {
            Log.e("OKT_SDK", "-------------WxSDK_initonError" + str);
            nj.a.a().b(new j9.a(String.valueOf(i)));
        }

        public void onInitSuccess() {
            Log.e("OKT_SDK", "---------------WxSDK_onInitSuccess----------------------");
            nj.a.a().b(new j9.a("0"));
        }
    }

    public class d implements nb.c {
        public lb.d a(Context context, f fVar) {
            fVar.a(new int[]{R.color.colorPrimary, android.R.color.white});
            return new ClassicsHeader(context);
        }
    }

    public class e implements nb.b {
        public lb.c a(Context context, f fVar) {
            return new BallPulseFooter(context).r(r.a().getResources().getColor(R.color.color_commen));
        }
    }

    public static void loadAdConf(String str, String str2, String str3) {
        loadAdConf(str, str2, str3, false);
    }

    @Override // android.app.Application
    public void onCreate() {
        Logger.d("SafeDK|SafeDK: App> Lcom/mgs/carparking/app/AppApplication;->onCreate()V");
        DexBridge.appClassOnCreateBefore(this);
        safedk_AppApplication_onCreate_bbdf4c402a780e2be10909c2ace6b7a9(this);
    }

    static {
        SmartRefreshLayout.setDefaultRefreshHeaderCreator(new d());
        SmartRefreshLayout.setDefaultRefreshFooterCreator(new e());
    }

    public static void loadAdConf(String str, String str2, String str3, boolean z) {
        if (o.b(str)) {
            str = "AA5086F1E0EFD90B";
        }
        if (o.b(str2)) {
            str2 = "1182";
        }
        if (o.b(str3)) {
            str3 = "8f317dfc21fbbb0c2c656de3cdc10b47";
        }
        if (o.a(str, l0.b()) && o.a(str2, l0.c()) && o.a(str3, l0.a()) && !z) {
            return;
        }
        WxSDK.initSdk(BaseApplication.getInstance().getApplicationContext(), new c());
        WxSDK.setDebugFlag(true);
    }

    public final boolean c() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
        String str = getApplicationInfo().processName;
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid && str.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }

    public static void loadP2pSdk() {
        String absolutePath = BaseApplication.getInstance().getExternalFilesDir("").getAbsolutePath();
        if (Environment.getExternalStorageDirectory() != null) {
            absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        port = new hls().load("f5a0b17fb86616e6625670cf603b0399", "com.esmoviecine.movie_es", "63", absolutePath, BaseApplication.getInstance().getExternalFilesDir("").getAbsolutePath(), l0.G(), "1");
        Log.i("wangyi", "端口号为：" + port);
    }

    public static void safedk_AppApplication_onCreate_bbdf4c402a780e2be10909c2ace6b7a9(AppApplication p0) {
        super.onCreate();
        s.f.a(p0);
        r.e(p0);
        if (!p0.c()) {
            return;
        }
        f9.a.c(p0);
        if (!o.b(l0.o())) {
            RetrofitUrlManager.getInstance().setGlobalDomain(l0.o());
        }
        new ja.a().b(p0, p0.new a());
        if (k.h(p0).f(AdInfoEntry.class) != null) {
            adInfoEntry = (AdInfoEntry) k.h(p0).f(AdInfoEntry.class);
        }
        if (k.h(p0).b("CACHE_DOMAIN_LIST", ApiconfEntry.class).size() > 0) {
            apiList = k.h(p0).b("CACHE_DOMAIN_LIST", ApiconfEntry.class);
        }
        da.c.i(true, true);
        ak.g.d(true);
        x.b();
        w6.a.e(p0);
        CaocConfig.a.c().b(0).d(false).g(true).h(true).i(true).f(UdpDataSource.DEFAULT_MAX_PACKET_SIZE).e(Integer.valueOf(R.mipmap.ic_launcher)).a();
        AppEventsLogger.a(p0);
        loadAdConf(l0.b(), l0.c(), l0.a(), true);
        p0.new b().start();
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        pp_hlsProtected.b(this);
        MultiDex.install(this);
    }

    public String getGAID() {
        AdvertisingIdClient.Info advertisingIdInfo;
        Log.e("getGAID", f9.a.e(this));
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this);
        } catch (GooglePlayServicesNotAvailableException unused) {
            Log.e("getGAID", "GooglePlayServicesNotAvailableException");
            advertisingIdInfo = null;
        } catch (IOException unused2) {
            Log.e("getGAID", "IOException");
            advertisingIdInfo = null;
        } catch (Exception e2) {
            Log.e("getGAID", "Exception:" + e2.toString());
            advertisingIdInfo = null;
        }
        if (advertisingIdInfo != null) {
            Log.e("getGAID", "gaid用户禁止获取:" + advertisingIdInfo.isLimitAdTrackingEnabled());
            String id = advertisingIdInfo.getId();
            if (!TextUtils.isEmpty(id)) {
                k.h(getApplicationContext()).m("key_gaid", id);
            }
            Log.e("getGAID", "gaid:" + id);
            return id;
        }
        return "";
    }
}
