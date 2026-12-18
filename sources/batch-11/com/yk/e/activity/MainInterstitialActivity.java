package com.yk.e.activity;

import aj.h;
import aj.l;
import aj.w;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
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
import b.d;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.object.MainParams;
import com.yk.e.object.SendLoader;
import com.yk.e.pl.BaseAdPlayer;
import com.yk.e.util.AdLog;
import com.yk.e.util.AdPlayer;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ImageLoader;
import java.util.Locale;
import pl.droidsonroids.gif.GifImageView;
import pl.droidsonroids.gif.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MainInterstitialActivity extends Activity {
    public static final /* synthetic */ int I11L = 0;
    public AdPlayer I1I;
    public MainInterstitialActivity IL1Iii;
    public TextView ILL;
    public MainParams ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public SendLoader f0ILl;
    public LinearLayout Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public WebView f1IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public RelativeLayout f2IiL;
    public MainInterstitialAdCallBack Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public ImageView f3Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public RelativeLayout f4L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public GifImageView f5iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public ImageView f6lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ProgressBar f9lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LinearLayout f10il;
    public boolean LlLI1 = false;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public double f8llL1ii = 1.775d;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public String f7lIlii = "";
    public String iIi1 = "";
    public boolean iIlLiL = true;
    public iILLL1 I11li1 = new iILLL1();

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public L11I f11lL = new L11I();

    public class I1I implements View.OnClickListener {
        public final /* synthetic */ Activity IL1Iii;

        public I1I(Activity activity) {
            this.IL1Iii = activity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MainInterstitialActivity mainInterstitialActivity = MainInterstitialActivity.this;
            if (mainInterstitialActivity.ILil.adAreaType == 1) {
                l.l(this.IL1Iii, mainInterstitialActivity.iIi1, MainInterstitialActivity.this.f7lIlii);
                MainInterstitialActivity.this.I1I(this.IL1Iii);
                MainInterstitialActivity.this.Lil.onAdClick();
                MainInterstitialActivity.this.Lil.onAdClose();
                MainInterstitialActivity.this.IL1Iii(this.IL1Iii);
            }
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public final /* synthetic */ Activity IL1Iii;

        public IL1Iii(Activity activity) {
            this.IL1Iii = activity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MainInterstitialAdCallBack mainInterstitialAdCallBack = MainInterstitialActivity.this.Lil;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdClose();
            }
            MainInterstitialActivity.this.IL1Iii(this.IL1Iii);
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                MainInterstitialActivity mainInterstitialActivity = MainInterstitialActivity.this;
                mainInterstitialActivity.iIlLiL = !mainInterstitialActivity.iIlLiL;
                MainInterstitialActivity mainInterstitialActivity2 = MainInterstitialActivity.this;
                MainInterstitialActivity.ILil(mainInterstitialActivity2, mainInterstitialActivity2.iIlLiL);
                if (MainInterstitialActivity.this.I1I != null) {
                    if (MainInterstitialActivity.this.iIlLiL) {
                        MainInterstitialActivity.this.I1I.hasVoice();
                    } else {
                        MainInterstitialActivity.this.I1I.noVoice();
                    }
                }
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
            }
        }
    }

    /* JADX INFO: renamed from: com.yk.e.activity.MainInterstitialActivity$I丨L, reason: invalid class name */
    public class IL implements View.OnClickListener {
        public final /* synthetic */ Activity IL1Iii;

        public IL(Activity activity) {
            this.IL1Iii = activity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MainInterstitialActivity mainInterstitialActivity = MainInterstitialActivity.this;
            Activity activity = this.IL1Iii;
            int i = MainInterstitialActivity.I11L;
            mainInterstitialActivity.I1I(activity);
            MainInterstitialActivity.this.Lil.onAdClick();
            MainInterstitialActivity.this.Lil.onAdClose();
            MainInterstitialActivity.this.IL1Iii(this.IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.yk.e.activity.MainInterstitialActivity$I丨iL, reason: invalid class name */
    public class IiL implements Runnable {
        public final /* synthetic */ int IL1Iii;

        public IiL(int i) {
            this.IL1Iii = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainInterstitialActivity.this.ILL.setText(String.valueOf(this.IL1Iii - 1));
            MainInterstitialActivity.this.IL1Iii(this.IL1Iii - 1);
        }
    }

    /* JADX INFO: renamed from: com.yk.e.activity.MainInterstitialActivity$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends WebViewClient {
        public L11I() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            MainInterstitialActivity.this.f9lLi1LL.setVisibility(0);
            MainInterstitialActivity.this.f1IL.setVisibility(8);
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!webView.getSettings().getLoadsImagesAutomatically()) {
                webView.getSettings().setLoadsImagesAutomatically(true);
            }
            MainInterstitialActivity.this.f9lLi1LL.setVisibility(8);
            MainInterstitialActivity.this.f1IL.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            MainInterstitialActivity.this.f9lLi1LL.setVisibility(0);
            MainInterstitialActivity.this.f1IL.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            MainInterstitialActivity.this.LlLI1 = true;
        }
    }

    /* JADX INFO: renamed from: com.yk.e.activity.MainInterstitialActivity$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements View.OnClickListener {
        public iILLL1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MainInterstitialActivity.ILil(MainInterstitialActivity.this);
        }
    }

    /* JADX INFO: renamed from: com.yk.e.activity.MainInterstitialActivity$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements BaseAdPlayer.IPlayerCallback {
        public lLi1LL() {
        }

        public final void onPlayComplete() {
            if (MainInterstitialActivity.this.Lil != null) {
                MainInterstitialActivity.this.Lil.onAdVideoComplete();
            }
            if (MainInterstitialActivity.this.ILil.playable.equals("1")) {
                StringBuilder sbIL1Iii = com.yk.e.I1I.IL1Iii("playableUrlLoadFailed ");
                sbIL1Iii.append(MainInterstitialActivity.this.LlLI1);
                AdLog.d(sbIL1Iii.toString());
                if (MainInterstitialActivity.this.LlLI1) {
                    MainInterstitialActivity.ILil(MainInterstitialActivity.this);
                    return;
                }
                if (TextUtils.isEmpty(MainInterstitialActivity.this.ILil.playableUrl)) {
                    AdLog.d("playableUrl is empty!");
                    MainInterstitialActivity.ILil(MainInterstitialActivity.this);
                } else {
                    MainInterstitialActivity.this.f5iILLL1.setVisibility(8);
                    MainInterstitialActivity.this.f10il.setVisibility(8);
                    MainInterstitialActivity.this.Ilil.setVisibility(0);
                    MainInterstitialActivity.this.f1IL.loadUrl(MainInterstitialActivity.this.ILil.playableUrl);
                }
            }
        }

        public final void onPlayFailed(String str) {
            MainInterstitialActivity mainInterstitialActivity = MainInterstitialActivity.this;
            int i = MainInterstitialActivity.I11L;
            mainInterstitialActivity.IL1Iii(str);
        }

        public final void onStartPlay() {
            MainInterstitialAdCallBack mainInterstitialAdCallBack = MainInterstitialActivity.this.Lil;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdVideoStart();
            }
        }
    }

    /* JADX INFO: renamed from: com.yk.e.activity.MainInterstitialActivity$丨il, reason: invalid class name and case insensitive filesystem */
    public class C0024il {
        public C0024il() {
        }

        @JavascriptInterface
        public void adClick(String str) {
            try {
                MainInterstitialActivity mainInterstitialActivity = MainInterstitialActivity.this;
                mainInterstitialActivity.I1I((Activity) mainInterstitialActivity.IL1Iii);
                MainInterstitialActivity.this.Lil.onAdClick();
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
                MainInterstitialActivity.this.Lil.onAdClose();
                MainInterstitialActivity mainInterstitialActivity = MainInterstitialActivity.this;
                mainInterstitialActivity.IL1Iii((Activity) mainInterstitialActivity.IL1Iii);
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
            }
        }
    }

    public final void ILil(Activity activity) {
        StringBuilder sbIL1Iii = com.yk.e.I1I.IL1Iii("开启广告误触 ");
        sbIL1Iii.append(this.ILil.adAreaType == 1);
        AdLog.d(sbIL1Iii.toString());
        this.f4L11I = (RelativeLayout) findViewById(IDUtil.getViewID(this, "main_interstitial_root_rl"));
        this.f2IiL = (RelativeLayout) findViewById(IDUtil.getViewID(this, "main_interstitial_content_rl"));
        this.f10il = (LinearLayout) findViewById(IDUtil.getViewID(this, "main_interstitial_player_root_ly"));
        this.f5iILLL1 = (GifImageView) findViewById(IDUtil.getViewID(this, "main_im_gif_interstitial"));
        this.ILL = (TextView) findViewById(IDUtil.getViewID(this, "main_txt_cd"));
        this.f3Ll1 = (ImageView) findViewById(IDUtil.getViewID(this, "main_img_close"));
        this.f1IL = (WebView) findViewById(IDUtil.getViewID(this, "main_interstitial_wv_wb"));
        this.Ilil = (LinearLayout) findViewById(IDUtil.getViewID(this, "main_interstitial_wv_ly"));
        this.f9lLi1LL = (ProgressBar) findViewById(IDUtil.getViewID(this, "main_interstitial_wv_pb"));
        this.f6lIiI = (ImageView) findViewById(IDUtil.getViewID(this, "main_img_voice"));
        this.f3Ll1.setOnClickListener(new IL1Iii(activity));
        this.f6lIiI.setOnClickListener(new ILil());
        this.f4L11I.setOnClickListener(new I1I(activity));
        this.f5iILLL1.setOnClickListener(new IL(activity));
    }

    public final void I1I(Activity activity) {
        h.a().c(activity, 6, this.ILil, this.f0ILl.adPlcID, false);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            AdLog.d("横竖屏切换，重新调整尺寸");
            IL1Iii(this.f2IiL);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        try {
            this.IL1Iii = this;
            setContentView(IDUtil.getLayoutID(this, "main_layout_interstitial"));
            Intent intent = getIntent();
            this.f7lIlii = intent.getStringExtra("adID");
            this.iIi1 = intent.getStringExtra("adType");
            SendLoader sendLoader = (SendLoader) Constant.interstitialVideoAdMap.get(this.f7lIlii);
            this.f0ILl = sendLoader;
            if (sendLoader == null) {
                AdLog.e("mainSendLoader is empty, adID" + this.f7lIlii);
                finish();
                return;
            }
            this.ILil = sendLoader.getMainParams();
            this.Lil = (MainInterstitialAdCallBack) this.f0ILl.getAdCallBack();
            ILil((Activity) this.IL1Iii);
            IL1Iii(this.f2IiL);
            if (!TextUtils.isEmpty(this.ILil.videoUrl)) {
                AdPlayer adPlayer = this.f0ILl.getAdPlayer();
                this.I1I = adPlayer;
                boolean zIsVoice = adPlayer.isVoice();
                this.iIlLiL = zIsVoice;
                ImageView imageView = this.f6lIiI;
                if (imageView != null) {
                    if (zIsVoice) {
                        str = "main_ico_voice";
                    } else {
                        str = "main_ico_no_voice";
                    }
                    imageView.setImageResource(IDUtil.getDrawable(this, str));
                }
                this.f6lIiI.setVisibility(0);
                IL1Iii(this.I1I);
                IL1Iii();
            } else {
                IL1Iii(this.IL1Iii, this.ILil.imgUrl);
            }
            this.ILL.setVisibility(0);
            this.f3Ll1.setVisibility(8);
            this.ILL.setText(String.valueOf(this.ILil.countDownTime));
            IL1Iii(this.ILil.countDownTime);
            this.Lil.onAdShow(new AdInfo());
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            MainInterstitialAdCallBack mainInterstitialAdCallBack = this.Lil;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdFail(AdSdkStateCode.MAIN_LOGIC_ERROR, Log.getStackTraceString(e2));
                return;
            }
            StringBuilder sbIL1Iii = com.yk.e.I1I.IL1Iii("mainAdCallBack is null, msg = ");
            sbIL1Iii.append(e2.getMessage());
            AdLog.e(sbIL1Iii.toString());
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void IL1Iii(AdPlayer adPlayer) {
        View rootView = this.f0ILl.getRootView();
        this.f10il.removeAllViews();
        w.a(rootView);
        this.f10il.addView(rootView, new LinearLayout.LayoutParams(-1, -1));
        adPlayer.addFragmentLife(this.IL1Iii);
        adPlayer.setViewOnClickListener(this.I11li1);
        adPlayer.setIPlayerCallback(new lLi1LL());
        adPlayer.play4PreLoad();
    }

    public final void IL1Iii() {
        if (this.ILil.playable.equals("1")) {
            WebSettings settings = this.f1IL.getSettings();
            this.f1IL.setVerticalScrollBarEnabled(false);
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
            this.f1IL.getSettings().setLoadsImagesAutomatically(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            this.f1IL.setWebViewClient(this.f11lL);
            this.f1IL.addJavascriptInterface(new C0024il(), "OktH5Bridge");
            this.f1IL.loadUrl(this.ILil.playableUrl);
        }
    }

    public static void ILil(MainInterstitialActivity mainInterstitialActivity, boolean z) {
        ImageView imageView = mainInterstitialActivity.f6lIiI;
        if (imageView != null) {
            imageView.setImageResource(IDUtil.getDrawable(mainInterstitialActivity, z ? "main_ico_voice" : "main_ico_no_voice"));
        }
    }

    public static void ILil(MainInterstitialActivity mainInterstitialActivity) {
        mainInterstitialActivity.Lil.onAdClick();
        mainInterstitialActivity.Lil.onAdClose();
        mainInterstitialActivity.I1I((Activity) mainInterstitialActivity.IL1Iii);
        mainInterstitialActivity.IL1Iii((Activity) mainInterstitialActivity.IL1Iii);
    }

    public final void IL1Iii(RelativeLayout relativeLayout) {
        int i;
        int i2;
        int i3 = this.IL1Iii.getResources().getDisplayMetrics().widthPixels;
        int i5 = this.IL1Iii.getResources().getDisplayMetrics().heightPixels;
        if (i3 < i5) {
            i2 = (i3 / 7) * 5;
            i = (int) (((double) i2) * this.f8llL1ii);
        } else {
            i = (i5 / 10) * 9;
            i2 = (int) (((double) i) / this.f8llL1ii);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i;
    }

    public final void IL1Iii(int i) {
        try {
            if (i < 0) {
                this.ILL.setVisibility(8);
                this.f3Ll1.setVisibility(0);
            } else {
                new Handler().postDelayed(new IiL(i), 1000L);
            }
        } catch (Exception e2) {
            d.a(e2, com.yk.e.I1I.IL1Iii("countdown error, msg = "), e2);
            this.ILL.setVisibility(8);
            this.f3Ll1.setVisibility(0);
        }
    }

    public final void IL1Iii(Activity activity) {
        try {
            if (this.I1I != null) {
                this.f2IiL.setVisibility(8);
                this.I1I.release();
            }
            activity.finish();
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }

    public final void IL1Iii(Activity activity, String str) {
        try {
            String lowerCase = str.substring(str.lastIndexOf(".")).toLowerCase(Locale.ROOT);
            ImageLoader imageLoader = new ImageLoader();
            this.f5iILLL1.setVisibility(0);
            this.f10il.setVisibility(8);
            this.Ilil.setVisibility(8);
            if (!".gif".equals(lowerCase)) {
                Bitmap bitmapFromLocal = imageLoader.getBitmapFromLocal(activity, str);
                if (bitmapFromLocal == null) {
                    IL1Iii("img is null");
                } else {
                    this.f5iILLL1.setImageBitmap(bitmapFromLocal);
                }
            } else {
                c gifDrawable4Local = imageLoader.getGifDrawable4Local(activity, str);
                if (gifDrawable4Local == null) {
                    IL1Iii("gif is null");
                } else {
                    this.f5iILLL1.setImageDrawable(gifDrawable4Local);
                }
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }

    public final void IL1Iii(String str) {
        MainInterstitialAdCallBack mainInterstitialAdCallBack = this.Lil;
        if (mainInterstitialAdCallBack != null) {
            mainInterstitialAdCallBack.onAdFail(AdSdkStateCode.MAIN_RENDER_FAILED, str);
            return;
        }
        AdLog.e("mainAdCallBack is null, msg = " + str);
    }
}
