package com.yk.e.activity;

import aj.w;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import b.c;
import b.d;
import b.f;
import b.h;
import b.i;
import b.m;
import b.p;
import b.u;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.callBack.MainVideoAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.object.MainParams;
import com.yk.e.object.SendLoader;
import com.yk.e.pl.OktVideoView;
import com.yk.e.util.AdLog;
import com.yk.e.util.AdPlayer;
import com.yk.e.util.AppUtil;
import com.yk.e.util.Constant;
import com.yk.e.util.FileLoader;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ImageLoader;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.StringUtil;
import java.io.File;
import xyz.doikki.videoplayer.player.VideoView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class BaseVideoActivity extends BaseActivity {
    public int I11L;
    public MainVideoAdCallBack I1I;
    public TextView IL1Iii;
    public TextView ILL;
    public SendLoader ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public TextView f5ILl;
    public RelativeLayout Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public TextView f8IiL;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public IL1Iii f10LIll;
    public TextView Lil;
    public ImageView LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public RelativeLayout f11Ll1;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public WebView f12L1l;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public TextView f13L11I;
    public AdPlayer baseAdPlayer;
    public String iIi1;
    public String iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ImageView f15iILLL1;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public ProgressBar f16l1IIi1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public ImageView f17lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public TextView f18lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public LinearLayout f19lIlii;
    public RelativeLayout llI;
    public ImageView llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public TextView f20llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public RelativeLayout f21lLi1LL;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public ImageView f22iILLl;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ImageView f23il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public MainParams f24lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int f25l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public LinearLayout f26;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public VideoView f27LLlI1;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f7IL = true;
    public boolean I11li1 = false;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f281 = false;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int f14LlLLL = 0;
    public boolean LL1IL = false;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f9L111 = false;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public boolean f6IIi = false;

    public class I1I implements Runnable {
        public final /* synthetic */ int IL1Iii;

        public I1I(int i) {
            this.IL1Iii = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.IL1Iii;
            BaseVideoActivity baseVideoActivity = BaseVideoActivity.this;
            if (i <= baseVideoActivity.f14LlLLL) {
                baseVideoActivity.IL1Iii.setVisibility(8);
                BaseVideoActivity.this.f18lIII.setVisibility(0);
                BaseVideoActivity baseVideoActivity2 = BaseVideoActivity.this;
                baseVideoActivity2.f18lIII.setText(IDUtil.getString(baseVideoActivity2, "main_skip"));
                BaseVideoActivity.IL1Iii(BaseVideoActivity.this);
                return;
            }
            baseVideoActivity.IL1Iii.setText(String.valueOf(i - 1));
            BaseVideoActivity baseVideoActivity3 = BaseVideoActivity.this;
            if (baseVideoActivity3.I11li1) {
                return;
            }
            baseVideoActivity3.IL1Iii(this.IL1Iii - 1);
        }
    }

    public class IL1Iii extends WebViewClient {
        public IL1Iii() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            BaseVideoActivity.this.f16l1IIi1.setVisibility(0);
            BaseVideoActivity.this.f12L1l.setVisibility(8);
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!webView.getSettings().getLoadsImagesAutomatically()) {
                webView.getSettings().setLoadsImagesAutomatically(true);
            }
            BaseVideoActivity.this.f16l1IIi1.setVisibility(8);
            BaseVideoActivity.this.f12L1l.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            BaseVideoActivity.this.f16l1IIi1.setVisibility(0);
            BaseVideoActivity.this.f12L1l.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            BaseVideoActivity.this.f6IIi = true;
        }
    }

    public class ILil implements Handler.Callback {
        public ILil() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            String stringExtra;
            Intent intent = (Intent) message.obj;
            if (intent != null) {
                try {
                    if (intent.hasExtra("fileUrl") && (stringExtra = intent.getStringExtra("fileUrl")) != null && (stringExtra.equals(BaseVideoActivity.this.f24lL.clickUrl) || stringExtra.equals(BaseVideoActivity.this.f24lL.webUrl))) {
                        if (intent.hasExtra("progress")) {
                            if (Constant.fileLoadRunning(stringExtra)) {
                                int intExtra = intent.getIntExtra("progress", 0);
                                BaseVideoActivity.this.ILL.setText(intExtra + "%");
                                BaseVideoActivity.this.f20llL1ii.setText(intExtra + "%");
                                if (intExtra == 100) {
                                    BaseVideoActivity baseVideoActivity = BaseVideoActivity.this;
                                    baseVideoActivity.ILL.setText(baseVideoActivity.getString("main_install"));
                                    BaseVideoActivity baseVideoActivity2 = BaseVideoActivity.this;
                                    baseVideoActivity2.f20llL1ii.setText(baseVideoActivity2.getString("main_install_now"));
                                }
                            }
                        } else if (intent.hasExtra("downLoadFail")) {
                            BaseVideoActivity baseVideoActivity3 = BaseVideoActivity.this;
                            baseVideoActivity3.ILL.setText(baseVideoActivity3.getString("main_downLoad"));
                            BaseVideoActivity baseVideoActivity4 = BaseVideoActivity.this;
                            baseVideoActivity4.f20llL1ii.setText(baseVideoActivity4.getString("main_downLoad_now"));
                        }
                    }
                } catch (Exception e2) {
                    AdLog.e(e2.getMessage(), e2);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yk.e.activity.BaseVideoActivity$I丨L, reason: invalid class name */
    public class IL {
        public final /* synthetic */ BaseVideoActivity IL1Iii;

        public IL(RewardVideoActivity rewardVideoActivity) {
            this.IL1Iii = rewardVideoActivity;
        }

        @JavascriptInterface
        public void adClick(String str) {
            try {
                this.IL1Iii.IL1Iii();
                this.IL1Iii.I1I.onAdClick();
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
            }
        }

        @JavascriptInterface
        public void extendMethod(String str) {
            AdLog.d("extendMethod, jsonStr = " + str);
        }

        @JavascriptInterface
        public void finish(String str) {
            try {
                this.IL1Iii.closeAd();
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
            }
        }
    }

    public void IL1Iii() {
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void showDetail(boolean z) {
        if (!z) {
            this.f11Ll1.setVisibility(8);
            this.Ilil.setVisibility(0);
            return;
        }
        this.f11Ll1.setVisibility(0);
        if (this.I11L == 0) {
            this.f19lIlii.getLayoutParams().width = ScreenUtil.getScreenWidth(this) / 2;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f19lIlii.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.addRule(11);
        }
        this.Ilil.setVisibility(8);
    }

    public final void IL1Iii(AdPlayer adPlayer, View view, OktVideoView oktVideoView) {
        getWindow().setFlags(128, 128);
        this.Ilil = (RelativeLayout) findViewById("main_layout_video");
        this.IL1Iii = (TextView) findViewById("main_txt_count_down_time");
        this.f21lLi1LL = (RelativeLayout) findViewById("main_layout_bottom");
        this.f15iILLL1 = (ImageView) findViewById("main_img_logo");
        this.f8IiL = (TextView) findViewById("main_txt_name");
        this.f13L11I = (TextView) findViewById("main_txt_summary");
        this.f23il = (ImageView) findViewById("main_img_voice");
        this.ILL = (TextView) findViewById("main_btn_download");
        this.f11Ll1 = (RelativeLayout) findViewById("main_layout_detail");
        this.f17lIiI = (ImageView) findViewById("main_img_detail_logo");
        this.f5ILl = (TextView) findViewById("main_txt_detail_name");
        this.Lil = (TextView) findViewById("main_txt_detail_summary");
        this.LlLI1 = (ImageView) findViewById("main_img_detail_close");
        this.f20llL1ii = (TextView) findViewById("main_btn_detail_download");
        this.f19lIlii = (LinearLayout) findViewById("main_layout_content");
        this.llliI = (ImageView) findViewById("main_img_lager");
        this.f26 = (LinearLayout) findViewById("main_reward_content_ly");
        this.llI = (RelativeLayout) findViewById("main_reward_web_ly");
        this.f12L1l = (WebView) findViewById("main_reward_web_wv");
        this.f16l1IIi1 = (ProgressBar) findViewById("main_reward_web_pb");
        this.f22iILLl = (ImageView) findViewById("main_reward_web_close");
        this.f27LLlI1 = oktVideoView;
        this.baseAdPlayer = adPlayer;
        this.f26.removeAllViews();
        w.a(view);
        this.f26.addView(view, new LinearLayout.LayoutParams(-1, -1));
        this.f23il.setVisibility(8);
        this.IL1Iii.setVisibility(8);
        this.f21lLi1LL.setVisibility(8);
        showDetail(false);
        try {
            this.f23il.setVisibility(0);
            this.IL1Iii.setVisibility(0);
            this.f21lLi1LL.setVisibility(0);
            int duration = this.baseAdPlayer.getDuration();
            this.IL1Iii.setVisibility(0);
            this.IL1Iii.setText(String.valueOf(duration));
            IL1Iii(duration);
            this.baseAdPlayer.addFragmentLife(this);
            this.baseAdPlayer.setIPlayerCallback(new p((RewardVideoActivity) this));
            this.baseAdPlayer.play4PreLoad();
            MainParams mainParams = this.f24lL;
            IL1Iii(mainParams.videoWidth, mainParams.videoHeight);
            new ImageLoader().loadImg(this, this.f24lL.logoUrl, new i((RewardVideoActivity) this));
            this.f8IiL.setText(this.f24lL.name);
            this.f5ILl.setText(this.f24lL.name);
            if (TextUtils.isEmpty(this.f24lL.name)) {
                this.f5ILl.setVisibility(8);
            } else {
                this.f5ILl.setVisibility(0);
            }
            this.f13L11I.setText(this.f24lL.summary);
            this.Lil.setText(this.f24lL.summary);
            if (TextUtils.isEmpty(this.f24lL.summary)) {
                this.Lil.setVisibility(8);
            } else {
                this.Lil.setVisibility(0);
            }
            this.iIi1 = this.f24lL.packageName;
            new ImageLoader().loadImg(this, this.f24lL.imgUrl, new m((RewardVideoActivity) this));
            MainParams mainParams2 = this.f24lL;
            this.f25l = mainParams2.type;
            this.f14LlLLL = mainParams2.skipTime;
            this.I1I.onAdShow(new AdInfo());
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            MainVideoAdCallBack mainVideoAdCallBack = this.I1I;
            int i = AdSdkStateCode.MAIN_LOGIC_ERROR;
            e2.getMessage();
            mainVideoAdCallBack.onAdFail(i, IL1Iii("main_ad_load_err"));
        }
        RewardVideoActivity rewardVideoActivity = (RewardVideoActivity) this;
        this.f23il.setOnClickListener(new com.yk.e.activity.IL1Iii(rewardVideoActivity));
        this.LlLI1.setOnClickListener(new h(rewardVideoActivity));
        u uVar = new u(rewardVideoActivity);
        this.f11Ll1.setOnClickListener(uVar);
        this.f21lLi1LL.setOnClickListener(uVar);
        TextView textView = (TextView) findViewById("main_txt_skip");
        this.f18lIII = textView;
        textView.setOnClickListener(new f(rewardVideoActivity));
        boolean zEquals = this.f24lL.playable.equals("1");
        AdLog.d("开启互动广告 " + zEquals);
        if (!zEquals) {
            AdLog.d("不开启互动广告");
            return;
        }
        WebSettings settings = this.f12L1l.getSettings();
        this.f12L1l.setVerticalScrollBarEnabled(false);
        settings.setSupportZoom(false);
        settings.setSaveFormData(false);
        settings.setJavaScriptEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setBuiltInZoomControls(false);
        settings.setAppCacheEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        this.f12L1l.getSettings().setLoadsImagesAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        this.f22iILLl.setOnClickListener(new c(rewardVideoActivity));
        this.f12L1l.setWebViewClient(this.f10LIll);
        this.f12L1l.addJavascriptInterface(new IL(rewardVideoActivity), "OktH5Bridge");
        this.f12L1l.loadUrl(this.f24lL.playableUrl);
    }

    public final void ILil() {
        try {
            if (!this.f281) {
                this.f281 = true;
                this.I1I.onAdVideoComplete();
                if (this.f24lL.playable.equals("1")) {
                    AdLog.d("playableUrlLoadFailed " + this.f6IIi);
                    if (this.f6IIi) {
                        IL1Iii();
                        this.I1I.onAdClick();
                        closeAd();
                    } else if (TextUtils.isEmpty(this.f24lL.playableUrl)) {
                        AdLog.d("playableUrl is empty!");
                        IL1Iii();
                        this.I1I.onAdClick();
                        closeAd();
                    } else {
                        this.f11Ll1.setVisibility(8);
                        this.Ilil.setVisibility(8);
                        this.llI.setVisibility(0);
                        this.f12L1l.loadUrl(this.f24lL.playableUrl);
                    }
                } else {
                    showDetail(true);
                }
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }

    public void closeAd() {
        this.I1I.onAdClose();
        finish();
    }

    public BaseVideoActivity() {
        new Handler(Looper.getMainLooper(), new ILil());
        this.f10LIll = new IL1Iii();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AdPlayer adPlayer = this.baseAdPlayer;
        if (adPlayer != null) {
            adPlayer.release();
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.I11li1 = true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onResume() {
        AdPlayer adPlayer;
        super.onResume();
        if (this.I11li1 && (adPlayer = this.baseAdPlayer) != null) {
            IL1Iii(adPlayer.getRestTime());
        }
        this.I11li1 = false;
        int i = this.f25l;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
            } else {
                String pathByUrl = FileLoader.getPathByUrl(this, this.f24lL.clickUrl);
                if (TextUtils.isEmpty(this.iIi1) && new File(pathByUrl).exists()) {
                    this.iIi1 = AppUtil.getPackageName(this, pathByUrl);
                }
                if (StringUtil.isAppInstalled(this, this.iIi1)) {
                    this.ILL.setText(getString("main_open"));
                    this.f20llL1ii.setText(getString("main_open_now"));
                    return;
                } else if (FileLoader.isApkVaild(this, this.f24lL.clickUrl)) {
                    this.ILL.setText(getString("main_install"));
                    this.f20llL1ii.setText(getString("main_install_now"));
                    return;
                } else {
                    this.ILL.setText(getString("main_downLoad"));
                    this.f20llL1ii.setText(getString("main_downLoad_now"));
                    return;
                }
            }
        }
        this.ILL.setText(getString("main_open"));
        this.f20llL1ii.setText(getString("main_open_now"));
    }

    public final void IL1Iii(int i) {
        try {
            if (this.f9L111) {
                return;
            }
            if (i < 0) {
                AdPlayer adPlayer = this.baseAdPlayer;
                if (adPlayer != null) {
                    adPlayer.stop();
                }
                ILil();
                return;
            }
            new Handler().postDelayed(new I1I(i), 1000L);
        } catch (Exception e2) {
            d.a(e2, com.yk.e.I1I.IL1Iii("countdown error, msg = "), e2);
        }
    }

    public final String IL1Iii(String str) {
        return String.format("platform:%s, msg:%s", "wx", IDUtil.getString(this, str));
    }

    public final void IL1Iii(int i, int i2) {
        if (i > i2 && this.I11L == 1) {
            this.llliI.setVisibility(0);
            int screenWidth = ScreenUtil.getScreenWidth(this);
            int i3 = (i2 * screenWidth) / i;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f27LLlI1.getLayoutParams();
            layoutParams.width = screenWidth;
            layoutParams.height = i3;
            this.f27LLlI1.setLayoutParams(layoutParams);
            return;
        }
        if (i2 > i && this.I11L == 0) {
            this.llliI.setVisibility(0);
            int screenHeight = ScreenUtil.getScreenHeight(this);
            int i5 = (i * screenHeight) / i2;
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f27LLlI1.getLayoutParams();
            layoutParams2.width = i5;
            layoutParams2.height = screenHeight;
            this.f27LLlI1.setLayoutParams(layoutParams2);
            return;
        }
        this.llliI.setVisibility(8);
    }

    public static void IL1Iii(BaseVideoActivity baseVideoActivity) {
        if (baseVideoActivity.LL1IL) {
            return;
        }
        baseVideoActivity.LL1IL = true;
        ((MainRewardVideoAdCallBack) baseVideoActivity.I1I).onReward("");
    }
}
