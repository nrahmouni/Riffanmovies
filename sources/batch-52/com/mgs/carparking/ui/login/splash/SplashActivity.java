package com.mgs.carparking.ui.login.splash;

import ak.k;
import ak.o;
import ak.r;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.basecommon.ui.BarActivity;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.netbean.AdInfoEntry;
import da.b;
import da.e;
import da.i;
import da.l0;
import da.p;
import f9.f;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import u9.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class SplashActivity extends BarActivity implements t9.a {
    public Handler h = new Handler();
    public String i = "SplashActivity.classdeepLink";
    public AdInfoDetailEntry j = new AdInfoDetailEntry();
    public boolean k = false;
    public String l = "";
    public c m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strB = i.b(SplashActivity.this);
            if (o.b(strB)) {
                da.c.f("");
                return;
            }
            Log.e("request", strB);
            AppApplication.clipStr = strB;
            Matcher matcher = Pattern.compile("#invited#(.+)#@#").matcher(strB);
            if (!matcher.find()) {
                da.c.f("");
                return;
            }
            String strGroup = matcher.group(1);
            if (o.b(strGroup)) {
                da.c.f("");
            } else {
                da.c.f(strGroup);
                i.a();
            }
        }
    }

    public void showToast(String str) {
    }

    public void copyinit() {
        this.h.postDelayed(new a(), 30L);
    }

    @Override // t9.a
    public void isConf(boolean z) {
        c cVar;
        if (!z || (cVar = this.m) == null) {
            return;
        }
        cVar.d();
    }

    @Override // t9.a
    public void setAdInfo(AdInfoEntry adInfoEntry) {
        if (adInfoEntry == null) {
            return;
        }
        this.k = true;
        k.h(r.a()).l(adInfoEntry);
        AppApplication.adInfoEntry = adInfoEntry;
        if (l0.w() == 0) {
            l0.z0(1);
            p.a(this);
            finish();
        } else if (adInfoEntry.getAd_position_1() != null && adInfoEntry.getAd_position_1().size() > 0) {
            b.K(this, adInfoEntry.getAd_position_1());
        } else {
            p.a(this);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        mj.b.b().c(1);
        super.onCreate(bundle);
        f.d(getWindow().getDecorView());
        setContentView(R.layout.acitivity_splash, false);
        if (isTaskRoot() && !e.i(this) && !e.o()) {
            c cVar = new c(this);
            this.m = cVar;
            cVar.e();
            copyinit();
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }
}
