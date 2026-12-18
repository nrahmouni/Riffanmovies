package com.mgs.carparking.ui.login.splash;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.KeyEvent;
import com.kc.openset.ad.listener.OSETAppOpenListener;
import com.kc.openset.ad.splash.OSETAppOpen;
import com.mgs.carparking.basecommon.ui.BarActivity;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.unity3d.ads.R;
import da.c;
import da.p;
import e5.k;
import f9.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class SplashOpenSetActivity extends BarActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14i;
    public String k;
    public int l;
    public CountDownTimer r;
    public String h = SplashOpenSetActivity.class.getSimpleName();
    public AdInfoDetailEntry j = new AdInfoDetailEntry();
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public OSETAppOpenListener q = new a();

    public class a implements OSETAppOpenListener {
        public a() {
        }

        public void onClick() {
            SplashOpenSetActivity.this.o = true;
            f9.b.d(SplashOpenSetActivity.this.h, "onClick");
            c.c(3, SplashOpenSetActivity.this.j.getAd_type(), SplashOpenSetActivity.this.j.getAd_source_id(), 1, SplashOpenSetActivity.this.l, 1, 0, 0);
        }

        public void onClose() {
            f9.b.d(SplashOpenSetActivity.this.h, "onclose +isOnPause=" + SplashOpenSetActivity.this.n + "isClick=" + SplashOpenSetActivity.this.o);
            SplashOpenSetActivity.this.p = true;
            if (SplashOpenSetActivity.this.n || SplashOpenSetActivity.this.o) {
                return;
            }
            if (SplashOpenSetActivity.this.f14i) {
                SplashOpenSetActivity.this.finish();
            } else {
                SplashOpenSetActivity.this.u();
            }
        }

        public void onError(String str, String str2) {
            f9.b.d(SplashOpenSetActivity.this.h, "onError——————code:" + str + "----message:" + str2);
            c.c(1, SplashOpenSetActivity.this.j.getAd_type(), SplashOpenSetActivity.this.j.getAd_source_id(), 1, SplashOpenSetActivity.this.l, 0, 0, 0);
            c.b("adposition:1 Ad_source_id:" + SplashOpenSetActivity.this.j.getAd_source_id() + " +s:" + str + " s1:" + str2);
            SplashOpenSetActivity splashOpenSetActivity = SplashOpenSetActivity.this;
            if (splashOpenSetActivity.q != null) {
                splashOpenSetActivity.w();
                if (SplashOpenSetActivity.this.f14i) {
                    SplashOpenSetActivity.this.finish();
                } else {
                    SplashOpenSetActivity.this.u();
                }
            }
        }

        public void onShow() {
            f9.b.d(SplashOpenSetActivity.this.h, "onShow ");
            c.c(2, SplashOpenSetActivity.this.j.getAd_type(), SplashOpenSetActivity.this.j.getAd_source_id(), 1, SplashOpenSetActivity.this.l, 1, 0, 0);
            SplashOpenSetActivity.this.m = true;
        }
    }

    public class b extends CountDownTimer {
        public b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (SplashOpenSetActivity.this.m) {
                return;
            }
            if (SplashOpenSetActivity.this.f14i) {
                SplashOpenSetActivity.this.finish();
            } else {
                SplashOpenSetActivity.this.u();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            k.c(SplashOpenSetActivity.this.h, "seconds remaining: " + (j / 100));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 == 4 || i2 == 3) {
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public final void u() {
        this.q = null;
        p.a(this);
        overridePendingTransition(0, 0);
        finish();
    }

    public final void v() {
        if (this.r == null) {
            this.r = new b(3500L, 100L);
        }
        this.r.start();
    }

    public final void w() {
        CountDownTimer countDownTimer = this.r;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.r = null;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        mj.b.b().c(1);
        super.onCreate(bundle);
        f.d(getWindow().getDecorView());
        setContentView(R.layout.activity_open_set_splash, false);
        this.f14i = getIntent().getBooleanExtra("flag", false);
        AdInfoDetailEntry adInfoDetailEntry = (AdInfoDetailEntry) getIntent().getSerializableExtra("adInfoDetailEntry");
        this.j = adInfoDetailEntry;
        if (adInfoDetailEntry != null) {
            this.k = adInfoDetailEntry.getSdk_ad_id();
            this.l = this.j.getAd_id();
            ((OSETAppOpen) OSETAppOpen.getInstance().setPosId(this.k)).show(this, this.q);
        } else if (!this.f14i) {
            u();
        } else {
            finish();
        }
        v();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        w();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        f9.b.d(this.h, "onPause");
        if (this.o) {
            this.n = true;
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        f9.b.d(this.h, "onResume");
        if (this.n && this.p) {
            if (!this.f14i) {
                u();
                return;
            } else {
                finish();
                return;
            }
        }
        this.o = false;
        this.n = false;
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }
}
