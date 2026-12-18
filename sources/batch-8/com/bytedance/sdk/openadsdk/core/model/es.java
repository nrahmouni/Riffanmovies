package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.nvX;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class es implements Handler.Callback {
    private String AK;
    private TextView AXM;
    private ValueAnimator BO;
    private boolean BS;
    public final oeT Bc;
    public View Cc;
    private com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE DM;
    public ObjectAnimator DmF;
    private int Dxv;
    public TextView EO;
    public ObjectAnimator EV;
    private com.bytedance.sdk.openadsdk.core.widget.IlO.Cc HSR;
    private AtomicBoolean HTA;
    private LinearLayout.LayoutParams Hg;
    public ImageView IlO;
    private com.bytedance.sdk.openadsdk.core.Cc.tV Jz;
    public FrameLayout MY;
    public ValueAnimator NV;
    private ImageView OOq;
    private com.bytedance.sdk.openadsdk.core.widget.zPa Tx;
    private final View YA;
    public com.bytedance.sdk.openadsdk.core.MY.MY bWL;
    private TextView cL;
    private View cl;
    private final Activity dY;
    private Handler ea;
    private TextView es;
    private int fdM;
    private boolean gQ;
    private com.bytedance.sdk.openadsdk.common.tV hL;
    public com.bytedance.sdk.openadsdk.core.MY.IlO hp;
    private FrameLayout kBB;
    public FrameLayout lEW;
    private String lMM;
    private int mmj;
    private FrameLayout nm;
    private final com.bytedance.sdk.openadsdk.core.rp.tV.MY nvX;
    private long oc;
    private com.bytedance.sdk.openadsdk.core.vSq oeT;
    private com.bytedance.sdk.openadsdk.core.Cc.lEW pFe;
    private com.bytedance.sdk.openadsdk.common.rp pP;
    private ILoader quf;
    public com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO rp;
    public FrameLayout tV;
    private View tl;
    private MY ts;
    private com.bytedance.sdk.component.DmF.vCE vAh;
    public RelativeLayout vCE;
    private com.bytedance.sdk.openadsdk.core.lEW.xF wD;
    private View wPn;
    private com.bytedance.sdk.openadsdk.core.widget.zPa xF;
    private com.bytedance.sdk.openadsdk.tV.EV zLG;
    private View zPa;
    private final AtomicBoolean vSq = new AtomicBoolean(false);
    private final AtomicBoolean ssS = new AtomicBoolean(false);
    private volatile int uvo = 0;
    private volatile int KC = 0;
    private volatile int Ea = 0;
    private float ii = -1.0f;
    private final AtomicBoolean qz = new AtomicBoolean(false);
    private long qvT = -1L;
    private final AtomicBoolean dm = new AtomicBoolean(false);

    public static class MY implements com.bytedance.sdk.openadsdk.tV.NV {
        private final String EO;
        private final int IlO;
        private final oeT MY;
        private final WeakReference<es> tV;

        public void IlO(int i) {
            es esVar = this.tV.get();
            if (esVar != null) {
                com.bytedance.sdk.openadsdk.tV.EO.IlO.IlO(this.IlO, esVar.Ea, esVar.KC, esVar.uvo - esVar.KC, this.MY, this.EO, i);
            }
        }

        public MY(int i, oeT oet, String str, es esVar) {
            this.IlO = i;
            this.MY = oet;
            this.EO = str;
            this.tV = new WeakReference<>(esVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean MY(int i) {
        return i == 1 || i == 2 || i == 4 || i == 5;
    }

    public static /* synthetic */ int bWL(es esVar) {
        int i = esVar.KC;
        esVar.KC = i + 1;
        return i;
    }

    public static /* synthetic */ int ea(es esVar) {
        int i = esVar.Ea;
        esVar.Ea = i + 1;
        return i;
    }

    public static /* synthetic */ int rp(es esVar) {
        int i = esVar.uvo;
        esVar.uvo = i + 1;
        return i;
    }

    public static class IlO implements com.bytedance.sdk.component.Cc.lEW {
        public Bitmap IlO(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.tV.IlO.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), bitmap, 25);
        }
    }

    public es(Activity activity, final oeT oet, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.rp.tV.MY my, View view) {
        this.dY = activity;
        this.Bc = oet;
        this.lMM = str;
        this.nvX = my;
        this.YA = view;
        this.mmj = zLG.IlO(str);
        if (oet != null) {
            this.AK = oet.tU();
        }
        if (!TextUtils.isEmpty(this.AK)) {
            this.quf = com.bytedance.sdk.openadsdk.Bc.MY.IlO().MY();
            int iIlO = com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(this.quf, this.AK);
            this.Dxv = iIlO;
            this.fdM = iIlO > 0 ? 2 : 0;
        }
        boolean zTV = tV(oet);
        boolean zCc = Cc(oet);
        boolean zMY = MY(oet);
        if (zMY) {
            this.lMM = "landingpage_split_screen";
        } else if (zTV) {
            this.lMM = "landingpage_direct";
        } else if (zCc) {
            this.lMM = "aggregate_page";
        } else if (EO(oet)) {
            this.lMM = "landingpage_split_ceiling";
        }
        this.hp = new com.bytedance.sdk.openadsdk.core.MY.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), oet, this.lMM, zLG.IlO(str));
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        this.hp.IlO(map);
        View viewFindViewById = activity.findViewById(R.id.content);
        this.hp.IlO(viewFindViewById);
        com.bytedance.sdk.openadsdk.core.MY.MY my2 = new com.bytedance.sdk.openadsdk.core.MY.MY(activity, oet, this.lMM, zLG.IlO(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.es.1
            public boolean IlO(NV nv, Map<String, Object> map2) {
                if (es.lEW(oet) && es.this.HSR != null) {
                    es.this.HSR.IlO(nv);
                    es.this.HSR.IlO(map2);
                    if (es.Bc(es.this.Bc) || es.this.gQ) {
                        return true;
                    }
                }
                return super.IlO(nv, map2);
            }
        };
        this.bWL = my2;
        my2.IlO(map);
        this.bWL.IlO(viewFindViewById);
        this.lEW = frameLayout;
        try {
            if (zMY || zTV || zCc) {
                this.ea = new Handler(Looper.getMainLooper(), this);
            }
            if (zTV || zCc) {
                Handler handler = this.ea;
                handler.sendMessage(handler.obtainMessage(100, 0, 0));
            }
        } catch (Exception e) {
            Log.e("LandingPageModel", "LandingPageModel: ", e);
        }
    }

    public static boolean Bc(oeT oet) {
        return (oet == null || oet.LO() == 1 || !lEW(oet)) ? false : true;
    }

    public static boolean Cc(oeT oet) {
        return oet != null && oet.vAh() == 33;
    }

    public static boolean DmF(oeT oet) {
        return oet != null && oet.vAh() == 19;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void EV() {
        com.bytedance.sdk.component.DmF.vCE vce = this.vAh;
        if (vce != null && vce.getWebView() != null) {
            com.bytedance.sdk.openadsdk.core.widget.IlO.EO.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO()).IlO(false).MY(false).IlO(this.vAh.getWebView());
            com.bytedance.sdk.component.DmF.vCE vce2 = this.vAh;
            if (vce2 != null && vce2.getWebView() != null) {
                this.ts = new MY(this.Dxv, this.Bc, this.lMM, this);
                if (this.vAh.j_() && (this.vAh.getWebViewClient() instanceof com.bytedance.sdk.openadsdk.core.widget.IlO.Cc)) {
                    com.bytedance.sdk.openadsdk.tV.EV evMY = ((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this.vAh.getWebViewClient()).MY();
                    this.zLG = evMY;
                    if (evMY != null) {
                        evMY.IlO(this.ts);
                        this.zLG.MY(true);
                    }
                } else {
                    this.zLG = new com.bytedance.sdk.openadsdk.tV.EV(this.Bc, this.vAh.getWebView(), this.ts, this.fdM).MY(true);
                }
                this.zLG.IlO(this.lMM);
                com.bytedance.sdk.openadsdk.common.tV tVVarIlO = zLG.IlO(this.Bc, this.vAh, this.dY, this.lMM);
                this.hL = tVVarIlO;
                if (tVVarIlO != null) {
                    tVVarIlO.IlO(this.lMM);
                }
                zLG.IlO(this.Bc, this.vAh);
            }
            rp();
            if (this.vAh.j_()) {
                xF();
            }
            this.vAh.setLandingPage(true);
            this.vAh.setTag(this.lMM);
            this.vAh.setMaterialMeta(this.Bc.Ct());
            com.bytedance.sdk.openadsdk.core.widget.IlO.Cc cc = new com.bytedance.sdk.openadsdk.core.widget.IlO.Cc(com.bytedance.sdk.openadsdk.core.cl.IlO(), this.oeT, this.Bc.ED(), this.hL, this.zLG, true) { // from class: com.bytedance.sdk.openadsdk.core.model.es.12
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$12;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str);
                    safedk_es$12_onPageFinished_9fb99f33fd2c8820b0292d80f1e649f4(webView, str);
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                    return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$12;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                    return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", webView, str, safedk_es$12_shouldInterceptRequest_15eaebba4026ef07f0fbd20775abee13(webView, str));
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$12;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
                    boolean zSafedk_es$12_shouldOverrideUrlLoading_41b57fff03684ca2845b64551e41fb8a = safedk_es$12_shouldOverrideUrlLoading_41b57fff03684ca2845b64551e41fb8a(webView, str);
                    BrandSafetyUtils.onShouldOverrideUrlLoading("com.bytedance.sdk", webView, str, zSafedk_es$12_shouldOverrideUrlLoading_41b57fff03684ca2845b64551e41fb8a);
                    return zSafedk_es$12_shouldOverrideUrlLoading_41b57fff03684ca2845b64551e41fb8a;
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        es.this.ea();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                public WebResourceResponse safedk_es$12_shouldInterceptRequest_15eaebba4026ef07f0fbd20775abee13(WebView p0, String p1) {
                    try {
                        if (TextUtils.isEmpty(es.this.AK)) {
                            return super.shouldInterceptRequest(p0, p1);
                        }
                        es.rp(es.this);
                        WebResourceResponseModel webResourceResponseModelIlO = com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(es.this.quf, es.this.AK, p1);
                        if (webResourceResponseModelIlO != null && webResourceResponseModelIlO.getWebResourceResponse() != null) {
                            es.bWL(es.this);
                            return webResourceResponseModelIlO.getWebResourceResponse();
                        }
                        if (webResourceResponseModelIlO != null && webResourceResponseModelIlO.getMsg() == 2) {
                            es.ea(es.this);
                        }
                        return super.shouldInterceptRequest(p0, p1);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.oeT.IlO("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(p0, p1);
                    }
                }

                public boolean safedk_es$12_shouldOverrideUrlLoading_41b57fff03684ca2845b64551e41fb8a(WebView p0, String p1) {
                    if (!es.EO(es.this.Bc) || zLG.IlO(p0) != 1) {
                        return super.shouldOverrideUrlLoading(p0, p1);
                    }
                    Intent intent = new Intent(es.this.dY, (Class<?>) TTCeilingLandingPageActivity.class);
                    intent.putExtra("second_url", p1);
                    com.bytedance.sdk.openadsdk.core.pP.IlO().vCE();
                    com.bytedance.sdk.openadsdk.core.pP.IlO().IlO(es.this.Bc);
                    com.bytedance.sdk.component.utils.MY.IlO(((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).tV, intent, null);
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    es.this.nvX.EV();
                    es.this.oc = System.currentTimeMillis();
                    if (es.MY(es.this.Bc) && es.this.ea != null && !oeT.Cc(es.this.Bc)) {
                        es.this.ea.sendEmptyMessageDelayed(com.bytedance.R.styleable.AppCompatTheme_switchStyle, 2000L);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    boolean z;
                    boolean z2;
                    super.onReceivedError(webView, i, str, str2);
                    String strTV = com.bytedance.sdk.openadsdk.core.widget.IlO.Cc.tV(str2);
                    boolean z3 = true;
                    if (((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).vCE != null) {
                        if (webView != null && str2 != null && str2.equals(webView.getUrl())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).vCE.IlO(webView, i, str, str2, com.bytedance.sdk.openadsdk.core.widget.IlO.Cc.tV(str2), z2);
                    }
                    if (strTV != null && strTV.startsWith("image")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (strTV == null || !strTV.startsWith("mp4")) {
                        z3 = false;
                    }
                    if (!z && !z3 && !es.this.vSq.get()) {
                        es.this.ea();
                    }
                }

                public void safedk_es$12_onPageFinished_9fb99f33fd2c8820b0292d80f1e649f4(WebView p0, String p1) {
                    super.onPageFinished(p0, p1);
                    es.this.hp();
                }
            };
            this.HSR = cc;
            this.vAh.setWebViewClient(cc);
            this.HSR.IlO(this.Bc);
            this.HSR.IlO(this.lMM);
            this.HSR.IlO(this.nvX);
            this.vAh.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.tV(this.oeT, this.zLG, this.hL) { // from class: com.bytedance.sdk.openadsdk.core.model.es.13
                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    if (es.this.dY != null && !es.this.dY.isFinishing() && i == 100) {
                        es.this.hp();
                    }
                    if (es.this.pP != null) {
                        es.this.pP.IlO(i);
                    }
                }
            });
            if (this.DM == null) {
                this.DM = com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), this.Bc, this.lMM);
            }
            this.vAh.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.14
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (es.this.DM != null) {
                        es.this.DM.tV();
                    }
                }
            });
            com.bytedance.sdk.component.DmF.vCE vce3 = this.vAh;
            vce3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.xF.IlO(vce3.getWebView(), 7206));
            this.vAh.setMixedContentMode(0);
            this.vAh.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.15
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (es.this.zLG != null) {
                        es.this.zLG.MY(i2);
                    }
                }
            });
            this.vAh.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.16
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$16;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
                    return safedk_es$16_onTouch_5cc17194c2a514eecfdefd898202744b(view, motionEvent);
                }

                public boolean safedk_es$16_onTouch_5cc17194c2a514eecfdefd898202744b(View p0, MotionEvent p1) {
                    if (es.this.DmF()) {
                        int action = p1.getAction();
                        if (action == 0) {
                            es.this.ii = p1.getY();
                        } else if (action == 1) {
                            if (BS.IlO(es.this.ii, p1.getY(), es.this.dY)) {
                                es.this.IlO(5);
                            }
                        } else if (action == 2) {
                            p1.setAction(3);
                        }
                    }
                    if ((!es.this.gQ || es.lEW(es.this.Bc)) && !es.Cc(es.this.Bc)) {
                        es.this.bWL.onTouch(p0, p1);
                    }
                    if ((!es.this.gQ || es.lEW(es.this.Bc)) && !es.Cc(es.this.Bc) && p1.getAction() == 1 && es.this.bWL.Bc()) {
                        View p2 = es.this.vAh.getWebView();
                        p2.performClick();
                        es.this.gQ = true;
                    }
                    if (es.this.zLG != null) {
                        es.this.zLG.IlO(p1);
                    }
                    if (es.this.hL == null) {
                        return false;
                    }
                    es.this.hL.IlO(p1);
                    return false;
                }
            });
            this.vAh.getWebView().setOnClickListener(this.bWL);
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.Bc, this.lMM, this.fdM);
            if (!this.vAh.j_()) {
                com.bytedance.sdk.openadsdk.utils.oeT.IlO(this.vAh, this.Bc.pFe());
            }
            this.BS = true;
        }
        com.bytedance.sdk.component.DmF.vCE vce4 = this.vAh;
        if (vce4 == null || this.pP == null || vce4.EO()) {
            return;
        }
        this.pP.IlO();
    }

    public static boolean NV(oeT oet) {
        return (oet == null || !com.bytedance.sdk.openadsdk.core.cl.tV().xF() || !oet.AK() || MY(oet) || tV(oet) || Cc(oet)) ? false : true;
    }

    private void bWL() {
        this.vCE.setVisibility(8);
        if (tV(this.Bc) || Cc(this.Bc) || !tV() || EO(this.Bc)) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.EV = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(100L);
        this.EV.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.18
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) es.this.kBB.getLayoutParams();
                layoutParams.weight = (float) (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.25d);
                es.this.IlO((float) (1.0d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2d)));
                es.this.kBB.setLayoutParams(layoutParams);
            }
        });
        this.EV.start();
    }

    private void cL() {
        if (tV()) {
            this.tl.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.OOq, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.DmF = duration;
            duration.setRepeatMode(2);
            this.DmF.setRepeatCount(-1);
            this.DmF.start();
            this.tl.setClickable(true);
            this.tl.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$5;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
                    return safedk_es$5_onTouch_61fb3fc35d5e88ce035c9b88fc78d652(view, motionEvent);
                }

                public boolean safedk_es$5_onTouch_61fb3fc35d5e88ce035c9b88fc78d652(View p0, MotionEvent p1) {
                    if (!es.this.gQ) {
                        es.this.bWL.onTouch(p0, p1);
                    }
                    if (p1.getAction() != 3 && p1.getAction() != 1) {
                        return false;
                    }
                    es.this.NV = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    es.this.NV.setDuration(200L);
                    es.this.NV.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.5.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) es.this.kBB.getLayoutParams();
                            layoutParams.weight = (float) (((double) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f)) + 0.25d);
                            es.this.IlO((float) (0.800000011920929d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5d)));
                            es.this.kBB.setLayoutParams(layoutParams);
                        }
                    });
                    if (es.this.bWL.Bc()) {
                        View p2 = es.this.tl;
                        p2.performClick();
                        es.this.gQ = true;
                    }
                    es.this.NV.start();
                    View p3 = es.this.tl;
                    p3.setVisibility(8);
                    return true;
                }
            });
            this.tl.setOnClickListener(this.bWL);
        }
        if (!es()) {
            this.lEW.setVisibility(8);
            this.MY.setVisibility(0);
            this.IlO.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.IlO.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$6;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_es$6_onClick_f94586cccb9fd4f117bc2b785bb626a0(view);
                }

                public void safedk_es$6_onClick_f94586cccb9fd4f117bc2b785bb626a0(View p0) {
                    es esVar = es.this;
                    com.bytedance.sdk.openadsdk.tV.EO.MY(esVar.Bc, esVar.lMM);
                }
            });
            oeT oet = this.Bc;
            if (oet != null && oet.Hg() != null && this.Bc.Hg().size() > 0 && this.Bc.Hg().get(0) != null && !TextUtils.isEmpty(this.Bc.Hg().get(0).IlO())) {
                com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.Bc.Hg().get(0), this.IlO, this.Bc, new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.core.model.es.7
                    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
                        if (es.this.ea != null) {
                            es.this.ea.removeMessages(com.bytedance.R.styleable.AppCompatTheme_switchStyle);
                        }
                    }

                    public void IlO(int i, String str, @Nullable Throwable th) {
                        if (es.this.ea != null) {
                            es.this.ea.removeMessages(com.bytedance.R.styleable.AppCompatTheme_switchStyle);
                        }
                        es.this.NV();
                    }
                });
            }
        }
        try {
            String strIlO = this.Bc.Hg().get(0).IlO();
            com.bytedance.sdk.openadsdk.DmF.tV.IlO().IlO(strIlO).IlO(this.Bc.Hg().get(0).MY()).MY(this.Bc.Hg().get(0).EO()).Cc(BS.Cc(com.bytedance.sdk.openadsdk.core.cl.IlO())).tV(BS.EO(com.bytedance.sdk.openadsdk.core.cl.IlO())).EO(1).IlO(new IlO()).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(this.Bc, strIlO, new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.core.model.es.8
                public void IlO(int i, String str, @Nullable Throwable th) {
                }

                public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
                    try {
                        Object objMY = ev.MY();
                        if (objMY != null && ev.EO() != null) {
                            Drawable bitmapDrawable = null;
                            if (objMY instanceof Bitmap) {
                                bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.cl.IlO().getResources(), (Bitmap) objMY);
                            } else if (objMY instanceof Drawable) {
                                if (Build.VERSION.SDK_INT >= 28 && (objMY instanceof AnimatedImageDrawable)) {
                                    ((AnimatedImageDrawable) objMY).start();
                                }
                                bitmapDrawable = (Drawable) objMY;
                            }
                            if (!es.this.es()) {
                                es.this.MY.setBackground(bitmapDrawable);
                                return;
                            }
                            es.this.tV.setBackground(bitmapDrawable);
                            View viewNV = es.this.nvX.NV();
                            if (viewNV != null && (viewNV.getParent() instanceof View)) {
                                ((View) viewNV.getParent()).setBackground(bitmapDrawable);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    private void cl() {
        com.bytedance.sdk.openadsdk.common.EV loadingStyle;
        com.bytedance.sdk.openadsdk.common.rp rpVar = this.pP;
        if (rpVar != null && (loadingStyle = rpVar.getLoadingStyle()) != null) {
            this.Tx = loadingStyle.MY();
            this.pFe = loadingStyle.EO();
        }
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVar = this.Jz;
        if (tVVar != null) {
            tVVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$3;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_es$3_onClick_c7a79029477745ca6637afcb550dab98(view);
                }

                public void safedk_es$3_onClick_c7a79029477745ca6637afcb550dab98(View p0) {
                    View p1 = es.this.Jz;
                    if (p1.getTag() != null) {
                        View p2 = es.this.Jz;
                        if (p2.getTag().equals(1)) {
                            es.this.IlO(3);
                            return;
                        }
                        View p3 = es.this.Jz;
                        if (p3.getTag().equals(2)) {
                            es.this.IlO(4);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void ea() {
        LinearLayout.LayoutParams layoutParams;
        if (this.vSq.get()) {
            return;
        }
        zPa();
        this.ssS.set(true);
        this.nvX.lEW();
        com.bytedance.sdk.openadsdk.common.rp rpVar = this.pP;
        if (rpVar != null) {
            rpVar.MY();
        }
        if (Cc(this.Bc)) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), this.Bc, this.lMM, "show_agg_backup");
            View view = this.cl;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.cl.getLayoutParams();
                layoutParams2.addRule(13);
                layoutParams2.addRule(10, 0);
                this.cl.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout = this.vCE;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/es$2;->onClick(Landroid/view/View;)V");
                            CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                            safedk_es$2_onClick_c5178571e548b41ecca7421bd00af26e(view2);
                        }

                        public void safedk_es$2_onClick_c5178571e548b41ecca7421bd00af26e(View p0) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.zPa.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.zPa.getLayoutParams();
        layoutParams3.addRule(13);
        layoutParams3.addRule(10, 0);
        this.zPa.setLayoutParams(layoutParams3);
        if (this.Bc.HTA() != null && !TextUtils.isEmpty(this.Bc.HTA().IlO())) {
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.Bc.HTA().IlO(), this.Bc.HTA().MY(), this.Bc.HTA().EO(), this.xF, this.Bc);
        }
        this.cL.setText(this.Bc.hL());
        this.es.setText(this.Bc.gm());
        if (this.AXM != null) {
            MY();
            this.AXM.setClickable(true);
            this.AXM.setOnClickListener(this.hp);
            this.AXM.setOnTouchListener(this.hp);
        }
        if (!EO(this.Bc) || (layoutParams = this.Hg) == null) {
            return;
        }
        if (layoutParams.weight < 30.0f) {
            EO(8);
        } else {
            EO(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean es() {
        return oeT.Cc(this.Bc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hp() {
        if (this.vSq.get() || this.ssS.get()) {
            return;
        }
        this.vSq.set(true);
        long jElapsedRealtime = this.qvT == -1 ? 0L : SystemClock.elapsedRealtime() - this.qvT;
        if (EO(this.Bc)) {
            com.bytedance.sdk.openadsdk.tV.EO.EO(this.Bc, this.lMM, jElapsedRealtime);
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(this.Bc, this.lMM, System.currentTimeMillis() - this.oc, true);
        bWL();
    }

    public static boolean lEW(oeT oet) {
        if (oet != null) {
            return oet.vAh() == 19 || oet.vAh() == 20;
        }
        return false;
    }

    private void rp() {
        com.bytedance.sdk.openadsdk.core.vSq vsq = new com.bytedance.sdk.openadsdk.core.vSq(this.dY);
        this.oeT = vsq;
        vsq.IlO(this.nvX);
        this.oeT.MY(this.vAh).IlO(com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(this.Bc)).EO(this.Bc.ED()).tV(this.Bc.KT()).IlO(this.Bc).MY(Cc(this.Bc) ? this.mmj : -1).IlO(this.Bc.quf()).MY(this.lMM).Cc(this.Bc.tcT()).IlO(this.vAh).IlO(new com.bytedance.sdk.openadsdk.core.widget.Cc() { // from class: com.bytedance.sdk.openadsdk.core.model.es.17
            public void IlO() {
                if (es.Cc(es.this.Bc) && (es.this.dY instanceof com.bytedance.sdk.openadsdk.core.rp.tV.MY)) {
                    ((com.bytedance.sdk.openadsdk.core.rp.tV.MY) es.this.dY).c_();
                } else if (es.this.HSR != null) {
                    es.this.HSR.EO();
                }
            }
        });
    }

    public static boolean vCE(oeT oet) {
        return tV(oet) && !DmF(oet);
    }

    private void xF() {
        com.bytedance.sdk.component.DmF.vCE vce = this.vAh;
        if (vce == null || vce.getWebView() == null) {
            return;
        }
        this.uvo = this.vAh.IlO;
        this.KC = this.vAh.MY;
        this.Ea = this.vAh.EO;
        if (this.vAh.MY()) {
            this.nvX.EV();
            this.oc = System.currentTimeMillis();
        }
        if (this.vAh.tV()) {
            hp();
        }
        if (this.vAh.EO()) {
            hp();
            int iIlO = zLG.IlO(this.vAh.getWebView());
            MY my = this.ts;
            if (my != null) {
                my.IlO(iIlO != 1 ? 0 : 1);
            }
        }
    }

    private void zPa() {
        if ((tV(this.Bc) || Cc(this.Bc)) && (this.dY instanceof com.bytedance.sdk.openadsdk.core.rp.tV.MY)) {
            this.nvX.EV();
            this.nvX.rp();
        }
    }

    public void EO() {
        if (es()) {
            try {
                String strNV = this.Bc.fdM().NV();
                com.bytedance.sdk.openadsdk.DmF.tV.IlO().IlO(strNV).IlO(this.Bc.fdM().EO()).MY(this.Bc.fdM().MY()).Cc(BS.Cc(com.bytedance.sdk.openadsdk.core.cl.IlO())).tV(BS.EO(com.bytedance.sdk.openadsdk.core.cl.IlO())).EO(2).IlO(new IlO()).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(this.Bc, strNV, new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.core.model.es.4
                    public void IlO(int i, String str, @Nullable Throwable th) {
                    }

                    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
                        try {
                            Object objMY = ev.MY();
                            if (objMY != null && ev.EO() != null) {
                                BitmapDrawable bitmapDrawable = null;
                                if (objMY instanceof Bitmap) {
                                    bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.cl.IlO().getResources(), (Bitmap) objMY);
                                }
                                View viewNV = es.this.nvX.NV();
                                if (bitmapDrawable != null && viewNV != null && (viewNV.getParent() instanceof View)) {
                                    ((View) viewNV.getParent()).setBackground(bitmapDrawable);
                                }
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.oeT.EO("LandingPageModel", th.getMessage());
                        }
                    }
                }));
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        oeT oet;
        oeT oet2;
        int i = message.what;
        if (i == 100) {
            int i2 = message.arg1;
            long jTV = 20;
            if (tV(this.Bc) && (oet2 = this.Bc) != null && oet2.ea() != null) {
                jTV = this.Bc.ea().MY();
            } else if (Cc(this.Bc) && (oet = this.Bc) != null && oet.ea() != null) {
                jTV = this.Bc.ea().tV();
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO = this.rp;
            if (ilO != null) {
                ilO.IlO(((long) i2) * 1000, jTV * 1000);
            }
            long j = i2;
            if (j >= jTV) {
                com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO2 = this.rp;
                if (ilO2 != null) {
                    ilO2.IlO(jTV * 1000, 100);
                }
            } else if (j < jTV && this.ea != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i2 + 1;
                this.ea.sendMessageDelayed(messageObtain, 1000L);
            }
        } else if (i == 101) {
            NV();
        }
        return true;
    }

    public boolean tV() {
        return this.Bc.uI() == 15 || this.Bc.uI() == 16;
    }

    public void Cc() {
        FrameLayout frameLayout = this.kBB;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.wPn;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public boolean DmF() {
        AtomicBoolean atomicBoolean;
        return (!EO(this.Bc) || (atomicBoolean = this.HTA) == null || atomicBoolean.get()) ? false : true;
    }

    public void MY() {
        oeT oet = this.Bc;
        if (oet == null || TextUtils.isEmpty(oet.aa())) {
            return;
        }
        this.AXM.setText(this.Bc.aa());
    }

    public void vCE() {
        com.bytedance.sdk.component.DmF.vCE vce;
        com.bytedance.sdk.openadsdk.tV.EV ev = this.zLG;
        if (ev != null && (vce = this.vAh) != null) {
            ev.IlO(vce);
        }
        Handler handler = this.ea;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.BO;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.BO.cancel();
        }
        ValueAnimator valueAnimator2 = this.NV;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.NV.cancel();
        }
        ObjectAnimator objectAnimator = this.EV;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.EV.cancel();
        }
        com.bytedance.sdk.openadsdk.common.rp rpVar = this.pP;
        if (rpVar != null) {
            rpVar.MY();
        }
        ObjectAnimator objectAnimator2 = this.DmF;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.bytedance.sdk.component.DmF.vCE vce2 = this.vAh;
        if (vce2 != null) {
            nvX.IlO(vce2.getWebView());
        }
        this.vAh = null;
        com.bytedance.sdk.openadsdk.core.vSq vsq = this.oeT;
        if (vsq != null) {
            vsq.rp();
        }
        com.bytedance.sdk.openadsdk.tV.EV ev2 = this.zLG;
        if (ev2 != null) {
            ev2.tV(true);
        }
        if (!TextUtils.isEmpty(this.AK) && this.BS) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO.IlO(this.KC, this.uvo, this.Bc);
        }
        com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(this.quf);
    }

    public static boolean tV(oeT oet) {
        if (oet == null) {
            return false;
        }
        if (DmF(oet)) {
            return true;
        }
        return oet.Jz() == 3 && oet.vAh() == 5 && !OOq.MY(oet) && (oet.La() == 0.0f || oet.La() == 100.0f);
    }

    public void Bc() {
        com.bytedance.sdk.openadsdk.core.vSq vsq = this.oeT;
        if (vsq != null) {
            vsq.EV();
        }
        com.bytedance.sdk.openadsdk.tV.EV ev = this.zLG;
        if (ev != null) {
            ev.Bc();
        }
    }

    public void NV() {
        if ("landingpage_split_screen".equals(this.lMM) && com.bytedance.sdk.openadsdk.AXM.IlO.IlO("default_split_style", false) && this.dm.compareAndSet(false, true)) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.es.10
                @Override // java.lang.Runnable
                public void run() {
                    es.this.BO = ValueAnimator.ofFloat(1.0f, 0.0f);
                    es.this.BO.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.10.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            if (es.this.wPn != null) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) es.this.wPn.getLayoutParams();
                                layoutParams.weight = fFloatValue;
                                es.this.wPn.setLayoutParams(layoutParams);
                            }
                        }
                    });
                    es.this.BO.setDuration(500L);
                    es.this.BO.start();
                    if (es.this.tl != null) {
                        es.this.tl.setVisibility(8);
                    }
                }
            });
        }
    }

    public void lEW() {
        com.bytedance.sdk.openadsdk.tV.EV ev = this.zLG;
        if (ev != null) {
            ev.lEW();
        }
    }

    public static boolean MY(oeT oet) {
        return oet != null && oet.Jz() == 3 && oet.vAh() == 6 && !OOq.MY(oet) && oet.BES() == 1 && (oet.La() == 0.0f || oet.La() == 100.0f);
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO) {
        this.rp = ilO;
    }

    public void IlO() {
        long jIlO;
        View view;
        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        com.bytedance.sdk.component.DmF.vCE vce = (com.bytedance.sdk.component.DmF.vCE) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.AXM);
        this.vAh = vce;
        if (vce != null && !oeT.IlO(this.Bc)) {
            if (!this.vAh.j_()) {
                this.vAh.Cc();
            }
        } else {
            BS.IlO((View) this.vAh, 8);
        }
        this.kBB = (FrameLayout) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.xF);
        this.pP = (com.bytedance.sdk.openadsdk.common.rp) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.pP);
        this.tl = this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.oeT);
        this.OOq = (ImageView) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.vAh);
        this.wPn = this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.nvX);
        this.MY = (FrameLayout) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.cL);
        this.IlO = (ImageView) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.es);
        this.vCE = (RelativeLayout) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.kBB);
        this.EO = (TextView) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.lQ);
        this.tV = (FrameLayout) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.NV);
        View viewFindViewById = this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.tl);
        this.zPa = viewFindViewById;
        if (viewFindViewById == null) {
            this.zPa = this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.mmj);
        }
        this.cl = this.dY.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.OOq);
        this.cL = (TextView) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.oc);
        this.es = (TextView) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.vSq);
        this.xF = (com.bytedance.sdk.openadsdk.core.widget.zPa) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.wPn);
        this.AXM = (TextView) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.dY);
        if (this.EO != null && this.Bc.ea() != null) {
            this.EO.setText(this.Bc.ea().Cc());
        }
        this.Cc = this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.lMM);
        this.Jz = (com.bytedance.sdk.openadsdk.core.Cc.tV) this.YA.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.TkD);
        if ((tV(this.Bc) || MY(this.Bc) || Cc(this.Bc) || EO(this.Bc)) && this.Bc.ea() != null) {
            View view2 = this.Cc;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (Cc(this.Bc)) {
                jIlO = this.Bc.ea().EO();
            } else {
                jIlO = this.Bc.ea().IlO();
            }
            com.bytedance.sdk.openadsdk.core.bWL.EO().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.es.11
                @Override // java.lang.Runnable
                public void run() {
                    if (es.this.vSq.get()) {
                        return;
                    }
                    es esVar = es.this;
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(esVar.Bc, esVar.lMM, System.currentTimeMillis() - es.this.oc, false);
                    es.this.ea();
                }
            }, jIlO * 1000);
        }
        EV();
        if (MY(this.Bc)) {
            cL();
            if (!tV()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.kBB.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.kBB.setLayoutParams(layoutParams);
            }
        }
        if ((tV(this.Bc) || Cc(this.Bc)) && (view = this.wPn) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.rp rpVar = this.pP;
        if (rpVar != null) {
            rpVar.IlO(this.Bc);
        }
        if (EO(this.Bc)) {
            cl();
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO.IlO(SystemClock.elapsedRealtime() - lValueOf.longValue(), this.Bc, this.lMM, this.quf, this.AK);
    }

    public static boolean EO(oeT oet) {
        return oet != null && oet.Jz() == 3 && oet.kBB() == 38 && oet.BES() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(int i) {
        BS.IlO((View) this.Tx, i);
        BS.IlO((View) this.pFe, i);
        if (this.ssS.get()) {
            BS.IlO((View) this.cL, i);
            BS.IlO((View) this.es, i);
            BS.IlO((View) this.xF, i);
            BS.IlO((View) this.AXM, 0);
        }
    }

    public static boolean IlO(oeT oet) {
        if (oet == null || DmF(oet)) {
            return false;
        }
        return tV(oet) || MY(oet) || Cc(oet);
    }

    public void IlO(float f) {
        try {
            this.nvX.DmF();
        } catch (Throwable unused) {
        }
    }

    public void IlO(@NonNull com.bytedance.sdk.openadsdk.core.lEW.xF xFVar, FrameLayout frameLayout) {
        this.wD = xFVar;
        this.nm = frameLayout;
    }

    public void IlO(int i) {
        com.bytedance.sdk.openadsdk.core.lEW.xF xFVar = this.wD;
        if (xFVar != null) {
            xFVar.Cc(i);
        }
    }

    public void IlO(final int i, com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        float f;
        int iVCE;
        if (i == 3 || MY(i)) {
            if (this.nm == null || bwl == null) {
                return;
            }
            AtomicBoolean atomicBoolean = this.HTA;
            if (atomicBoolean != null) {
                if (i == 1) {
                    return;
                }
                if (i == 5 && atomicBoolean.get()) {
                    return;
                }
            }
            final LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.wPn.getLayoutParams();
            this.Hg = (LinearLayout.LayoutParams) this.kBB.getLayoutParams();
            final float f2 = layoutParams.weight;
            cl clVarZPa = this.Bc.zPa();
            if (MY(i)) {
                if (clVarZPa != null) {
                    iVCE = clVarZPa.Cc();
                    f = iVCE;
                } else {
                    f = 30.0f;
                }
            } else if (clVarZPa != null) {
                iVCE = clVarZPa.vCE();
                f = iVCE;
            } else {
                f = 70.0f;
            }
            final float f3 = f;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.nm.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            }
            final FrameLayout.LayoutParams layoutParams3 = layoutParams2;
            final int i2 = layoutParams3.height;
            final int i3 = layoutParams3.width;
            final int i4 = layoutParams3.leftMargin;
            final int i5 = layoutParams3.topMargin;
            final int iMY = BS.MY(this.dY, (float) bwl.lEW());
            final int iMY2 = BS.MY(this.dY, (float) bwl.DmF());
            final int iMY3 = BS.MY(this.dY, (float) bwl.vCE());
            final int iMY4 = BS.MY(this.dY, (float) bwl.Bc());
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.NV = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.NV.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.es.9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    LinearLayout.LayoutParams layoutParams4 = layoutParams;
                    float f4 = f2;
                    layoutParams4.weight = f4 + ((f3 - f4) * fFloatValue);
                    es.this.Hg.weight = 100.0f - layoutParams.weight;
                    if (es.this.wPn != null) {
                        es.this.wPn.setLayoutParams(layoutParams);
                    }
                    if (es.this.kBB != null) {
                        es.this.kBB.setLayoutParams(es.this.Hg);
                    }
                    if (es.this.Hg.weight < 30.0f) {
                        es.this.EO(8);
                    } else {
                        es.this.EO(0);
                    }
                    FrameLayout.LayoutParams layoutParams5 = layoutParams3;
                    int i6 = i3;
                    layoutParams5.width = i6 + ((int) ((iMY - i6) * fFloatValue));
                    int i7 = i2;
                    layoutParams5.height = i7 + ((int) ((iMY2 - i7) * fFloatValue));
                    int i8 = i4;
                    layoutParams5.leftMargin = i8 + ((int) ((iMY3 - i8) * fFloatValue));
                    int i9 = i5;
                    layoutParams5.topMargin = i9 + ((int) ((iMY4 - i9) * fFloatValue));
                    if (es.this.nm != null) {
                        es.this.nm.setLayoutParams(layoutParams3);
                    }
                    es.this.IlO(0.0f);
                    if (fFloatValue == 1.0f) {
                        if (es.this.Jz != null) {
                            BS.IlO((View) es.this.Jz, 0);
                            if (es.this.MY(i)) {
                                es.this.Jz.setImageDrawable(com.bytedance.sdk.component.utils.pP.EO(es.this.dY, "tt_ad_zoom_down"));
                                es.this.Jz.setTag(1);
                            } else {
                                es.this.Jz.setImageDrawable(com.bytedance.sdk.component.utils.pP.EO(es.this.dY, "tt_ad_zoom_up"));
                                es.this.Jz.setTag(2);
                            }
                        }
                        if (es.this.HTA == null) {
                            es.this.HTA = new AtomicBoolean();
                        }
                        es.this.HTA.set(es.this.MY(i));
                    }
                }
            });
            com.bytedance.sdk.openadsdk.tV.EO.tV(this.Bc, this.lMM, i);
            this.NV.start();
            if (this.qz.compareAndSet(false, true)) {
                this.qvT = SystemClock.elapsedRealtime();
            }
            com.bytedance.sdk.openadsdk.tV.EV ev = this.zLG;
            if (ev != null) {
                ev.IlO(true, SystemClock.elapsedRealtime());
            }
            BS.IlO((View) this.Jz, 8);
        }
    }
}
