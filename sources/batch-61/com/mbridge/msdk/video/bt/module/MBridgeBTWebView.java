package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.video.signal.impl.k;
import com.mgs.carparking.dbtable.AdNumShowEntry;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MBridgeBTWebView extends MBridgeBTWebViewDiff {
    private String p;
    private String q;
    private String r;
    private boolean s;
    private ImageView t;
    private boolean u;
    private com.mbridge.msdk.videocommon.setting.c v;
    private List<CampaignEx> w;
    private WebView x;

    public class a extends com.mbridge.msdk.mbsignalcommon.listener.a {
        public void a(Object obj) {
            super.a(obj);
            try {
                k kVar = ((MBridgeBTWebViewDiff) MBridgeBTWebView.this).jsCommon;
                String strEncodeToString = "";
                String strC = kVar != null ? kVar.c() : "";
                if (TextUtils.isEmpty(strC)) {
                    o0.a("RVWindVaneWebView", "getEndScreenInfo failed");
                } else {
                    strEncodeToString = Base64.encodeToString(strC.getBytes(), 2);
                    o0.a("RVWindVaneWebView", "getEndScreenInfo success");
                }
                f.a().b(obj, strEncodeToString);
            } catch (Throwable th) {
                o0.a("RVWindVaneWebView", th.getMessage());
            }
        }

        public a() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            if (MBridgeBTWebView.this.x != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(AdNumShowEntry.ID, ((BTBaseView) MBridgeBTWebView.this).d);
                    jSONObject.put("code", BTBaseView.n);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(AdNumShowEntry.ID, ((BTBaseView) MBridgeBTWebView.this).d);
                    jSONObject2.put("result", 1);
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTWebView.this.x, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTWebView.this.x, e.getMessage());
                    o0.a("RVWindVaneWebView", e.getMessage());
                }
            }
            f.a().a(((MBridgeBTWebViewDiff) MBridgeBTWebView.this).webView);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            if (MBridgeBTWebView.this.x != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(AdNumShowEntry.ID, ((BTBaseView) MBridgeBTWebView.this).d);
                    jSONObject.put("code", BTBaseView.n);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(AdNumShowEntry.ID, ((BTBaseView) MBridgeBTWebView.this).d);
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTWebView.this.x, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTWebView.this.x, e.getMessage());
                    o0.a("RVWindVaneWebView", e.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            if (MBridgeBTWebView.this.x != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(AdNumShowEntry.ID, ((BTBaseView) MBridgeBTWebView.this).d);
                    jSONObject.put("code", BTBaseView.n);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(AdNumShowEntry.ID, ((BTBaseView) MBridgeBTWebView.this).d);
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", sslError.toString());
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTWebView.this.x, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTWebView.this.x, e.getMessage());
                    o0.a("RVWindVaneWebView", e.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i) {
            super.a(webView, i);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeBTWebView.this.x != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.n);
                    jSONObject.put(AdNumShowEntry.ID, ((BTBaseView) MBridgeBTWebView.this).d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("x", String.valueOf(view.getX()));
                    jSONObject2.put("y", String.valueOf(view.getY()));
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTWebView.this.x, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception unused) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTWebView.this.x, "onClicked", ((BTBaseView) MBridgeBTWebView.this).d);
                }
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeBTWebView.this.close();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) MBridgeBTWebView.this).webView;
                if (windVaneWebView != null) {
                    windVaneWebView.clearWebView();
                    ((MBridgeBTWebViewDiff) MBridgeBTWebView.this).webView.release();
                }
                MBridgeBTWebView.this.p = null;
                MBridgeBTWebView.this.q = null;
                MBridgeBTWebView.this.r = null;
                if (MBridgeBTWebView.this.x != null) {
                    MBridgeBTWebView.this.x = null;
                }
            } catch (Throwable th) {
                o0.a("BTBaseView", th.getMessage());
            }
        }
    }

    public MBridgeBTWebView(Context context) {
        super(context);
        this.s = false;
        this.u = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void expand(String str, boolean z) {
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void setIntentFilter(com.mbridge.msdk.mbsignalcommon.base.c cVar) {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView != null) {
            windVaneWebView.setFilter(cVar);
        }
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (((MBridgeBTWebViewDiff) this).webView != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", BTBaseView.n);
                jSONObject2.put(AdNumShowEntry.ID, ((BTBaseView) this).d);
                jSONObject2.put("eventName", str);
                jSONObject2.put("data", jSONObject);
                f.a().a((WebView) ((MBridgeBTWebViewDiff) this).webView, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.mbridge.msdk.video.bt.component.d.c().a(((MBridgeBTWebViewDiff) this).webView, "broadcast", ((BTBaseView) this).d);
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void close() {
        WebView webView = this.x;
        if (webView != null) {
            BTBaseView.a(webView, "onPlayerCloseBtnClicked", ((BTBaseView) this).d);
        }
    }

    public List<CampaignEx> getCampaigns() {
        return this.w;
    }

    public String getFilePath() {
        return this.q;
    }

    public String getFileURL() {
        return this.p;
    }

    public String getHtml() {
        return this.r;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public CampaignEx getMraidCampaign() {
        return ((BTBaseView) this).b;
    }

    public com.mbridge.msdk.videocommon.setting.c getRewardUnitSetting() {
        return this.v;
    }

    public WindVaneWebView getWebView() {
        return ((MBridgeBTWebViewDiff) this).webView;
    }

    public void init(Context context) {
        WindVaneWebView windVaneWebView = new WindVaneWebView(context);
        ((MBridgeBTWebViewDiff) this).webView = windVaneWebView;
        windVaneWebView.setBackgroundColor(0);
        ((MBridgeBTWebViewDiff) this).webView.setVisibility(0);
        k kVar = new k(null, ((BTBaseView) this).b, this.w);
        ((MBridgeBTWebViewDiff) this).jsCommon = kVar;
        kVar.setUnitId(((BTBaseView) this).c);
        if (com.mbridge.msdk.util.b.a()) {
            setChinaAlertInstallState(((MBridgeBTWebViewDiff) this).jsCommon);
        }
        ((MBridgeBTWebViewDiff) this).webView.setObject(((MBridgeBTWebViewDiff) this).jsCommon);
        ((MBridgeBTWebViewDiff) this).webView.setMraidObject(this);
        ((MBridgeBTWebViewDiff) this).webView.setWebViewListener(new a());
        addView(((MBridgeBTWebViewDiff) this).webView, new FrameLayout.LayoutParams(-1, -1));
        setOnClickListener(new b());
        try {
            ImageView imageView = new ImageView(getContext());
            this.t = imageView;
            imageView.setImageResource(findDrawable("mbridge_reward_close"));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
            layoutParams.gravity = 8388661;
            layoutParams.setMargins(30, 30, 30, 30);
            this.t.setLayoutParams(layoutParams);
            this.t.setVisibility(this.s ? 4 : 8);
            CampaignEx campaignEx = ((BTBaseView) this).b;
            if (campaignEx != null && campaignEx.isMraid()) {
                this.t.setVisibility(4);
            }
            this.t.setOnClickListener(new c());
            addView(this.t);
        } catch (Throwable th) {
            o0.a("BTBaseView", th.getMessage());
        }
    }

    public void onBackPressed() {
        if (((MBridgeBTWebViewDiff) this).webView != null) {
            com.mbridge.msdk.video.bt.component.d.c().a(((MBridgeBTWebViewDiff) this).webView, "onSystemBackPressed", ((BTBaseView) this).d);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (((MBridgeBTWebViewDiff) this).webView != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (configuration.orientation == 2) {
                    jSONObject.put("orientation", "landscape");
                } else {
                    jSONObject.put("orientation", "portrait");
                }
                jSONObject.put("instanceId", ((BTBaseView) this).d);
                f.a().a((WebView) ((MBridgeBTWebViewDiff) this).webView, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void onDestory() {
        if (this.u) {
            return;
        }
        this.u = true;
        try {
            if (((MBridgeBTWebViewDiff) this).webView != null) {
                com.mbridge.msdk.video.bt.component.d.c().a(((MBridgeBTWebViewDiff) this).webView, "onSystemDestory", ((BTBaseView) this).d);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new d(), 500L);
            setOnClickListener(null);
            removeAllViews();
        } catch (Throwable th) {
            o0.a("BTBaseView", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void open(String str) {
        try {
            String clickURL = ((BTBaseView) this).b.getClickURL();
            if (!TextUtils.isEmpty(str)) {
                ((BTBaseView) this).b.setClickURL(str);
                reportOpen(str);
            }
            ((BTBaseView) this).b.setClickTempSource(2);
            ((BTBaseView) this).b.setClickType(2);
            ((BTBaseView) this).b.setTriggerClickSource(2);
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(getContext(), ((BTBaseView) this).c);
            aVar.a(this);
            aVar.a(((BTBaseView) this).b);
            ((BTBaseView) this).b.setClickURL(clickURL);
        } catch (Throwable th) {
            o0.b("BTBaseView", th.getMessage());
        }
    }

    public void preload() {
        if (!TextUtils.isEmpty(this.p)) {
            MintegralNetworkBridge.webviewLoadUrl(((MBridgeBTWebViewDiff) this).webView, this.p);
        } else if (!TextUtils.isEmpty(this.q)) {
            MintegralNetworkBridge.webviewLoadUrl(((MBridgeBTWebViewDiff) this).webView, this.q);
        } else {
            if (TextUtils.isEmpty(this.r)) {
                return;
            }
            MintegralNetworkBridge.webviewLoadDataWithBaseURL(((MBridgeBTWebViewDiff) this).webView, "", this.r, "text/html", "UTF-8", null);
        }
    }

    public void setCampaigns(List<CampaignEx> list) {
        this.w = list;
    }

    public void setCreateWebView(WebView webView) {
        this.x = webView;
    }

    public void setFilePath(String str) {
        this.q = str;
    }

    public void setFileURL(String str) {
        this.p = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean zContains = str.contains("play.google.com");
        setWebviewClickable(!zContains);
        if (zContains) {
            setIntentFilter(new com.mbridge.msdk.mbsignalcommon.base.c());
        }
    }

    public void setHtml(String str) {
        this.r = str;
    }

    public void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c cVar) {
        this.v = cVar;
    }

    public void setTempTypeForMetrics(int i) {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView != null) {
            windVaneWebView.setTempTypeForMetrics(i);
        }
    }

    public void setWebViewLocalRequestId(String str) {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView != null) {
            windVaneWebView.setLocalRequestId(str);
        }
    }

    public void setWebViewRid(String str) {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView != null) {
            windVaneWebView.setRid(str);
        }
    }

    public void setWebviewClickable(boolean z) {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView != null) {
            windVaneWebView.setClickable(z);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void useCustomClose(boolean z) {
        try {
            this.t.setVisibility(z ? 4 : 0);
        } catch (Throwable th) {
            o0.b("BTBaseView", th.getMessage());
        }
    }

    public boolean webviewGoBack() {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView == null || !windVaneWebView.canGoBack()) {
            return false;
        }
        ((MBridgeBTWebViewDiff) this).webView.goBack();
        return true;
    }

    public boolean webviewGoForward() {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView == null || !windVaneWebView.canGoForward()) {
            return false;
        }
        ((MBridgeBTWebViewDiff) this).webView.goForward();
        return true;
    }

    public void webviewLoad(int i) {
        if (((MBridgeBTWebViewDiff) this).jsCommon == null) {
            ((MBridgeBTWebViewDiff) this).jsCommon = new k(null, ((BTBaseView) this).b, this.w);
        }
        CampaignEx campaignEx = ((BTBaseView) this).b;
        if (campaignEx != null) {
            ((MBridgeBTWebViewDiff) this).jsCommon.c(campaignEx);
        } else {
            List<CampaignEx> list = this.w;
            if (list != null && list.size() > 0) {
                ((MBridgeBTWebViewDiff) this).jsCommon.a(this.w);
                if (this.w.size() == 1) {
                    ((MBridgeBTWebViewDiff) this).jsCommon.c(this.w.get(0));
                }
            }
        }
        com.mbridge.msdk.videocommon.setting.c cVar = this.v;
        if (cVar != null) {
            ((MBridgeBTWebViewDiff) this).jsCommon.setRewardUnitSetting(cVar);
        }
        ((MBridgeBTWebViewDiff) this).jsCommon.setUnitId(((BTBaseView) this).c);
        ((MBridgeBTWebViewDiff) this).jsCommon.c(((BTBaseView) this).d);
        if (com.mbridge.msdk.util.b.a()) {
            setChinaAlertInstallState(((MBridgeBTWebViewDiff) this).jsCommon);
        }
        if (i == 1) {
            ((MBridgeBTWebViewDiff) this).jsCommon.r();
        }
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView != null) {
            windVaneWebView.setObject(((MBridgeBTWebViewDiff) this).jsCommon);
        }
        CampaignEx campaignEx2 = ((BTBaseView) this).b;
        if (campaignEx2 != null && campaignEx2.isMraid()) {
            this.t.setVisibility(4);
        }
        preload();
    }

    public boolean webviewReload() {
        WindVaneWebView windVaneWebView = ((MBridgeBTWebViewDiff) this).webView;
        if (windVaneWebView == null) {
            return false;
        }
        windVaneWebView.reload();
        return true;
    }

    public void onFinishRedirection(Campaign campaign, String str) {
        s0.a(campaign, this);
    }

    public void onRedirectionFailed(Campaign campaign, String str) {
        s0.a(campaign, this);
    }

    public void onStartRedirection(Campaign campaign, String str) {
        s0.b(campaign, this);
    }

    public void reportOpen(String str) {
        try {
            CampaignEx mraidCampaign = getMraidCampaign();
            if (mraidCampaign != null) {
                new h(getContext()).a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), ((BTBaseView) this).c, str, ((BTBaseView) this).b.isBidCampaign());
            }
        } catch (Throwable th) {
            o0.a("BTBaseView", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void unload() {
        close();
    }

    public MBridgeBTWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = false;
        this.u = false;
    }
}
