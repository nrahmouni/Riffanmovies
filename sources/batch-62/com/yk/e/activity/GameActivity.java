package com.yk.e.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import b.e;
import b.g;
import b.j;
import b.k;
import b.l;
import b.q;
import b.t;
import b.v;
import com.safedk.android.utils.Logger;
import com.yk.e.custom.StatusView;
import com.yk.e.object.SendLoader;
import com.yk.e.util.Constant;
import com.yk.e.util.LogUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class GameActivity extends BaseActivity {
    public LinearLayout I1I;
    public StatusView IL1Iii;
    public WebView ILil;
    public SendLoader Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ProgressBar f0IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ImageView f1IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f2Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f3L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f5lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f6lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f7il;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f4iILLL1 = "";
    public float ILL = 0.0f;

    public static void IL1Iii(GameActivity gameActivity, String str) {
        gameActivity.getClass();
        if (gameActivity.checkSelfPermission("android.permission.CALL_PHONE") == 0) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(gameActivity, new Intent("android.intent.action.CALL", Uri.parse(str)));
        } else {
            gameActivity.requestPermissions(new String[]{"android.permission.CALL_PHONE"}, 1001);
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (i2 == 1001) {
            if (strArr.length != 0 && iArr[0] != 0) {
                Toast.makeText(this, "请允许拨号权限后再试", 0).show();
                return;
            }
            String str = this.f4iILLL1;
            if (checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, new Intent("android.intent.action.CALL", Uri.parse(str)));
            } else {
                requestPermissions(new String[]{"android.permission.CALL_PHONE"}, 1001);
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        showFullTheme();
        setStatusViewNoHeight();
        setContentView("main_game_web");
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        LogUtil.i("zhazha", "web url = " + stringExtra);
        this.f0IL = (ProgressBar) findViewById("main_progress_bar_web");
        WebView webView = (WebView) findViewById("main_webView");
        this.ILil = webView;
        webView.setWebChromeClient(new v(this));
        this.ILil.clearCache(true);
        WebSettings settings = this.ILil.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowFileAccess(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setSupportMultipleWindows(true);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON_DEMAND);
        settings.setCacheMode(-1);
        this.ILil.setWebViewClient(new e(this));
        this.ILil.loadUrl(stringExtra);
        this.ILil.setOnKeyListener(new l(this));
        this.I1I = (LinearLayout) findViewById("main_layout_bottom");
        ((ImageView) findViewById("main_img_left")).setOnClickListener(new q(this));
        ((ImageView) findViewById("main_img_home")).setOnClickListener(new g(this));
        ((ImageView) findViewById("main_img_refresh")).setOnClickListener(new j(this));
        ((ImageView) findViewById("main_img_fullscreen")).setOnClickListener(new k(this));
        ImageView imageView = (ImageView) findViewById("main_img_no_full");
        this.f1IiL = imageView;
        imageView.setOnTouchListener(new t(this));
        this.IL1Iii = (StatusView) findViewById("main_statusview");
        this.f2Ll1 = ScreenUtil.getScreenWidth(this);
        this.f5lIiI = ScreenUtil.getScreenHeight(this);
        String stringExtra2 = intent.getStringExtra("adID");
        this.f6lLi1LL = stringExtra2;
        SendLoader sendLoader = (SendLoader) Constant.appDetailAdMap.get(stringExtra2);
        this.Ilil = sendLoader;
        if (sendLoader != null) {
            Constant.appDetailAdMap.remove(this.f6lLi1LL);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    public static void IL1Iii(GameActivity gameActivity, boolean z) {
        if (z) {
            gameActivity.getWindow().setFlags(1024, 1024);
            gameActivity.showFullTheme();
            gameActivity.f5lIiI = ScreenUtil.getNavigationBarHeight(gameActivity) + ScreenUtil.getStatusBarHeight(gameActivity) + gameActivity.f5lIiI;
            gameActivity.IL1Iii.setVisibility(8);
            gameActivity.f1IiL.setVisibility(0);
            gameActivity.I1I.setVisibility(8);
            return;
        }
        gameActivity.getClass();
        gameActivity.f5lIiI = ScreenUtil.getScreenHeight(gameActivity);
        gameActivity.getWindow().clearFlags(1024);
        gameActivity.setStatusViewNoHeight();
        gameActivity.IL1Iii.setVisibility(0);
        gameActivity.f1IiL.setVisibility(8);
        gameActivity.I1I.setVisibility(0);
    }
}
