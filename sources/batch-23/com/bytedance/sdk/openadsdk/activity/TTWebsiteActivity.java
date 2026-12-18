package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.common.cl;
import com.bytedance.sdk.openadsdk.core.Cc.Bc;
import com.bytedance.sdk.openadsdk.core.Cc.lEW;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.nvX;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.EV;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private WebView EO;
    private String IlO = null;
    private cl MY;

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.cl.MY(getApplicationContext());
        if (!bWL.Cc()) {
            finish();
            return;
        }
        final String stringExtra = getIntent().getStringExtra("_extra_meta");
        String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
        String stringExtra3 = getIntent().getStringExtra("_privacy_url");
        String stringExtra4 = getIntent().getStringExtra("_privacy_title");
        if (TextUtils.isEmpty(stringExtra3)) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc = new com.bytedance.sdk.openadsdk.core.Cc.Cc(this);
        if (Build.VERSION.SDK_INT >= 35) {
            cc.setFitsSystemWindows(true);
        }
        cc.setBackgroundColor(-1);
        cc.setId(520093726);
        cc.setOrientation(1);
        cc.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(cc);
            int iMY = BS.MY(this, 5.0f);
            int iMY2 = BS.MY(this, 8.0f);
            int iMY3 = BS.MY(this, 10.0f);
            int iMY4 = BS.MY(this, 12.0f);
            int iMY5 = BS.MY(this, 14.0f);
            int iMY6 = BS.MY(this, 20.0f);
            int iMY7 = BS.MY(this, 24.0f);
            int iMY8 = BS.MY(this, 40.0f);
            int iMY9 = BS.MY(this, 44.0f);
            int iMY10 = BS.MY(this, 191.0f);
            Bc bc = new Bc(this);
            bc.setGravity(15);
            bc.setLayoutParams(new LinearLayout.LayoutParams(-1, iMY9));
            com.bytedance.sdk.openadsdk.core.Cc.tV tVVar = new com.bytedance.sdk.openadsdk.core.Cc.tV(this);
            tVVar.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iMY8, iMY9);
            layoutParams.setMarginStart(iMY2);
            tVVar.setLayoutParams(layoutParams);
            tVVar.setClickable(true);
            tVVar.setFocusable(true);
            tVVar.setPadding(iMY5, iMY4, iMY5, iMY4);
            tVVar.setImageDrawable(pP.EO(this, "tt_ad_arrow_backward"));
            final com.bytedance.sdk.openadsdk.core.Cc.tV tVVar2 = new com.bytedance.sdk.openadsdk.core.Cc.tV(this);
            tVVar2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iMY8, iMY9);
            layoutParams2.addRule(17, 520093720);
            tVVar2.setLayoutParams(layoutParams2);
            tVVar2.setClickable(true);
            tVVar2.setFocusable(true);
            tVVar2.setPadding(iMY4, iMY5, iMY4, iMY5);
            tVVar2.setImageDrawable(pP.EO(this, "tt_ad_xmark"));
            lEW lew = new lEW(this);
            lew.setId(zPa.KT);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iMY10, iMY7);
            layoutParams3.setMarginStart(iMY);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            lew.setLayoutParams(layoutParams3);
            lew.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            lew.setGravity(17);
            lew.setSingleLine(true);
            lew.setTextColor(Color.parseColor("#222222"));
            lew.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.Cc.tV tVVar3 = new com.bytedance.sdk.openadsdk.core.Cc.tV(this);
            tVVar3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iMY8, iMY9);
            layoutParams4.addRule(16, 520093742);
            tVVar3.setLayoutParams(layoutParams4);
            tVVar3.setPadding(iMY3, iMY4, iMY3, iMY4);
            tVVar3.setImageDrawable(pP.EO(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.Cc.tV tVVar4 = new com.bytedance.sdk.openadsdk.core.Cc.tV(this);
            tVVar4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iMY8, iMY9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(iMY2);
            tVVar4.setLayoutParams(layoutParams5);
            tVVar4.setPadding(iMY4, iMY6, iMY4, iMY6);
            tVVar4.setImageDrawable(pP.EO(this, "tt_ad_threedots"));
            final com.bytedance.sdk.openadsdk.core.Cc.vCE vce = new com.bytedance.sdk.openadsdk.core.Cc.vCE(this, null, R.style.Widget.ProgressBar.Horizontal);
            vce.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, BS.MY(this, 2.0f));
            layoutParams6.addRule(12);
            vce.setLayoutParams(layoutParams6);
            vce.setProgress(1);
            vce.setProgressDrawable(EV.IlO(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, BS.MY(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            bc.addView(tVVar);
            bc.addView(tVVar2);
            bc.addView(lew);
            bc.addView(tVVar3);
            bc.addView(tVVar4);
            bc.addView(vce);
            bc.addView(view);
            cc.addView(bc);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.EO = webView;
                webView.setBackgroundColor(-1);
                cc.addView(this.EO, new ViewGroup.LayoutParams(-1, -1));
                tVVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$1;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                        safedk_TTWebsiteActivity$1_onClick_d8cd77bea57b26aad36834f5e0ba44d8(view2);
                    }

                    public void safedk_TTWebsiteActivity$1_onClick_d8cd77bea57b26aad36834f5e0ba44d8(View p0) {
                        if (TTWebsiteActivity.this.EO.canGoBack()) {
                            TTWebsiteActivity.this.EO.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                tVVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$2;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                        safedk_TTWebsiteActivity$2_onClick_f5f79c59603abad0c3d6c7c1a7e7d495(view2);
                    }

                    public void safedk_TTWebsiteActivity$2_onClick_f5f79c59603abad0c3d6c7c1a7e7d495(View p0) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                tVVar2.setVisibility(4);
                tVVar2.setClickable(false);
                if (!TextUtils.isEmpty(stringExtra4)) {
                    lew.setText(stringExtra4);
                }
                tVVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$3;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                        safedk_TTWebsiteActivity$3_onClick_3f967ff73fae907dadffa55f4069e51e(view2);
                    }

                    public void safedk_TTWebsiteActivity$3_onClick_3f967ff73fae907dadffa55f4069e51e(View p0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.EO.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.MY.IlO(TTWebsiteActivity.this, intent, null);
                    }
                });
                tVVar4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$4;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                        safedk_TTWebsiteActivity$4_onClick_d1bd09a9df9df7b640401a2216204c5c(view2);
                    }

                    public void safedk_TTWebsiteActivity$4_onClick_d1bd09a9df9df7b640401a2216204c5c(View p0) {
                        if (TTWebsiteActivity.this.MY == null) {
                            TTWebsiteActivity.this.MY = new cl(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.MY.IlO(stringExtra);
                            TTWebsiteActivity.this.MY.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.MY.show();
                    }
                });
                this.IlO = stringExtra3;
                if (!TextUtils.isEmpty(stringExtra2)) {
                    String strEncode = URLEncoder.encode(stringExtra2);
                    if (this.IlO.contains("?")) {
                        this.IlO += "&gdid_encrypted=" + strEncode;
                    } else {
                        this.IlO += "?gdid_encrypted=" + strEncode;
                    }
                }
                if (this.IlO == null) {
                    finish();
                    return;
                }
                WebSettings settings = this.EO.getSettings();
                settings.setMixedContentMode(0);
                try {
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                    settings.setSavePassword(false);
                    settings.setAllowFileAccess(false);
                } catch (Throwable unused) {
                }
                HashMap map = new HashMap();
                map.put("Referer", "https://www.pangleglobal.com/");
                try {
                    this.EO.loadUrl(this.IlO, map);
                } catch (Throwable unused2) {
                    this.EO.loadUrl(this.IlO);
                }
                this.EO.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView2, int i) {
                        super.onProgressChanged(webView2, i);
                        if (vce != null && !TTWebsiteActivity.this.isFinishing()) {
                            if (i == 100) {
                                vce.setVisibility(8);
                                if (webView2.canGoBack()) {
                                    tVVar2.setVisibility(0);
                                    tVVar2.setClickable(true);
                                    return;
                                } else {
                                    tVVar2.setVisibility(4);
                                    tVVar2.setClickable(false);
                                    return;
                                }
                            }
                            vce.setVisibility(0);
                            vce.setProgress(i);
                        }
                    }
                });
                this.EO.setWebViewClient(new com.bytedance.sdk.component.DmF.vCE.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                    @Override // android.webkit.WebViewClient
                    public void onLoadResource(WebView view2, String url) {
                        super.onLoadResource(view2, url);
                        CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view2, url);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                        CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView2, str);
                        safedk_TTWebsiteActivity$6_onPageFinished_1bf132ccf02adb00b374ab5fb4ce6ab3(webView2, str);
                    }

                    @Override // android.webkit.WebViewClient
                    @RequiresApi(api = 23)
                    public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView2, webResourceRequest, webResourceError);
                        webResourceError.getErrorCode();
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view2, WebResourceRequest webResourceRequest) {
                        return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view2, webResourceRequest, super.shouldInterceptRequest(view2, webResourceRequest));
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view2, String url) {
                        return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", view2, url, super.shouldInterceptRequest(view2, url));
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$6;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
                        boolean zSafedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708 = safedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708(webView2, str);
                        BrandSafetyUtils.onShouldOverrideUrlLoading("com.bytedance.sdk", webView2, str, zSafedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708);
                        return zSafedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708;
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, int i, String str, String str2) {
                        super.onReceivedError(webView2, i, str, str2);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                        Objects.toString(webResourceResponse);
                    }

                    public void safedk_TTWebsiteActivity$6_onPageFinished_1bf132ccf02adb00b374ab5fb4ce6ab3(WebView p0, String p1) {
                        super.onPageFinished(p0, p1);
                    }

                    public boolean safedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708(WebView p0, String p1) {
                        try {
                            Uri uri = Uri.parse(p1);
                            if (!xF.IlO(p1)) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uri);
                                    intent.addFlags(268435456);
                                    com.bytedance.sdk.component.utils.MY.IlO(TTWebsiteActivity.this, intent, null);
                                    return true;
                                } catch (Throwable unused3) {
                                    return true;
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        return super.shouldOverrideUrlLoading(p0, p1);
                    }
                });
                com.bytedance.sdk.openadsdk.core.widget.IlO.EO.MY(this.EO);
            } catch (Exception e) {
                oeT.IlO("TTAD.TTWebsiteActivity", "onCreate: ", e);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        nvX.IlO(this.EO);
        super.onDestroy();
    }

    public static void IlO(Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str) {
        if (context == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), oet, str, "open_policy");
        if (TextUtils.isEmpty(oet.Uj().EO())) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
        intent.putExtra("_extra_meta", oet.NST().toString());
        intent.putExtra("_extra_glo_d", oet.gYU());
        intent.putExtra("_privacy_url", oet.Uj().EO());
        intent.putExtra("_privacy_title", oet.Uj().tV());
        com.bytedance.sdk.component.utils.MY.IlO(context, intent, null);
    }
}
