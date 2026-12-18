package com.mgs.carparking.ui;

import ak.o;
import ak.p;
import ak.r;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.androidupnp.service.ClingUpnpService;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityMainBinding;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.model.MAINVIEWMODEL;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.server.NetBroadcastReceiver;
import com.mgs.carparking.ui.channelcontent.CategoryFragment;
import com.mgs.carparking.ui.homecontent.HomePageFragment;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.ui.mine.MineFragment;
import com.mgs.carparking.ui.mine.languageswitching.SetLanguageDialog;
import com.mgs.carparking.ui.ranklist.RankNumberNewFragment;
import com.mgs.carparking.ui.spiel.SpielFragment;
import com.mgs.carparking.widgets.tab.TabLayout;
import com.pp.hls;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.wangxiong.sdk.WxSDK;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainPreloadAdCallback;
import da.d0;
import da.l0;
import da.x;
import j9.b0;
import j9.n;
import j9.t;
import j9.u;
import j9.y;
import j9.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k9.j;
import k9.k;
import k9.m;
import l8.l;
import me.goldze.mvvmhabit.base.BaseApplication;
import okhttp3.Response;
import v9.h0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MainActivity extends BaseActivity<ActivityMainBinding, MAINVIEWMODEL> implements TabLayout.a {
    public va.a f;
    public NetBroadcastReceiver j;
    public BroadcastReceiver mTransportStateBroadcastReceiver;
    public fa.d o;
    public static final String[] p = {"android.permission.READ_PHONE_STATE"};
    public static r8.a mBrowseRegistryListener = new r8.a();
    public static o8.a mClingPlayControl = null;
    public static d0 rxTimer = null;
    public Handler g = new Handler();
    public boolean h = false;
    public boolean i = false;
    public List<String> k = new ArrayList();
    public boolean l = true;
    public long m = 0L;
    public Handler mHandler = new h(this, null);
    public ServiceConnection n = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((MAINVIEWMODEL) MainActivity.this.b).g.set(Boolean.FALSE);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!l0.x() && AppApplication.adInfoEntry.getAd_position_9() != null && AppApplication.adInfoEntry.getAd_position_9().size() > 0) {
                da.b.b(MainActivity.this, AppApplication.adInfoEntry.getAd_position_9());
            }
        }
    }

    public class c implements sa.f.c {
        public final /* synthetic */ sa.f a;

        public c(sa.f fVar) {
            this.a = fVar;
        }

        public void a(int i) {
            this.a.dismiss();
            Bundle bundle = new Bundle();
            bundle.putInt("id", i);
            MainActivity.this.startActivity(VideoPlayDetailActivity.class, bundle);
        }
    }

    public class d implements x.b {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public d(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            try {
                ((MAINVIEWMODEL) MainActivity.this.b).o(this.a, this.b, response.body().string());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public class e implements ServiceConnection {
        public e() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.e("wangyi", "mUpnpServiceConnection onServiceConnected");
            ClingUpnpService clingUpnpServiceB = ((ClingUpnpService.a) iBinder).b();
            s8.a aVarC = s8.a.c();
            aVarC.i(clingUpnpServiceB);
            aVarC.h(new s8.b());
            aVarC.d().k(MainActivity.mBrowseRegistryListener);
            aVarC.g();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.e("wangyi", "mUpnpServiceConnection onServiceDisconnected");
            s8.a.c().i(null);
        }
    }

    public class f implements MainPreloadAdCallback {
        public f() {
        }

        @Override // com.yk.e.callBack.MainPreloadAdCallback
        public void onFailed() {
            Log.i("wangyi", "预加载激励视频广告失败！");
        }

        @Override // com.yk.e.callBack.MainPreloadAdCallback
        public void onSucceeded() {
            Log.i("wangyi", "预加载激励视频广告成功！");
        }
    }

    public class g implements MainPreloadAdCallback {
        public g() {
        }

        @Override // com.yk.e.callBack.MainPreloadAdCallback
        public void onFailed() {
            Log.i("wangyi", "预加载插屏广告失败！");
        }

        @Override // com.yk.e.callBack.MainPreloadAdCallback
        public void onSucceeded() {
            Log.i("wangyi", "预加载插屏广告成功！");
        }
    }

    public final class h extends Handler {
        public h() {
        }

        public /* synthetic */ h(MainActivity mainActivity, a aVar) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 161:
                    Log.i("wangyi", "Execute PLAY_ACTION");
                    MainActivity.mClingPlayControl.a(1);
                    break;
                case 162:
                    Log.i("wangyi", "Execute PAUSE_ACTION");
                    MainActivity.mClingPlayControl.a(2);
                    break;
                case 163:
                    Log.i("wangyi", "Execute STOP_ACTION");
                    MainActivity.mClingPlayControl.a(3);
                    MainActivity.this.destroy();
                    break;
                case 164:
                    Log.i("wangyi", "Execute TRANSITIONING_ACTION");
                    break;
                case 165:
                    Log.e("wangyi", "Execute ERROR_ACTION");
                    break;
            }
        }
    }

    public class i extends BroadcastReceiver {
        public i() {
        }

        public /* synthetic */ i(MainActivity mainActivity, a aVar) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.e("wangyi", "Receive playback intent:" + action);
            if ("com.mgs.carparking.androidupnp.action.playing".equals(action)) {
                MainActivity.this.mHandler.sendEmptyMessage(161);
                return;
            }
            if ("com.mgs.carparking.androidupnp.action.paused_playback".equals(action)) {
                MainActivity.this.mHandler.sendEmptyMessage(162);
            } else if ("com.mgs.carparking.androidupnp.action.stopped".equals(action)) {
                MainActivity.this.mHandler.sendEmptyMessage(163);
            } else if ("com.mgs.carparking.androidupnp.action.transitioning".equals(action)) {
                MainActivity.this.mHandler.sendEmptyMessage(164);
            }
        }
    }

    public static /* synthetic */ void G(u uVar) throws Exception {
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public int initContentView(Bundle bundle) {
        return R.layout.activity_main;
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public int initVariableId() {
        return 7;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4 || keyEvent.getAction() != 0) {
            return super.onKeyDown(i2, keyEvent);
        }
        if (System.currentTimeMillis() - this.m > 2000) {
            p.b(r.a().getResources().getString(R.string.text_toast_outapp));
            this.m = System.currentTimeMillis();
            return true;
        }
        destroy();
        finish();
        System.exit(0);
        return true;
    }

    public void onNetChange(int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(j9.h hVar) throws Exception {
        ((ActivityMainBinding) this.a).c.a(3).setUpData(new TabLayout.b(R.drawable.selector_tab_spiel, AppApplication.ex_tab_name, R.drawable.selector_tab_home_color, -1, SpielFragment.class, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(b0 b0Var) throws Exception {
        ((ActivityMainBinding) this.a).c.setCurrentTab(b0Var.a() - 101);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(n nVar) throws Exception {
        ((MAINVIEWMODEL) this.b).h.set(Boolean.valueOf(nVar.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(t tVar) throws Exception {
        if (AppApplication.adInfoEntry.getAd_position_1() != null && AppApplication.adInfoEntry.getAd_position_1().size() > 0) {
            da.b.J(this, AppApplication.adInfoEntry.getAd_position_1());
        }
        da.c.a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(z zVar) throws Exception {
        if (da.e.v(this, "com.mgs.carparking.androidupnp.service.ClingUpnpService")) {
            return;
        }
        Log.i("wangyi", "初始化service");
        mClingPlayControl = new o8.a();
        bindServices();
        N();
    }

    public final void N() {
        this.mTransportStateBroadcastReceiver = new i(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.mgs.carparking.androidupnp.action.playing");
        intentFilter.addAction("com.mgs.carparking.androidupnp.action.paused_playback");
        intentFilter.addAction("com.mgs.carparking.androidupnp.action.stopped");
        intentFilter.addAction("com.mgs.carparking.androidupnp.action.transitioning");
        intentFilter.addAction("com.mgs.carparking.androidupnp.action.position_callback");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.mTransportStateBroadcastReceiver, intentFilter, 4);
        }
    }

    public void appNotice() {
        if (AppApplication.adInfoEntry.getAd_position_7() == null || AppApplication.adInfoEntry.getAd_position_7().size() <= 0) {
            return;
        }
        AdInfoDetailEntry adInfoDetailEntry = (AdInfoDetailEntry) AppApplication.adInfoEntry.getAd_position_7().get(0);
        if (adInfoDetailEntry.getAd_id() != l0.n()) {
            l0.p0(adInfoDetailEntry.getAd_id());
            l0.o0(0);
        }
        if (adInfoDetailEntry.getNum() == 0) {
            if (isFinishing()) {
                return;
            }
            new sa.e(this, adInfoDetailEntry).showAtLocation(((ActivityMainBinding) this.a).c, 0, 0, 0);
        } else {
            if (adInfoDetailEntry.getNum() <= l0.m() || isFinishing()) {
                return;
            }
            l0.o0(l0.m() + 1);
            new sa.e(this, adInfoDetailEntry).showAtLocation(((ActivityMainBinding) this.a).c, 0, 0, 0);
        }
    }

    public void bindServices() {
        bindService(new Intent(this, (Class<?>) ClingUpnpService.class), this.n, 1);
    }

    public void destroy() {
        if (this.mTransportStateBroadcastReceiver != null) {
            unbindService(this.n);
            unregisterReceiver(this.mTransportStateBroadcastReceiver);
            s8.a.c().a();
            q8.c.e().b();
            mClingPlayControl = null;
            this.mTransportStateBroadcastReceiver = null;
            ga.a.a();
            d0 d0Var = rxTimer;
            if (d0Var != null) {
                d0Var.b();
                rxTimer = null;
            }
        }
    }

    public void getPermissions() {
        h(new RxPermissions(this).request(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}).subscribe(new k9.c(this)));
    }

    public void getSign(String str) {
        if (AppApplication.port > 0) {
            String str2 = System.currentTimeMillis() + "";
            x.a("http://127.0.0.1:" + AppApplication.port + "/control?msg=verify&device_id=" + f9.a.a(r.a()) + str + "&ts=" + str2, new d(str, str2));
        }
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public void initData() {
        super.initData();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabLayout.b(R.drawable.selector_tab_home, getString(R.string.main_tab_home), R.drawable.selector_tab_home_color, -1, HomePageFragment.class, 0));
        arrayList.add(new TabLayout.b(R.drawable.selector_tab_rank, getString(R.string.main_tab_rank), R.drawable.selector_tab_home_color, -1, RankNumberNewFragment.class, 1));
        arrayList.add(new TabLayout.b(R.drawable.selector_tab_channel, getString(R.string.main_tab_channel), R.drawable.selector_tab_home_color, -1, CategoryFragment.class, 2));
        arrayList.add(new TabLayout.b(R.drawable.selector_tab_spiel, AppApplication.ex_tab_name, R.drawable.selector_tab_home_color, -1, SpielFragment.class, 3));
        arrayList.add(new TabLayout.b(R.drawable.selector_tab_mine, getString(R.string.main_tab_mine), R.drawable.selector_tab_home_color, -1, MineFragment.class, 4));
        h(nj.a.a().d(j9.h.class).subscribe(new k9.a(this)));
        ((ActivityMainBinding) this.a).c.b(arrayList, this);
        if (!this.h) {
            ((ActivityMainBinding) this.a).c.setCurrentTab(getIntent().getIntExtra("id", 0));
            this.h = true;
        }
        if (l0.L() == 0) {
            new SetLanguageDialog(this).show();
            l0.R0(1);
        } else {
            new h0().H(this, this, false);
        }
        this.g.postDelayed(new a(), 5000L);
        this.g.postDelayed(new b(), 500L);
        M();
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public MAINVIEWMODEL initViewModel() {
        return new MAINVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    public void loadAdFloatViewAd() {
        if (AppApplication.adInfoEntry.getAd_position_18() == null || AppApplication.adInfoEntry.getAd_position_18().size() <= 0) {
            return;
        }
        List ad_position_18 = AppApplication.adInfoEntry.getAd_position_18();
        int num = AdNumShowDao.getInstance().getNum(102);
        if (num >= ad_position_18.size() - 1) {
            loadAdFloatAdOnce(ad_position_18, 0);
        } else {
            loadAdFloatAdOnce(ad_position_18, num + 1);
        }
    }

    public void loadFloatAdWX(AdInfoDetailEntry adInfoDetailEntry) {
        fa.d dVar = this.o;
        if (dVar != null) {
            dVar.d();
        }
        fa.d dVar2 = new fa.d(this);
        this.o = dVar2;
        dVar2.c(adInfoDetailEntry);
        AdNumShowDao.getInstance().updateWxFloatAdNum(AdNumShowDao.getInstance().getNum(103) + 1);
    }

    public void loadP2pSdk() {
        if (AppApplication.port <= 0) {
            hls hlsVar = new hls();
            da.e.x("BE2FB29B23E42031B1900D85E0756B75+com.esmoviecine.movie_es+63");
            Log.i("wangyi", "googlep2p2sign为：" + da.e.x("BE2FB29B23E42031B1900D85E0756B75+com.esmoviecine.movie_es+63"));
            Log.i("wangyi", "localp2p2sign为：" + da.e.x("A21635498FB7F1E13648270050E1346E+com.esmoviecine.movie_es+63"));
            String absolutePath = getExternalFilesDir("").getAbsolutePath();
            if (Environment.getExternalStorageDirectory() != null) {
                absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            }
            AppApplication.port = hlsVar.load("f5a0b17fb86616e6625670cf603b0399", "com.esmoviecine.movie_es", "63", absolutePath, getExternalFilesDir("").getAbsolutePath(), l0.G(), "1");
            Log.i("wangyi", "端口号为：" + AppApplication.port);
            if (!o.b(AppApplication.clipStr)) {
                Matcher matcher = Pattern.compile("#yingshi#(.+)#@#").matcher(AppApplication.clipStr);
                if (matcher.find() && !o.b(matcher.group(1))) {
                    getSign(AppApplication.clipStr);
                }
            }
        }
        da.e.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Boolean bool) throws Exception {
        if (!bool.booleanValue() && !l.g()) {
            h9.a aVarC = h9.a.c(new k9.d(this));
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.BDAlertDialog).setTitle(r.a().getResources().getString(R.string.str_tip)).setMessage(r.a().getResources().getString(R.string.str_stored_permissions_tip)).setPositiveButton(r.a().getResources().getString(R.string.text_mine_setting), aVarC).setCancelable(false).create();
            aVarC.b(alertDialogCreate);
            alertDialogCreate.show();
            return;
        }
        if (l0.g() == 0) {
            l0.h0(1);
            for (String str : p) {
                if (ContextCompat.checkSelfPermission(this, str) != 0) {
                    this.k.add(str);
                    if (!this.k.isEmpty()) {
                        List<String> list = this.k;
                        ActivityCompat.requestPermissions(this, (String[]) list.toArray(new String[list.size()]), 1);
                    }
                }
            }
        }
        if (!o.b(l0.G())) {
            loadP2pSdk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(j9.a aVar) throws Exception {
        if (aVar.getType().equals("0")) {
            Log.e("OKT_SDK", "---------------WxSDK_onInitSuccess----------------------");
            M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(y yVar) throws Exception {
        destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(RecommandVideosEntity recommandVideosEntity) {
        if (!isFinishing()) {
            l0.t0(1);
            sa.f fVar = new sa.f(this, recommandVideosEntity);
            fVar.showAtLocation(((ActivityMainBinding) this.a).a, 0, 0, 0);
            fVar.a(new c(fVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(j9.g gVar) throws Exception {
        appNotice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Void r1) {
        loadP2pSdk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        da.z.a(this);
    }

    public final void M() {
        WxSDK.initAdCache(this);
        if (AppApplication.adInfoEntry.getAd_position_4() != null && AppApplication.adInfoEntry.getAd_position_4().size() > 0) {
            WxSDK.preloadRewardAd(new f());
        }
        if (AppApplication.adInfoEntry.getAd_position_9() != null && AppApplication.adInfoEntry.getAd_position_9().size() > 0) {
            for (int i2 = 0; i2 < AppApplication.adInfoEntry.getAd_position_9().size(); i2++) {
                WxSDK.preloadInterstitialAd(new g());
            }
        }
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public void initViewObservable() {
        super.initViewObservable();
        h(nj.a.a().d(j9.a.class).subscribe(new k9.e(this)));
        h(nj.a.a().d(b0.class).subscribe(new k9.f(this)));
        h(nj.a.a().e(n.class).subscribe(new k9.g(this)));
        h(nj.a.a().d(u.class).subscribe(new k9.h()));
        ((MAINVIEWMODEL) this.b).j.observe(this, new k9.i(this));
        h(nj.a.a().d(j9.g.class).subscribe(new j(this)));
        h(nj.a.a().d(t.class).subscribe(new k(this)));
        ((MAINVIEWMODEL) this.b).l.observe(this, new k9.l(this));
        h(nj.a.a().d(z.class).subscribe(new m(this)));
        h(nj.a.a().d(y.class).subscribe(new k9.b(this)));
    }

    public void loadAdFloatAdOnce(List<AdInfoDetailEntry> list, int i2) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i2);
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(103)) {
                    AdNumShowDao.getInstance().updateFloatAdIndexNum(i2);
                    loadFloatAdWX(adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i2 + 1;
                    if (i3 == list.size()) {
                        i3 = 0;
                    }
                    loadAdFloatAdOnce(list, i3);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateFloatAdIndexNum(i2);
            loadFloatAdWX(adInfoDetailEntry);
        }
    }

    @Override // com.mgs.carparking.app.BaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        r.g(this);
        super.onCreate(bundle);
        ak.n.a(this);
        this.j = new NetBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.j, intentFilter);
        MainSDK.getInstance().initAdCache(this);
    }

    @Override // com.mgs.carparking.app.BaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.g = null;
        }
        Handler handler2 = this.mHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        try {
            unregisterReceiver(this.j);
            destroy();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        getPermissions();
    }

    public void onTabClick(TabLayout.b bVar) {
        try {
            va.a aVar = (va.a) getSupportFragmentManager().findFragmentByTag(bVar.f.getSimpleName());
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            if (aVar == null) {
                aVar = (va.a) bVar.f.newInstance();
                fragmentTransactionBeginTransaction.add(R.id.mFragmentContainerLayout, aVar.getFragment(), bVar.f.getSimpleName());
                va.a aVar2 = this.f;
                if (aVar2 != null) {
                    fragmentTransactionBeginTransaction.hide(aVar2.getFragment());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                fragmentTransactionBeginTransaction.show(aVar.getFragment());
                va.a aVar3 = this.f;
                if (aVar3 != null) {
                    fragmentTransactionBeginTransaction.hide(aVar3.getFragment());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            this.f = aVar;
            if (aVar.getFragment().getClass().equals(HomePageFragment.class)) {
                fa.d dVar = this.o;
                if (dVar != null) {
                    dVar.d();
                }
                loadAdFloatViewAd();
                return;
            }
            if (this.f.getFragment().getClass().equals(CategoryFragment.class)) {
                fa.d dVar2 = this.o;
                if (dVar2 != null) {
                    dVar2.d();
                }
                loadAdFloatViewAd();
                return;
            }
            if (this.f.getFragment().getClass().equals(RankNumberNewFragment.class)) {
                fa.d dVar3 = this.o;
                if (dVar3 != null) {
                    dVar3.d();
                }
                loadAdFloatViewAd();
                return;
            }
            fa.d dVar4 = this.o;
            if (dVar4 != null) {
                dVar4.d();
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InstantiationException e3) {
            e3.printStackTrace();
        }
    }
}
