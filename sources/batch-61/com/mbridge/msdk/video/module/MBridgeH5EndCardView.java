package com.mbridge.msdk.video.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MBridgeH5EndCardView extends MBridgeH5EndCardViewDiff {
    private int A;
    private long B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private String K;
    public Handler L;
    private boolean M;
    private boolean N;
    public boolean O;
    public View m;
    public RelativeLayout n;
    public ImageView o;
    public WindVaneWebView p;
    private boolean q;
    public Handler r;
    public String s;
    public boolean t;
    public boolean u;
    private boolean v;
    private int w;
    private int x;
    private boolean y;
    private boolean z;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 100) {
                if (MBridgeH5EndCardView.this.C) {
                    ((MBridgeBaseView) MBridgeH5EndCardView.this).notifyListener.a(122, "");
                }
                ((MBridgeBaseView) MBridgeH5EndCardView.this).notifyListener.a(103, "");
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeH5EndCardView.this.onCloseViewClick();
        }
    }

    public class c extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public final /* synthetic */ boolean a;

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
            if (mBridgeH5EndCardView.u) {
                return;
            }
            mBridgeH5EndCardView.t = true;
            ((MBridgeBaseView) mBridgeH5EndCardView).notifyListener.a(100, "");
            if (((MBridgeBaseView) MBridgeH5EndCardView.this).b != null) {
                m mVar = new m();
                mVar.n(((MBridgeBaseView) MBridgeH5EndCardView.this).b.getRequestId());
                mVar.o(((MBridgeBaseView) MBridgeH5EndCardView.this).b.getRequestIdNotice());
                mVar.b(((MBridgeBaseView) MBridgeH5EndCardView.this).b.getId());
                mVar.d(1);
                mVar.e(String.valueOf(System.currentTimeMillis() - MBridgeH5EndCardView.this.B));
                mVar.m("onPageFinished");
                String str2 = "2";
                if (((MBridgeBaseView) MBridgeH5EndCardView.this).b.getAdType() == 287) {
                    mVar.a("3");
                } else if (((MBridgeBaseView) MBridgeH5EndCardView.this).b.getAdType() == 94) {
                    mVar.a("1");
                } else if (((MBridgeBaseView) MBridgeH5EndCardView.this).b.getAdType() == 42) {
                    mVar.a("2");
                }
                if (((MBridgeBaseView) MBridgeH5EndCardView.this).b.isMraid()) {
                    mVar.b(m.N);
                } else {
                    mVar.g(((MBridgeBaseView) MBridgeH5EndCardView.this).b.getendcard_url());
                    if (y0.b(((MBridgeBaseView) MBridgeH5EndCardView.this).b.getendcard_url()) && ((MBridgeBaseView) MBridgeH5EndCardView.this).b.getendcard_url().contains(".zip")) {
                        str2 = "1";
                    }
                    mVar.f(str2);
                    mVar.b(m.O);
                }
                MBridgeH5EndCardView mBridgeH5EndCardView2 = MBridgeH5EndCardView.this;
                com.mbridge.msdk.foundation.same.report.g.b(mVar, mBridgeH5EndCardView2.unitId, ((MBridgeBaseView) mBridgeH5EndCardView2).b);
            }
            ((MBridgeBaseView) MBridgeH5EndCardView.this).notifyListener.a(120, "");
            if (this.a) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 3);
                eVar.a("result", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", ((MBridgeBaseView) MBridgeH5EndCardView.this).b, eVar);
            } catch (Throwable th) {
                o0.b("WindVaneWebView", th.getMessage());
            }
        }

        public c(boolean z) {
            this.a = z;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void b(WebView webView, int i) {
            super.b(webView, i);
            MBridgeH5EndCardView.this.A = i;
            if (!MBridgeH5EndCardView.this.z) {
                MBridgeH5EndCardView.this.z = true;
                if (i == 1) {
                    MBridgeH5EndCardView.this.reportRenderResult("success", 4);
                } else {
                    ((MBridgeBaseView) MBridgeH5EndCardView.this).notifyListener.a(127, "");
                    MBridgeH5EndCardView.this.reportRenderResult("failed", 6);
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
            if (mBridgeH5EndCardView.u) {
                return;
            }
            ((MBridgeBaseView) mBridgeH5EndCardView).notifyListener.a(118, "onReceivedError " + i + str);
            MBridgeH5EndCardView.this.reportRenderResult(str, 3);
            ((MBridgeBaseView) MBridgeH5EndCardView.this).notifyListener.a(127, "");
            ((MBridgeBaseView) MBridgeH5EndCardView.this).notifyListener.a(129, "");
            MBridgeH5EndCardView.this.u = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i) {
            super.a(webView, i);
            o0.c("WindVaneWebView", "h5EncardView readyStatus:" + i + "- isError" + MBridgeH5EndCardView.this.u);
            MBridgeH5EndCardView.this.A = i;
            if (!MBridgeH5EndCardView.this.u) {
                MBridgeH5EndCardView.this.a(System.currentTimeMillis() - MBridgeH5EndCardView.this.B, false);
            }
            if (this.a) {
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("type", 3);
                    eVar.a("result", Integer.valueOf(i));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", ((MBridgeBaseView) MBridgeH5EndCardView.this).b, eVar);
                } catch (Throwable th) {
                    o0.b("WindVaneWebView", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView) {
            super.a(webView);
            MBridgeH5EndCardView.this.setCloseVisible(0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            try {
                o0.a("MBridgeBaseView", "webviewshow");
                try {
                    int[] iArr = new int[2];
                    MBridgeH5EndCardView.this.p.getLocationOnScreen(iArr);
                    o0.b("MBridgeBaseView", "coordinate:" + iArr[0] + "--" + iArr[1]);
                    JSONObject jSONObject = new JSONObject();
                    Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                    if (contextD != null) {
                        jSONObject.put("startX", t0.b(contextD, iArr[0]));
                        jSONObject.put("startY", t0.b(contextD, iArr[1]));
                        jSONObject.put(com.mbridge.msdk.foundation.same.a.l, t0.d(contextD));
                    }
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    o0.b("MBridgeBaseView", th.getMessage(), th);
                    string = "";
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "webviewshow", Base64.encodeToString(string.toString().getBytes(), 2));
                ((MBridgeBaseView) MBridgeH5EndCardView.this).notifyListener.a(109, "");
                MBridgeH5EndCardView.this.i();
                MBridgeH5EndCardView.this.startCounterEndCardShowTimer();
                com.mbridge.msdk.mbsignalcommon.windvane.f fVarA = com.mbridge.msdk.mbsignalcommon.windvane.f.a();
                MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
                fVarA.a((WebView) mBridgeH5EndCardView.p, "oncutoutfetched", Base64.encodeToString(mBridgeH5EndCardView.K.getBytes(), 0));
                MBridgeH5EndCardView.this.e();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class e implements com.mbridge.msdk.foundation.feedback.a {
        public void a() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("MBridgeBaseView", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        public void close() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("MBridgeBaseView", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        public e() {
        }

        public void a(String str) {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("MBridgeBaseView", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public class f implements Runnable {
        private MBridgeH5EndCardView a;

        public f(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            try {
                Thread.sleep(300L);
            } catch (InterruptedException e) {
                o0.b("CloseRunnable", e.getMessage());
            }
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView == null || (handler = mBridgeH5EndCardView.L) == null) {
                return;
            }
            handler.sendEmptyMessage(100);
        }
    }

    public class g implements Runnable {
        private MBridgeH5EndCardView a;

        public g(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.z) {
                return;
            }
            this.a.z = true;
            this.a.t = false;
            MBridgeH5EndCardView.this.reportRenderResult("timeout", 5);
            ((MBridgeBaseView) this.a).notifyListener.a(127, "");
            o0.a("MBridgeBaseView", "notify TYPE_NOTIFY_SHOW_NATIVE_ENDCARD");
        }
    }

    public static class h implements Runnable {
        private MBridgeH5EndCardView a;
        private int b;

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView == null || ((MBridgeBaseView) mBridgeH5EndCardView).b == null) {
                return;
            }
            try {
                if (mBridgeH5EndCardView.y) {
                    o0.c("MBridgeBaseView", "insertEndCardReadyState hasInsertLoadEndCardReport true return");
                    return;
                }
                this.a.y = true;
                m mVar = new m("m_download_end", 12, (this.b * 1000) + "", ((MBridgeBaseView) this.a).b.getendcard_url(), ((MBridgeBaseView) this.a).b.getId(), this.a.unitId, "ready timeout", (y0.b(((MBridgeBaseView) this.a).b.getendcard_url()) && ((MBridgeBaseView) this.a).b.getendcard_url().contains(".zip")) ? "1" : "2");
                try {
                    if (((MBridgeBaseView) this.a).b.getAdType() == 287) {
                        mVar.a("3");
                    } else if (((MBridgeBaseView) this.a).b.getAdType() == 94) {
                        mVar.a("1");
                    } else if (((MBridgeBaseView) this.a).b.getAdType() == 42) {
                        mVar.a("2");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                mVar.n(((MBridgeBaseView) this.a).b.getRequestId());
                mVar.k(((MBridgeBaseView) this.a).b.getCurrentLocalRid());
                mVar.o(((MBridgeBaseView) this.a).b.getRequestIdNotice());
                mVar.a(((MBridgeBaseView) this.a).b.getAdSpaceT());
                this.a.isLoadSuccess();
            } catch (Throwable th) {
                o0.b("MBridgeBaseView", th.getMessage(), th);
            }
        }

        public h(MBridgeH5EndCardView mBridgeH5EndCardView, int i) {
            this.a = mBridgeH5EndCardView;
            this.b = i;
        }
    }

    public class i implements Runnable {
        private MBridgeH5EndCardView a;

        public i(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.G = true;
            }
        }
    }

    public class j implements Runnable {
        private MBridgeH5EndCardView a;

        public j(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.H = true;
            }
        }
    }

    public class k implements Runnable {
        private MBridgeH5EndCardView a;

        public k(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null) {
                if (!mBridgeH5EndCardView.I) {
                    MBridgeH5EndCardView.this.setCloseVisible(0);
                }
                this.a.D = true;
            }
        }
    }

    public MBridgeH5EndCardView(Context context) {
        super(context);
        this.q = false;
        this.r = new Handler();
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = 1;
        this.x = 1;
        this.y = false;
        this.z = false;
        this.A = 1;
        this.B = 0L;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = "";
        this.L = new a(Looper.getMainLooper());
        this.M = false;
        this.N = false;
        this.O = false;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void expand(String str, boolean z) {
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void install(CampaignEx campaignEx) {
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void notifyCloseBtn(int i2) {
        if (i2 == 0) {
            this.E = true;
        } else {
            if (i2 != 1) {
                return;
            }
            this.F = true;
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void readyStatus(int i2) {
    }

    private void f() {
        if (this.M || this.E) {
            return;
        }
        this.M = true;
        int i2 = this.w;
        if (i2 == 0) {
            this.G = true;
            return;
        }
        this.G = false;
        if (i2 > -1) {
            this.r.postDelayed(new i(this), this.w * 1000);
        }
    }

    private void g() {
        if (this.N || this.E) {
            return;
        }
        this.N = true;
        int i2 = this.x;
        if (i2 == 0) {
            this.H = true;
            return;
        }
        this.H = false;
        if (i2 > -1) {
            this.r.postDelayed(new j(this), this.x * 1000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a */
    private void h() {
        int iV;
        try {
            this.B = System.currentTimeMillis();
            String str = ((MBridgeBaseView) this).b.getendcard_url();
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.unitId);
            if (this.v && y0.b(str)) {
                if (str.contains("wfr=1") || (cVarC != null && cVarC.v() > 0)) {
                    if (str.contains("wfr=1")) {
                        String[] strArrSplit = str.split("&");
                        if (strArrSplit != null && strArrSplit.length > 0) {
                            int length = strArrSplit.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    iV = 20;
                                    break;
                                }
                                String str2 = strArrSplit[i2];
                                if (y0.b(str2) && str2.contains("to") && str2.split("=") != null && str2.split("=").length > 0) {
                                    iV = t0.a(str2.split("=")[1]);
                                    break;
                                }
                                i2++;
                            }
                        } else {
                            iV = 20;
                            break;
                        }
                    } else {
                        if (cVarC == null || cVarC.v() <= 0) {
                            iV = 20;
                            break;
                        }
                        iV = cVarC.v();
                    }
                    if (iV >= 0) {
                        excuteEndCardShowTask(iV);
                    } else {
                        excuteEndCardShowTask(20);
                    }
                }
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        int i2 = getResources().getConfiguration().orientation;
        String str = "undefined";
        if (i2 != 0) {
            if (i2 == 1) {
                str = "portrait";
            } else if (i2 == 2) {
                str = "landscape";
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", str);
            jSONObject.put("locked", "true");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put("placementType", "Interstitial");
        map.put("state", "default");
        map.put("viewable", "true");
        map.put("currentAppOrientation", jSONObject);
        if (getContext() instanceof Activity) {
            float fN = k0.n(getContext());
            float fM = k0.m(getContext());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f2 = displayMetrics.widthPixels;
            float f3 = displayMetrics.heightPixels;
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(this.p, fN, fM);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.p, f2, f3);
        }
        com.mbridge.msdk.mbsignalcommon.mraid.a aVarA = com.mbridge.msdk.mbsignalcommon.mraid.a.a();
        WindVaneWebView windVaneWebView = this.p;
        aVarA.b(windVaneWebView, windVaneWebView.getLeft(), this.p.getTop(), this.p.getWidth(), this.p.getHeight());
        com.mbridge.msdk.mbsignalcommon.mraid.a aVarA2 = com.mbridge.msdk.mbsignalcommon.mraid.a.a();
        WindVaneWebView windVaneWebView2 = this.p;
        aVarA2.a(windVaneWebView2, windVaneWebView2.getLeft(), this.p.getTop(), this.p.getWidth(), this.p.getHeight());
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.p, map);
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.p, com.mbridge.msdk.mbsignalcommon.mraid.d.f);
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.p);
    }

    public boolean canBackPress() {
        ImageView imageView = this.o;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void excuteEndCardShowTask(int i2) {
        this.r.postDelayed(new h(this, i2), i2 * 1000);
    }

    public void excuteTask() {
        if (this.v || this.w <= -1) {
            return;
        }
        this.r.postDelayed(new k(this), this.w * 1000);
    }

    public void executeEndCardShow(int i2) {
        this.r.postDelayed(new g(this), i2 * 1000);
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public CampaignEx getMraidCampaign() {
        return ((MBridgeBaseView) this).b;
    }

    public String getURL() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null) {
            this.C = false;
            return null;
        }
        this.C = true;
        if (campaignEx.isMraid()) {
            this.v = false;
            String mraid = ((MBridgeBaseView) this).b.getMraid();
            if (TextUtils.isEmpty(mraid)) {
                return ((MBridgeBaseView) this).b.getEndScreenUrl();
            }
            File file = new File(mraid);
            try {
                if (file.exists() && file.isFile() && file.canRead()) {
                    mraid = "file:////" + mraid;
                } else {
                    mraid = ((MBridgeBaseView) this).b.getEndScreenUrl();
                }
                return mraid;
            } catch (Throwable th) {
                if (!MBridgeConstans.DEBUG) {
                    return mraid;
                }
                th.printStackTrace();
                return mraid;
            }
        }
        String str = ((MBridgeBaseView) this).b.getendcard_url();
        if (y0.a(str)) {
            this.v = false;
            return ((MBridgeBaseView) this).b.getEndScreenUrl();
        }
        this.v = true;
        String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(str);
        if (!TextUtils.isEmpty(h5ResAddress)) {
            return h5ResAddress + "&native_adtype=" + ((MBridgeBaseView) this).b.getAdType();
        }
        try {
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path) && path.toLowerCase().endsWith(".zip")) {
                String endScreenUrl = ((MBridgeBaseView) this).b.getEndScreenUrl();
                if (TextUtils.isEmpty(endScreenUrl)) {
                    return null;
                }
                this.v = false;
                excuteTask();
                return endScreenUrl;
            }
        } catch (Throwable th2) {
            o0.b("MBridgeBaseView", th2.getMessage());
        }
        return str + "&native_adtype=" + ((MBridgeBaseView) this).b.getAdType();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void handlerPlayableException(String str) {
        if (this.u) {
            return;
        }
        this.u = true;
        this.t = false;
        if (((MBridgeBaseView) this).b != null) {
            m mVar = new m();
            mVar.n(((MBridgeBaseView) this).b.getRequestId());
            mVar.o(((MBridgeBaseView) this).b.getRequestIdNotice());
            mVar.b(((MBridgeBaseView) this).b.getId());
            mVar.m(str);
            com.mbridge.msdk.foundation.same.report.g.a(mVar, ((MBridgeBaseView) this).a.getApplicationContext(), this.unitId);
        }
    }

    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_endcard_h5");
        if (g0.a(iFindLayout)) {
            View viewInflate = ((MBridgeBaseView) this).c.inflate(iFindLayout, (ViewGroup) null);
            this.m = viewInflate;
            try {
                ((MBridgeBaseView) this).e = a(viewInflate);
            } catch (Exception unused) {
                ((MBridgeBaseView) this).e = false;
            }
            addView(this.m, getContentLayoutParams());
            d();
            j();
        }
    }

    public boolean isLoadSuccess() {
        return this.t;
    }

    public boolean isPlayable() {
        return this.v;
    }

    public void j() {
        if (((MBridgeBaseView) this).e) {
            setMatchParent();
        }
    }

    public void onBackPress() {
        boolean z;
        if (this.D || (((z = this.E) && this.F) || (!(z || !this.G || this.O) || (!z && this.H && this.O)))) {
            onCloseViewClick();
        }
    }

    public void onCloseViewClick() {
        try {
            if (this.p != null) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.p, "onSystemDestory", "");
                new Thread(new f(this)).start();
            } else {
                ((MBridgeBaseView) this).notifyListener.a(103, "");
                ((MBridgeBaseView) this).notifyListener.a(119, "webview is null when closing webview");
            }
        } catch (Exception e2) {
            ((MBridgeBaseView) this).notifyListener.a(103, "");
            ((MBridgeBaseView) this).notifyListener.a(119, "close webview exception" + e2.getMessage());
            o0.a("MBridgeBaseView", e2.getMessage());
        }
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", ((MBridgeBaseView) this).b);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    public void onFinishRedirection(Campaign campaign, String str) {
        if (campaign == null) {
            return;
        }
        s0.a(campaign, this);
    }

    public void onRedirectionFailed(Campaign campaign, String str) {
        if (campaign == null) {
            return;
        }
        s0.a(campaign, this);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void orientation(Configuration configuration) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.p, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void release() {
        Handler handler = this.r;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.r = null;
        }
        Handler handler2 = this.L;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.L = null;
        }
        this.n.removeAllViews();
        this.p.release();
        this.p = null;
    }

    public void reportRenderResult(String str, int i2) {
        if (((MBridgeBaseView) this).b == null || this.u) {
            return;
        }
        m mVar = new m();
        mVar.n(((MBridgeBaseView) this).b.getRequestId());
        mVar.o(((MBridgeBaseView) this).b.getRequestIdNotice());
        mVar.b(((MBridgeBaseView) this).b.getId());
        mVar.d(i2);
        mVar.e(String.valueOf(System.currentTimeMillis() - this.B));
        mVar.m(str);
        String str2 = "2";
        if (((MBridgeBaseView) this).b.getAdType() == 287) {
            mVar.a("3");
        } else if (((MBridgeBaseView) this).b.getAdType() == 94) {
            mVar.a("1");
        } else if (((MBridgeBaseView) this).b.getAdType() == 42) {
            mVar.a("2");
        }
        if (((MBridgeBaseView) this).b.isMraid()) {
            mVar.b(m.N);
        } else {
            mVar.g(((MBridgeBaseView) this).b.getendcard_url());
            if (y0.b(((MBridgeBaseView) this).b.getendcard_url()) && ((MBridgeBaseView) this).b.getendcard_url().contains(".zip")) {
                str2 = "1";
            }
            mVar.f(str2);
            mVar.b(m.O);
        }
        com.mbridge.msdk.foundation.same.report.g.b(mVar, this.unitId, ((MBridgeBaseView) this).b);
    }

    public void setCloseDelayShowTime(int i2) {
        this.w = i2;
    }

    public void setCloseVisible(int i2) {
        if (((MBridgeBaseView) this).e) {
            this.o.setVisibility(i2);
        }
    }

    public void setCloseVisibleForMraid(int i2) {
        if (((MBridgeBaseView) this).e) {
            this.I = true;
            if (i2 == 4) {
                this.o.setImageDrawable(new ColorDrawable(16711680));
            } else {
                this.o.setImageResource(findDrawable("mbridge_reward_close"));
            }
            this.o.setVisibility(0);
        }
    }

    public void setError(boolean z) {
        this.u = z;
    }

    public void setHtmlSource(String str) {
        this.s = str;
    }

    public void setLoadPlayable(boolean z) {
        this.O = z;
    }

    public void setPlayCloseBtnTm(int i2) {
        this.x = i2;
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }

    public void startCounterEndCardShowTimer() {
        try {
            String str = ((MBridgeBaseView) this).b.getendcard_url();
            int iA = 15;
            if (y0.b(str) && str.contains("wfl=1")) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        if (y0.b(str2) && str2.contains("timeout") && str2.split("=") != null && str2.split("=").length > 0) {
                            iA = t0.a(str2.split("=")[1]);
                        }
                    }
                }
                executeEndCardShow(iA);
            }
        } catch (Throwable th) {
            o0.a("MBridgeBaseView", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void toggleCloseBtn(int i2) {
        int visibility = this.o.getVisibility();
        if (i2 == 1) {
            this.D = true;
            visibility = 0;
        } else if (i2 == 2) {
            this.D = false;
            visibility = 8;
            if (this.O) {
                g();
            } else {
                f();
            }
        }
        setCloseVisible(visibility);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void useCustomClose(boolean z) {
        try {
            setCloseVisibleForMraid(z ? 4 : 0);
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.p;
        if (windVaneWebView != null) {
            windVaneWebView.post(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx != null) {
                campaignEx.setCampaignUnitId(this.unitId);
                com.mbridge.msdk.foundation.feedback.b.b().d(this.unitId + "_1");
                com.mbridge.msdk.foundation.feedback.b.b().a(this.unitId + "_2", ((MBridgeBaseView) this).b);
            }
            CampaignEx campaignEx2 = ((MBridgeBaseView) this).b;
            if (campaignEx2 == null || !campaignEx2.isMraid()) {
                return;
            }
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            imageView.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_notice", "drawable"));
            ImageView imageView2 = this.o;
            RelativeLayout.LayoutParams layoutParams = imageView2 != null ? (RelativeLayout.LayoutParams) imageView2.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f), t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f));
            layoutParams2.addRule(9);
            layoutParams2.addRule(10);
            if (layoutParams != null) {
                layoutParams2.leftMargin = layoutParams.rightMargin;
                layoutParams2.topMargin = layoutParams.topMargin;
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
            } else {
                layoutParams2.leftMargin = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f);
                layoutParams2.topMargin = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f);
            }
            addView(imageView, layoutParams2);
            t0.a(4, imageView, ((MBridgeBaseView) this).b, com.mbridge.msdk.foundation.controller.c.m().d(), false, new e());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void close() {
        try {
            onCloseViewClick();
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    public void d() {
        super.d();
        if (((MBridgeBaseView) this).e) {
            this.o.setOnClickListener(new b());
        }
    }

    public void defaultShow() {
        super.defaultShow();
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        orientation(configuration);
    }

    public void onStartRedirection(Campaign campaign, String str) {
        s0.b(campaign, this);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0 && !this.J) {
            this.J = true;
            setFocusableInTouchMode(true);
            requestFocus();
            requestFocusFromTouch();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx != null && campaignEx.isMraid()) {
            if (z) {
                com.mbridge.msdk.mbsignalcommon.mraid.a.a().c(this.p, "true");
            } else {
                com.mbridge.msdk.mbsignalcommon.mraid.a.a().c(this.p, "false");
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void open(String str) {
        super.open(str);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        boolean z;
        String url = getURL();
        if (((MBridgeBaseView) this).e && ((MBridgeBaseView) this).b != null && !TextUtils.isEmpty(url) && this.p != null) {
            this.B = System.currentTimeMillis();
            try {
                reportRenderResult("start", 0);
            } catch (Exception unused) {
            }
            com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(((MBridgeBaseView) this).b);
            aVar.a(((MBridgeBaseView) this).b.getAppName());
            this.p.setDownloadListener(aVar);
            this.p.setCampaignId(((MBridgeBaseView) this).b.getId());
            this.p.setTempTypeForMetrics(3);
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx != null) {
                this.p.setCampaignEx(campaignEx);
            }
            setCloseVisible(8);
            this.p.setApiManagerJSFactory(bVar);
            if (((MBridgeBaseView) this).b.isMraid()) {
                this.p.setMraidObject(this);
            }
            if (!url.contains("wfr=1") && !url.contains("wfl=1")) {
                z = false;
            } else {
                z = true;
            }
            this.p.setWebViewListener(new c(z));
            if (TextUtils.isEmpty(((MBridgeBaseView) this).b.getMraid())) {
                h();
            }
            setHtmlSource(HTMLResourceManager.getInstance().getHtmlContentFromUrl(url));
            if (TextUtils.isEmpty(this.s)) {
                MintegralNetworkBridge.webviewLoadUrl(this.p, url);
            } else {
                MintegralNetworkBridge.webviewLoadDataWithBaseURL(this.p, url, this.s, "text/html", "UTF-8", null);
            }
        } else {
            reportRenderResult("PL URL IS NULL", 3);
            ((MBridgeBaseView) this).notifyListener.a(127, "");
            ((MBridgeBaseView) this).notifyListener.a(129, "");
        }
        this.O = false;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void reportOpen(String str) {
        CampaignEx mraidCampaign = getMraidCampaign();
        if (mraidCampaign != null) {
            new com.mbridge.msdk.foundation.same.report.h(getContext()).a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.unitId, str, ((MBridgeBaseView) this).b.isBidCampaign());
        }
    }

    public void setNotchValue(String str, int i2, int i3, int i4, int i5) {
        if (!TextUtils.isEmpty(str)) {
            this.K = str;
        }
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx != null && campaignEx.getAdSpaceT() != 2) {
            o0.b("MBridgeBaseView", "NOTCH H5ENDCARD " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
            int iA = t0.a(getContext(), 20.0f);
            layoutParams.setMargins(i2 + iA, i4 + iA, i3 + iA, i5 + iA);
            this.o.setLayoutParams(layoutParams);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void unload() {
        close();
    }

    public void volumeChange(double d2) {
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.p, d2);
    }

    private boolean a(View view) {
        this.o = (ImageView) view.findViewById(findID("mbridge_windwv_close"));
        this.n = (RelativeLayout) view.findViewById(findID("mbridge_windwv_content_rl"));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext());
        this.p = windVaneWebView;
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx != null) {
            windVaneWebView.setLocalRequestId(campaignEx.getCurrentLocalRid());
        }
        this.p.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.n.addView(this.p);
        return isNotNULL(new View[]{this.o, this.p});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2, boolean z) {
        int i2;
        int i3;
        String str;
        int i4;
        String str2;
        try {
            if (this.y) {
                return;
            }
            this.y = true;
            String str3 = (y0.b(((MBridgeBaseView) this).b.getendcard_url()) && ((MBridgeBaseView) this).b.getendcard_url().contains(".zip")) ? "1" : "2";
            int i5 = 2;
            if (z) {
                i4 = 12;
                str2 = "ready timeout";
                i2 = i4;
                str = str2;
                i3 = i5;
            } else if (this.A == 2) {
                i5 = 3;
                i4 = 11;
                str2 = "ready no";
                i2 = i4;
                str = str2;
                i3 = i5;
            } else {
                i2 = 10;
                i3 = 1;
                str = "ready yes";
            }
            String str4 = str;
            String str5 = str;
            int i6 = i3;
            m mVar = new m("m_download_end", i2, j2 + "", ((MBridgeBaseView) this).b.getendcard_url(), ((MBridgeBaseView) this).b.getId(), this.unitId, str4, str3);
            try {
                if (((MBridgeBaseView) this).b.getAdType() == 287) {
                    mVar.a("3");
                } else if (((MBridgeBaseView) this).b.getAdType() == 94) {
                    mVar.a("1");
                } else if (((MBridgeBaseView) this).b.getAdType() == 42) {
                    mVar.a("2");
                }
            } catch (NullPointerException e2) {
                e2.printStackTrace();
            }
            mVar.n(((MBridgeBaseView) this).b.getRequestId());
            mVar.k(((MBridgeBaseView) this).b.getCurrentLocalRid());
            mVar.o(((MBridgeBaseView) this).b.getRequestIdNotice());
            mVar.a(((MBridgeBaseView) this).b.getAdSpaceT());
            a(mVar, ((MBridgeBaseView) this).b);
            if (isLoadSuccess() || i6 != 1) {
                return;
            }
            mVar.d(i6);
            mVar.e(String.valueOf(j2));
            mVar.b(((MBridgeBaseView) this).b.getId());
            mVar.m(str5);
            if (((MBridgeBaseView) this).b.isMraid()) {
                mVar.b(m.N);
            } else {
                mVar.g(((MBridgeBaseView) this).b.getendcard_url());
                mVar.f(str3);
                mVar.b(m.O);
            }
            com.mbridge.msdk.foundation.same.report.g.b(mVar, this.unitId, ((MBridgeBaseView) this).b);
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage(), th);
        }
    }

    public MBridgeH5EndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q = false;
        this.r = new Handler();
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = 1;
        this.x = 1;
        this.y = false;
        this.z = false;
        this.A = 1;
        this.B = 0L;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = "";
        this.L = new a(Looper.getMainLooper());
        this.M = false;
        this.N = false;
        this.O = false;
    }

    private static void a(m mVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), campaignEx.getCampaignUnitId());
            if (cVarC != null) {
                mVar.s(cVarC.x());
            }
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC != null) {
                mVar.r(aVarC.f());
            }
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }
}
