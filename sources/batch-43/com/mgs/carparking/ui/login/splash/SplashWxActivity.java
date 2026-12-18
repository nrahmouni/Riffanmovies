package com.mgs.carparking.ui.login.splash;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.basecommon.ui.BarActivity;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.callBack.SplashAdCallBack;
import com.wangxiong.sdk.view.SplashAd;
import com.yk.e.object.AdInfo;
import da.c;
import da.p;
import f9.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class SplashWxActivity extends BarActivity {
    public static final String[] u = {"android.permission.READ_PHONE_STATE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    public FrameLayout i;
    public boolean o;
    public String p;
    public int q;
    public RelativeLayout r;
    public SplashAd s;
    public List<String> h = new ArrayList();
    public boolean j = false;
    public boolean k = false;
    public Handler l = new Handler();
    public boolean m = false;
    public AdInfoDetailEntry n = new AdInfoDetailEntry();
    public SplashAdCallBack t = new a();

    public class a implements SplashAdCallBack {
        public a() {
        }

        public void onAdClick() {
            Log.i("SplashActivity", "开屏广告被点击了");
            SplashWxActivity.this.k = true;
            c.c(3, SplashWxActivity.this.n.getAd_type(), SplashWxActivity.this.n.getAd_source_id(), 1, SplashWxActivity.this.q, 1, 0, 0);
        }

        public void onAdClose() {
            Log.i("SplashActivity", "开屏广告关闭");
            SplashWxActivity.this.k = true;
            SplashWxActivity.this.r();
        }

        public void onAdComplete() {
            Log.i("SplashActivity", "开屏广告播放完成");
        }

        public void onAdFail(int i, String str) {
            Log.i("SplashActivity", "开屏广告加载失败:" + str);
            c.c(1, SplashWxActivity.this.n.getAd_type(), SplashWxActivity.this.n.getAd_source_id(), 1, SplashWxActivity.this.q, 0, 0, 0);
            c.b("adposition:1 Ad_source_id:" + SplashWxActivity.this.n.getAd_source_id() + " +s:" + i + " s1:" + str);
            SplashWxActivity splashWxActivity = SplashWxActivity.this;
            if (splashWxActivity.t != null) {
                splashWxActivity.s();
            }
        }

        public void onAdLoaded() {
            SplashAd splashAd;
            Log.i("SplashActivity", "开屏广告缓存成功");
            SplashWxActivity.this.m = true;
            c.c(4, SplashWxActivity.this.n.getAd_type(), SplashWxActivity.this.n.getAd_source_id(), 1, SplashWxActivity.this.q, 1, 0, 0);
            SplashWxActivity splashWxActivity = SplashWxActivity.this;
            if (splashWxActivity.t == null || (splashAd = splashWxActivity.s) == null) {
                return;
            }
            splashAd.showAd();
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i("SplashActivity", "开屏广告展示了");
            Log.e("SplashActivity", "onShowSuccessed");
            SplashWxActivity.this.m = true;
            SplashWxActivity.this.r.setVisibility(8);
            AdNumShowDao.getInstance().updateSplashTdNum(AdNumShowDao.getInstance().getNum(2) + 1);
            c.c(2, SplashWxActivity.this.n.getAd_type(), SplashWxActivity.this.n.getAd_source_id(), 1, SplashWxActivity.this.q, 1, 0, 0);
        }

        public void onAdSkipped() {
            Log.i("SplashActivity", "开屏广告跳过了");
            SplashWxActivity.this.k = true;
            SplashWxActivity.this.r();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SplashWxActivity.this.m) {
                return;
            }
            if (SplashWxActivity.this.o) {
                SplashWxActivity.this.finish();
            } else {
                SplashWxActivity.this.s();
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 || i == 3) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void s() {
        this.t = null;
        this.k = false;
        p.a(this);
        finish();
    }

    public void initData() {
        for (String str : u) {
            if (ContextCompat.checkSelfPermission(this, str) != 0) {
                this.h.add(str);
            }
        }
        this.i = (FrameLayout) findViewById(R.id.splash_container);
        this.o = getIntent().getBooleanExtra("flag", false);
        AdInfoDetailEntry adInfoDetailEntry = (AdInfoDetailEntry) getIntent().getSerializableExtra("adInfoDetailEntry");
        this.n = adInfoDetailEntry;
        if (adInfoDetailEntry != null) {
            this.p = adInfoDetailEntry.getSdk_ad_id();
            this.q = this.n.getAd_id();
            if (this.h.isEmpty()) {
                t();
            } else {
                List<String> list = this.h;
                ActivityCompat.requestPermissions(this, (String[]) list.toArray(new String[list.size()]), 1);
            }
        } else if (this.o) {
            finish();
        } else {
            s();
        }
        postLoad();
    }

    public void postLoad() {
        this.l.postDelayed(new b(), 3500L);
    }

    public final void r() {
        if (this.j && this.k) {
            this.j = false;
            if (this.o) {
                finish();
            } else {
                s();
            }
        }
    }

    public final void t() {
        try {
            SplashAd splashAd = new SplashAd(this, this.p, this.i, this.t);
            this.s = splashAd;
            splashAd.loadAd();
            c.c(7, this.n.getAd_type(), this.n.getAd_source_id(), 1, this.q, 0, 0, 0);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        mj.b.b().c(1);
        super.onCreate(bundle);
        f.d(getWindow().getDecorView());
        setContentView(R.layout.activity_splash_wx, false);
        this.r = (RelativeLayout) findViewById(R.id.show_ad);
        initData();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.l = null;
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.j = false;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.j = true;
        r();
    }
}
