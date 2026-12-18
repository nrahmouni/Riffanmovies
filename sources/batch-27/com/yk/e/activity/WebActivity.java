package com.yk.e.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import b.a;
import b.b;
import b.s;
import b.w;
import b.x;
import com.safedk.android.utils.Logger;
import com.yk.e.object.SendLoader;
import com.yk.e.util.Constant;
import com.yk.e.util.LogUtil;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class WebActivity extends BaseActivity {
    public ProgressBar I1I;
    public WebView IL1Iii;
    public TextView ILil;
    public String Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public SendLoader f40IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f41lLi1LL = "";

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 1001) {
            if (strArr.length != 0 && iArr[0] != 0) {
                Toast.makeText(this, "请允许拨号权限后再试", 0).show();
                return;
            }
            String str = this.f41lLi1LL;
            if (checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, new Intent("android.intent.action.CALL", Uri.parse(str)));
            } else {
                requestPermissions(new String[]{"android.permission.CALL_PHONE"}, 1001);
            }
        }
    }

    public static void IL1Iii(WebActivity webActivity, String str) {
        webActivity.getClass();
        if (webActivity.checkSelfPermission("android.permission.CALL_PHONE") == 0) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(webActivity, new Intent("android.intent.action.CALL", Uri.parse(str)));
        } else {
            webActivity.requestPermissions(new String[]{"android.permission.CALL_PHONE"}, 1001);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusViewNoHeight();
        setContentView("main_view_web");
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        LogUtil.i("zhazha", "web url = " + stringExtra);
        this.ILil = (TextView) findViewById("main_txt_title");
        this.I1I = (ProgressBar) findViewById("main_progress_bar_web");
        WebView webView = (WebView) findViewById("main_webView");
        this.IL1Iii = webView;
        webView.setWebChromeClient(new b(this));
        this.IL1Iii.clearCache(true);
        WebSettings settings = this.IL1Iii.getSettings();
        settings.setJavaScriptEnabled(true);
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
        this.IL1Iii.setWebViewClient(new w(this));
        this.IL1Iii.loadUrl(stringExtra);
        this.IL1Iii.setOnKeyListener(new a(this));
        ((ImageView) findViewById("main_img_cancel")).setOnClickListener(new s(this));
        ((ImageView) findViewById("main_img_refresh")).setOnClickListener(new x(this));
        String stringExtra2 = intent.getStringExtra("adID");
        this.Ilil = stringExtra2;
        SendLoader sendLoader = (SendLoader) Constant.appDetailAdMap.get(stringExtra2);
        this.f40IL = sendLoader;
        if (sendLoader != null) {
            Constant.appDetailAdMap.remove(this.Ilil);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }
}
