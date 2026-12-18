package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBAlertDialog;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.services.core.request.metrics.AdOperationMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MBridgeVideoView extends MBridgeBaseView implements com.mbridge.msdk.video.signal.j {
    private static int R0;
    private static int S0;
    private static int T0;
    private static int U0;
    private static int V0;
    private static boolean W0;
    private static long X0;
    private boolean A;
    private int A0;
    private FrameLayout B;
    private int B0;
    private MBridgeClickCTAView C;
    private int C0;
    private com.mbridge.msdk.video.signal.factory.b D;
    private AcquireRewardPopViewParameters D0;
    private int E;
    private MBAcquireRewardPopView E0;
    private int F;
    private boolean F0;
    private RelativeLayout G;
    private RelativeLayout G0;
    private boolean H;
    private CollapsibleWebView H0;
    private boolean I;
    private RelativeLayout I0;
    private boolean J;
    private boolean J0;
    private String K;
    private int K0;
    private int L;
    private boolean L0;
    private int M;
    private boolean M0;
    private int N;
    private w N0;
    private MBAlertDialog O;
    private boolean O0;
    private com.mbridge.msdk.widget.dialog.b P;
    private Runnable P0;
    private String Q;
    private final Runnable Q0;
    private double R;
    private double S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean a0;
    private boolean b0;
    private boolean c0;
    private boolean d0;
    private boolean e0;
    private int f0;
    private boolean g0;
    private int h0;
    private AdSession i0;
    private MediaEvents j0;
    private String k0;
    private int l0;
    private TextView m;
    private int m0;
    public List<CampaignEx> mCampOrderViewData;
    public int mCampaignSize;
    public int mCurrPlayNum;
    public int mCurrentPlayProgressTime;
    public int mMuteSwitch;
    public PlayerView mPlayerView;
    public SoundImageView mSoundImageView;
    private View n;
    private int n0;
    private RelativeLayout o;
    private boolean o0;
    private ImageView p;
    private boolean p0;
    private ProgressBar q;
    private boolean q0;
    private FeedBackButton r;
    private boolean r0;
    private ImageView s;
    private boolean s0;
    private MBridgeSegmentsProgressBar t;
    private boolean t0;
    public TextView tvFlag;
    private com.mbridge.msdk.video.module.listener.a u;
    private boolean u0;
    private u v;
    private boolean v0;
    private boolean w;
    private boolean w0;
    private com.mbridge.msdk.video.dynview.listener.a x;
    private AlphaAnimation x0;
    private com.mbridge.msdk.video.dynview.listener.f y;
    private MBridgeBaitClickView y0;
    private int z;
    private int z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeVideoView.this.d0 = true;
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public b(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBridgeVideoView.this.o == null) {
                return;
            }
            MBridgeVideoView.this.o.setVisibility(0);
            CampaignEx campaignEx = ((MBridgeBaseView) MBridgeVideoView.this).b;
            if (campaignEx == null || campaignEx.getAdSpaceT() == 2) {
                return;
            }
            MBridgeVideoView.this.o.setPadding(this.a, this.b, this.c, this.d);
            MBridgeVideoView.this.o.startAnimation(MBridgeVideoView.this.x0);
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {

        public class a implements Runnable {
            public final /* synthetic */ Bitmap a;

            /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$c$a$a, reason: collision with other inner class name */
            public class RunnableC0002a implements Runnable {
                public final /* synthetic */ Bitmap a;

                public RunnableC0002a(Bitmap bitmap) {
                    this.a = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    MBridgeVideoView.this.p.setVisibility(0);
                    MBridgeVideoView.this.p.setImageBitmap(this.a);
                }
            }

            public a(Bitmap bitmap) {
                this.a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    MBridgeVideoView.this.p.post(new RunnableC0002a(y.a(this.a, 10)));
                } catch (Exception e) {
                    o0.b("MBridgeBaseView", e.getMessage());
                }
            }
        }

        public c() {
        }

        public void onFailedLoad(String str, String str2) {
            o0.b("MBridgeBaseView", str);
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled() || MBridgeVideoView.this.p == null) {
                        return;
                    }
                    com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new a(bitmap));
                } catch (Throwable th) {
                    o0.b("MBridgeBaseView", th.getMessage());
                }
            }
        }
    }

    public class d implements CollapsibleWebView.e {
        public void a(View view, String str) {
            JSONException e;
            JSONObject jSONObject;
            if (MBridgeVideoView.this.J0) {
                return;
            }
            MBridgeVideoView.this.J0 = true;
            if (MBridgeVideoView.this.G0 != null && MBridgeVideoView.this.G0.getVisibility() != 0) {
                MBridgeVideoView.this.G0.setVisibility(0);
            }
            Context context = MBridgeVideoView.this.getContext();
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.click.a.a(context, ((MBridgeBaseView) mBridgeVideoView).b, mBridgeVideoView.getUnitId(), ((MBridgeBaseView) MBridgeVideoView.this).b.getNoticeUrl(), true, false, com.mbridge.msdk.click.retry.a.o);
            com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), ((MBridgeBaseView) MBridgeVideoView.this).b);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("result", 1);
            if (MBridgeVideoView.this.u != null) {
                JSONObject jSONObject2 = null;
                try {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.a(0));
                    } catch (JSONException e2) {
                        e = e2;
                        jSONObject2 = jSONObject;
                        e.printStackTrace();
                        jSONObject = jSONObject2;
                    }
                } catch (JSONException e3) {
                    e = e3;
                }
                MBridgeVideoView.this.u.a(131, jSONObject);
                ((MBridgeBaseView) MBridgeVideoView.this).b.setClickType(1);
                ((MBridgeBaseView) MBridgeVideoView.this).b.setClickTempSource(1);
                ((MBridgeBaseView) MBridgeVideoView.this).b.setTriggerClickSource(2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000149", ((MBridgeBaseView) MBridgeVideoView.this).b);
                eVar.a(com.safedk.android.analytics.brandsafety.c.e, 9);
                ArrayList arrayList = new ArrayList();
                arrayList.add("web_view");
                eVar.a("click_path", arrayList.toString());
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000150", ((MBridgeBaseView) MBridgeVideoView.this).b, eVar);
            }
            eVar.a(VideoLookHistoryEntry.URL, str);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_render", ((MBridgeBaseView) MBridgeVideoView.this).b, eVar);
        }

        public void a(View view, Map<String, String> map) {
        }

        public void b(View view, Map<String, String> map) {
            String str;
            String str2 = ShapeEntity.ShapeArgs.DEFAULT_D;
            if (map != null) {
                String str3 = map.get(VideoLookHistoryEntry.URL);
                if (str3 != null) {
                    str2 = str3;
                }
                str = map.get("description");
            } else {
                str = ShapeEntity.ShapeArgs.DEFAULT_D;
            }
            a(str2, str);
        }

        public d() {
        }

        public void b(View view, String str) {
            a(str, "timeout");
        }

        private void a(String str, String str2) {
            if (MBridgeVideoView.this.J0) {
                return;
            }
            MBridgeVideoView.this.J0 = true;
            if (str == null) {
                str = ShapeEntity.ShapeArgs.DEFAULT_D;
            }
            if (MBridgeVideoView.this.G0 != null && MBridgeVideoView.this.G0.getVisibility() == 0) {
                MBridgeVideoView.this.G0.setVisibility(8);
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("result", 2);
            eVar.a(VideoLookHistoryEntry.URL, str);
            eVar.a(AdOperationMetric.REASON, str2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_render", ((MBridgeBaseView) MBridgeVideoView.this).b, eVar);
        }
    }

    public class e extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.mintegral.msdk", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/video/module/MBridgeVideoView$e;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished("com.mintegral.msdk", webView, str);
            safedk_MBridgeVideoView$e_onPageFinished_19d5df63618c79b0a6cffa7cb499639a(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        }

        public void safedk_MBridgeVideoView$e_onPageFinished_19d5df63618c79b0a6cffa7cb499639a(WebView p0, String p1) {
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.mintegral.msdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.mintegral.msdk", view, url, super.shouldInterceptRequest(view, url));
        }

        public e() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            o0.b("MBridgeBaseView", "WebView called onRenderProcessGone");
            if (webView != null) {
                try {
                    ViewGroup viewGroup = (ViewGroup) webView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                    if (webView instanceof WindVaneWebView) {
                        ((WindVaneWebView) webView).release();
                    } else {
                        webView.destroy();
                    }
                } catch (Throwable th) {
                    o0.b("MBridgeBaseView", th.getMessage());
                }
            }
            return true;
        }
    }

    public class f implements CommonWebView.h {
        public f() {
        }

        public void a() {
            if (MBridgeVideoView.this.I0 != null) {
                MBridgeVideoView.this.I0.setVisibility(0);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("status", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_zoom", ((MBridgeBaseView) MBridgeVideoView.this).b, eVar);
            }
            if (MBridgeVideoView.this.H0 != null) {
                MBridgeVideoView.this.H0.setCustomizedToolBarMarginWidthPixel(0, 0, 0, 0);
            }
            MBridgeVideoView.this.p();
        }
    }

    public class g implements CommonWebView.h {
        public g() {
        }

        public void a() {
            if (MBridgeVideoView.this.I0 != null) {
                MBridgeVideoView.this.I0.setVisibility(8);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("status", 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_zoom", ((MBridgeBaseView) MBridgeVideoView.this).b, eVar);
            }
            if (MBridgeVideoView.this.H0 != null) {
                MBridgeVideoView.this.H0.setCustomizedToolBarMarginWidthPixel(0, MBridgeVideoView.this.K0, 0, 0);
            }
            MBridgeVideoView.this.o();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeVideoView.this.I0 != null) {
                MBridgeVideoView.this.I0.setVisibility(0);
            }
            if (MBridgeVideoView.this.G0 != null) {
                MBridgeVideoView.this.G0.setVisibility(8);
            }
            if (MBridgeVideoView.this.s0) {
                return;
            }
            MBridgeVideoView.this.p();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            if (((MBridgeBaseView) mBridgeVideoView).notifyListener != null) {
                ((MBridgeBaseView) mBridgeVideoView).b.setTriggerClickSource(2);
                MBridgeVideoView.this.b("bait_click_clicked");
            }
        }
    }

    public class j implements AcquireRewardPopViewBehaviourListener {
        public j() {
        }

        public void onOutOfContentClicked(float f, float f2) {
            if (MBridgeVideoView.this.u != null) {
                MBridgeVideoView.this.u.a(105, ShapeEntity.ShapeArgs.DEFAULT_D);
            }
        }

        public void onReceivedFail(String str) {
            MBridgeVideoView.this.J = false;
            if (com.mbridge.msdk.util.b.b()) {
                MBridgeVideoView.this.setCover(false);
            }
            MBridgeVideoView.this.p();
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(((MBridgeBaseView) mBridgeVideoView).b, mBridgeVideoView.Q, MBridgeVideoView.this.z0, 2, str);
        }

        public void onReceivedSuccess(int i) {
            MBridgeVideoView.this.J = false;
            if (com.mbridge.msdk.util.b.b()) {
                MBridgeVideoView.this.setCover(false);
            }
            int videoCompleteTime = MBridgeVideoView.this.getVideoCompleteTime() - i;
            ((MBridgeBaseView) MBridgeVideoView.this).b.setVideoCompleteTime(videoCompleteTime);
            MBridgeVideoView.this.p();
            com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) MBridgeVideoView.this).notifyListener;
            if (aVar != null) {
                aVar.a(130, Integer.valueOf(videoCompleteTime));
            }
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(((MBridgeBaseView) mBridgeVideoView).b, mBridgeVideoView.Q, MBridgeVideoView.this.z0, 1, ShapeEntity.ShapeArgs.DEFAULT_D);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBridgeVideoView.this.B != null) {
                MBridgeVideoView.this.B.setVisibility(8);
            }
        }
    }

    public class l implements com.mbridge.msdk.video.dynview.listener.h {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ com.mbridge.msdk.video.dynview.c b;

        public class a extends com.mbridge.msdk.widget.a {
            public a() {
            }

            public void a(View view) {
                if (view instanceof TextView) {
                    ((MBridgeBaseView) MBridgeVideoView.this).b.setTriggerClickSource(1);
                } else {
                    ((MBridgeBaseView) MBridgeVideoView.this).b.setTriggerClickSource(2);
                }
                if (((MBridgeBaseView) MBridgeVideoView.this).b.getRewardTemplateMode() == null || ((MBridgeBaseView) MBridgeVideoView.this).b.getRewardTemplateMode().f() != 902) {
                    MBridgeVideoView.this.b("video_play_click");
                } else {
                    MBridgeVideoView.this.j();
                }
            }
        }

        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                if (this.a != null && aVar.b() != null) {
                    aVar.b().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.a.addView(aVar.b());
                }
                if (aVar.a() != null) {
                    Iterator it = aVar.a().iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setOnClickListener(new a());
                    }
                }
                MBridgeVideoView.this.w0 = aVar.c();
                MBridgeVideoView.this.n();
                boolean unused = MBridgeVideoView.W0 = false;
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                CampaignEx campaignEx = ((MBridgeBaseView) mBridgeVideoView).b;
                if (campaignEx != null) {
                    campaignEx.setTemplateRenderSucc(mBridgeVideoView.w0);
                }
                MBridgeVideoView.this.E = this.b.j();
                MBridgeVideoView.this.F = this.b.e();
            }
        }

        public l(ViewGroup viewGroup, com.mbridge.msdk.video.dynview.c cVar) {
            this.a = viewGroup;
            this.b = cVar;
        }

        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            o0.b("MBridgeBaseView", "errorMsg：" + aVar.c());
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBridgeVideoView.this.A0 <= 0) {
                MBridgeVideoView.this.showRewardPopView();
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                mBridgeVideoView.removeCallbacks(mBridgeVideoView.Q0);
            } else {
                MBridgeVideoView.W(MBridgeVideoView.this);
                MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                mBridgeVideoView2.postDelayed(mBridgeVideoView2.Q0, 1000L);
            }
        }
    }

    public class n implements PlayerView.OnPlayerViewVisibleListener {
        public n() {
        }

        public void playerViewVisibleCallback() {
            if (MBridgeVideoView.this.w) {
                return;
            }
            MBridgeVideoView.this.w = true;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            if (((MBridgeBaseView) mBridgeVideoView).notifyListener == null || mBridgeVideoView.v == null) {
                return;
            }
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            ((MBridgeBaseView) mBridgeVideoView2).notifyListener.a(20, mBridgeVideoView2.v);
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((MBridgeBaseView) MBridgeVideoView.this).notifyListener != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ((MBridgeBaseView) MBridgeVideoView.this).b.setClickTempSource(1);
                ((MBridgeBaseView) MBridgeVideoView.this).b.setTriggerClickSource(2);
                ((MBridgeBaseView) MBridgeVideoView.this).notifyListener.a(1, jSONObject);
            }
            if (MBridgeVideoView.this.j0 != null) {
                try {
                    MBridgeVideoView.this.j0.adUserInteraction(InteractionType.CLICK);
                    o0.a("omsdk", "play video view:  click");
                } catch (Exception e2) {
                    o0.b("omsdk", e2.getMessage());
                }
            }
            MBridgeVideoView.this.setCTALayoutVisibleOrGone();
        }
    }

    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((MBridgeBaseView) MBridgeVideoView.this).b.setClickTempSource(1);
            ((MBridgeBaseView) MBridgeVideoView.this).b.setTriggerClickSource(2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_player_click", ((MBridgeBaseView) MBridgeVideoView.this).b);
            if (((MBridgeBaseView) MBridgeVideoView.this).notifyListener != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ((MBridgeBaseView) MBridgeVideoView.this).notifyListener.a(1, jSONObject);
            }
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            Integer num = 2;
            PlayerView playerView = MBridgeVideoView.this.mPlayerView;
            if (playerView != null) {
                eVar.a("mute_state", Boolean.valueOf(playerView.isSilent()));
                if (MBridgeVideoView.this.mPlayerView.isSilent()) {
                    num = 1;
                }
            }
            if (num.intValue() == 1) {
                MBridgeVideoView.this.mMuteSwitch = 2;
            } else {
                MBridgeVideoView.this.mMuteSwitch = 1;
            }
            com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) MBridgeVideoView.this).notifyListener;
            if (aVar != null) {
                aVar.a(5, num);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_sound_click", ((MBridgeBaseView) MBridgeVideoView.this).b, eVar);
        }
    }

    public class r implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(com.safedk.android.analytics.brandsafety.c.e, 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000148", ((MBridgeBaseView) MBridgeVideoView.this).b, eVar);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
            if (!MBridgeVideoView.this.g0) {
                CampaignEx campaignEx = ((MBridgeBaseView) MBridgeVideoView.this).b;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || ((MBridgeBaseView) MBridgeVideoView.this).b.getRewardTemplateMode().f() != 5002010 || !MBridgeVideoView.this.s0) {
                    MBridgeVideoView.this.y();
                    return;
                }
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                if (((MBridgeBaseView) mBridgeVideoView).notifyListener != null) {
                    mBridgeVideoView.L0 = true;
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    ((MBridgeBaseView) mBridgeVideoView2).notifyListener.a(2, mBridgeVideoView2.c(mBridgeVideoView2.s0));
                    return;
                }
                return;
            }
            MBridgeVideoView.this.v0 = true;
            CampaignEx campaignEx2 = ((MBridgeBaseView) MBridgeVideoView.this).b;
            if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && ((MBridgeBaseView) MBridgeVideoView.this).b.getRewardTemplateMode().f() == 5002010 && MBridgeVideoView.this.s0) {
                MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                if (((MBridgeBaseView) mBridgeVideoView3).notifyListener != null) {
                    mBridgeVideoView3.L0 = true;
                    MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                    ((MBridgeBaseView) mBridgeVideoView4).notifyListener.a(2, mBridgeVideoView4.c(mBridgeVideoView4.s0));
                    return;
                }
                return;
            }
            if (MBridgeVideoView.this.r0) {
                MBridgeVideoView.this.y();
                return;
            }
            com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) MBridgeVideoView.this).notifyListener;
            if (aVar != null) {
                aVar.a(123, ShapeEntity.ShapeArgs.DEFAULT_D);
            }
        }

        public r() {
        }
    }

    public class s implements com.mbridge.msdk.widget.dialog.b {
        public void c() {
        }

        public s() {
        }

        public void a() {
            MBridgeVideoView.this.I = false;
            MBridgeVideoView.this.q0 = true;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.I);
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(((MBridgeBaseView) mBridgeVideoView2).a, ((MBridgeBaseView) mBridgeVideoView2).b, mBridgeVideoView2.k0, MBridgeVideoView.this.Q, 1, 1, 1);
            if (MBridgeVideoView.this.g0 && MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                if (((MBridgeBaseView) mBridgeVideoView3).notifyListener != null) {
                    mBridgeVideoView3.L0 = true;
                    MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                    ((MBridgeBaseView) mBridgeVideoView4).notifyListener.a(2, mBridgeVideoView4.c(mBridgeVideoView4.s0));
                    return;
                }
                return;
            }
            if (MBridgeVideoView.this.g0 && MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.I) {
                MBridgeVideoView.this.p();
                return;
            }
            MBridgeVideoView mBridgeVideoView5 = MBridgeVideoView.this;
            if (((MBridgeBaseView) mBridgeVideoView5).notifyListener != null) {
                mBridgeVideoView5.L0 = true;
                ((MBridgeBaseView) MBridgeVideoView.this).notifyListener.a(2, ShapeEntity.ShapeArgs.DEFAULT_D);
            }
        }

        public void b() {
            MBridgeVideoView.this.I = false;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.I);
            if (MBridgeVideoView.this.g0 && (MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.I || MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.H)) {
                MBridgeVideoView.this.p0 = true;
                com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) MBridgeVideoView.this).notifyListener;
                if (aVar != null) {
                    aVar.a(124, ShapeEntity.ShapeArgs.DEFAULT_D);
                }
                MBridgeVideoView.this.u0 = true;
                MBridgeVideoView.this.gonePlayingCloseView();
            }
            MBridgeVideoView.this.p();
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(((MBridgeBaseView) mBridgeVideoView2).a, ((MBridgeBaseView) mBridgeVideoView2).b, mBridgeVideoView2.k0, MBridgeVideoView.this.Q, 1, 0, 1);
        }
    }

    public class t implements com.mbridge.msdk.foundation.feedback.a {
        public void a() {
            MBridgeVideoView.this.o();
        }

        public t() {
        }

        public void a(String str) {
            MBridgeVideoView.this.p();
        }

        public void close() {
            MBridgeVideoView.this.p();
        }
    }

    public interface u {
        void a();
    }

    public static class v {
        public int a;
        public int b;
        public boolean c;

        public String toString() {
            return "ProgressData{curPlayPosition=" + this.a + ", allDuration=" + this.b + '}';
        }
    }

    public static final class w extends DefaultVideoPlayerStatusListener {
        private MBridgeVideoView a;
        private int b;
        private int c;
        private int d;
        private boolean e;
        private MediaEvents f;
        private boolean k;
        private String l;
        private CampaignEx m;
        private int n;
        private int o;
        private v g = new v();
        private boolean h = false;
        private boolean i = false;
        private boolean j = false;
        private boolean p = false;

        public int b() {
            return this.d;
        }

        public void d() {
            this.a = null;
            boolean unused = MBridgeVideoView.W0 = false;
        }

        private void c() {
            int i;
            CampaignEx campaignEx;
            String str;
            if (!q0.a().a("h_c_r_w_p_c", false) || (i = this.n) == 100 || this.o != 0 || this.p || i == 0 || (campaignEx = this.m) == null) {
                return;
            }
            try {
                if (campaignEx.getAdType() == 94 || this.m.getAdType() == 287) {
                    str = this.m.getRequestId() + this.m.getId() + this.m.getVideoUrlEncode();
                } else {
                    str = this.m.getId() + this.m.getVideoUrlEncode() + this.m.getBidToken();
                }
                com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.l, str);
                if (aVarA != null) {
                    aVarA.v();
                    this.p = true;
                    if (MBridgeConstans.DEBUG) {
                        o0.b("DefaultVideoPlayerStatusListener", "CDRate is : 0  and start download when player create!");
                    }
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("DefaultVideoPlayerStatusListener", e.getMessage());
                }
            }
        }

        private void e() {
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mBridgeVideoView.m.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 25.0f);
                this.a.m.setLayoutParams(layoutParams);
            }
            int iA = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 5.0f);
            this.a.m.setPadding(iA, 0, iA, 0);
        }

        public void a(CampaignEx campaignEx) {
            this.m = campaignEx;
        }

        public void b(int i, int i2) {
            this.n = i;
            this.o = i2;
            c();
        }

        public void onBufferingTimeOut(String str) {
            try {
                ((MBridgeBaseView) this.a).notifyListener.a(13, ShapeEntity.ShapeArgs.DEFAULT_D);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void onPlayError(String str) {
            o0.b("DefaultVideoPlayerStatusListener", "errorStr" + str);
            super.onPlayError(str);
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null) {
                ((MBridgeBaseView) mBridgeVideoView).notifyListener.a(12, str);
            }
        }

        public void onPlayStarted(int i) {
            PlayerView playerView;
            CampaignEx campaignEx;
            super.onPlayStarted(i);
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.g();
            }
            if (!this.e) {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (mBridgeVideoView2 != null) {
                    mBridgeVideoView2.A = true;
                    ((MBridgeBaseView) this.a).notifyListener.a(10, this.g);
                }
                this.e = true;
            }
            this.d = i;
            CampaignEx campaignEx2 = this.m;
            if (campaignEx2 != null) {
                int videoCompleteTime = campaignEx2.getVideoCompleteTime();
                if (videoCompleteTime <= 0) {
                    videoCompleteTime = i;
                }
                if (this.m.isDynamicView()) {
                    b(videoCompleteTime);
                } else {
                    a(videoCompleteTime);
                }
            }
            MBridgeVideoView mBridgeVideoView3 = this.a;
            if (mBridgeVideoView3 != null && mBridgeVideoView3.q != null) {
                this.a.q.setMax(i);
            }
            MBridgeVideoView mBridgeVideoView4 = this.a;
            if (mBridgeVideoView4 != null && mBridgeVideoView4.o != null && (campaignEx = this.m) != null && campaignEx.getAdSpaceT() == 2) {
                this.a.o.setVisibility(0);
            }
            MBridgeVideoView mBridgeVideoView5 = this.a;
            if (mBridgeVideoView5 != null && mBridgeVideoView5.m != null && this.a.m.getVisibility() == 0) {
                this.a.f();
            }
            boolean unused = MBridgeVideoView.W0 = false;
            if (this.a != null && this.m.isDynamicView()) {
                if (this.a.F != -5) {
                    if (this.a.F == 0) {
                        this.a.setCTALayoutVisibleOrGone();
                    }
                } else if (this.a.E == 0) {
                    this.a.setCTALayoutVisibleOrGone();
                }
            }
            MBridgeVideoView mBridgeVideoView6 = this.a;
            if (mBridgeVideoView6 != null) {
                mBridgeVideoView6.showMoreOfferInPlayTemplate();
                this.a.showBaitClickView();
                this.a.q();
            }
            if (this.f != null) {
                float volume = 0.0f;
                try {
                    MBridgeVideoView mBridgeVideoView7 = this.a;
                    if (mBridgeVideoView7 != null && (playerView = mBridgeVideoView7.mPlayerView) != null) {
                        volume = playerView.getVolume();
                    }
                    this.f.start(i, volume);
                    o0.a("omsdk", "play video view:  videoEvents.start");
                } catch (Exception e) {
                    o0.b("omsdk", e.getMessage());
                }
            }
        }

        public w(MBridgeVideoView mBridgeVideoView) {
            this.a = mBridgeVideoView;
            if (mBridgeVideoView != null) {
                this.l = mBridgeVideoView.getUnitId();
                this.m = mBridgeVideoView.getCampaign();
            }
        }

        public void a(boolean z) {
            this.k = z;
        }

        public void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                MediaEvents mediaEvents = this.f;
                if (mediaEvents != null) {
                    mediaEvents.bufferFinish();
                    o0.a("omsdk", "play:  videoEvents.bufferFinish()");
                }
                ((MBridgeBaseView) this.a).notifyListener.a(14, ShapeEntity.ShapeArgs.DEFAULT_D);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                if (this.f != null) {
                    o0.a("omsdk", "play:  videoEvents.bufferStart()");
                    this.f.bufferStart();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void onPlayCompleted() {
            MBridgeVideoView mBridgeVideoView;
            super.onPlayCompleted();
            this.a.s0 = true;
            CampaignEx campaignEx = this.m;
            if (campaignEx != null) {
                if (this.k && campaignEx.getRewardTemplateMode() != null && this.m.getRewardTemplateMode().f() == 5002010) {
                    this.a.m.setText("0");
                } else {
                    this.a.m.setText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                }
                this.m.setVideoPlayProgress(100);
                if (this.m.getAdSpaceT() == 2) {
                    this.a.n.setVisibility(4);
                    if (this.a.r != null) {
                        this.a.r.setClickable(false);
                    }
                    SoundImageView soundImageView = this.a.mSoundImageView;
                    if (soundImageView != null) {
                        soundImageView.setClickable(false);
                    }
                }
            } else {
                this.a.m.setText("0");
            }
            MediaEvents mediaEvents = this.f;
            if (mediaEvents != null) {
                mediaEvents.complete();
                o0.a("omsdk", "play:  videoEvents.complete()");
            }
            this.a.mPlayerView.setClickable(false);
            String strC = this.a.c(true);
            CampaignEx campaignEx2 = this.m;
            if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && this.m.getRewardTemplateMode().f() == 5002010) {
                this.a.x();
            }
            CampaignEx campaignEx3 = this.m;
            if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (mBridgeVideoView = this.a) != null && mBridgeVideoView.x != null) {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (mBridgeVideoView2.mCampaignSize > mBridgeVideoView2.mCurrPlayNum) {
                    HashMap map = new HashMap();
                    map.put("position", Integer.valueOf(this.a.mCurrPlayNum));
                    int i = this.a.mMuteSwitch;
                    if (i != 0) {
                        map.put("mute", Integer.valueOf(i));
                    }
                    this.a.x.a(map);
                    return;
                }
            }
            MBridgeVideoView mBridgeVideoView3 = this.a;
            if (mBridgeVideoView3 != null) {
                ((MBridgeBaseView) mBridgeVideoView3).notifyListener.a(121, ShapeEntity.ShapeArgs.DEFAULT_D);
                ((MBridgeBaseView) this.a).notifyListener.a(11, strC);
            }
            int i2 = this.c;
            this.b = i2;
            this.a.mCurrentPlayProgressTime = i2;
            boolean unused = MBridgeVideoView.W0 = true;
        }

        public void onPlayProgress(int i, int i2) {
            CampaignEx campaignEx;
            super.onPlayProgress(i, i2);
            if (MBridgeVideoView.X0 == 0) {
                long unused = MBridgeVideoView.X0 = System.currentTimeMillis();
            }
            if (!this.a.M0 && this.a.y != null) {
                this.a.M0 = true;
                this.a.y.a();
            }
            if (((MBridgeBaseView) this.a).e) {
                int videoCompleteTime = 0;
                CampaignEx campaignEx2 = this.m;
                if (campaignEx2 != null) {
                    videoCompleteTime = campaignEx2.getVideoCompleteTime();
                    if (videoCompleteTime <= 0) {
                        videoCompleteTime = i2;
                    }
                    com.mbridge.msdk.foundation.feedback.b.b().b(this.m.getCampaignUnitId() + "_1", i);
                }
                CampaignEx campaignEx3 = this.m;
                if (campaignEx3 != null && campaignEx3.isDynamicView() && this.m.getDynamicTempCode() == 5) {
                    try {
                        b(videoCompleteTime, this.a.z, i);
                    } catch (Exception e) {
                        o0.b("DefaultVideoPlayerStatusListener", e.getMessage());
                    }
                } else {
                    a(videoCompleteTime, i2, i);
                    this.g.a = i;
                }
            }
            this.c = i2;
            v vVar = this.g;
            vVar.b = i2;
            vVar.c = this.a.u0;
            this.b = i;
            if (this.a.s != null) {
                this.a.s.setTag(ShapeEntity.ShapeArgs.DEFAULT_D + this.b);
            }
            MBridgeVideoView mBridgeVideoView = this.a;
            mBridgeVideoView.mCurrentPlayProgressTime = i;
            ((MBridgeBaseView) mBridgeVideoView).notifyListener.a(15, this.g);
            MediaEvents mediaEvents = this.f;
            if (mediaEvents != null) {
                int i3 = (i * 100) / i2;
                int i4 = ((i + 1) * 100) / i2;
                if (i3 <= 25 && 25 < i4 && !this.h) {
                    this.h = true;
                    mediaEvents.firstQuartile();
                    o0.a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i3 <= 50 && 50 < i4 && !this.i) {
                    this.i = true;
                    mediaEvents.midpoint();
                    o0.a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i3 <= 75 && 75 < i4 && !this.j) {
                    this.j = true;
                    mediaEvents.thirdQuartile();
                    o0.a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            if (this.a.g0 && !this.a.o0 && this.a.l0 == com.mbridge.msdk.foundation.same.a.I) {
                this.a.y();
            }
            try {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (mBridgeVideoView2 != null && mBridgeVideoView2.t != null) {
                    int i5 = (i * 100) / i2;
                    this.a.t.setProgress(i5, this.a.mCurrPlayNum - 1);
                    this.m.setVideoPlayProgress(i5);
                }
                MBridgeVideoView mBridgeVideoView3 = this.a;
                if (mBridgeVideoView3 != null) {
                    int i6 = mBridgeVideoView3.F != -5 ? this.a.F : this.a.E;
                    if (i6 != -1 && i == i6 && (campaignEx = ((MBridgeBaseView) this.a).b) != null && campaignEx.isDynamicView()) {
                        this.a.setCTALayoutVisibleOrGone();
                    }
                }
            } catch (Throwable th) {
                o0.b("DefaultVideoPlayerStatusListener", th.getMessage());
            }
            a(i, i2);
        }

        public void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        public void a(String str) {
            this.l = str;
        }

        private void b(int i) {
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView == null || mBridgeVideoView.m == null) {
                return;
            }
            String str = "mbridge_reward_video_time_count_num_bg";
            if (this.m.getDynamicTempCode() == 5) {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (mBridgeVideoView2.mCurrPlayNum > 1 && i <= 0) {
                    mBridgeVideoView2.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                    e();
                    return;
                }
            }
            if (i <= 0) {
                str = "mbridge_reward_shape_progress";
            } else if (!this.k || this.m.getDynamicTempCode() == 5) {
                e();
            }
            CampaignEx campaignEx = this.m;
            if (campaignEx != null && campaignEx.getUseSkipTime() == 1 && this.k) {
                e();
            }
            this.a.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "drawable"));
        }

        public int a() {
            return this.b;
        }

        private void a(int i) {
            if (i > 0) {
                this.a.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 30.0f));
                int iA = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 5.0f);
                layoutParams.addRule(1, g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_native_endcard_feed_btn", "id"));
                layoutParams.setMargins(iA, 0, 0, 0);
                this.a.m.setPadding(iA, 0, iA, 0);
                this.a.m.setLayoutParams(layoutParams);
                return;
            }
            this.a.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_shape_progress", "drawable"));
        }

        private void a(int i, int i2) {
            int i3;
            String str;
            int i4 = this.n;
            if (i4 == 100 || this.p || i4 == 0) {
                return;
            }
            if (this.o > i4) {
                this.o = i4 / 2;
            }
            int i5 = this.o;
            if (i5 < 0 || i < (i3 = (i2 * i5) / 100)) {
                return;
            }
            if (this.m.getAdType() != 94 && this.m.getAdType() != 287) {
                str = this.m.getId() + this.m.getVideoUrlEncode() + this.m.getBidToken();
            } else {
                str = this.m.getRequestId() + this.m.getId() + this.m.getVideoUrlEncode();
            }
            com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.l, str);
            if (aVarA != null) {
                aVarA.v();
                this.p = true;
                o0.b("DefaultVideoPlayerStatusListener", "CDRate is : " + i3 + " and start download !");
            }
        }

        private void b(int i, int i2, int i3) {
            int i4;
            StringBuilder sb;
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView == null) {
                return;
            }
            String string = (String) mBridgeVideoView.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
            String str = (String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left", "string"));
            if (i >= 0) {
                if (this.m.getUseSkipTime() == 1) {
                    int iMin = Math.min(this.a.L, i);
                    if (iMin >= i || iMin <= 0) {
                        i4 = i - i3;
                        if (this.k) {
                            if (i4 <= 0) {
                                this.a.m.setVisibility(4);
                            } else {
                                str = (String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                            }
                        }
                    } else {
                        i4 = iMin - i3;
                        if (i4 <= 0) {
                            i4 = i - i3;
                            if (this.k) {
                                this.a.m.setVisibility(4);
                            }
                        } else {
                            str = (String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                        }
                    }
                } else {
                    i4 = i - i3;
                }
                if (i4 > 0) {
                    string = i4 + str;
                }
            } else {
                i4 = i2 - i3;
                if (i4 > 0) {
                    if (i <= 0) {
                        sb = new StringBuilder();
                        sb.append(i4);
                        sb.append(ShapeEntity.ShapeArgs.DEFAULT_D);
                    } else {
                        sb = new StringBuilder();
                        sb.append(i4);
                        sb.append(str);
                    }
                    string = sb.toString();
                } else if (i <= 0) {
                    string = "0";
                }
            }
            this.g.a = i3;
            this.a.m.setText(string);
            if (this.a.q != null && this.a.q.getVisibility() == 0) {
                this.a.q.setProgress(i3);
            }
            if (i4 >= this.a.C0 || this.a.E0 == null || !this.a.J) {
                return;
            }
            this.a.E0.onTimeLessThanReduce(i4);
        }

        private void a(int i, int i2, int i3) {
            StringBuilder sb;
            String str;
            String string;
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView == null) {
                return;
            }
            int i4 = 0;
            if (this.k) {
                string = String.format("%s", Integer.valueOf(i2 - i3));
            } else {
                if (i > i2) {
                    i = i2;
                }
                int i5 = i <= 0 ? i2 - i3 : i - i3;
                if (i5 <= 0) {
                    string = i <= 0 ? "0" : (String) mBridgeVideoView.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                } else {
                    if (i <= 0) {
                        sb = new StringBuilder();
                        sb.append(i5);
                        str = ShapeEntity.ShapeArgs.DEFAULT_D;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i5);
                        str = (String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left", "string"));
                    }
                    sb.append(str);
                    string = sb.toString();
                    i4 = i5;
                }
                if (i4 < this.a.C0 && this.a.E0 != null && this.a.J) {
                    this.a.E0.onTimeLessThanReduce(i4);
                }
            }
            CampaignEx campaignEx = this.m;
            if (campaignEx != null && campaignEx.getUseSkipTime() == 1) {
                int iMin = Math.min(this.a.L, i2);
                if (iMin >= i || iMin < 0) {
                    int i6 = i - i3;
                    if (this.k) {
                        if (i6 > 0) {
                            string = i6 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (i6 == 0) {
                            this.a.m.setVisibility(4);
                        }
                    }
                } else {
                    int i7 = iMin - i3;
                    if (i7 > 0) {
                        string = i7 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                    } else if (this.k && i7 == 0) {
                        this.a.m.setVisibility(4);
                    }
                }
            }
            this.a.m.setText(string);
            if (this.a.q == null || this.a.q.getVisibility() != 0) {
                return;
            }
            this.a.q.setProgress(i3);
        }
    }

    public MBridgeVideoView(Context context) {
        super(context);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.w = false;
        this.z = 0;
        this.H = false;
        this.I = false;
        this.J = false;
        this.Q = ShapeEntity.ShapeArgs.DEFAULT_D;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.g0 = false;
        this.h0 = 2;
        this.o0 = false;
        this.p0 = false;
        this.q0 = false;
        this.r0 = true;
        this.s0 = false;
        this.t0 = false;
        this.u0 = false;
        this.v0 = false;
        this.w0 = false;
        this.z0 = 0;
        this.A0 = 5;
        this.B0 = 5;
        this.C0 = 5;
        this.F0 = false;
        this.J0 = false;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        this.N0 = new w(this);
        this.O0 = false;
        this.P0 = new k();
        this.Q0 = new m();
    }

    private int getVideoAllDuration() {
        try {
            w wVar = this.N0;
            int iB = wVar != null ? wVar.b() : 0;
            return iB == 0 ? ((MBridgeBaseView) this).b.getVideoLength() : iB;
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getVideoCompleteTime() {
        int videoCompleteTime = 0;
        try {
            int videoAllDuration = getVideoAllDuration();
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx == null) {
                return videoAllDuration;
            }
            videoCompleteTime = campaignEx.getVideoCompleteTime();
            if (((MBridgeBaseView) this).b.getDynamicTempCode() != 5 && videoCompleteTime > videoAllDuration) {
                videoCompleteTime = videoAllDuration;
            }
            if (videoCompleteTime <= 0) {
                return videoAllDuration;
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage());
        }
        return videoCompleteTime;
    }

    private void t() {
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void alertWebViewShowed() {
        this.I = true;
        setShowingAlertViewCover(true);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void closeVideoOperate(int i2, int i3) {
        if (i2 == 1) {
            this.v0 = true;
            if (getVisibility() == 0) {
                y();
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(com.safedk.android.analytics.brandsafety.c.e, 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000148", ((MBridgeBaseView) this).b, eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", ((MBridgeBaseView) this).b);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
        if (i3 == 1) {
            gonePlayingCloseView();
        } else if (i3 == 2) {
            if (this.u0 && getVisibility() == 0) {
                return;
            }
            x();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public void init(Context context) {
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void notifyCloseBtn(int i2) {
        if (i2 == 0) {
            this.b0 = true;
            this.d0 = false;
        } else if (i2 == 1) {
            this.c0 = true;
        }
    }

    public void notifyVideoClose() {
        this.L0 = true;
        ((MBridgeBaseView) this).notifyListener.a(2, ShapeEntity.ShapeArgs.DEFAULT_D);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setDialogRole(int i2) {
        this.r0 = i2 == 1;
        o0.b("MBridgeBaseView", i2 + " " + this.r0);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i2, int i3) {
        soundOperate(i2, i3, "2");
    }

    public static /* synthetic */ int W(MBridgeVideoView mBridgeVideoView) {
        int i2 = mBridgeVideoView.A0;
        mBridgeVideoView.A0 = i2 - 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        w wVar;
        RelativeLayout relativeLayout;
        try {
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || ((MBridgeBaseView) this).b.getRewardTemplateMode().f() != 5002010 || (relativeLayout = this.I0) == null || relativeLayout.getVisibility() == 0) {
                if (!this.U) {
                    boolean zPlayVideo = this.mPlayerView.playVideo();
                    CampaignEx campaignEx2 = ((MBridgeBaseView) this).b;
                    if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() != 2 && !zPlayVideo && (wVar = this.N0) != null) {
                        wVar.onPlayError("play video failed");
                    }
                    this.U = true;
                    return;
                }
                MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
                if (mBAcquireRewardPopView != null && this.J) {
                    mBAcquireRewardPopView.onResume();
                }
                if (this.J) {
                    return;
                }
                if (!com.mbridge.msdk.util.b.a()) {
                    w();
                } else {
                    if (this.F0 || this.I) {
                        return;
                    }
                    this.mPlayerView.setIsCovered(false);
                    w();
                }
            }
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage(), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        String strE;
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.H) {
            return;
        }
        if (!TextUtils.isEmpty(((MBridgeBaseView) this).b.getMof_template_url())) {
            strE = ((MBridgeBaseView) this).b.getMof_template_url();
        } else if (((MBridgeBaseView) this).b.getRewardTemplateMode() == null) {
            return;
        } else {
            strE = ((MBridgeBaseView) this).b.getRewardTemplateMode().e();
        }
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        try {
            String strA = z0.a(strE, "guideShow");
            String strA2 = z0.a(strE, "guideDelay");
            String strA3 = z0.a(strE, "guideTime");
            String strA4 = z0.a(strE, "guideRewardTime");
            if (!TextUtils.isEmpty(strA)) {
                this.z0 = Integer.parseInt(strA);
            }
            if (!TextUtils.isEmpty(strA2)) {
                int i2 = Integer.parseInt(strA2);
                this.A0 = i2;
                if (i2 > 10 || i2 < 3) {
                    this.A0 = 5;
                }
            }
            if (!TextUtils.isEmpty(strA3)) {
                int i3 = Integer.parseInt(strA3);
                this.B0 = i3;
                if (i3 > 10 || i3 < 3) {
                    this.B0 = 5;
                }
            }
            if (!TextUtils.isEmpty(strA4)) {
                int i4 = Integer.parseInt(strA4);
                this.C0 = i4;
                if (i4 > 10 || i4 < 5) {
                    this.C0 = 5;
                }
            }
            int i5 = this.z0;
            if (i5 > 0 && i5 <= 2) {
                int videoCompleteTime = getVideoCompleteTime();
                if (videoCompleteTime == 0 || videoCompleteTime > this.A0) {
                    int i6 = videoCompleteTime - this.A0;
                    if (i6 >= 0 && this.C0 > i6) {
                        this.C0 = i6;
                    }
                    int videoAllDuration = getVideoAllDuration();
                    if (this.C0 >= videoAllDuration) {
                        this.C0 = videoAllDuration - this.A0;
                    }
                    if (this.A0 >= videoAllDuration) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(((MBridgeBaseView) this).b.getAppName());
                    com.mbridge.msdk.setting.g gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
                    this.D0 = new AcquireRewardPopViewParameters.Builder(ShapeEntity.ShapeArgs.DEFAULT_D, this.Q, this.z0, gVarB != null ? gVarB.k() : "US").setAutoDismissTime(this.B0).setReduceTime(this.C0).setBehaviourListener(new j()).setRightAnswerList(arrayList).build();
                    postDelayed(this.Q0, 1000L);
                }
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage());
        }
    }

    private void r() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || campaignEx.getAdSpaceT() != 2 || this.tvFlag == null) {
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            this.tvFlag.setText("AD");
        } else {
            this.tvFlag.setText("广告");
        }
    }

    private void s() {
        int iF;
        int iB;
        float fG = t0.g(((MBridgeBaseView) this).a);
        float f2 = t0.f(((MBridgeBaseView) this).a);
        double d2 = this.R;
        if (d2 > 0.0d) {
            double d3 = this.S;
            if (d3 > 0.0d && fG > 0.0f && f2 > 0.0f) {
                double d4 = d2 / d3;
                double d5 = fG / f2;
                o0.c("MBridgeBaseView", "videoWHDivide:" + d4 + "  screenWHDivide:" + d5);
                double dA = t0.a(Double.valueOf(d4));
                double dA2 = t0.a(Double.valueOf(d5));
                o0.c("MBridgeBaseView", "videoWHDivideFinal:" + dA + "  screenWHDivideFinal:" + dA2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
                if (dA > dA2) {
                    double d6 = (((double) fG) * this.S) / this.R;
                    layoutParams.width = -1;
                    layoutParams.height = (int) d6;
                    layoutParams.gravity = 17;
                } else if (dA < dA2) {
                    layoutParams.width = (int) (((double) f2) * d4);
                    layoutParams.height = -1;
                    layoutParams.gravity = 17;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                }
                try {
                    CampaignEx campaignEx = ((MBridgeBaseView) this).b;
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        if (((MBridgeBaseView) this).b.getRewardTemplateMode() != null) {
                            iF = ((MBridgeBaseView) this).b.getRewardTemplateMode().f();
                            iB = ((MBridgeBaseView) this).b.getRewardTemplateMode().b();
                        } else {
                            iF = 904;
                            iB = ((MBridgeBaseView) this).a.getResources().getConfiguration().orientation;
                        }
                        if (iF == 102 || iF == 202) {
                            if (iB == 1) {
                                layoutParams.width = -1;
                                layoutParams.gravity = 17;
                                layoutParams.height = (int) (this.S / (this.R / ((double) fG)));
                            } else {
                                layoutParams.height = -1;
                                layoutParams.gravity = 17;
                                layoutParams.width = (int) (((double) f2) * d4);
                            }
                        }
                        if (iF == 202 && !TextUtils.isEmpty(((MBridgeBaseView) this).b.getImageUrl())) {
                            setBlurBackgroundImage(((MBridgeBaseView) this).b.getImageUrl());
                        }
                        if (iF == 302 || iF == 802 || iF == 5002010) {
                            double d7 = this.R;
                            double d8 = this.S;
                            if (d7 / d8 > 1.0d) {
                                layoutParams.width = -1;
                                layoutParams.height = (int) ((d8 * ((double) fG)) / d7);
                            } else {
                                int iA = t0.a(getContext(), 220.0f);
                                layoutParams.width = (int) ((this.R * ((double) iA)) / this.S);
                                layoutParams.height = iA;
                            }
                        }
                    }
                } catch (Throwable th) {
                    o0.b("MBridgeBaseView", th.getMessage());
                }
                this.mPlayerView.setLayoutParams(layoutParams);
                setMatchParent();
                return;
            }
        }
        v();
    }

    private void setPlayerViewRadius(int i2) {
        if (i2 > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(t0.a(getContext(), i2));
            gradientDrawable.setColor(-1);
            gradientDrawable.setStroke(1, 0);
            setBackground(gradientDrawable);
            this.mPlayerView.setBackground(gradientDrawable);
            setClipToOutline(true);
            this.mPlayerView.setClipToOutline(true);
        }
    }

    private void u() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null) {
            return;
        }
        if (campaignEx.getAdSpaceT() == 2) {
            t();
        } else {
            s();
        }
    }

    private void v() {
        try {
            setLayoutParam(0, 0, -1, -1);
            if (isLandscape() || !((MBridgeBaseView) this).e) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
            int iG = t0.g(((MBridgeBaseView) this).a);
            layoutParams.width = -1;
            layoutParams.height = (iG * 9) / 16;
            layoutParams.gravity = 17;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void w() {
        if (this.s0) {
            if (!this.t0) {
                this.mPlayerView.seekToEndFrame();
            }
            this.t0 = true;
        } else {
            this.mPlayerView.onResume();
        }
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || campaignEx.isRewardPopViewShowed) {
            return;
        }
        post(this.Q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (!((MBridgeBaseView) this).e || this.n.getVisibility() == 0) {
            return;
        }
        if (!((MBridgeBaseView) this).h || this.A) {
            this.n.setVisibility(0);
        }
        this.a0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        int i2;
        com.mbridge.msdk.video.module.listener.a aVar;
        boolean z;
        try {
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && ((MBridgeBaseView) this).b.getRewardTemplateMode().f() == 5002010 && this.L0 && !(z = this.s0)) {
                com.mbridge.msdk.video.module.listener.a aVar2 = ((MBridgeBaseView) this).notifyListener;
                if (aVar2 != null) {
                    this.L0 = true;
                    aVar2.a(2, c(z));
                    return;
                }
                return;
            }
            if (!this.g0 || ((i2 = this.l0) != com.mbridge.msdk.foundation.same.a.H && i2 != com.mbridge.msdk.foundation.same.a.I)) {
                CampaignEx campaignEx2 = ((MBridgeBaseView) this).b;
                if (campaignEx2 == null || campaignEx2.getAdSpaceT() == 2) {
                    com.mbridge.msdk.video.module.listener.a aVar3 = ((MBridgeBaseView) this).notifyListener;
                    if (aVar3 != null) {
                        this.L0 = true;
                        aVar3.a(2, ShapeEntity.ShapeArgs.DEFAULT_D);
                        return;
                    }
                    return;
                }
                boolean zM = m();
                if (zM && this.N == 1 && !this.e0) {
                    o();
                    com.mbridge.msdk.video.module.listener.a aVar4 = ((MBridgeBaseView) this).notifyListener;
                    if (aVar4 != null) {
                        aVar4.a(8, ShapeEntity.ShapeArgs.DEFAULT_D);
                        return;
                    }
                    return;
                }
                if (((MBridgeBaseView) this).notifyListener != null) {
                    this.L0 = true;
                    if (((MBridgeBaseView) this).b.getAdType() == 94 && !zM) {
                        ((MBridgeBaseView) this).notifyListener.a(17, ShapeEntity.ShapeArgs.DEFAULT_D);
                    }
                    ((MBridgeBaseView) this).notifyListener.a(2, c(!zM));
                    return;
                }
                return;
            }
            if (this.o0) {
                if (i2 != com.mbridge.msdk.foundation.same.a.I || (aVar = ((MBridgeBaseView) this).notifyListener) == null) {
                    return;
                }
                this.L0 = true;
                aVar.a(2, c(this.s0));
                return;
            }
            if (i2 == com.mbridge.msdk.foundation.same.a.I && this.v0) {
                com.mbridge.msdk.video.module.listener.a aVar5 = ((MBridgeBaseView) this).notifyListener;
                if (aVar5 != null) {
                    this.L0 = true;
                    aVar5.a(2, c(this.s0));
                    return;
                }
                return;
            }
            if (this.r0) {
                int curPosition = this.mPlayerView.getCurPosition() / 1000;
                int videoLength = (int) ((curPosition / (this.mPlayerView.getDuration() == 0 ? ((MBridgeBaseView) this).b.getVideoLength() : this.mPlayerView.getDuration())) * 100.0f);
                if (this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                    o();
                    int i3 = this.m0;
                    if (i3 == com.mbridge.msdk.foundation.same.a.J && videoLength >= this.n0) {
                        com.mbridge.msdk.video.module.listener.a aVar6 = ((MBridgeBaseView) this).notifyListener;
                        if (aVar6 != null) {
                            this.L0 = true;
                            aVar6.a(2, c(this.s0));
                            return;
                        }
                        return;
                    }
                    if (i3 == com.mbridge.msdk.foundation.same.a.K && curPosition >= this.n0) {
                        com.mbridge.msdk.video.module.listener.a aVar7 = ((MBridgeBaseView) this).notifyListener;
                        if (aVar7 != null) {
                            this.L0 = true;
                            aVar7.a(2, c(this.s0));
                            return;
                        }
                        return;
                    }
                    com.mbridge.msdk.video.module.listener.a aVar8 = ((MBridgeBaseView) this).notifyListener;
                    if (aVar8 != null) {
                        aVar8.a(8, ShapeEntity.ShapeArgs.DEFAULT_D);
                    }
                }
                if (this.l0 == com.mbridge.msdk.foundation.same.a.I) {
                    int i4 = this.m0;
                    if (i4 == com.mbridge.msdk.foundation.same.a.J && videoLength >= this.n0) {
                        o();
                        com.mbridge.msdk.video.module.listener.a aVar9 = ((MBridgeBaseView) this).notifyListener;
                        if (aVar9 != null) {
                            aVar9.a(8, ShapeEntity.ShapeArgs.DEFAULT_D);
                            return;
                        }
                        return;
                    }
                    if (i4 != com.mbridge.msdk.foundation.same.a.K || curPosition < this.n0) {
                        return;
                    }
                    o();
                    com.mbridge.msdk.video.module.listener.a aVar10 = ((MBridgeBaseView) this).notifyListener;
                    if (aVar10 != null) {
                        aVar10.a(8, ShapeEntity.ShapeArgs.DEFAULT_D);
                    }
                }
            }
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    public void addCTAView() {
        if (this.B == null) {
            return;
        }
        if (this.C == null) {
            MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(getContext());
            this.C = mBridgeClickCTAView;
            mBridgeClickCTAView.setCampaign(((MBridgeBaseView) this).b);
            this.C.setUnitId(this.Q);
            com.mbridge.msdk.video.module.listener.a aVar = this.u;
            if (aVar != null) {
                this.C.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.i(aVar));
            }
            this.C.preLoadData(this.D);
        }
        this.B.addView(this.C);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void dismissAllAlert() {
        MBAlertDialog mBAlertDialog = this.O;
        if (mBAlertDialog != null) {
            mBAlertDialog.dismiss();
        }
        com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) this).notifyListener;
        if (aVar != null) {
            aVar.a(125, ShapeEntity.ShapeArgs.DEFAULT_D);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewHeight() {
        return V0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewLeft() {
        return T0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewRadius() {
        return R0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewTop() {
        return S0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewWidth() {
        return U0;
    }

    public int getBufferTimeout() {
        return this.M;
    }

    public int getCloseAlert() {
        return this.N;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public String getCurrentProgress() {
        try {
            int iA = this.N0.a();
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", a(iA, videoLength));
            jSONObject.put("time", iA);
            jSONObject.put(VideoLookHistoryEntry.DURATION, videoLength + ShapeEntity.ShapeArgs.DEFAULT_D);
            return jSONObject.toString();
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage(), th);
            return "{}";
        }
    }

    public int getMute() {
        return this.h0;
    }

    public String getPlayURL() {
        return this.K;
    }

    public String getUnitId() {
        return this.Q;
    }

    public int getVideoSkipTime() {
        return this.L;
    }

    public void gonePlayingCloseView() {
        if (((MBridgeBaseView) this).e && this.n.getVisibility() != 8) {
            this.n.setVisibility(8);
            this.a0 = false;
        }
        i();
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void hideAlertView(int i2) {
        if (this.I) {
            this.I = false;
            this.o0 = true;
            setShowingAlertViewCover(false);
            com.mbridge.msdk.foundation.same.report.j.a(((MBridgeBaseView) this).a, ((MBridgeBaseView) this).b, com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).c(), this.Q, 1, i2, 1);
            if (i2 == 0) {
                p();
                if (this.g0) {
                    int i3 = this.l0;
                    if (i3 == com.mbridge.msdk.foundation.same.a.I || i3 == com.mbridge.msdk.foundation.same.a.H) {
                        this.p0 = true;
                        com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) this).notifyListener;
                        if (aVar != null) {
                            aVar.a(124, ShapeEntity.ShapeArgs.DEFAULT_D);
                        }
                        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
                        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && ((MBridgeBaseView) this).b.getRewardTemplateMode().f() == 5002010) {
                            x();
                            return;
                        } else {
                            this.u0 = true;
                            gonePlayingCloseView();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            this.q0 = true;
            boolean z = this.g0;
            if (z && this.l0 == com.mbridge.msdk.foundation.same.a.I) {
                p();
                return;
            }
            if (z && this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                com.mbridge.msdk.video.module.listener.a aVar2 = ((MBridgeBaseView) this).notifyListener;
                if (aVar2 != null) {
                    this.L0 = true;
                    aVar2.a(2, c(this.s0));
                    return;
                }
                return;
            }
            com.mbridge.msdk.video.module.listener.a aVar3 = ((MBridgeBaseView) this).notifyListener;
            if (aVar3 != null) {
                this.L0 = true;
                aVar3.a(2, ShapeEntity.ShapeArgs.DEFAULT_D);
            }
        }
    }

    public boolean isInstDialogShowing() {
        return this.F0;
    }

    public boolean isMiniCardShowing() {
        return this.W;
    }

    public boolean isRewardPopViewShowing() {
        return this.J;
    }

    public boolean isShowingAlertView() {
        return this.I;
    }

    public boolean isShowingTransparent() {
        return this.e0;
    }

    public void onActivityPause() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onPause();
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage());
        }
    }

    public void onActivityResume() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onResume();
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage());
        }
    }

    public void onActivityStop() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onStop();
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage());
        }
    }

    public void onBackPress() {
        boolean z;
        if (this.W || this.I || this.p0) {
            return;
        }
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && ((MBridgeBaseView) this).b.getRewardTemplateMode().f() == 5002010 && (z = this.s0)) {
            com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) this).notifyListener;
            if (aVar != null) {
                this.L0 = true;
                aVar.a(2, c(z));
                return;
            }
            return;
        }
        if (this.a0) {
            y();
            return;
        }
        boolean z2 = this.b0;
        if (z2 && this.c0) {
            y();
        } else {
            if (z2 || !this.d0) {
                return;
            }
            y();
        }
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.D = bVar;
        if (!((MBridgeBaseView) this).e) {
            com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) this).notifyListener;
            if (aVar != null) {
                aVar.a(12, "MBridgeVideoView initSuccess false");
            }
        } else if (!TextUtils.isEmpty(this.K) && ((MBridgeBaseView) this).b != null) {
            AdSession adSession = this.i0;
            if (adSession != null) {
                adSession.registerAdView(this.mPlayerView);
                SoundImageView soundImageView = this.mSoundImageView;
                if (soundImageView != null) {
                    this.i0.addFriendlyObstruction(soundImageView, FriendlyObstructionPurpose.OTHER, null);
                }
                this.i0.addFriendlyObstruction(this.m, FriendlyObstructionPurpose.OTHER, null);
                this.i0.addFriendlyObstruction(this.n, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            }
            k();
            this.mPlayerView.initBufferIngParam(this.M);
            this.mPlayerView.initVFPData(this.K, ((MBridgeBaseView) this).b.getVideoUrlEncode(), this.N0);
            soundOperate(this.h0, -1, null);
        }
        W0 = false;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressBarOperate(int i2) {
        ProgressBar progressBar;
        if (((MBridgeBaseView) this).e) {
            if (i2 == 1) {
                ProgressBar progressBar2 = this.q;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                    return;
                }
                return;
            }
            if (i2 != 2 || (progressBar = this.q) == null) {
                return;
            }
            progressBar.setVisibility(0);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressOperate(int i2, int i3) {
        if (((MBridgeBaseView) this).e) {
            o0.c("MBridgeBaseView", "progressOperate progress:" + i2);
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            if (i2 > 0 && i2 <= videoLength && this.mPlayerView != null) {
                o0.c("MBridgeBaseView", "progressOperate progress:" + i2);
                this.mPlayerView.seekTo(i2 * 1000);
            }
            if (i3 == 1) {
                this.m.setVisibility(8);
            } else if (i3 == 2) {
                this.m.setVisibility(0);
            }
            if (this.m.getVisibility() == 0) {
                f();
            }
        }
    }

    public void releasePlayer() {
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null && !this.V) {
                playerView.release();
                if (!TextUtils.isEmpty(this.K)) {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    long jCurrentTimeMillis = X0;
                    if (jCurrentTimeMillis != 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - X0;
                    }
                    eVar.a(VideoLookHistoryEntry.DURATION, Long.valueOf(jCurrentTimeMillis));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", ((MBridgeBaseView) this).b, eVar);
                }
            }
            w wVar = this.N0;
            if (wVar != null) {
                wVar.d();
            }
            if (this.u != null) {
                this.u = null;
            }
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    public void setAdSession(AdSession adSession) {
        this.i0 = adSession;
    }

    public void setBufferTimeout(int i2) {
        this.M = i2;
    }

    public void setCTALayoutVisibleOrGone() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || this.B == null) {
            return;
        }
        if (campaignEx.getRewardTemplateMode() == null || ((MBridgeBaseView) this).b.getRewardTemplateMode().f() != 902) {
            int i2 = this.F;
            if (i2 != -5) {
                if (i2 == -3) {
                    return;
                }
                if (this.C == null) {
                    addCTAView();
                }
                if (this.F == -1) {
                    if (this.B.getVisibility() != 0) {
                        this.B.setVisibility(0);
                        postDelayed(this.P0, 3000L);
                    } else {
                        this.B.setVisibility(8);
                        getHandler().removeCallbacks(this.P0);
                    }
                }
                if (this.F >= 0) {
                    this.B.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.E < -1) {
                return;
            }
            if (this.C == null) {
                addCTAView();
            }
            int i3 = this.E;
            if (i3 >= 0) {
                this.B.setVisibility(0);
                return;
            }
            if (i3 == -1) {
                if (this.B.getVisibility() != 0) {
                    this.B.setVisibility(0);
                    postDelayed(this.P0, 3000L);
                } else {
                    this.B.setVisibility(8);
                    getHandler().removeCallbacks(this.P0);
                }
            }
        }
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.listener.a aVar, List<CampaignEx> list, int i2, int i3) {
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar;
        this.x = aVar;
        this.mCampaignSize = list.size();
        this.mCurrPlayNum = i2;
        this.z = i3;
        this.mCampOrderViewData = list;
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || campaignEx.getDynamicTempCode() != 5) {
            CampaignEx campaignEx2 = ((MBridgeBaseView) this).b;
            if (campaignEx2 == null || campaignEx2.getProgressBarShow() != 1 || (mBridgeSegmentsProgressBar = this.t) == null) {
                return;
            }
            mBridgeSegmentsProgressBar.init(1, 3);
            this.t.setVisibility(0);
            return;
        }
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar2 = this.t;
        if (mBridgeSegmentsProgressBar2 == null || this.mCampOrderViewData == null) {
            return;
        }
        if (this.mCampaignSize > 1) {
            mBridgeSegmentsProgressBar2.setVisibility(0);
            this.t.init(this.mCampaignSize, 2);
            for (int i4 = 0; i4 < this.mCampOrderViewData.size(); i4++) {
                int videoPlayProgress = this.mCampOrderViewData.get(i4).getVideoPlayProgress();
                if (videoPlayProgress > 0) {
                    this.t.setProgress(videoPlayProgress, i4);
                }
                if (this.mCampOrderViewData.get(i4).isRewardPopViewShowed) {
                    this.H = true;
                }
            }
            return;
        }
        CampaignEx campaignEx3 = ((MBridgeBaseView) this).b;
        if (campaignEx3 == null || campaignEx3.getProgressBarShow() != 1) {
            this.t.setVisibility(8);
            return;
        }
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar3 = this.t;
        if (mBridgeSegmentsProgressBar3 != null) {
            mBridgeSegmentsProgressBar3.init(1, 3);
            this.t.setVisibility(0);
        }
    }

    public void setCloseAlert(int i2) {
        this.N = i2;
    }

    public void setContainerViewOnNotifyListener(com.mbridge.msdk.video.module.listener.a aVar) {
        this.u = aVar;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setCover(boolean z) {
        if (((MBridgeBaseView) this).e) {
            this.mPlayerView.setIsCovered(z);
        }
    }

    public void setIPlayVideoViewLayoutCallBack(com.mbridge.msdk.video.dynview.listener.f fVar) {
        this.y = fVar;
    }

    public void setIVRewardEnable(int i2, int i3, int i4) {
        this.l0 = i2;
        this.m0 = i3;
        this.n0 = i4;
    }

    public void setInstDialogState(boolean z) {
        PlayerView playerView;
        this.F0 = z;
        if (!com.mbridge.msdk.util.b.a() || (playerView = this.mPlayerView) == null) {
            return;
        }
        playerView.setIsCovered(z);
    }

    public void setIsIV(boolean z) {
        this.g0 = z;
        w wVar = this.N0;
        if (wVar != null) {
            wVar.a(z);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setMiniEndCardState(boolean z) {
        this.W = z;
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        RelativeLayout relativeLayout;
        try {
            o0.b("MBridgeBaseView", "NOTCH VideoView " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            int i6 = layoutParams.leftMargin;
            int i7 = layoutParams.rightMargin;
            int i8 = layoutParams.topMargin;
            int i9 = layoutParams.bottomMargin;
            this.K0 = i4;
            if (!(Math.max(Math.max(i6, i7), Math.max(i8, i9)) > Math.max(Math.max(i2, i3), Math.max(i4, i5))) && (relativeLayout = this.o) != null) {
                relativeLayout.postDelayed(new b(i2, i4, i3, i5), 200L);
            }
            if (this.m.getVisibility() == 0) {
                f();
            }
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    public void setPlayURL(String str) {
        this.K = str;
    }

    public void setPlayerViewAttachListener(u uVar) {
        this.v = uVar;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setScaleFitXY(int i2) {
        this.f0 = i2;
    }

    public void setShowingAlertViewCover(boolean z) {
        MBAcquireRewardPopView mBAcquireRewardPopView;
        if (z && (mBAcquireRewardPopView = this.E0) != null && this.J && this.I) {
            mBAcquireRewardPopView.onPause();
        }
        this.mPlayerView.setIsCovered(z);
    }

    public void setShowingTransparent(boolean z) {
        this.e0 = z;
    }

    public void setSoundState(int i2) {
        this.h0 = i2;
    }

    public void setUnitId(String str) {
        this.Q = str;
        w wVar = this.N0;
        if (wVar != null) {
            wVar.a(str);
        }
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.j0 = mediaEvents;
        w wVar = this.N0;
        if (wVar != null) {
            wVar.f = mediaEvents;
        }
        PlayerView playerView = this.mPlayerView;
        if (playerView != null) {
            playerView.setVideoEvents(mediaEvents);
        }
    }

    public void setVideoLayout(CampaignEx campaignEx) {
        if (campaignEx != null) {
            ((MBridgeBaseView) this).b = campaignEx;
            ((MBridgeBaseView) this).h = campaignEx.isDynamicView();
        }
        if (((MBridgeBaseView) this).h) {
            a(this, campaignEx);
        } else {
            h();
        }
    }

    public void setVideoSkipTime(int i2) {
        this.L = i2;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showAlertView() {
        CampaignEx campaignEx;
        if (this.W) {
            return;
        }
        if (this.P == null) {
            this.P = new s();
        }
        if (this.O == null) {
            MBAlertDialog mBAlertDialog = new MBAlertDialog(getContext(), this.P);
            this.O = mBAlertDialog;
            AdSession adSession = this.i0;
            if (adSession != null) {
                adSession.addFriendlyObstruction(mBAlertDialog.getWindow().getDecorView(), FriendlyObstructionPurpose.NOT_VISIBLE, null);
            }
        }
        if (this.g0) {
            this.O.makeIVAlertView(this.l0, this.Q);
        } else {
            this.O.makeRVAlertView(this.Q);
        }
        PlayerView playerView = this.mPlayerView;
        if (playerView != null) {
            if (playerView.isComplete() && ((campaignEx = ((MBridgeBaseView) this).b) == null || campaignEx.getRewardTemplateMode() == null || ((MBridgeBaseView) this).b.getRewardTemplateMode().f() != 5002010)) {
                return;
            }
            this.O.show();
            this.o0 = true;
            this.I = true;
            setShowingAlertViewCover(true);
            String strC = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).c();
            this.k0 = strC;
            com.mbridge.msdk.foundation.same.report.j.a(((MBridgeBaseView) this).a, ((MBridgeBaseView) this).b, strC, this.Q, 1, 1);
        }
    }

    public void showBaitClickView() {
        int i2;
        MBridgeBaitClickView mBridgeBaitClickView;
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || !campaignEx.isDynamicView() || ((MBridgeBaseView) this).b.getRewardTemplateMode() == null) {
            return;
        }
        String strE = ((MBridgeBaseView) this).b.getRewardTemplateMode().e();
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        try {
            String strA = z0.a(strE, "bait_click");
            if (TextUtils.isEmpty(strA) || (i2 = Integer.parseInt(strA)) == 0 || (mBridgeBaitClickView = this.y0) == null) {
                return;
            }
            mBridgeBaitClickView.setVisibility(0);
            this.y0.init(i2);
            this.y0.startAnimation();
            this.y0.setOnClickListener(new i());
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showIVRewardAlertView(String str) {
        ((MBridgeBaseView) this).notifyListener.a(8, ShapeEntity.ShapeArgs.DEFAULT_D);
    }

    public void showMoreOfferInPlayTemplate() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || this.G == null || !campaignEx.isDynamicView() || ((MBridgeBaseView) this).b.getRewardTemplateMode() == null) {
            return;
        }
        String strE = ((MBridgeBaseView) this).b.getRewardTemplateMode().e();
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        try {
            String strA = z0.a(strE, "mof");
            if (TextUtils.isEmpty(strA) || Integer.parseInt(strA) != 1) {
                return;
            }
            com.mbridge.msdk.video.dynview.moffer.a.a().a(((MBridgeBaseView) this).b, this, new com.mbridge.msdk.video.module.listener.impl.i(this.u), 1);
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    public void showRewardPopView() {
        AcquireRewardPopViewParameters acquireRewardPopViewParameters;
        MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
        if (mBAcquireRewardPopView == null || (acquireRewardPopViewParameters = this.D0) == null) {
            return;
        }
        try {
            mBAcquireRewardPopView.init(acquireRewardPopViewParameters);
            this.E0.setVisibility(0);
            setCover(true);
            o();
            this.J = true;
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx != null) {
                campaignEx.isRewardPopViewShowed = true;
            }
        } catch (Exception e2) {
            o0.b("MBridgeBaseView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showVideoLocation(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (((MBridgeBaseView) this).e) {
            this.o.setPadding(0, 0, 0, 0);
            setVisibility(0);
            if (this.o.getVisibility() != 0) {
                this.o.setVisibility(0);
            }
            if (this.m.getVisibility() == 0) {
                f();
            }
            if (!b(i4, i5) || this.T) {
                u();
                return;
            }
            S0 = i7;
            T0 = i8;
            U0 = i9 + 4;
            V0 = i10 + 4;
            float f2 = i4 / i5;
            float f3 = 0.0f;
            try {
                f3 = (float) (this.R / this.S);
            } catch (Throwable th) {
                o0.b("MBridgeBaseView", th.getMessage(), th);
            }
            if (i6 > 0) {
                R0 = i6;
                setPlayerViewRadius(i6);
            }
            if (Math.abs(f2 - f3) > 0.1f && this.f0 != 1) {
                u();
                SpecialsBridge.MBridgeVideoView_videoOperate(this, 1);
                return;
            }
            u();
            if (!this.e0) {
                setLayoutParam(i3, i2, i4, i5);
                return;
            }
            setLayoutCenter(i4, i5);
            if (W0) {
                ((MBridgeBaseView) this).notifyListener.a(114, ShapeEntity.ShapeArgs.DEFAULT_D);
            } else {
                ((MBridgeBaseView) this).notifyListener.a(116, ShapeEntity.ShapeArgs.DEFAULT_D);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i2, int i3, String str) {
        com.mbridge.msdk.video.module.listener.a aVar;
        SoundImageView soundImageView;
        if (((MBridgeBaseView) this).e) {
            this.h0 = i2;
            if (i2 == 1) {
                this.D.getJSCommon().g(i2);
                SoundImageView soundImageView2 = this.mSoundImageView;
                if (soundImageView2 != null) {
                    soundImageView2.setSoundStatus(false);
                }
                this.mPlayerView.closeSound();
                try {
                    MediaEvents mediaEvents = this.j0;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                        o0.a("omsdk", "play video view:  mute");
                    }
                } catch (Exception e2) {
                    o0.a("OMSDK", e2.getMessage());
                }
            } else if (i2 == 2) {
                this.D.getJSCommon().g(i2);
                SoundImageView soundImageView3 = this.mSoundImageView;
                if (soundImageView3 != null) {
                    soundImageView3.setSoundStatus(true);
                }
                this.mPlayerView.openSound();
                try {
                    MediaEvents mediaEvents2 = this.j0;
                    if (mediaEvents2 != null) {
                        mediaEvents2.volumeChange(1.0f);
                        o0.a("omsdk", "play video view:  unmute");
                    }
                } catch (Exception e3) {
                    o0.a("OMSDK", e3.getMessage());
                }
            }
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                SoundImageView soundImageView4 = this.mSoundImageView;
                if (soundImageView4 != null) {
                    soundImageView4.setVisibility(0);
                }
            } else if (i3 == 1) {
                SoundImageView soundImageView5 = this.mSoundImageView;
                if (soundImageView5 != null) {
                    soundImageView5.setVisibility(8);
                }
            } else if (i3 == 2 && (soundImageView = this.mSoundImageView) != null) {
                soundImageView.setVisibility(0);
            }
        }
        if (str == null || !str.equals("2") || (aVar = ((MBridgeBaseView) this).notifyListener) == null) {
            return;
        }
        aVar.a(7, Integer.valueOf(i2));
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void videoOperate(int i2) {
        o0.a("MBridgeBaseView", "VideoView videoOperate:" + i2);
        if (((MBridgeBaseView) this).e) {
            if (i2 == 1) {
                if (getVisibility() == 0 && isfront()) {
                    o0.a("MBridgeBaseView", "VideoView videoOperate:play");
                    RelativeLayout relativeLayout = this.I0;
                    if ((relativeLayout != null && relativeLayout.getVisibility() != 0) || this.I || com.mbridge.msdk.foundation.feedback.b.f) {
                        return;
                    }
                    if (!com.mbridge.msdk.util.b.a()) {
                        p();
                        return;
                    } else {
                        if (this.W || this.F0) {
                            return;
                        }
                        p();
                        return;
                    }
                }
                return;
            }
            if (i2 == 2) {
                if (getVisibility() == 0 && isfront()) {
                    o0.a("MBridgeBaseView", "VideoView videoOperate:pause");
                    o();
                    return;
                }
                return;
            }
            if (i2 == 3) {
                if (this.V) {
                    return;
                }
                this.mPlayerView.stop();
                CampaignEx campaignEx = ((MBridgeBaseView) this).b;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || ((MBridgeBaseView) this).b.getRewardTemplateMode().f() != 5002010) {
                    this.mPlayerView.release();
                    this.V = true;
                    if (TextUtils.isEmpty(this.K)) {
                        return;
                    }
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    long jCurrentTimeMillis = X0;
                    if (jCurrentTimeMillis != 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - X0;
                    }
                    eVar.a(VideoLookHistoryEntry.DURATION, Long.valueOf(jCurrentTimeMillis));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", ((MBridgeBaseView) this).b, eVar);
                    return;
                }
                return;
            }
            if (i2 == 5) {
                if (com.mbridge.msdk.util.b.a()) {
                    this.F0 = true;
                    if (this.V) {
                        return;
                    }
                    o();
                    return;
                }
                return;
            }
            if (i2 == 4) {
                if (com.mbridge.msdk.util.b.a()) {
                    this.F0 = false;
                    if (this.V || isMiniCardShowing()) {
                        return;
                    }
                    p();
                    return;
                }
                return;
            }
            if (i2 != 6 || this.V) {
                return;
            }
            this.mPlayerView.release();
            this.V = true;
            if (TextUtils.isEmpty(this.K)) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
            long jCurrentTimeMillis2 = X0;
            if (jCurrentTimeMillis2 != 0) {
                jCurrentTimeMillis2 = System.currentTimeMillis() - X0;
            }
            eVar2.a(VideoLookHistoryEntry.DURATION, Long.valueOf(jCurrentTimeMillis2));
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", ((MBridgeBaseView) this).b, eVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(boolean z) {
        if (!this.g0) {
            return ShapeEntity.ShapeArgs.DEFAULT_D;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.o0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.F);
            }
            if (this.q0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.D);
            }
            if (this.p0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.E);
            }
            jSONObject.put("complete_info", z ? 1 : 2);
            return jSONObject.toString();
        } catch (Exception unused) {
            o0.b("MBridgeBaseView", "getIVRewardStatusString ERROR");
            return ShapeEntity.ShapeArgs.DEFAULT_D;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.Q);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.Q + "_1", ((MBridgeBaseView) this).b);
        }
        if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
            if (this.r != null) {
                com.mbridge.msdk.foundation.feedback.b.b().a(this.Q + "_1", this.r);
                return;
            }
            return;
        }
        FeedBackButton feedBackButton = this.r;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        CollapsibleWebView collapsibleWebView = this.H0;
        if (collapsibleWebView == null || ((MBridgeBaseView) this).b == null || !TextUtils.isEmpty(collapsibleWebView.getUrl())) {
            return;
        }
        this.H0.loadUrl(((MBridgeBaseView) this).b.getClickURL());
        this.H0.setToolBarTitle(((MBridgeBaseView) this).b.getAppName());
        com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        if (gVarD == null) {
            gVarD = com.mbridge.msdk.setting.h.b().a();
        }
        this.H0.setPageLoadTimtout((int) gVarD.o0());
        this.H0.setPageLoadListener(new d());
        this.H0.setWebViewClient(new e());
        this.H0.setCollapseListener(new f());
        this.H0.setExpandListener(new g());
        this.H0.setExitsClickListener(new h());
    }

    private int getCDRate() {
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).g();
    }

    private void h() {
        int iFindLayout = findLayout("mbridge_reward_videoview_item");
        if (g0.a(iFindLayout)) {
            ((MBridgeBaseView) this).c.inflate(iFindLayout, this);
            n();
        }
        W0 = false;
        r();
    }

    private void i() {
        if (this.O0 || this.d0 || this.b0) {
            return;
        }
        this.O0 = true;
        int i2 = this.L;
        if (i2 < 0) {
            return;
        }
        if (i2 == 0) {
            this.d0 = true;
        } else {
            new Handler().postDelayed(new a(), this.L * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.B == null) {
            return;
        }
        if (this.C == null) {
            addCTAView();
        }
        if (this.B.getVisibility() != 0) {
            this.B.setVisibility(0);
            postDelayed(this.P0, 3000L);
        } else {
            this.B.setVisibility(8);
            getHandler().removeCallbacks(this.P0);
        }
    }

    private void k() {
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if (campaignEx == null || !y0.b(campaignEx.getVideoResolution())) {
            return;
        }
        String videoResolution = ((MBridgeBaseView) this).b.getVideoResolution();
        o0.c("MBridgeBaseView", "MBridgeBaseView videoResolution:" + videoResolution);
        String[] strArrSplit = videoResolution.split("x");
        if (strArrSplit.length == 2) {
            if (t0.m(strArrSplit[0]) > 0.0d) {
                this.R = t0.m(strArrSplit[0]);
            }
            if (t0.m(strArrSplit[1]) > 0.0d) {
                this.S = t0.m(strArrSplit[1]);
            }
            o0.c("MBridgeBaseView", "MBridgeBaseView mVideoW:" + this.R + "  mVideoH:" + this.S);
        }
        if (this.R <= 0.0d) {
            this.R = 1280.0d;
        }
        if (this.S <= 0.0d) {
            this.S = 720.0d;
        }
    }

    private boolean l() {
        try {
            this.mPlayerView = (PlayerView) findViewById(filterFindViewId(this.w0, "mbridge_vfpv"));
            this.mSoundImageView = (SoundImageView) findViewById(filterFindViewId(this.w0, "mbridge_sound_switch"));
            this.m = (TextView) findViewById(filterFindViewId(this.w0, "mbridge_tv_count"));
            View viewFindViewById = findViewById(filterFindViewId(this.w0, "mbridge_rl_playing_close"));
            this.n = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(4);
            }
            this.o = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_top_control"));
            this.p = (ImageView) findViewById(filterFindViewId(this.w0, "mbridge_videoview_bg"));
            this.q = (ProgressBar) findViewById(filterFindViewId(this.w0, "mbridge_video_progress_bar"));
            this.r = (FeedBackButton) findViewById(filterFindViewId(this.w0, "mbridge_native_endcard_feed_btn"));
            this.s = (ImageView) findViewById(filterFindViewId(this.w0, "mbridge_iv_link"));
            this.G0 = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_scale_webview_layout"));
            this.I0 = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_header_layout"));
            if (this.G0 != null) {
                CollapsibleWebView collapsibleWebView = new CollapsibleWebView(getContext());
                this.H0 = collapsibleWebView;
                this.G0.addView(collapsibleWebView, new RelativeLayout.LayoutParams(-1, -1));
            }
            t0.a(1, this.s, ((MBridgeBaseView) this).b, ((MBridgeBaseView) this).a, false, new t());
            this.t = (MBridgeSegmentsProgressBar) findViewById(filterFindViewId(this.w0, "mbridge_reward_segment_progressbar"));
            this.B = (FrameLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_cta_layout"));
            this.y0 = (MBridgeBaitClickView) findViewById(filterFindViewId(this.w0, "mbridge_animation_click_view"));
            this.G = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_moreoffer_layout"));
            this.E0 = (MBAcquireRewardPopView) findViewById(filterFindViewId(this.w0, "mbridge_reward_popview"));
            this.tvFlag = (TextView) findViewById(filterFindViewId(this.w0, "mbridge_tv_flag"));
            return isNotNULL(new View[]{this.mPlayerView, this.mSoundImageView, this.m, this.n});
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage(), th);
            return false;
        }
    }

    private boolean m() {
        int videoCompleteTime = getVideoCompleteTime();
        int curPosition = (this.mPlayerView.getCurPosition() / 1000) + 1;
        if (((MBridgeBaseView) this).b.getDynamicTempCode() != 5 || this.mCurrPlayNum <= 1) {
            if ((videoCompleteTime > 0 && curPosition < videoCompleteTime) || videoCompleteTime == 0) {
                return true;
            }
        } else if (videoCompleteTime != 0 && videoCompleteTime > 0 && curPosition < videoCompleteTime) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        PlayerView playerView;
        boolean zL = l();
        ((MBridgeBaseView) this).e = zL;
        if (!zL) {
            o0.b("MBridgeBaseView", "MBridgeVideoView init fail");
        }
        if (q0.a().a("i_l_s_t_r_i", false) && (playerView = this.mPlayerView) != null) {
            playerView.setNotifyListener(new n());
        }
        d();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.x0 = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null) {
                playerView.onPause();
                CampaignEx campaignEx = ((MBridgeBaseView) this).b;
                if (campaignEx != null && !campaignEx.isRewardPopViewShowed) {
                    removeCallbacks(this.Q0);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    this.mPlayerView.setIsCovered(this.F0 || this.I || this.J);
                }
                CampaignEx campaignEx2 = ((MBridgeBaseView) this).b;
                if (campaignEx2 == null || campaignEx2.getNativeVideoTracking() == null || ((MBridgeBaseView) this).b.isHasReportAdTrackPause()) {
                    return;
                }
                ((MBridgeBaseView) this).b.setHasReportAdTrackPause(true);
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                CampaignEx campaignEx3 = ((MBridgeBaseView) this).b;
                com.mbridge.msdk.click.a.a(contextD, campaignEx3, this.Q, campaignEx3.getNativeVideoTracking().n(), false, false);
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage(), th);
        }
    }

    private void setBlurBackgroundImage(String str) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, new c());
    }

    public void d() {
        super.d();
        if (((MBridgeBaseView) this).e) {
            if (((MBridgeBaseView) this).h) {
                if (com.mbridge.msdk.video.dynview.util.a.b(((MBridgeBaseView) this).b) == -1 || com.mbridge.msdk.video.dynview.util.a.b(((MBridgeBaseView) this).b) == 100) {
                    this.mPlayerView.setOnClickListener(new o());
                }
            } else {
                this.mPlayerView.setOnClickListener(new p());
            }
            SoundImageView soundImageView = this.mSoundImageView;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(new q());
            }
            this.n.setOnClickListener(new r());
        }
    }

    public void defaultShow() {
        super.defaultShow();
        this.T = true;
        showVideoLocation(0, 0, t0.g(((MBridgeBaseView) this).a), t0.f(((MBridgeBaseView) this).a), 0, 0, 0, 0, 0);
        SpecialsBridge.MBridgeVideoView_videoOperate(this, 1);
        if (this.L == 0) {
            closeVideoOperate(-1, 2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public boolean isH5Canvas() {
        if (getLayoutParams().height >= t0.f(((MBridgeBaseView) this).a.getApplicationContext())) {
            return false;
        }
        return true;
    }

    public boolean isfront() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int childCount = viewGroup.getChildCount();
        int i2 = iIndexOfChild + 1;
        boolean z = false;
        while (i2 <= childCount - 1) {
            if (viewGroup.getChildAt(i2).getVisibility() == 0 && this.W) {
                return false;
            }
            i2++;
            z = true;
        }
        return z;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CampaignEx campaignEx = ((MBridgeBaseView) this).b;
        if ((campaignEx == null || !campaignEx.isDynamicView()) && ((MBridgeBaseView) this).e && this.T) {
            u();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.P0 != null) {
                getHandler().removeCallbacks(this.P0);
            }
            if (this.z0 != 0) {
                removeCallbacks(this.Q0);
            }
        } catch (Throwable th) {
            o0.b("MBridgeBaseView", th.getMessage());
        }
    }

    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        w wVar = this.N0;
        if (wVar != null) {
            wVar.a(campaignEx);
            this.N0.b(a(campaignEx), getCDRate());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setVisible(int i2) {
        setVisibility(i2);
    }

    private boolean b(int i2, int i3) {
        return i2 > 0 && i3 > 0 && t0.g(((MBridgeBaseView) this).a) >= i2 && t0.f(((MBridgeBaseView) this).a) >= i3;
    }

    private void a(ViewGroup viewGroup, CampaignEx campaignEx) {
        com.mbridge.msdk.video.dynview.c cVarB = new com.mbridge.msdk.video.dynview.wrapper.c().b(viewGroup, campaignEx);
        com.mbridge.msdk.video.dynview.b.a().a(cVarB, new l(viewGroup, cVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        JSONObject jSONObject;
        JSONException e2;
        if (this.u != null) {
            CampaignEx campaignEx = ((MBridgeBaseView) this).b;
            if (campaignEx != null) {
                campaignEx.setClickTempSource(1);
                try {
                    CampaignEx.c rewardTemplateMode = ((MBridgeBaseView) this).b.getRewardTemplateMode();
                    String str2 = ShapeEntity.ShapeArgs.DEFAULT_D;
                    if (rewardTemplateMode != null) {
                        str2 = rewardTemplateMode.f() + ShapeEntity.ShapeArgs.DEFAULT_D;
                    }
                    com.mbridge.msdk.foundation.same.report.j.a(((MBridgeBaseView) this).a, str, ((MBridgeBaseView) this).b.getCampaignUnitId(), ((MBridgeBaseView) this).b.isBidCampaign(), ((MBridgeBaseView) this).b.getRequestId(), ((MBridgeBaseView) this).b.getRequestIdNotice(), ((MBridgeBaseView) this).b.getId(), str2);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, a(0));
                } catch (JSONException e4) {
                    e2 = e4;
                    e2.printStackTrace();
                }
            } catch (JSONException e5) {
                jSONObject = null;
                e2 = e5;
            }
            this.u.a(105, jSONObject);
            if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                try {
                    com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), ((MBridgeBaseView) this).b);
                } catch (Exception e6) {
                    o0.b("MBridgeBaseView", e6.getMessage());
                }
            }
        }
    }

    private String a(int i2, int i3) {
        if (i3 != 0) {
            try {
                return t0.a(Double.valueOf(i2 / i3)) + ShapeEntity.ShapeArgs.DEFAULT_D;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i3 + ShapeEntity.ShapeArgs.DEFAULT_D;
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getReady_rate() != -1) {
                return campaignEx.getReady_rate();
            }
            return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).w();
        }
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).w();
    }

    public MBridgeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.w = false;
        this.z = 0;
        this.H = false;
        this.I = false;
        this.J = false;
        this.Q = ShapeEntity.ShapeArgs.DEFAULT_D;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.g0 = false;
        this.h0 = 2;
        this.o0 = false;
        this.p0 = false;
        this.q0 = false;
        this.r0 = true;
        this.s0 = false;
        this.t0 = false;
        this.u0 = false;
        this.v0 = false;
        this.w0 = false;
        this.z0 = 0;
        this.A0 = 5;
        this.B0 = 5;
        this.C0 = 5;
        this.F0 = false;
        this.J0 = false;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        this.N0 = new w(this);
        this.O0 = false;
        this.P0 = new k();
        this.Q0 = new m();
    }
}
