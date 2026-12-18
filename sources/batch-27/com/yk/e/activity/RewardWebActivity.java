package com.yk.e.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import b.n;
import b.o;
import b.r;
import com.safedk.android.utils.Logger;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.callBack.MainVideoAdCallBack;
import com.yk.e.object.MainParams;
import com.yk.e.object.SendLoader;
import com.yk.e.util.AdLog;
import com.yk.e.util.AppUtil;
import com.yk.e.util.Constant;
import com.yk.e.util.FileLoader;
import com.yk.e.util.LogUtil;
import com.yk.e.util.StringUtil;
import i.d;
import java.io.File;
import java.util.Timer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class RewardWebActivity extends BaseActivity {
    public TextView I1I;
    public WebView IL1Iii;
    public MainParams ILL;
    public ImageView ILil;
    public String Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TextView f30IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f31IiL;
    public int LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public MainVideoAdCallBack f32Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Timer f33L11I;
    public Handler iIi1;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f34iILLL1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public ProgressBar f37llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f38lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public SendLoader f39il;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f35lIiI = false;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f29ILl = false;
    public boolean Lil = false;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public IL1Iii f36lIlii = new IL1Iii();

    public class I1I implements Handler.Callback {
        public I1I() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            RewardWebActivity rewardWebActivity = RewardWebActivity.this;
            if (rewardWebActivity.f35lIiI) {
                return false;
            }
            int i = rewardWebActivity.LlLI1;
            if (i >= 0) {
                if (i <= 0) {
                    if (!rewardWebActivity.Lil) {
                        rewardWebActivity.Lil = true;
                        ((MainRewardVideoAdCallBack) rewardWebActivity.f32Ll1).onReward("");
                    }
                    rewardWebActivity.ILil.setVisibility(0);
                }
                RewardWebActivity.this.I1I.setText(RewardWebActivity.this.LlLI1 + "秒之后获得奖励");
                RewardWebActivity rewardWebActivity2 = RewardWebActivity.this;
                rewardWebActivity2.LlLI1 = rewardWebActivity2.LlLI1 - 1;
            } else {
                Timer timer = rewardWebActivity.f33L11I;
                if (timer != null) {
                    timer.cancel();
                    RewardWebActivity.this.f33L11I = null;
                }
                RewardWebActivity.this.I1I.setText("恭喜获得奖励！");
                RewardWebActivity rewardWebActivity3 = RewardWebActivity.this;
                if (!rewardWebActivity3.f29ILl) {
                    rewardWebActivity3.f29ILl = true;
                    rewardWebActivity3.f32Ll1.onAdVideoComplete();
                }
            }
            return false;
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RewardWebActivity rewardWebActivity = RewardWebActivity.this;
            int i = rewardWebActivity.f34iILLL1;
            if (i == 0) {
                RewardWebActivity.IL1Iii(rewardWebActivity, rewardWebActivity.ILL.clickUrl);
            } else if (i != 1) {
                if (i == 2) {
                    if (StringUtil.gotoProtocol(rewardWebActivity, rewardWebActivity.ILL.clickUrl)) {
                        RewardWebActivity.ILil(RewardWebActivity.this);
                    } else {
                        RewardWebActivity rewardWebActivity2 = RewardWebActivity.this;
                        RewardWebActivity.IL1Iii(rewardWebActivity2, rewardWebActivity2.ILL.webUrl);
                    }
                }
            } else if (StringUtil.isAppInstalled(rewardWebActivity, rewardWebActivity.f31IiL)) {
                RewardWebActivity rewardWebActivity3 = RewardWebActivity.this;
                StringUtil.openApp(rewardWebActivity3, rewardWebActivity3.f31IiL);
            } else {
                RewardWebActivity rewardWebActivity4 = RewardWebActivity.this;
                if (FileLoader.isApkVaild(rewardWebActivity4, rewardWebActivity4.ILL.clickUrl)) {
                    RewardWebActivity rewardWebActivity5 = RewardWebActivity.this;
                    AppUtil.installApk(RewardWebActivity.this, FileLoader.getPathByUrl(rewardWebActivity5, rewardWebActivity5.ILL.clickUrl));
                } else {
                    if (Constant.fileLoadRunning(RewardWebActivity.this.ILL.clickUrl)) {
                        RewardWebActivity rewardWebActivity6 = RewardWebActivity.this;
                        Toast.makeText(rewardWebActivity6, rewardWebActivity6.getString("main_has_start_downLoad"), 1).show();
                        return;
                    }
                    RewardWebActivity.this.getClass();
                }
            }
            RewardWebActivity.this.f32Ll1.onAdClick();
        }
    }

    public class ILil implements Handler.Callback {
        public ILil() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            String stringExtra;
            Intent intent = (Intent) message.obj;
            if (intent != null && intent.hasExtra("fileUrl") && (stringExtra = intent.getStringExtra("fileUrl")) != null && stringExtra.equals(RewardWebActivity.this.ILL.clickUrl)) {
                if (intent.hasExtra("progress")) {
                    if (Constant.fileLoadRunning(stringExtra)) {
                        int intExtra = intent.getIntExtra("progress", 0);
                        RewardWebActivity.this.f30IL.setText(intExtra + "%");
                        if (intExtra == 100) {
                            RewardWebActivity rewardWebActivity = RewardWebActivity.this;
                            rewardWebActivity.f30IL.setText(rewardWebActivity.getString("main_install"));
                        }
                    }
                } else if (intent.hasExtra("downLoadFail")) {
                    RewardWebActivity rewardWebActivity2 = RewardWebActivity.this;
                    rewardWebActivity2.f30IL.setText(rewardWebActivity2.getString("main_downLoad"));
                }
            }
            return false;
        }
    }

    public static void IL1Iii(RewardWebActivity rewardWebActivity, String str) {
        rewardWebActivity.getClass();
        try {
            Intent intent = new Intent(rewardWebActivity, (Class<?>) WebActivity.class);
            Constant.appDetailAdMap.put(rewardWebActivity.Ilil, rewardWebActivity.f39il);
            intent.putExtra("adID", rewardWebActivity.Ilil);
            intent.putExtra("url", str);
            intent.setFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(rewardWebActivity, intent);
        } catch (Exception e2) {
            LogUtil.printException(e2);
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public RewardWebActivity() {
        new Handler(Looper.getMainLooper(), new ILil());
        this.iIi1 = new Handler(Looper.getMainLooper(), new I1I());
    }

    public static void ILil(RewardWebActivity rewardWebActivity) {
        rewardWebActivity.getClass();
        d dVar = new d();
        dVar.a = rewardWebActivity.f39il.adPlcID;
        dVar.b = 3;
        dVar.c = rewardWebActivity.Ilil;
        dVar.f = 7;
        MainSDK.getInstance().statAd(dVar);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        setContentView("main_activity_reward_web");
        Intent intent = getIntent();
        this.Ilil = intent.getStringExtra("adID");
        this.f38lLi1LL = intent.getStringExtra("videoWebUrl");
        SendLoader sendLoader = (SendLoader) Constant.rewardVideoAdMap.get(this.Ilil);
        this.f39il = sendLoader;
        if (sendLoader == null) {
            finish();
            AdLog.e("mainSendLoader is empty, adID" + this.Ilil);
            return;
        }
        Constant.rewardVideoAdMap.remove(this.Ilil);
        SendLoader sendLoader2 = this.f39il;
        MainParams mainParams = sendLoader2.mainParams;
        this.ILL = mainParams;
        this.f32Ll1 = (MainVideoAdCallBack) sendLoader2.mainAdCallBack;
        int i = mainParams.countDownTime;
        this.LlLI1 = i;
        if (i == 0) {
            this.LlLI1 = 30;
        }
        this.f34iILLL1 = mainParams.type;
        this.f31IiL = mainParams.packageName;
        StringBuilder sbIL1Iii = com.yk.e.I1I.IL1Iii("web url = ");
        sbIL1Iii.append(this.f38lLi1LL);
        LogUtil.i("zhazha", sbIL1Iii.toString());
        this.I1I = (TextView) findViewById("main_txt_title");
        this.f37llL1ii = (ProgressBar) findViewById("main_progress_bar_web");
        WebView webView = (WebView) findViewById("main_webView");
        this.IL1Iii = webView;
        webView.setWebChromeClient(new WebChromeClient());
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
        this.IL1Iii.setWebViewClient(new r(this));
        this.IL1Iii.loadUrl(this.f38lLi1LL);
        ImageView imageView = (ImageView) findViewById("main_img_close");
        this.ILil = imageView;
        imageView.setOnClickListener(new n(this));
        TextView textView = (TextView) findViewById("main_btn_download");
        this.f30IL = textView;
        textView.setOnClickListener(this.f36lIlii);
        Timer timer = this.f33L11I;
        if (timer != null) {
            timer.cancel();
        }
        this.I1I.setText(this.LlLI1 + "秒之后获得奖励");
        this.f33L11I = new Timer();
        this.f33L11I.schedule(new o(this), 1000L, 1000L);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f35lIiI = true;
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f35lIiI = false;
        int i = this.f34iILLL1;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
            } else {
                String pathByUrl = FileLoader.getPathByUrl(this, this.ILL.clickUrl);
                if (TextUtils.isEmpty(this.f31IiL) && new File(pathByUrl).exists()) {
                    this.f31IiL = AppUtil.getPackageName(this, pathByUrl);
                }
                if (StringUtil.isAppInstalled(this, this.f31IiL)) {
                    this.f30IL.setText(getString("main_open"));
                    return;
                } else if (FileLoader.isApkVaild(this, this.ILL.clickUrl)) {
                    this.f30IL.setText(getString("main_install"));
                    return;
                } else {
                    this.f30IL.setText(getString("main_downLoad"));
                    return;
                }
            }
        }
        this.f30IL.setText(getString("main_open"));
    }
}
