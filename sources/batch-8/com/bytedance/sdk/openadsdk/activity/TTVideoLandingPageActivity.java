package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.wPn;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.nvX;
import com.bytedance.sdk.openadsdk.core.pP;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc;
import com.bytedance.sdk.openadsdk.tV.EV;
import com.bytedance.sdk.openadsdk.tV.NV;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements com.bytedance.sdk.openadsdk.NV.tV {
    public com.bytedance.sdk.openadsdk.core.widget.IlO.vCE.IlO AK;
    public EV BS;
    public Context Cc;
    public int DM;
    public String DmF;
    public ImageView EO;
    public int EV;
    public String HSR;
    public com.bytedance.sdk.component.DmF.vCE IlO;
    public ImageView MY;
    public vSq NV;
    public bWL OOq;
    public com.bytedance.sdk.openadsdk.core.rp.MY.vCE bWL;
    public String dY;
    public long ea;
    private int fdM;
    private int hL;
    public com.bytedance.sdk.openadsdk.core.widget.IlO kBB;
    public String lEW;
    public com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE oc;
    public RelativeLayout oeT;
    public TextView pP;
    public FrameLayout rp;
    public TextView tV;
    public TextView tl;
    private ILoader uvo;
    public TextView vAh;
    public int vCE;
    public Button wPn;
    public com.bytedance.sdk.openadsdk.multipro.MY.IlO zLG;
    public oeT zPa;
    public int hp = -1;
    public int cl = 0;
    public int cL = 0;
    public int es = 0;
    public int xF = 0;
    public String AXM = "ダウンロード";
    public boolean vSq = false;
    public boolean lMM = false;
    public boolean nvX = true;
    public boolean YA = false;
    public String mmj = null;
    public AtomicBoolean ssS = new AtomicBoolean(true);
    public JSONArray gQ = null;
    private final AtomicInteger KC = new AtomicInteger(0);
    private final AtomicInteger Ea = new AtomicInteger(0);
    private final AtomicInteger Dxv = new AtomicInteger(0);
    public com.bytedance.sdk.openadsdk.core.MY.IlO quf = null;
    private final com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.MY Jz = new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        public void IlO(boolean z) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.vSq = z;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            if (!z) {
                BS.IlO((View) TTVideoLandingPageActivity.this.IlO, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.rp.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                marginLayoutParams.width = tTVideoLandingPageActivity2.es;
                marginLayoutParams.height = tTVideoLandingPageActivity2.xF;
                marginLayoutParams.leftMargin = tTVideoLandingPageActivity2.cL;
                marginLayoutParams.topMargin = tTVideoLandingPageActivity2.cl;
                tTVideoLandingPageActivity2.rp.setLayoutParams(marginLayoutParams);
                return;
            }
            BS.IlO((View) TTVideoLandingPageActivity.this.IlO, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.rp.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity3.cL = marginLayoutParams2.leftMargin;
            tTVideoLandingPageActivity3.cl = marginLayoutParams2.topMargin;
            tTVideoLandingPageActivity3.es = marginLayoutParams2.width;
            tTVideoLandingPageActivity3.xF = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            tTVideoLandingPageActivity3.rp.setLayoutParams(marginLayoutParams2);
        }
    };
    private final wPn.IlO wD = new wPn.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        public void IlO(Context context, Intent intent, boolean z, final int i) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    IlO(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void IlO(int i) {
            com.bytedance.sdk.component.DmF.vCE vce;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.DM == 0 && i != 0 && (vce = tTVideoLandingPageActivity.IlO) != null && (str = tTVideoLandingPageActivity.mmj) != null) {
                vce.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce2 = TTVideoLandingPageActivity.this.bWL;
            if (vce2 != null && vce2.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.lMM && tTVideoLandingPageActivity2.DM != i) {
                    tTVideoLandingPageActivity2.bWL.getNativeVideoController().EO(i);
                }
            }
            TTVideoLandingPageActivity.this.DM = i;
        }
    };

    @SuppressLint({"StaticFieldLeak"})
    public static class IlO extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap IlO;
        private final WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY> MY;

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapIlO = com.bytedance.sdk.component.adexpress.tV.IlO.IlO(cl.IlO(), this.IlO, 25);
                if (bitmapIlO == null) {
                    return null;
                }
                return new BitmapDrawable(cl.IlO().getResources(), bitmapIlO);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        private IlO(Bitmap bitmap, com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my) {
            this.IlO = bitmap;
            this.MY = new WeakReference<>(my);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY> weakReference;
            if (drawable == null || (weakReference = this.MY) == null || weakReference.get() == null) {
                return;
            }
            this.MY.get().IlO(drawable);
        }
    }

    public abstract boolean Cc();

    public abstract View IlO();

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.bWL.Cc()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            cl.MY(this);
        } catch (Throwable unused2) {
        }
        this.DM = xF.EO(getApplicationContext());
        try {
            setContentView(IlO());
            this.Cc = this;
            Intent intent = getIntent();
            this.vCE = intent.getIntExtra("sdk_version", 1);
            this.lEW = intent.getStringExtra("adid");
            this.DmF = intent.getStringExtra("log_extra");
            this.EV = intent.getIntExtra("source", -1);
            this.mmj = intent.getStringExtra("url");
            String stringExtra = intent.getStringExtra("web_title");
            this.dY = intent.getStringExtra("event_tag");
            this.HSR = intent.getStringExtra("gecko_id");
            this.YA = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.ea = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.zPa = com.bytedance.sdk.openadsdk.core.MY.IlO(new JSONObject(stringExtra3));
                    } catch (Exception unused3) {
                    }
                }
                oeT oet = this.zPa;
                if (oet != null) {
                    this.hp = oet.uI();
                }
            } else {
                oeT oetMY = pP.IlO().MY();
                this.zPa = oetMY;
                if (oetMY != null) {
                    this.hp = oetMY.uI();
                }
                pP.IlO().vCE();
            }
            if (this.zPa == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.HSR)) {
                this.uvo = com.bytedance.sdk.openadsdk.Bc.MY.IlO().MY();
                int iIlO = com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(this.uvo, this.HSR);
                this.fdM = iIlO;
                this.hL = iIlO > 0 ? 2 : 0;
            }
            if (stringExtra2 != null) {
                try {
                    this.zLG = com.bytedance.sdk.openadsdk.multipro.MY.IlO.IlO(new JSONObject(stringExtra2));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.MY.IlO ilO = this.zLG;
                if (ilO != null) {
                    this.ea = ilO.Bc;
                }
            }
            if (bundle != null) {
                String string = bundle.getString("material_meta");
                if (this.zPa == null) {
                    try {
                        this.zPa = com.bytedance.sdk.openadsdk.core.MY.IlO(new JSONObject(string));
                    } catch (Throwable unused5) {
                    }
                }
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.ea = j;
                }
            }
            EO();
            DmF();
            hp();
            IlO(4);
            if (this.IlO != null) {
                com.bytedance.sdk.openadsdk.core.widget.IlO.EO.IlO(this.Cc).IlO(true).MY(false).IlO(this.IlO.getWebView());
                EV evMY = new EV(this.zPa, this.IlO.getWebView(), new NV() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    public void IlO(int i) {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO.IlO(TTVideoLandingPageActivity.this.fdM, TTVideoLandingPageActivity.this.Dxv.get(), TTVideoLandingPageActivity.this.Ea.get(), TTVideoLandingPageActivity.this.KC.get() - TTVideoLandingPageActivity.this.Ea.get(), TTVideoLandingPageActivity.this.zPa, "landingpage_split_screen", i);
                    }
                }, this.hL).MY(true);
                this.BS = evMY;
                this.AK = evMY.IlO;
                evMY.IlO("landingpage_split_screen");
            }
            com.bytedance.sdk.component.DmF.vCE vce = this.IlO;
            if (vce != null) {
                vce.setLandingPage(true);
                this.IlO.setTag("landingpage_split_screen");
                this.IlO.setMaterialMeta(this.zPa.Ct());
                this.IlO.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.Cc(this.Cc, this.NV, this.lEW, this.BS, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // android.webkit.WebViewClient
                    public void onLoadResource(WebView view, String url) {
                        super.onLoadResource(view, url);
                        CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);
                        CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", view, url);
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                        return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageActivity$4;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                        return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", webView, str, safedk_TTVideoLandingPageActivity$4_shouldInterceptRequest_70bacd8d18e5c7fb197b2b534026d60a(webView, str));
                    }

                    public WebResourceResponse safedk_TTVideoLandingPageActivity$4_shouldInterceptRequest_70bacd8d18e5c7fb197b2b534026d60a(WebView p0, String p1) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.HSR)) {
                                return super.shouldInterceptRequest(p0, p1);
                            }
                            TTVideoLandingPageActivity.this.KC.incrementAndGet();
                            WebResourceResponseModel webResourceResponseModelIlO = com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(TTVideoLandingPageActivity.this.uvo, TTVideoLandingPageActivity.this.HSR, p1);
                            if (webResourceResponseModelIlO != null && webResourceResponseModelIlO.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.Ea.incrementAndGet();
                                return webResourceResponseModelIlO.getWebResourceResponse();
                            }
                            if (webResourceResponseModelIlO != null && webResourceResponseModelIlO.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.Dxv.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(p0, p1);
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.oeT.IlO("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(p0, p1);
                        }
                    }
                });
                com.bytedance.sdk.component.DmF.vCE vce2 = this.IlO;
                vce2.setUserAgentString(com.bytedance.sdk.openadsdk.utils.xF.IlO(vce2.getWebView(), this.vCE));
            }
            com.bytedance.sdk.component.DmF.vCE vce3 = this.IlO;
            if (vce3 != null) {
                vce3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.zPa, "landingpage_split_screen", this.hL);
            com.bytedance.sdk.openadsdk.utils.oeT.IlO(this.IlO, this.mmj);
            this.IlO.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.tV(this.NV, this.BS) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                }
            });
            this.IlO.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce4 = TTVideoLandingPageActivity.this.oc;
                    if (vce4 != null) {
                        vce4.tV();
                    }
                }
            });
            TextView textView = this.tV;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = com.bytedance.sdk.component.utils.pP.IlO(this, "tt_web_title_default");
                }
                textView.setText(stringExtra);
            }
            NV();
            tV();
            rp();
            com.bytedance.sdk.openadsdk.tV.EO.IlO.IlO(SystemClock.elapsedRealtime() - jElapsedRealtime, this.zPa, "landingpage_split_screen", this.uvo, this.HSR);
        } catch (Throwable unused6) {
            finish();
        }
    }

    private void IlO(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.wPn) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.wPn == null || tTVideoLandingPageActivity.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.wPn.setText(str);
            }
        });
    }

    private void bWL() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null || zPa()) {
            return;
        }
        this.bWL.bWL();
    }

    private void cL() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.NV.IlO("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cl() {
        return !TextUtils.isEmpty(this.mmj) && this.mmj.contains("__luban_sdk");
    }

    private void ea() {
        if (this.bWL == null || zPa()) {
            return;
        }
        this.bWL.bWL();
    }

    private void hp() {
        vSq vsq = new vSq(this);
        this.NV = vsq;
        vsq.MY(this.IlO).EO(this.lEW).tV(this.DmF).MY(this.EV).IlO(this.zPa).IlO(this.zPa.quf()).IlO(this.IlO).MY("landingpage_split_screen").Cc(this.zPa.tcT());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void rp() {
        oeT oet = this.zPa;
        if (oet == null || oet.Jz() != 4) {
            return;
        }
        this.OOq.setVisibility(0);
        Button button = (Button) findViewById(zPa.VH);
        this.wPn = button;
        if (button != null) {
            IlO(MY());
            this.wPn.setOnClickListener(this.quf);
            this.wPn.setOnTouchListener(this.quf);
        }
    }

    private boolean zPa() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null) {
            return true;
        }
        return this.bWL.getNativeVideoController().rp();
    }

    public int Bc() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null) {
            return 0;
        }
        return this.bWL.getNativeVideoController().DmF();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void DmF() {
        oeT oet = this.zPa;
        if (oet == null) {
            return;
        }
        this.oc = Bc.IlO(this, oet, this.dY);
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO = new com.bytedance.sdk.openadsdk.core.MY.IlO(this, this.zPa, this.dY, this.EV);
        this.quf = ilO;
        ilO.IlO(false);
        this.quf.EO(true);
        this.tl.setOnClickListener(this.quf);
        this.tl.setOnTouchListener(this.quf);
        this.quf.IlO(this.oc);
    }

    public void EO() {
        this.OOq = (bWL) findViewById(zPa.wD);
        this.IlO = (com.bytedance.sdk.component.DmF.vCE) findViewById(zPa.quf);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.MY = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageActivity$8;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_TTVideoLandingPageActivity$8_onClick_8becff8855aaffa33f686ea19bcfc1c9(view);
                }

                public void safedk_TTVideoLandingPageActivity$8_onClick_8becff8855aaffa33f686ea19bcfc1c9(View p0) {
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.IlO != null) {
                        com.bytedance.sdk.openadsdk.core.widget.IlO.vCE.IlO ilO = tTVideoLandingPageActivity.AK;
                        if (ilO != null) {
                            ilO.IlO();
                        }
                        if (TTVideoLandingPageActivity.this.IlO.DmF()) {
                            TTVideoLandingPageActivity.this.IlO.NV();
                            return;
                        }
                        if (TTVideoLandingPageActivity.this.cl()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        JSONObject jSONObjectIlO = null;
                        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = TTVideoLandingPageActivity.this.bWL;
                        if (vce != null && vce.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                            jSONObjectIlO = zLG.IlO(tTVideoLandingPageActivity2.zPa, tTVideoLandingPageActivity2.bWL.getNativeVideoController().vCE(), TTVideoLandingPageActivity.this.bWL.getNativeVideoController().NV());
                        }
                        JSONObject jSONObject = jSONObjectIlO;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(tTVideoLandingPageActivity3.zPa, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.vCE(), TTVideoLandingPageActivity.this.Bc(), jSONObject, null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce != null) {
            vce.setIsAutoPlay(this.YA);
        }
        ImageView imageView2 = (ImageView) findViewById(zPa.zLG);
        this.EO = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageActivity$9;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_TTVideoLandingPageActivity$9_onClick_df389c5d78bce6f751d1ca8c5d18117f(view);
                }

                public void safedk_TTVideoLandingPageActivity$9_onClick_df389c5d78bce6f751d1ca8c5d18117f(View p0) {
                    com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce2 = TTVideoLandingPageActivity.this.bWL;
                    if (vce2 != null) {
                        JSONObject jSONObjectIlO = null;
                        if (vce2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObjectIlO = zLG.IlO(tTVideoLandingPageActivity.zPa, tTVideoLandingPageActivity.bWL.getNativeVideoController().vCE(), TTVideoLandingPageActivity.this.bWL.getNativeVideoController().NV());
                        }
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(tTVideoLandingPageActivity2.zPa, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.vCE(), TTVideoLandingPageActivity.this.Bc(), jSONObjectIlO, null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.tV = (TextView) findViewById(zPa.KT);
        this.rp = (FrameLayout) findViewById(zPa.DM);
        this.oeT = (RelativeLayout) findViewById(zPa.BS);
        this.vAh = (TextView) findViewById(zPa.gQ);
        this.pP = (TextView) findViewById(zPa.HSR);
        this.tl = (TextView) findViewById(zPa.AK);
        this.kBB = (com.bytedance.sdk.openadsdk.core.widget.IlO) findViewById(zPa.ssS);
        lEW();
    }

    public void EV() {
        try {
            wPn.IlO(this.wD);
        } catch (Exception unused) {
        }
    }

    public String MY() {
        oeT oet = this.zPa;
        if (oet != null && !TextUtils.isEmpty(oet.aa())) {
            this.AXM = this.zPa.aa();
        }
        return this.AXM;
    }

    public void NV() {
        wPn.IlO(this.wD, this.Cc);
    }

    public void lEW() {
        String strHL;
        oeT oet = this.zPa;
        if (oet == null || oet.Jz() != 4) {
            return;
        }
        BS.IlO((View) this.oeT, 0);
        if (!TextUtils.isEmpty(this.zPa.dm())) {
            strHL = this.zPa.dm();
        } else if (TextUtils.isEmpty(this.zPa.gm())) {
            strHL = !TextUtils.isEmpty(this.zPa.hL()) ? this.zPa.hL() : "";
        } else {
            strHL = this.zPa.gm();
        }
        if (this.zPa.HTA() != null && this.zPa.HTA().IlO() != null) {
            BS.IlO((View) this.kBB, 0);
            BS.IlO((View) this.vAh, 4);
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.zPa.HTA(), this.kBB, this.zPa);
        } else if (!TextUtils.isEmpty(strHL)) {
            BS.IlO((View) this.kBB, 4);
            BS.IlO((View) this.vAh, 0);
            this.vAh.setText(strHL.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.zPa.aa())) {
            this.tl.setText(this.zPa.aa());
        }
        if (!TextUtils.isEmpty(strHL)) {
            this.pP.setText(strHL);
        }
        BS.IlO((View) this.pP, 0);
        BS.IlO((View) this.tl, 0);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce;
        if (this.vSq && (vce = this.bWL) != null && vce.getNativeVideoController() != null) {
            this.bWL.getNativeVideoController().Cc(null, null);
            this.vSq = false;
        } else if (!cl() || this.ssS.getAndSet(true)) {
            super.onBackPressed();
        } else {
            cL();
            IlO(0);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        oeT oet = this.zPa;
        bundle.putString("material_meta", oet != null ? oet.eDn().toString() : null);
        bundle.putLong("video_play_position", this.ea);
        bundle.putBoolean("is_complete", this.lMM);
        long jCc = this.ea;
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce != null && vce.getNativeVideoController() != null) {
            jCc = this.bWL.getNativeVideoController().Cc();
        }
        bundle.putLong("video_play_position", jCc);
        super.onSaveInstanceState(bundle);
    }

    public void tV() {
        if (Cc()) {
            try {
                com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = new com.bytedance.sdk.openadsdk.core.rp.MY.vCE(this.Cc, this.zPa, true, null);
                this.bWL = vce;
                if (vce.getNativeVideoController() != null) {
                    this.bWL.getNativeVideoController().IlO(false);
                }
                if (this.lMM) {
                    this.rp.setVisibility(0);
                    this.rp.removeAllViews();
                    this.rp.addView(this.bWL);
                    this.bWL.MY(true);
                } else {
                    if (!this.YA) {
                        this.ea = 0L;
                    }
                    if (this.zLG != null && this.bWL.getNativeVideoController() != null) {
                        this.bWL.getNativeVideoController().EO(this.zLG.Bc);
                        this.bWL.getNativeVideoController().tV(this.zLG.Cc);
                        this.bWL.IlO(cl.tV().MY(String.valueOf(this.zPa.hFV())), "landingPageInit");
                    }
                    if (this.bWL.IlO(this.ea, this.nvX, this.lMM)) {
                        this.rp.setVisibility(0);
                        this.rp.removeAllViews();
                        this.rp.addView(this.bWL);
                    }
                    if (this.bWL.getNativeVideoController() != null) {
                        this.bWL.getNativeVideoController().IlO(false);
                        this.bWL.getNativeVideoController().IlO(this.Jz);
                    }
                }
                String strIlO = this.zPa.Hg().get(0).IlO();
                com.bytedance.sdk.openadsdk.DmF.tV.IlO().IlO(strIlO).IlO(this.zPa.Hg().get(0).MY()).MY(this.zPa.Hg().get(0).EO()).Cc(BS.Cc(cl.IlO())).tV(BS.EO(cl.IlO())).EO(2).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(this.zPa, strIlO, new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    public void IlO(int i, String str, @Nullable Throwable th) {
                    }

                    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
                        try {
                            Object objMY = ev.MY();
                            if (objMY instanceof Bitmap) {
                                new IlO((Bitmap) objMY, TTVideoLandingPageActivity.this.bWL.getNativeVideoController().xF()).execute(new Void[0]);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.bWL.findViewById(520093726).setOnTouchListener(null);
                this.bWL.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("TTVideoLandingPage", e.getMessage());
                if (this.bWL == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.DM == 0) {
                try {
                    Toast.makeText(this, com.bytedance.sdk.component.utils.pP.IlO(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public long vCE() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null) {
            return 0L;
        }
        return this.bWL.getNativeVideoController().lEW();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rp();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EV();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.zPa.vCE(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.DmF.vCE vce = this.IlO;
        if (vce != null) {
            nvX.IlO(vce.getWebView());
        }
        this.IlO = null;
        vSq vsq = this.NV;
        if (vsq != null) {
            vsq.rp();
        }
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce2 = this.bWL;
        if (vce2 != null && vce2.getNativeVideoController() != null) {
            this.bWL.getNativeVideoController().tV();
        }
        this.bWL = null;
        this.zPa = null;
        EV ev = this.BS;
        if (ev != null) {
            ev.tV(true);
        }
        if (!TextUtils.isEmpty(this.HSR)) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO.IlO(this.Ea.get(), this.KC.get(), this.zPa);
        }
        com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(this.uvo);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ea();
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce != null && vce.getNativeVideoController() != null) {
            IlO(this.bWL.getNativeVideoController());
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.nvX) {
            bWL();
        }
        this.nvX = false;
        vSq vsq = this.NV;
        if (vsq != null) {
            vsq.EV();
        }
        EV ev = this.BS;
        if (ev != null) {
            ev.Bc();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.tV.IlO(this, this.zPa);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        EV ev = this.BS;
        if (ev != null) {
            ev.lEW();
        }
    }

    private void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo) {
        this.lMM = this.lMM || eo.rp();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.lMM));
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(eo.Cc()));
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(eo.lEW() + eo.vCE()));
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_duration", Long.valueOf(eo.lEW()));
    }

    private void IlO(final int i) {
        if (this.EO == null || !cl()) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                BS.IlO((View) TTVideoLandingPageActivity.this.EO, i);
            }
        });
    }

    public void IlO(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.gQ = jSONArray;
    }
}
