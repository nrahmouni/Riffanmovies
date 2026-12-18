package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.cL.Bc;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.ea;
import com.bytedance.sdk.openadsdk.common.rp;
import com.bytedance.sdk.openadsdk.common.zPa;
import com.bytedance.sdk.openadsdk.core.Cc.lEW;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.hp;
import com.bytedance.sdk.openadsdk.tV.EV;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity {
    private com.bytedance.sdk.openadsdk.core.widget.IlO.Cc BO;
    private long HTA;
    private zPa Hg;
    private View Jz;
    public TTAdDislikeToast KC;
    private rp fdM;
    private View hL;
    private TextView ii;
    private TextView nm;
    private boolean pFe;
    private com.bytedance.sdk.openadsdk.common.tV qvT;
    private LinearLayout qz;
    private PAGLogoView ts;
    public ea uvo;
    private boolean wD;
    private boolean Tx = false;
    public final AtomicBoolean Ea = new AtomicBoolean(false);
    public final AtomicBoolean Dxv = new AtomicBoolean(false);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        oeT oet;
        com.bytedance.sdk.component.DmF.vCE vce;
        super.onCreate(bundle);
        if (!bWL.Cc() || (oet = ((TTVideoLandingPageActivity) this).zPa) == null || (vce = ((TTVideoLandingPageActivity) this).IlO) == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.common.tV tVVarIlO = zLG.IlO(oet, vce, ((TTVideoLandingPageActivity) this).Cc, ((TTVideoLandingPageActivity) this).dY);
        this.qvT = tVVarIlO;
        if (tVVarIlO != null) {
            tVVarIlO.IlO("landingpage_split_screen");
        }
        this.pFe = cl.tV().xF();
        if (((TTVideoLandingPageActivity) this).IlO.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).IlO.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    EV ev = ((TTVideoLandingPageActivity) TTVideoLandingPageLink2Activity.this).BS;
                    if (ev != null) {
                        ev.MY(i2);
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.widget.IlO.Cc cc = new com.bytedance.sdk.openadsdk.core.widget.IlO.Cc(((TTVideoLandingPageActivity) this).Cc, ((TTVideoLandingPageActivity) this).NV, ((TTVideoLandingPageActivity) this).lEW, this.qvT, ((TTVideoLandingPageActivity) this).BS, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$7;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str);
                safedk_TTVideoLandingPageLink2Activity$7_onPageFinished_29d2550c931810cdffd6cc4615910995(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", view, url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                TTVideoLandingPageLink2Activity.this.HTA = System.currentTimeMillis();
            }

            public void safedk_TTVideoLandingPageLink2Activity$7_onPageFinished_29d2550c931810cdffd6cc4615910995(WebView p0, String p1) {
                super.onPageFinished(p0, p1);
                try {
                    if (TTVideoLandingPageLink2Activity.this.hL != null && !TTVideoLandingPageLink2Activity.this.wD) {
                        TTVideoLandingPageLink2Activity.this.hL.setVisibility(8);
                    }
                    if (TTVideoLandingPageLink2Activity.this.qz != null) {
                        TTVideoLandingPageLink2Activity.this.qz.setVisibility(0);
                    }
                    TTVideoLandingPageLink2Activity.this.Tx = true;
                    TTVideoLandingPageLink2Activity.this.bWL();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).zPa, ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).dY, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.HTA, true);
                } catch (Throwable unused) {
                }
            }
        };
        this.BO = cc;
        cc.IlO(((TTVideoLandingPageActivity) this).zPa);
        ((TTVideoLandingPageActivity) this).IlO.setWebViewClient(this.BO);
        ((TTVideoLandingPageActivity) this).IlO.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.tV(((TTVideoLandingPageActivity) this).NV, ((TTVideoLandingPageActivity) this).BS, this.qvT) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTVideoLandingPageLink2Activity.this.pFe && TTVideoLandingPageLink2Activity.this.Hg != null && i == 100) {
                    TTVideoLandingPageLink2Activity.this.Hg.IlO(webView, ((TTVideoLandingPageActivity) TTVideoLandingPageLink2Activity.this).AK);
                }
                if (TTVideoLandingPageLink2Activity.this.fdM != null) {
                    TTVideoLandingPageLink2Activity.this.fdM.IlO(i);
                }
            }
        });
        TextView textView = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.lQ);
        if (textView != null && ((TTVideoLandingPageActivity) this).zPa.ea() != null) {
            textView.setText(((TTVideoLandingPageActivity) this).zPa.ea().Cc());
        }
        long jIlO = 10000;
        oeT oet2 = ((TTVideoLandingPageActivity) this).zPa;
        if (oet2 != null && oet2.ea() != null) {
            jIlO = ((TTVideoLandingPageActivity) this).zPa.ea().IlO() * 1000;
        }
        bWL.EO().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.wD = true;
                    if (TTVideoLandingPageLink2Activity.this.fdM != null) {
                        TTVideoLandingPageLink2Activity.this.fdM.MY();
                    }
                    TTVideoLandingPageLink2Activity.this.Jz.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.ts != null) {
                        TTVideoLandingPageLink2Activity.this.ts.setVisibility(0);
                    }
                    if (TTVideoLandingPageLink2Activity.this.Tx) {
                        return;
                    }
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).zPa, ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).dY, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.HTA, false);
                } catch (Exception unused) {
                }
            }
        }, jIlO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bWL() {
        rp rpVar = this.fdM;
        if (rpVar != null) {
            rpVar.MY();
        }
    }

    private void ea() {
        TTAdDislikeToast tTAdDislikeToast = this.KC;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hp() {
        com.bytedance.sdk.openadsdk.tV.EO.IlO(((TTVideoLandingPageActivity) this).zPa, "landingpage_split_screen", "click_video", null);
    }

    private void zPa() {
        try {
            if (this.uvo == null) {
                ea eaVar = new ea(((TTVideoLandingPageActivity) this).Cc, ((TTVideoLandingPageActivity) this).zPa);
                this.uvo = eaVar;
                eaVar.setDislikeSource("landing_page");
                this.uvo.setCallback(new ea.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
                    public void IlO(View view) {
                        TTVideoLandingPageLink2Activity.this.Ea.set(true);
                    }

                    public void IlO(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.Dxv.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.Dxv.set(true);
                        TTVideoLandingPageLink2Activity.this.cl();
                    }

                    public void MY(View view) {
                        TTVideoLandingPageLink2Activity.this.Ea.set(false);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.uvo);
            if (this.KC == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(((TTVideoLandingPageActivity) this).Cc);
                this.KC = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    public boolean Cc() {
        int i = ((TTVideoLandingPageActivity) this).hp;
        return i == 5 || i == 15 || i == 50;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void DmF() {
        super.DmF();
        oeT oet = ((TTVideoLandingPageActivity) this).zPa;
        if (oet != null) {
            oet.vCE(true);
        }
        TextView textView = this.ii;
        if (textView != null) {
            textView.setText(MY());
            this.ii.setClickable(true);
            this.ii.setOnClickListener(((TTVideoLandingPageActivity) this).quf);
            this.ii.setOnTouchListener(((TTVideoLandingPageActivity) this).quf);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void EO() {
        super.EO();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(pP.IlO(cl.IlO(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$12;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_TTVideoLandingPageLink2Activity$12_onClick_894a37655b01d0c1a7c730b2114f467f(view);
                }

                public void safedk_TTVideoLandingPageLink2Activity$12_onClick_894a37655b01d0c1a7c730b2114f467f(View p0) {
                    TTVideoLandingPageLink2Activity.this.rp();
                }
            });
        }
        this.nm = (TextView) findViewById(520093714);
        this.fdM = (rp) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.KC);
        this.hL = findViewById(com.bytedance.sdk.openadsdk.utils.zPa.uvo);
        this.Jz = findViewById(com.bytedance.sdk.openadsdk.utils.zPa.mmj);
        TextView textView2 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.Dxv);
        TextView textView3 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.fdM);
        com.bytedance.sdk.openadsdk.core.widget.zPa zpa = (com.bytedance.sdk.openadsdk.core.widget.zPa) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.Ea);
        this.ii = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.hL);
        if (((TTVideoLandingPageActivity) this).zPa.HTA() != null && !TextUtils.isEmpty(((TTVideoLandingPageActivity) this).zPa.HTA().IlO())) {
            Bc.IlO().IlO(((TTVideoLandingPageActivity) this).zPa.HTA(), zpa, ((TTVideoLandingPageActivity) this).zPa);
        }
        textView2.setText(((TTVideoLandingPageActivity) this).zPa.hL());
        textView3.setText(((TTVideoLandingPageActivity) this).zPa.gm());
        View viewFindViewById = findViewById(com.bytedance.sdk.openadsdk.utils.zPa.Jz);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$13;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_TTVideoLandingPageLink2Activity$13_onClick_c48c78cdf038801b4a80a07480afd49e(view);
            }

            public void safedk_TTVideoLandingPageLink2Activity$13_onClick_c48c78cdf038801b4a80a07480afd49e(View p0) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.IlO(((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).Cc, ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).zPa, ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).dY);
            }
        });
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(((TTVideoLandingPageActivity) this).zPa);
        }
        com.bytedance.sdk.component.DmF.vCE vce = ((TTVideoLandingPageActivity) this).IlO;
        if (vce != null && vce.getWebView() != null) {
            zLG.IlO(((TTVideoLandingPageActivity) this).zPa, ((TTVideoLandingPageActivity) this).IlO);
        }
        boolean zXF = cl.tV().xF();
        this.pFe = zXF;
        if (zXF) {
            ((com.bytedance.sdk.openadsdk.common.bWL) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.nm)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(com.bytedance.sdk.openadsdk.utils.zPa.dm);
            this.qz = linearLayout;
            linearLayout.setVisibility(8);
            this.Hg = new zPa(this, this.qz, ((TTVideoLandingPageActivity) this).IlO, ((TTVideoLandingPageActivity) this).zPa, "landingpage_split_screen");
            if (((TTVideoLandingPageActivity) this).IlO.getWebView() != null) {
                ((TTVideoLandingPageActivity) this).IlO.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.14
                    public float IlO = 0.0f;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$14;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
                        return safedk_TTVideoLandingPageLink2Activity$14_onTouch_a34d5a4f92d5a6c1e5ed04d7ec9967ed(view, motionEvent);
                    }

                    public boolean safedk_TTVideoLandingPageLink2Activity$14_onTouch_a34d5a4f92d5a6c1e5ed04d7ec9967ed(View p0, MotionEvent p1) {
                        if (p1.getAction() == 0) {
                            this.IlO = p1.getY();
                        }
                        EV ev = ((TTVideoLandingPageActivity) TTVideoLandingPageLink2Activity.this).BS;
                        if (ev != null) {
                            ev.IlO(p1);
                        }
                        if (TTVideoLandingPageLink2Activity.this.qvT != null) {
                            TTVideoLandingPageLink2Activity.this.qvT.IlO(p1);
                        }
                        if (p1.getAction() == 2) {
                            float y = p1.getY();
                            float f = this.IlO;
                            if (y - f > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.Hg != null) {
                                    TTVideoLandingPageLink2Activity.this.Hg.IlO();
                                }
                                return false;
                            }
                            if (y - f < -8.0f && TTVideoLandingPageLink2Activity.this.Hg != null) {
                                TTVideoLandingPageLink2Activity.this.Hg.MY();
                            }
                        }
                        return false;
                    }
                });
            }
        } else if (((TTVideoLandingPageActivity) this).IlO.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).IlO.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$2;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
                    return safedk_TTVideoLandingPageLink2Activity$2_onTouch_e07c7ecb533d7d8a1fd10db6e64ff98c(view, motionEvent);
                }

                public boolean safedk_TTVideoLandingPageLink2Activity$2_onTouch_e07c7ecb533d7d8a1fd10db6e64ff98c(View p0, MotionEvent p1) {
                    EV ev = ((TTVideoLandingPageActivity) TTVideoLandingPageLink2Activity.this).BS;
                    if (ev != null) {
                        ev.IlO(p1);
                    }
                    if (TTVideoLandingPageLink2Activity.this.qvT == null) {
                        return false;
                    }
                    TTVideoLandingPageLink2Activity.this.qvT.IlO(p1);
                    return false;
                }
            });
        }
        rp rpVar = this.fdM;
        if (rpVar != null) {
            rpVar.IlO(((TTVideoLandingPageActivity) this).zPa);
        }
    }

    public void rp() {
        if (isFinishing()) {
            return;
        }
        if (this.Dxv.get()) {
            ea();
            return;
        }
        if (this.uvo == null) {
            zPa();
        }
        ea eaVar = this.uvo;
        if (eaVar != null) {
            eaVar.IlO();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void tV() {
        if (!Cc()) {
            try {
                ImageView imageView = new ImageView(this);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                Bc.IlO().IlO((com.bytedance.sdk.openadsdk.core.model.zPa) ((TTVideoLandingPageActivity) this).zPa.Hg().get(0), imageView, ((TTVideoLandingPageActivity) this).zPa);
                ((TTVideoLandingPageActivity) this).rp.setVisibility(0);
                ((TTVideoLandingPageActivity) this).rp.removeAllViews();
                ((TTVideoLandingPageActivity) this).rp.addView(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$5;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                        safedk_TTVideoLandingPageLink2Activity$5_onClick_9fee6148bff7bd1fe5405435fc5d12f6(view);
                    }

                    public void safedk_TTVideoLandingPageLink2Activity$5_onClick_9fee6148bff7bd1fe5405435fc5d12f6(View p0) {
                        com.bytedance.sdk.openadsdk.tV.EO.MY(((TTVideoLandingPageActivity) TTVideoLandingPageLink2Activity.this).zPa, "landingpage_split_screen");
                    }
                });
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.tV();
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = ((TTVideoLandingPageActivity) this).bWL;
        if (vce != null) {
            if (vce.getNativeVideoController() != null) {
                ((TTVideoLandingPageActivity) this).bWL.getNativeVideoController().IlO(false);
                ((TTVideoLandingPageActivity) this).bWL.getNativeVideoController().vCE(false);
                ((TTVideoLandingPageActivity) this).rp.setClickable(true);
                ((TTVideoLandingPageActivity) this).rp.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$3;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
                        return safedk_TTVideoLandingPageLink2Activity$3_onTouch_fbfa42fcd09872eeca58acfca8fa69ec(view, motionEvent);
                    }

                    public boolean safedk_TTVideoLandingPageLink2Activity$3_onTouch_fbfa42fcd09872eeca58acfca8fa69ec(View p0, MotionEvent p1) {
                        if (p1.getAction() == 0) {
                            TTVideoLandingPageLink2Activity.this.hp();
                            return false;
                        }
                        return false;
                    }
                });
            }
            ((TTVideoLandingPageActivity) this).bWL.getNativeVideoController().IlO(new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                public void IlO() {
                }

                public void IlO(long j, int i) {
                }

                public void MY(long j, int i) {
                }

                public void IlO(long j, long j2) {
                    if (TTVideoLandingPageLink2Activity.this.nm != null) {
                        int iMax = (int) Math.max(0L, (j2 - j) / 1000);
                        TTVideoLandingPageLink2Activity.this.nm.setText(String.valueOf(iMax));
                        if (iMax <= 0) {
                            TTVideoLandingPageLink2Activity.this.nm.setVisibility(8);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cl() {
        TTAdDislikeToast tTAdDislikeToast;
        if (!isFinishing() && (tTAdDislikeToast = this.KC) != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        rp rpVar = this.fdM;
        if (rpVar != null) {
            rpVar.IlO();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        bWL();
        if (!this.wD && ((TTVideoLandingPageActivity) this).BS != null && ((TTVideoLandingPageActivity) this).IlO != null && this.fdM.getVisibility() == 8) {
            ((TTVideoLandingPageActivity) this).BS.IlO(((TTVideoLandingPageActivity) this).IlO);
        }
        super.onDestroy();
    }

    public View IlO() {
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc = new com.bytedance.sdk.openadsdk.core.Cc.Cc(this);
        if (Build.VERSION.SDK_INT >= 35) {
            cc.setFitsSystemWindows(true);
        }
        cc.setOrientation(1);
        cc.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.Cc.EO(this);
        cc.addView(eo, new LinearLayout.LayoutParams(-1, BS.MY(this, 220.0f)));
        View eo2 = new com.bytedance.sdk.openadsdk.core.Cc.EO(this);
        eo2.setId(com.bytedance.sdk.openadsdk.utils.zPa.DM);
        eo.addView(eo2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc2 = new com.bytedance.sdk.openadsdk.core.Cc.Cc(this);
        cc2.setOrientation(0);
        cc2.setPadding(0, BS.MY(this, 20.0f), 0, 0);
        eo.addView(cc2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        cc2.addView(view, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.bWL bwl = new com.bytedance.sdk.openadsdk.core.widget.bWL(this);
        bwl.setId(520093713);
        bwl.setGravity(17);
        bwl.setText(pP.IlO(this, "tt_reward_feedback"));
        bwl.setTextColor(-1);
        bwl.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, BS.MY(this, 28.0f));
        int iMY = BS.MY(this, 16.0f);
        layoutParams2.rightMargin = iMY;
        layoutParams2.leftMargin = iMY;
        cc2.addView(bwl, layoutParams2);
        hp hpVar = new hp(this);
        hpVar.setId(com.bytedance.sdk.openadsdk.utils.zPa.zLG);
        hpVar.setPadding(BS.MY(this, 7.0f), BS.MY(this, 7.0f), BS.MY(this, 7.0f), BS.MY(this, 7.0f));
        hpVar.setImageResource(pP.tV(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(BS.MY(this, 28.0f), BS.MY(this, 28.0f));
        layoutParams3.rightMargin = BS.MY(this, 12.0f);
        cc2.addView(hpVar, layoutParams3);
        com.bytedance.sdk.openadsdk.core.Cc.Bc bc = new com.bytedance.sdk.openadsdk.core.Cc.Bc(this);
        bc.setVisibility(8);
        bc.setId(com.bytedance.sdk.openadsdk.utils.zPa.BS);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = BS.MY(this, 10.0f);
        cc.addView(bc, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.IlO ilO = new com.bytedance.sdk.openadsdk.core.widget.IlO(this);
        ilO.setId(com.bytedance.sdk.openadsdk.utils.zPa.ssS);
        ilO.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ilO.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(BS.MY(this, 44.0f), BS.MY(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = BS.MY(this, 5.0f);
        bc.addView(ilO, layoutParams5);
        lEW lew = new lEW(this);
        int i = com.bytedance.sdk.openadsdk.utils.zPa.gQ;
        lew.setId(i);
        lew.setBackground(com.bytedance.sdk.openadsdk.utils.EV.IlO(this, "tt_circle_solid_mian"));
        lew.setGravity(17);
        lew.setTextColor(-1);
        lew.setTextSize(2, 19.0f);
        lew.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(BS.MY(this, 44.0f), BS.MY(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = BS.MY(this, 5.0f);
        bc.addView(lew, layoutParams6);
        lEW lew2 = new lEW(this);
        lew2.setId(com.bytedance.sdk.openadsdk.utils.zPa.HSR);
        lew2.setMaxLines(1);
        lew2.setEllipsize(TextUtils.TruncateAt.END);
        lew2.setTextColor(Color.parseColor("#e5000000"));
        lew2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = BS.MY(this, 5.0f);
        layoutParams7.rightMargin = BS.MY(this, 80.0f);
        layoutParams7.addRule(1, i);
        bc.addView(lew2, layoutParams7);
        lEW lew3 = new lEW(this);
        lew3.setId(com.bytedance.sdk.openadsdk.utils.zPa.AK);
        lew3.setClickable(true);
        lew3.setMaxLines(1);
        lew3.setEllipsize(TextUtils.TruncateAt.END);
        lew3.setFocusable(true);
        lew3.setGravity(17);
        lew3.setText(pP.IlO(this, "tt_video_mobile_go_detail"));
        lew3.setTextColor(-1);
        lew3.setTextSize(2, 14.0f);
        lew3.setPadding(BS.MY(this, 2.0f), BS.MY(this, 2.0f), BS.MY(this, 2.0f), BS.MY(this, 2.0f));
        lew3.setBackground(com.bytedance.sdk.openadsdk.utils.EV.IlO(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(BS.MY(this, 90.0f), BS.MY(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = BS.MY(this, 5.0f);
        bc.addView(lew3, layoutParams8);
        com.bytedance.sdk.openadsdk.core.Cc.EO eo3 = new com.bytedance.sdk.openadsdk.core.Cc.EO(this);
        cc.addView(eo3, new LinearLayout.LayoutParams(-1, -1));
        View vce = new com.bytedance.sdk.component.DmF.vCE(this);
        vce.setId(com.bytedance.sdk.openadsdk.utils.zPa.quf);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = BS.MY(this, 2.0f);
        eo3.addView(vce, layoutParams9);
        com.bytedance.sdk.openadsdk.core.Cc.Bc bc2 = new com.bytedance.sdk.openadsdk.core.Cc.Bc(this);
        bc2.setId(com.bytedance.sdk.openadsdk.utils.zPa.uvo);
        bc2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        eo3.addView(bc2, new FrameLayout.LayoutParams(-1, -1));
        View rpVar = new rp(this);
        rpVar.setId(com.bytedance.sdk.openadsdk.utils.zPa.KC);
        bc2.addView(rpVar, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc3 = new com.bytedance.sdk.openadsdk.core.Cc.Cc(this);
        cc3.setId(com.bytedance.sdk.openadsdk.utils.zPa.mmj);
        cc3.setOrientation(1);
        cc3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        bc2.addView(cc3, layoutParams10);
        com.bytedance.sdk.openadsdk.core.widget.zPa zpa = new com.bytedance.sdk.openadsdk.core.widget.zPa(this);
        zpa.setId(com.bytedance.sdk.openadsdk.utils.zPa.Ea);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(BS.MY(this, 80.0f), BS.MY(this, 80.0f));
        layoutParams11.gravity = 17;
        cc3.addView(zpa, layoutParams11);
        lEW lew4 = new lEW(this);
        lew4.setId(com.bytedance.sdk.openadsdk.utils.zPa.Dxv);
        lew4.setTextColor(Color.parseColor("#161823"));
        lew4.setTextSize(0, BS.MY(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = BS.MY(this, 12.0f);
        cc3.addView(lew4, layoutParams12);
        lEW lew5 = new lEW(this);
        lew5.setId(com.bytedance.sdk.openadsdk.utils.zPa.fdM);
        lew5.setTextColor(Color.parseColor("#80161823"));
        lew5.setTextSize(0, BS.MY(this, 16.0f));
        lew5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int iMY2 = BS.MY(this, 60.0f);
        layoutParams13.rightMargin = iMY2;
        layoutParams13.leftMargin = iMY2;
        layoutParams13.topMargin = BS.MY(this, 8.0f);
        cc3.addView(lew5, layoutParams13);
        lEW lew6 = new lEW(this);
        lew6.setId(com.bytedance.sdk.openadsdk.utils.zPa.hL);
        lew6.setGravity(17);
        lew6.setTextColor(-1);
        lew6.setText(pP.IlO(this, "tt_video_mobile_go_detail"));
        lew6.setBackground(com.bytedance.sdk.openadsdk.utils.EV.IlO(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(BS.MY(this, 255.0f), BS.MY(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = BS.MY(this, 32.0f);
        cc3.addView(lew6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.ts = pAGLogoView;
        pAGLogoView.setId(com.bytedance.sdk.openadsdk.utils.zPa.Jz);
        this.ts.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, BS.MY(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = BS.MY(this, 18.0f);
        layoutParams15.bottomMargin = BS.MY(this, 61.0f);
        bc2.addView(this.ts, layoutParams15);
        View bwl2 = new com.bytedance.sdk.openadsdk.common.bWL(this, new com.bytedance.sdk.openadsdk.common.bWL.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
            public View IlO(Context context) {
                return new com.bytedance.sdk.openadsdk.common.Bc(context);
            }
        });
        bwl2.setId(com.bytedance.sdk.openadsdk.utils.zPa.wD);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, BS.MY(this, 48.0f));
        layoutParams16.gravity = 81;
        eo3.addView(bwl2, layoutParams16);
        View bwl3 = new com.bytedance.sdk.openadsdk.common.bWL(this, new com.bytedance.sdk.openadsdk.common.bWL.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
            public View IlO(Context context) {
                return new com.bytedance.sdk.openadsdk.common.lEW(context);
            }
        });
        bwl3.setId(com.bytedance.sdk.openadsdk.utils.zPa.nm);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, BS.MY(this, 44.0f));
        layoutParams17.gravity = 80;
        eo3.addView(bwl3, layoutParams17);
        return cc;
    }
}
