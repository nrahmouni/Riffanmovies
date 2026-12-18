package com.mbridge.msdk.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.ironsource.aq;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.b0;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.video.module.MBridgeBaseView;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MBTempContainer extends MBTempContainerDiff {
    private static final String s0 = "MBTempContainer";
    private int A;
    private int B;
    private boolean C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private String I;
    private String J;
    private List<CampaignEx> K;
    private int L;
    private com.mbridge.msdk.foundation.same.report.metrics.c M;
    public boolean N;
    private LayoutInflater O;
    public boolean P;
    public k Q;
    public WindVaneWebView R;
    public MBridgeContainerView S;
    public Handler T;
    private int U;
    private int V;
    public Runnable W;
    public Runnable a0;
    private View b0;
    private boolean c0;
    private boolean d0;
    private boolean e0;
    private boolean f0;
    private boolean g0;
    private boolean h0;
    private boolean i0;
    private boolean j0;
    private boolean k0;
    private boolean l0;
    private com.mbridge.msdk.mbsignalcommon.mraid.d m0;
    private AdSession n0;
    private MediaEvents o0;
    private AdEvents p0;
    private Runnable q0;
    private View r;
    private boolean r0;
    private CampaignEx s;
    private com.mbridge.msdk.videocommon.download.a t;
    private com.mbridge.msdk.video.bt.module.orglistener.h u;
    private com.mbridge.msdk.video.bt.module.listener.b v;
    private com.mbridge.msdk.video.dynview.listener.a w;
    private int x;
    private String y;
    private com.mbridge.msdk.video.signal.factory.b z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBTempContainer.this.b0.setVisibility(8);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBTempContainer.this.getActivityProxy().a() == 0) {
                MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
            } else {
                MBTempContainer.this.U = -3;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBTempContainer.this.getActivityProxy().a() == 0) {
                MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
            } else {
                MBTempContainer.this.U = -4;
            }
        }
    }

    public class d implements MBridgeVideoView.u {
        public d() {
        }

        public void a() {
            if (MBTempContainer.this.s != null) {
                MBTempContainer.this.l();
                if (!MBTempContainer.this.s.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).p || MBTempContainer.this.s.isCampaignIsFiltered()) {
                    MBTempContainer.this.u.a(MBTempContainer.this.M);
                }
                com.mbridge.msdk.video.bt.module.orglistener.f.a(MBTempContainer.this.getContext(), MBTempContainer.this.s, ((AbstractJSContainer) MBTempContainer.this).d, MBTempContainer.this.x);
            }
        }
    }

    public class e implements com.mbridge.msdk.video.dynview.listener.f {
        public e() {
        }

        public void a() {
            MBTempContainer.this.w();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBTempContainer.this.b0 != null) {
                MBTempContainer.this.b0.setVisibility(8);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractJSContainer) MBTempContainer.this).c != null) {
                ((AbstractJSContainer) MBTempContainer.this).c.finish();
            }
        }
    }

    public class h implements com.mbridge.msdk.foundation.feedback.a {
        public void a() {
            String string;
            MBTempContainer.this.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBTempContainer.s0, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(MBTempContainer.this.R, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        public h() {
        }

        public void close() {
            String string;
            MBTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBTempContainer.s0, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(MBTempContainer.this.R, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        public void a(String str) {
            String string;
            MBTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBTempContainer.s0, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(MBTempContainer.this.R, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public class i implements com.mbridge.msdk.mbsignalcommon.mraid.d.b {
        public i() {
        }

        public void a(double d) {
            MBridgeContainerView mBridgeContainerView;
            o0.b(MBTempContainer.s0, "volume is : " + d);
            try {
                if (MBTempContainer.this.s.isMraid() && (mBridgeContainerView = MBTempContainer.this.S) != null && mBridgeContainerView.getH5EndCardView() != null) {
                    MBTempContainer.this.S.getH5EndCardView().volumeChange(d);
                }
            } catch (Exception e) {
                o0.b(MBTempContainer.s0, e.getMessage());
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBTempContainer.this.b0.setBackgroundColor(0);
            MBTempContainer.this.b0.setVisibility(0);
            MBTempContainer.this.b0.bringToFront();
        }
    }

    public interface k {

        public static class a implements k {
            private boolean a = false;

            @Override // com.mbridge.msdk.video.bt.module.MBTempContainer.k
            public void a(boolean z) {
                this.a = z;
            }

            @Override // com.mbridge.msdk.video.bt.module.MBTempContainer.k
            public void onError(String str) {
                o0.b("ActivityErrorListener", str);
                this.a = true;
            }
        }

        void a(boolean z);

        void onError(String str);
    }

    public static final class l extends AppletSchemeCallBack {
        private CampaignEx a;

        public void onRequestFailed(int i, String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                o0.a(MBTempContainer.s0, "request wx scheme failed: errorCode: " + i + " errorMessage: " + str);
            }
            try {
                CampaignEx campaignEx = this.a;
                if (campaignEx != null) {
                    campaignEx.setClickURL(str2);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(MBTempContainer.s0, e.getMessage());
                }
            }
        }

        public void onRequestStart() {
            if (MBridgeConstans.DEBUG) {
                o0.a(MBTempContainer.s0, "start request wx scheme");
            }
        }

        public void onRequestSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                o0.a(MBTempContainer.s0, "request wx scheme success");
            }
            try {
                CampaignEx campaignEx = this.a;
                if (campaignEx != null) {
                    campaignEx.setDeepLinkUrl(str);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(MBTempContainer.s0, e.getMessage());
                }
            }
        }

        public l(CampaignEx campaignEx) {
            this.a = campaignEx;
        }
    }

    public final class m extends com.mbridge.msdk.video.module.listener.impl.a {
        public m(Activity activity, CampaignEx campaignEx) {
            super(activity, campaignEx);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00d9 */
        public void a(int i, Object obj) {
            if (com.mbridge.msdk.util.b.a()) {
                MBTempContainer.this.setChinaJsCommonContext();
            }
            String string = "";
            if (i != 108) {
                if (i != 113) {
                    if (i != 117) {
                        if (i != 126 && i != 128) {
                            if (i != 131) {
                                switch (i) {
                                    case 103:
                                    case 104:
                                        MBTempContainer.this.onAdClose();
                                        break;
                                    case 105:
                                        if (com.mbridge.msdk.util.b.a()) {
                                            MBTempContainer.this.setChinaCTACallBack();
                                        }
                                        com.mbridge.msdk.video.signal.d jSCommon = MBTempContainer.this.getJSCommon();
                                        if (obj != null) {
                                            string = obj.toString();
                                        }
                                        jSCommon.click(1, string);
                                        break;
                                    case 106:
                                        if (com.mbridge.msdk.util.b.a()) {
                                            MBTempContainer mBTempContainer = MBTempContainer.this;
                                            mBTempContainer.setChinaBrowserCallBack(mBTempContainer.v, MBTempContainer.this.y, MBTempContainer.this.u, MBTempContainer.this.s);
                                            if (((AbstractJSContainer) MBTempContainer.this).c != null && MBTempContainer.this.s != null) {
                                                MBTempContainer.this.onAdClose();
                                            }
                                        } else {
                                            MBTempContainer.this.u.a(true, ((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                                        }
                                        break;
                                }
                            } else {
                                MBTempContainer.this.u.a(true, ((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                            }
                        } else {
                            MBTempContainer.this.u.a(false, ((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                        }
                    } else {
                        MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) MBTempContainer.this).mbridgeVideoView;
                        if (mBridgeVideoView != null) {
                            mBridgeVideoView.setVisible(4);
                        }
                        MBTempContainer.this.j0 = true;
                        MBTempContainer.this.u.a(((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                    }
                } else {
                    MBTempContainer.this.u.a(true, ((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                }
            } else {
                if (com.mbridge.msdk.util.b.a()) {
                    MBTempContainer mBTempContainer2 = MBTempContainer.this;
                    mBTempContainer2.setChinaCallBackStatus(mBTempContainer2.R);
                }
                MBTempContainer.this.getJSCommon().a(new com.mbridge.msdk.video.signal.impl.a.b(MBTempContainer.this.getJSCommon(), new o(MBTempContainer.this, null)));
                com.mbridge.msdk.video.signal.d jSCommon2 = MBTempContainer.this.getJSCommon();
                if (obj != null) {
                    string = obj.toString();
                }
                jSCommon2.click(1, string);
            }
            super.a(i, obj);
        }
    }

    public final class n extends com.mbridge.msdk.video.module.listener.impl.f {
        private n() {
        }

        public /* synthetic */ n(MBTempContainer mBTempContainer, b bVar) {
            this();
        }

        public void a(int i, Object obj) {
            String string;
            super.a(i, obj);
            try {
                if (obj instanceof JSONObject) {
                    string = obj.toString();
                } else {
                    string = (String) obj;
                }
                if (((AbstractJSContainer) MBTempContainer.this).k && !TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    int iOptInt = jSONObject.optInt(aq.c);
                    int iOptInt2 = jSONObject.optInt("complete");
                    if (iOptInt == 2) {
                        MBTempContainer.this.A = com.mbridge.msdk.foundation.same.a.D;
                    } else if (iOptInt != 3) {
                        MBTempContainer.this.A = com.mbridge.msdk.foundation.same.a.F;
                    } else {
                        MBTempContainer.this.A = com.mbridge.msdk.foundation.same.a.E;
                    }
                    MBTempContainer.this.B = iOptInt2;
                }
            } catch (Exception unused) {
                o0.b("NotifyListener", "PlayableResultListener ERROR");
            }
            if (i != 120) {
                String string2 = "";
                if (i != 131) {
                    if (i != 126) {
                        if (i != 127) {
                            switch (i) {
                                case 100:
                                    MBTempContainer.this.k0 = true;
                                    MBTempContainer mBTempContainer = MBTempContainer.this;
                                    mBTempContainer.T.postDelayed(mBTempContainer.q0, 250L);
                                    MBTempContainer.this.u.a(MBTempContainer.this.M);
                                    break;
                                case 101:
                                case 102:
                                    MBTempContainer.this.getJSCommon().f();
                                    break;
                                case 103:
                                    MBTempContainer.this.d0 = true;
                                    if (MBTempContainer.this.s.isMraid()) {
                                        MBTempContainer.this.onAdClose();
                                    } else {
                                        MBTempContainer.this.getJSCommon().f();
                                    }
                                    break;
                                case 104:
                                    MBTempContainer.this.onAdClose();
                                    break;
                                case 105:
                                    if (com.mbridge.msdk.util.b.a()) {
                                        MBTempContainer.this.setChinaCTACallBack();
                                    }
                                    com.mbridge.msdk.video.signal.d jSCommon = MBTempContainer.this.getJSCommon();
                                    if (obj != null) {
                                        string2 = obj.toString();
                                    }
                                    jSCommon.click(1, string2);
                                    break;
                            }
                        }
                        MBTempContainer.this.d0 = true;
                        MBTempContainer.this.u.a(MBTempContainer.this.M);
                        MBTempContainer.this.u.a(((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                        MBTempContainer.this.getJSContainerModule().showEndcard(100);
                        return;
                    }
                    MBTempContainer.this.u.a(false, ((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                    return;
                }
                com.mbridge.msdk.video.signal.d jSCommon2 = MBTempContainer.this.getJSCommon();
                if (obj != null) {
                    string2 = obj.toString();
                }
                jSCommon2.click(4, string2);
                return;
            }
            MBTempContainer.this.u.a(((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
        }
    }

    public class o extends com.mbridge.msdk.video.signal.impl.a.a {
        private o() {
        }

        public void a(boolean z) {
            if (MBTempContainer.this.o0 != null) {
                try {
                    MBTempContainer.this.o0.adUserInteraction(InteractionType.CLICK);
                    o0.a("omsdk", "mbtc adUserInteraction click");
                } catch (Exception e) {
                    o0.b("omsdk", e.getMessage());
                }
            }
            super.a(z);
            MBTempContainer.this.u.a(z, ((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
        }

        public /* synthetic */ o(MBTempContainer mBTempContainer, b bVar) {
            this();
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            MBTempContainer.this.h0 = true;
            MBTempContainer.this.m();
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String strOptString = new JSONObject(MBTempContainer.this.getJSVideoModule().getCurrentProgress()).optString("progress", "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && strOptString.equals("1.0") && ((AbstractJSContainer) MBTempContainer.this).c != null) {
                        if (((AbstractJSContainer) MBTempContainer.this).p) {
                            MBTempContainer.this.onAdClose();
                        } else {
                            ((AbstractJSContainer) MBTempContainer.this).c.finish();
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (MBTempContainer.this.r0) {
                MBTempContainer.this.onResume();
            }
        }

        public void onInitSuccess() {
            super.onInitSuccess();
            MBTempContainer.this.receiveSuccess();
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            MBTempContainer.this.m();
            MBTempContainer.this.h0 = true;
        }

        public void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            MBTempContainer.this.y();
            if (MBTempContainer.this.r0) {
                MBTempContainer.this.onPause();
            }
        }

        public void a(int i, String str) {
            super.a(i, str);
            MBTempContainer.this.defaultLoad(i, str);
        }

        public void a() {
            super.a();
            MBTempContainer mBTempContainer = MBTempContainer.this;
            Handler handler = mBTempContainer.T;
            if (handler != null) {
                handler.removeCallbacks(mBTempContainer.W);
            }
        }
    }

    public final class p extends com.mbridge.msdk.video.module.listener.impl.f {
        private p() {
        }

        public /* synthetic */ p(MBTempContainer mBTempContainer, b bVar) {
            this();
        }

        public void a(int i, Object obj) {
            String string;
            int i2;
            super.a(i, obj);
            if (((AbstractJSContainer) MBTempContainer.this).k) {
                try {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (!TextUtils.isEmpty(str)) {
                            JSONObject jSONObject = new JSONObject(str);
                            MBTempContainer.this.A = jSONObject.getInt("Alert_window_status");
                            MBTempContainer.this.B = jSONObject.getInt("complete_info");
                        }
                    }
                } catch (Exception e) {
                    o0.b("NotifyListener", e.getMessage());
                }
            }
            if (i != 2) {
                if (i == 121) {
                    MBTempContainer.this.d0 = true;
                    MBTempContainer.this.u.b(((AbstractJSContainer) MBTempContainer.this).e, ((AbstractJSContainer) MBTempContainer.this).d);
                    MBTempContainer.this.i0 = false;
                    return;
                }
                if (i != 16) {
                    if (i != 17) {
                        switch (i) {
                            case 10:
                                MBTempContainer.this.i0 = true;
                                if (MBTempContainer.this.s != null && !q0.a().a("i_l_s_t_r_i", false)) {
                                    MBTempContainer.this.l();
                                    if (!MBTempContainer.this.s.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).p || MBTempContainer.this.s.isCampaignIsFiltered()) {
                                        MBTempContainer.this.u.a(MBTempContainer.this.M);
                                    }
                                    com.mbridge.msdk.video.bt.module.orglistener.f.a(MBTempContainer.this.getContext(), MBTempContainer.this.s, ((AbstractJSContainer) MBTempContainer.this).d, MBTempContainer.this.x);
                                    break;
                                }
                                break;
                        }
                    }
                    MBTempContainer.this.d0 = true;
                    MBridgeContainerView mBridgeContainerView = MBTempContainer.this.S;
                    if (mBridgeContainerView != null) {
                        mBridgeContainerView.setRewardStatus(true);
                        return;
                    }
                    return;
                }
                if (com.mbridge.msdk.util.b.a()) {
                    MBTempContainer.this.onAdClose();
                    return;
                } else {
                    MBTempContainer.this.getJSCommon().f();
                    return;
                }
            }
            if (i == 12) {
                try {
                    if (obj instanceof String) {
                        string = obj.toString();
                    } else {
                        string = "Play error but has no message.";
                    }
                } catch (Throwable th) {
                    o0.b("NotifyListener", th.getMessage());
                }
                com.mbridge.msdk.video.bt.module.orglistener.f.a(MBTempContainer.this.getContext(), MBTempContainer.this.s, ((AbstractJSContainer) MBTempContainer.this).d, string, MBTempContainer.this.x);
                if (!MBTempContainer.this.i0) {
                    if (((AbstractJSContainer) MBTempContainer.this).f.C() != 0) {
                        MBTempContainer.this.l();
                        if (MBTempContainer.this.s == null || !MBTempContainer.this.s.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).p || MBTempContainer.this.s.isCampaignIsFiltered()) {
                            MBTempContainer.this.u.a(MBTempContainer.this.M);
                        }
                    } else {
                        MBTempContainer.this.u.a(MBTempContainer.this.M, "play error");
                        MBTempContainer.this.i0 = false;
                        MBTempContainer.this.onAdClose();
                        return;
                    }
                }
            }
            com.mbridge.msdk.video.signal.j jSVideoModule = MBTempContainer.this.getJSVideoModule();
            if (i == 2) {
                i2 = 6;
            } else {
                i2 = 3;
            }
            jSVideoModule.videoOperate(i2);
            MBTempContainer.this.i0 = false;
            if (MBTempContainer.this.o0 != null && i == 2) {
                o0.b("omsdk", "mbtc skip");
                try {
                    MBTempContainer.this.o0.skipped();
                    MBTempContainer.this.o0 = null;
                } catch (Exception e2) {
                    o0.a("omsdk", e2.getMessage());
                }
            }
        }
    }

    public MBTempContainer(Context context) {
        super(context);
        this.x = 1;
        this.y = "";
        this.A = com.mbridge.msdk.foundation.same.a.F;
        this.C = false;
        this.I = "";
        this.K = new ArrayList();
        this.L = 0;
        this.N = false;
        this.P = false;
        this.Q = new k.a();
        this.T = new Handler();
        this.U = 0;
        this.V = 0;
        this.W = new b();
        this.a0 = new c();
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.g0 = false;
        this.h0 = false;
        this.i0 = false;
        this.j0 = false;
        this.k0 = false;
        this.l0 = false;
        this.n0 = null;
        this.o0 = null;
        this.p0 = null;
        this.q0 = new f();
        this.r0 = false;
        init(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void preload() {
    }

    public void setMediaPlayerUrl(String str) {
    }

    private void A() {
        if (this.s == null) {
            return;
        }
        AppletsModel appletsModel = null;
        try {
            appletsModel = AppletModelManager.getInstance().get(this.s);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        if (appletsModel != null) {
            try {
                if (appletsModel.can(0)) {
                    appletsModel.setUserClick(false);
                    appletsModel.requestWxAppletsScheme(0, new l(this.s));
                }
            } catch (Exception e3) {
                appletsModel.clearRequestState();
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    private int getCloseBtnTime() {
        CampaignEx campaignEx = this.s;
        if (campaignEx == null) {
            return 1;
        }
        boolean zA = t0.a("clsdly", campaignEx.getendcard_url());
        int iC = t0.c(this.s.getendcard_url(), "clsdly");
        if (!zA || iC < 0) {
            return this.s.getCbd() > -2 ? this.s.getCbd() : ((AbstractJSContainer) this).f.i();
        }
        return iC;
    }

    private void k() {
        if (((AbstractJSContainer) this).f == null) {
            ((AbstractJSContainer) this).f = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), ((AbstractJSContainer) this).d, ((AbstractJSContainer) this).k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
            if (mBridgeVideoView == null || ((MBridgeBaseView) mBridgeVideoView).notifyListener == null) {
                eVar.a("notify_listener", 0);
            } else {
                eVar.a("notify_listener", 1);
                com.mbridge.msdk.video.module.listener.a aVar = ((MBridgeBaseView) ((MBTempContainerDiff) this).mbridgeVideoView).notifyListener;
                if (aVar instanceof com.mbridge.msdk.video.module.listener.impl.n) {
                    eVar.a("listener_type", 1);
                } else if (aVar instanceof com.mbridge.msdk.video.module.listener.impl.m) {
                    eVar.a("listener_type", 2);
                } else {
                    eVar.a("listener_type", 3);
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = this.M;
            if (cVar != null) {
                cVar.a("2000130", eVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (isLoadSuccess()) {
            ((AbstractJSContainer) this).c.runOnUiThread(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdClose() {
        int i2;
        try {
            com.mbridge.msdk.video.bt.module.listener.b bVar = this.v;
            if (bVar == null) {
                Activity activity = ((AbstractJSContainer) this).c;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            if (((AbstractJSContainer) this).k && ((i2 = ((AbstractJSContainer) this).m) == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.I)) {
                boolean z = true;
                if (this.B != 1) {
                    z = false;
                }
                bVar.a(z, this.A);
            }
            this.v.a(this.y, this.d0, ((AbstractJSContainer) this).h);
        } catch (Exception unused) {
            Activity activity2 = ((AbstractJSContainer) this).c;
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    private void q() {
        AdSession adSession = this.n0;
        if (adSession != null) {
            try {
                MBridgeContainerView mBridgeContainerView = this.S;
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                adSession.addFriendlyObstruction(mBridgeContainerView, friendlyObstructionPurpose, null);
                View view = this.b0;
                if (view != null) {
                    this.n0.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
                }
                WindVaneWebView windVaneWebView = this.R;
                if (windVaneWebView != null) {
                    this.n0.addFriendlyObstruction(windVaneWebView, friendlyObstructionPurpose, null);
                }
                ((MBTempContainerDiff) this).mbridgeVideoView.setVideoEvents(this.o0);
                this.n0.start();
                if (this.p0 != null) {
                    VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    o0.a("omsdk", "bt:   adEvents.loaded");
                    this.p0.loaded(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
                    this.p0.impressionOccurred();
                }
            } catch (Exception e2) {
                o0.a("omsdk", e2.getMessage());
            }
        }
    }

    private void r() {
        CampaignEx campaignEx;
        int i2;
        boolean z = true;
        try {
            this.c0 = true;
            CampaignEx campaignEx2 = this.s;
            if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 2) {
                this.d0 = true;
            }
            MediaEvents mediaEvents = this.o0;
            if (mediaEvents != null && !this.d0) {
                try {
                    mediaEvents.skipped();
                    this.o0 = null;
                } catch (Exception e2) {
                    o0.a("omsdk", e2.getMessage());
                }
            }
            com.mbridge.msdk.video.bt.module.orglistener.h hVar = this.u;
            if (hVar != null) {
                if (((AbstractJSContainer) this).k && ((i2 = ((AbstractJSContainer) this).m) == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.I)) {
                    if (this.B != 1) {
                        z = false;
                    }
                    hVar.a(z, this.A);
                }
                if (!this.d0) {
                    ((AbstractJSContainer) this).h.a(0);
                }
                this.M.a(this.s);
                this.u.a(this.M, this.d0, ((AbstractJSContainer) this).h);
            }
            this.T.removeCallbacks(this.q0);
            if ((!((AbstractJSContainer) this).k && !((AbstractJSContainer) this).p) || ((campaignEx = this.s) != null && campaignEx.isDynamicView())) {
                u();
            }
            if (!((AbstractJSContainer) this).p) {
                if (((AbstractJSContainer) this).k) {
                    com.mbridge.msdk.videocommon.a.b(287, this.s);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.s);
                }
            }
            MBridgeContainerView mBridgeContainerView = this.S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.release();
            }
        } catch (Throwable th) {
            o0.b(s0, th.getMessage(), th);
        }
    }

    private void s() {
        com.mbridge.msdk.foundation.same.report.h hVar = new com.mbridge.msdk.foundation.same.report.h(getContext());
        CampaignEx campaignEx = this.s;
        if (campaignEx != null) {
            hVar.b(campaignEx.getRequestId(), this.s.getRequestIdNotice(), this.s.getId(), ((AbstractJSContainer) this).d, com.mbridge.msdk.mbsignalcommon.mraid.c.b(this.s.getId()), this.s.isBidCampaign());
            com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.s.getId());
            this.f0 = true;
        }
    }

    private void t() {
        Runnable runnable;
        int i2 = this.U;
        if (i2 == -3) {
            runnable = this.W;
        } else {
            runnable = i2 == -4 ? this.a0 : null;
        }
        if (runnable != null) {
            runnable.run();
            this.U = 0;
        }
    }

    private void u() {
        if (this.d0) {
            if (com.mbridge.msdk.util.b.a() && checkChinaSendToServerDiff(this.u)) {
                return;
            }
            o0.a(s0, "sendToServerRewardInfo");
            com.mbridge.msdk.video.module.report.b.a(this.s, ((AbstractJSContainer) this).h, ((AbstractJSContainer) this).d, ((AbstractJSContainer) this).g, this.J);
        }
    }

    private void v() {
        getJSCommon().setAdEvents(this.p0);
        getJSCommon().setAdSession(this.n0);
        getJSCommon().setVideoEvents(this.o0);
        getJSCommon().g(((AbstractJSContainer) this).j);
        getJSCommon().setUnitId(((AbstractJSContainer) this).d);
        getJSCommon().setRewardUnitSetting(((AbstractJSContainer) this).f);
        getJSCommon().a(new o(this, null));
        CampaignEx campaignEx = this.s;
        if (campaignEx != null) {
            if (campaignEx.isMraid() || this.s.isActiveOm()) {
                com.mbridge.msdk.mbsignalcommon.mraid.d dVar = new com.mbridge.msdk.mbsignalcommon.mraid.d(getContext());
                this.m0 = dVar;
                dVar.c();
                this.m0.a();
                this.m0.a(new i());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("temp_container", getWidth() + "x" + getHeight());
            if (this.R != null) {
                eVar.a("web_view", this.R.getWidth() + "x" + this.R.getHeight());
            }
            if (((MBTempContainerDiff) this).mbridgeVideoView != null) {
                eVar.a("mbridge_video_view", ((MBTempContainerDiff) this).mbridgeVideoView.getWidth() + "x" + ((MBTempContainerDiff) this).mbridgeVideoView.getHeight());
                if (((MBTempContainerDiff) this).mbridgeVideoView.mPlayerView != null) {
                    eVar.a("player_view", ((MBTempContainerDiff) this).mbridgeVideoView.mPlayerView.getWidth() + "x" + ((MBTempContainerDiff) this).mbridgeVideoView.mPlayerView.getHeight());
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = this.M;
            if (cVar != null) {
                cVar.a("2000136", eVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (isLoadSuccess()) {
            ((AbstractJSContainer) this).c.runOnUiThread(new j());
        }
    }

    public boolean canBackPress() {
        MBridgeContainerView mBridgeContainerView = this.S;
        return mBridgeContainerView == null || mBridgeContainerView.canBackPress();
    }

    public void defaultLoad(int i2, String str) {
        int i3;
        superDefaultLoad(i2, str);
        CampaignEx campaignEx = this.s;
        if (campaignEx != null && !campaignEx.isDynamicView()) {
            this.s.setTemplateRenderSucc(false);
        }
        if (!isLoadSuccess()) {
            b(i2, str);
            Activity activity = ((AbstractJSContainer) this).c;
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        b bVar = null;
        if (this.s.getPlayable_ads_without_video() == 2) {
            this.S.setCampaign(this.s);
            this.S.addOrderViewData(this.K);
            this.S.setUnitID(((AbstractJSContainer) this).d);
            this.S.setCloseDelayTime(getCloseBtnTime());
            this.S.setPlayCloseBtnTm(((AbstractJSContainer) this).f.u());
            this.S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.h(this.s, this.t, ((AbstractJSContainer) this).h, getInnerPlacementId(), ((AbstractJSContainer) this).d, new n(this, bVar), ((AbstractJSContainer) this).f.A(), ((AbstractJSContainer) this).p));
            this.S.preLoadData(this.z);
            this.z.getJSCommon().g(((AbstractJSContainer) this).j);
            SpecialsBridge.MintegralContainerView_showPlayableView(this.S);
        } else {
            b(i2, str);
            this.b0.setVisibility(8);
            loadModuleDatas();
            int iE = ((AbstractJSContainer) this).f.E();
            int h5CloseType = getH5CloseType();
            int i4 = h5CloseType != 0 ? h5CloseType : iE;
            CampaignEx campaignEx2 = this.s;
            if (campaignEx2 != null && campaignEx2.isDynamicView()) {
                ((MBTempContainerDiff) this).mbridgeVideoView.setContainerViewOnNotifyListener(new m(((AbstractJSContainer) this).c, this.s));
            }
            CampaignEx campaignEx3 = this.s;
            int iF = (campaignEx3 == null || campaignEx3.getVst() <= -2) ? ((AbstractJSContainer) this).f.F() : this.s.getVst();
            CampaignEx campaignEx4 = this.s;
            if (campaignEx4 != null && campaignEx4.getDynamicTempCode() == 5 && (i3 = this.x) > 1) {
                iF = a(iF, i3);
                this.s.setVst(iF);
            }
            int i5 = iF;
            ((MBTempContainerDiff) this).mbridgeVideoView.setVideoSkipTime(i5);
            MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
            mBridgeVideoView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.m(mBridgeVideoView, this.S, this.s, ((AbstractJSContainer) this).h, this.t, getInnerPlacementId(), ((AbstractJSContainer) this).d, i4, i5, new p(this, bVar), ((AbstractJSContainer) this).f.A(), ((AbstractJSContainer) this).p, ((AbstractJSContainer) this).f.C()));
            ((MBTempContainerDiff) this).mbridgeVideoView.setAdSession(this.n0);
            ((MBTempContainerDiff) this).mbridgeVideoView.setVideoEvents(this.o0);
            ((MBTempContainerDiff) this).mbridgeVideoView.defaultShow();
            MBridgeContainerView mBridgeContainerView = this.S;
            mBridgeContainerView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.b(((MBTempContainerDiff) this).mbridgeVideoView, mBridgeContainerView, this.s, ((AbstractJSContainer) this).h, this.t, getInnerPlacementId(), ((AbstractJSContainer) this).d, new m(((AbstractJSContainer) this).c, this.s), ((AbstractJSContainer) this).f.A(), ((AbstractJSContainer) this).p));
            this.S.defaultShow();
        }
        q();
    }

    public MBridgeContainerView findMBridgeContainerView() {
        return (MBridgeContainerView) findViewById(findID("mbridge_video_templete_container"));
    }

    public MBridgeVideoView findMBridgeVideoView() {
        return (MBridgeVideoView) findViewById(findID("mbridge_video_templete_videoview"));
    }

    public WindVaneWebView findWindVaneWebView() {
        try {
            if (!((AbstractJSContainer) this).p) {
                com.mbridge.msdk.videocommon.a.a aVarA = ((AbstractJSContainer) this).k ? com.mbridge.msdk.videocommon.a.a(287, this.s) : com.mbridge.msdk.videocommon.a.a(94, this.s);
                if (aVarA == null || !aVarA.c()) {
                    return null;
                }
                if (((AbstractJSContainer) this).k) {
                    com.mbridge.msdk.videocommon.a.b(287, this.s);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.s);
                }
                WindVaneWebView windVaneWebViewB = aVarA.b();
                if (this.g0) {
                    windVaneWebViewB.setWebViewTransparent();
                }
                return windVaneWebViewB;
            }
            CampaignEx campaignEx = this.s;
            if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
                return null;
            }
            com.mbridge.msdk.videocommon.a.a aVarB = com.mbridge.msdk.videocommon.a.b(((AbstractJSContainer) this).d + "_" + this.s.getId() + "_" + this.s.getRequestId() + "_" + this.s.getRewardTemplateMode().e());
            if (aVarB != null) {
                return aVarB.b();
            }
            return null;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e2.printStackTrace();
            return null;
        }
    }

    public AdEvents getAdEvents() {
        return this.p0;
    }

    public AdSession getAdSession() {
        return this.n0;
    }

    public CampaignEx getCampaign() {
        return this.s;
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    public int getH5CloseType() {
        com.mbridge.msdk.video.signal.impl.k kVarB = b(this.s);
        if (kVarB != null) {
            return kVarB.l();
        }
        return 0;
    }

    public int getH5MuteState() {
        com.mbridge.msdk.video.signal.impl.k kVarB = b(this.s);
        if (kVarB != null) {
            return kVarB.m();
        }
        return 0;
    }

    public String getInstanceId() {
        return this.y;
    }

    public boolean getIsShowingTransparent() {
        com.mbridge.msdk.video.signal.impl.k kVarB = b(this.s);
        if (kVarB != null) {
            return kVarB.p();
        }
        return false;
    }

    public int getLayoutID() {
        return findLayout(this.g0 ? "mbridge_reward_activity_video_templete_transparent" : "mbridge_reward_activity_video_templete");
    }

    public MediaEvents getVideoEvents() {
        return this.o0;
    }

    public boolean initViews() {
        View viewFindViewById = findViewById(findID("mbridge_video_templete_progressbar"));
        this.b0 = viewFindViewById;
        return viewFindViewById != null;
    }

    public boolean isHasDestoryed() {
        return this.C;
    }

    public boolean isLoadSuccess() {
        return this.P;
    }

    public void loadModuleDatas() {
        int i2;
        int i3;
        int h5MuteState = getH5MuteState();
        if (h5MuteState != 0) {
            ((AbstractJSContainer) this).j = h5MuteState;
        }
        int iE = ((AbstractJSContainer) this).f.E();
        int h5CloseType = getH5CloseType();
        int i4 = h5CloseType != 0 ? h5CloseType : iE;
        ((MBTempContainerDiff) this).mbridgeVideoView.setSoundState(((AbstractJSContainer) this).j);
        ((MBTempContainerDiff) this).mbridgeVideoView.setCampaign(this.s);
        ((MBTempContainerDiff) this).mbridgeVideoView.setPlayURL(this.t.g());
        CampaignEx campaignEx = this.s;
        int iF = (campaignEx == null || campaignEx.getVst() <= -2) ? ((AbstractJSContainer) this).f.F() : this.s.getVst();
        CampaignEx campaignEx2 = this.s;
        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (i3 = this.x) > 1) {
            iF = a(iF, i3);
            this.s.setVst(iF);
        }
        ((MBTempContainerDiff) this).mbridgeVideoView.setVideoSkipTime(iF);
        ((MBTempContainerDiff) this).mbridgeVideoView.setCloseAlert(((AbstractJSContainer) this).f.h());
        ((MBTempContainerDiff) this).mbridgeVideoView.setBufferTimeout(getBufferTimeout());
        int i5 = iF;
        ((MBTempContainerDiff) this).mbridgeVideoView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.n(this.z, this.s, ((AbstractJSContainer) this).h, this.t, getInnerPlacementId(), ((AbstractJSContainer) this).d, i4, iF, new p(this, null), ((AbstractJSContainer) this).f.A(), ((AbstractJSContainer) this).p, ((AbstractJSContainer) this).f.C()));
        ((MBTempContainerDiff) this).mbridgeVideoView.setShowingTransparent(this.g0);
        ((MBTempContainerDiff) this).mbridgeVideoView.setAdSession(this.n0);
        if (((AbstractJSContainer) this).k && ((i2 = ((AbstractJSContainer) this).m) == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.I)) {
            ((MBTempContainerDiff) this).mbridgeVideoView.setIVRewardEnable(i2, ((AbstractJSContainer) this).n, ((AbstractJSContainer) this).o);
            ((MBTempContainerDiff) this).mbridgeVideoView.setDialogRole(getH5DialogRole());
        }
        this.S.setCampaign(this.s);
        this.S.addOrderViewData(this.K);
        this.S.setUnitID(((AbstractJSContainer) this).d);
        this.S.setCloseDelayTime(getCloseBtnTime());
        this.S.setPlayCloseBtnTm(((AbstractJSContainer) this).f.u());
        this.S.setVideoInteractiveType(((AbstractJSContainer) this).f.D());
        this.S.setEndscreenType(((AbstractJSContainer) this).f.m());
        this.S.setVideoSkipTime(i5);
        this.S.setShowingTransparent(this.g0);
        this.S.setJSFactory(this.z);
        this.z.getJSCommon().g(((AbstractJSContainer) this).j);
        if (this.s.getPlayable_ads_without_video() == 2) {
            this.S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.h(this.s, this.t, ((AbstractJSContainer) this).h, getInnerPlacementId(), ((AbstractJSContainer) this).d, new n(this, null), ((AbstractJSContainer) this).f.A(), ((AbstractJSContainer) this).p));
            this.S.preLoadData(this.z);
            SpecialsBridge.MintegralContainerView_showPlayableView(this.S);
        } else {
            this.S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.c(this.z, this.s, ((AbstractJSContainer) this).h, this.t, getInnerPlacementId(), ((AbstractJSContainer) this).d, new m(((AbstractJSContainer) this).c, this.s), ((AbstractJSContainer) this).f.A(), ((AbstractJSContainer) this).p));
            this.S.preLoadData(this.z);
            ((MBTempContainerDiff) this).mbridgeVideoView.preLoadData(this.z);
        }
        if (this.g0) {
            this.S.setMBridgeClickMiniCardViewTransparent();
        }
    }

    public boolean n() {
        this.R = findWindVaneWebView();
        MBridgeVideoView mBridgeVideoViewFindMBridgeVideoView = findMBridgeVideoView();
        ((MBTempContainerDiff) this).mbridgeVideoView = mBridgeVideoViewFindMBridgeVideoView;
        mBridgeVideoViewFindMBridgeVideoView.setVideoLayout(this.s);
        ((MBTempContainerDiff) this).mbridgeVideoView.setIsIV(((AbstractJSContainer) this).k);
        ((MBTempContainerDiff) this).mbridgeVideoView.setUnitId(((AbstractJSContainer) this).d);
        ((MBTempContainerDiff) this).mbridgeVideoView.setCamPlayOrderCallback(this.w, this.K, this.x, this.L);
        if (((AbstractJSContainer) this).p) {
            ((MBTempContainerDiff) this).mbridgeVideoView.setNotchPadding(this.E, this.F, this.G, this.H);
        }
        MBridgeContainerView mBridgeContainerViewFindMBridgeContainerView = findMBridgeContainerView();
        this.S = mBridgeContainerViewFindMBridgeContainerView;
        if (((AbstractJSContainer) this).p) {
            mBridgeContainerViewFindMBridgeContainerView.setNotchPadding(this.D, this.E, this.F, this.G, this.H);
        }
        if (q0.a().a("i_l_s_t_r_i", false)) {
            ((MBTempContainerDiff) this).mbridgeVideoView.setPlayerViewAttachListener(new d());
        }
        ((MBTempContainerDiff) this).mbridgeVideoView.setIPlayVideoViewLayoutCallBack(new e());
        return (((MBTempContainerDiff) this).mbridgeVideoView == null || this.S == null || !initViews()) ? false : true;
    }

    public boolean o() {
        if (((MBTempContainerDiff) this).mbridgeVideoView == null) {
            return false;
        }
        if (com.mbridge.msdk.util.b.a()) {
            return ((MBTempContainerDiff) this).mbridgeVideoView.isShowingAlertView() || checkChinaShowingAlertViewState() || ((MBTempContainerDiff) this).mbridgeVideoView.isRewardPopViewShowing();
        }
        return ((MBTempContainerDiff) this).mbridgeVideoView.isShowingAlertView() || ((MBTempContainerDiff) this).mbridgeVideoView.isRewardPopViewShowing();
    }

    public void onBackPressed() {
        MBridgeContainerView mBridgeContainerView;
        MBridgeContainerView mBridgeContainerView2;
        MBridgeVideoView mBridgeVideoView;
        MBridgeVideoView mBridgeVideoView2;
        if (this.g0 && (mBridgeVideoView2 = ((MBTempContainerDiff) this).mbridgeVideoView) != null) {
            mBridgeVideoView2.notifyVideoClose();
            return;
        }
        CampaignEx campaignEx = this.s;
        if (((campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.s.getRewardTemplateMode().f() == 5002010) || this.i0) && (mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView) != null) {
            if (!mBridgeVideoView.isMiniCardShowing()) {
                ((MBTempContainerDiff) this).mbridgeVideoView.onBackPress();
                return;
            }
            MBridgeContainerView mBridgeContainerView3 = this.S;
            if (mBridgeContainerView3 != null) {
                mBridgeContainerView3.onMiniEndcardBackPress();
                return;
            }
            return;
        }
        if (this.k0 && (mBridgeContainerView2 = this.S) != null) {
            mBridgeContainerView2.onPlayableBackPress();
            return;
        }
        if (this.j0 && (mBridgeContainerView = this.S) != null) {
            mBridgeContainerView.onEndcardBackPress();
        }
        if (getJSCommon().a()) {
            if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                getActivityProxy().e();
                return;
            }
            return;
        }
        if (!canBackPress()) {
            o0.a(s0, "onBackPressed can't excute");
            return;
        }
        Activity activity = ((AbstractJSContainer) this).c;
        if (activity == null || ((AbstractJSContainer) this).p || this.l0) {
            return;
        }
        this.l0 = true;
        activity.onBackPressed();
    }

    public void onDestroy() {
        if (this.C) {
            return;
        }
        this.C = true;
        super.onDestroy();
        try {
            if (com.mbridge.msdk.util.b.a()) {
                setChinaDestroy();
            }
            MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.releasePlayer();
            }
            WindVaneWebView windVaneWebView = this.R;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.R.clearWebView();
                this.R.release();
            }
            if (this.v != null) {
                this.v = null;
            }
            this.T.removeCallbacks(this.W);
            this.T.removeCallbacks(this.a0);
            getJSCommon().release();
            if (((AbstractJSContainer) this).k) {
                com.mbridge.msdk.setting.h.b().g(((AbstractJSContainer) this).d);
            }
            if (!this.c0) {
                r();
            }
            if (!this.f0) {
                s();
            }
            com.mbridge.msdk.mbsignalcommon.mraid.d dVar = this.m0;
            if (dVar != null) {
                dVar.d();
            }
            if (this.n0 != null) {
                o0.b("omsdk", "tc onDestroy");
                this.n0.removeAllFriendlyObstructions();
                this.n0.finish();
                this.n0 = null;
            }
            if (!((AbstractJSContainer) this).p) {
                if (isLoadSuccess()) {
                    this.T.postDelayed(new g(), 100L);
                } else {
                    Activity activity = ((AbstractJSContainer) this).c;
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }
            if (!this.f0) {
                s();
            }
            com.mbridge.msdk.video.bt.component.d.c().a(this.y);
        } catch (Throwable th) {
            o0.a(s0, th.getMessage());
        }
    }

    public void p() {
        ViewGroup viewGroup;
        List<CampaignEx> list;
        WindVaneWebView windVaneWebView = this.R;
        this.z = new com.mbridge.msdk.video.signal.factory.b(((AbstractJSContainer) this).c, windVaneWebView, ((MBTempContainerDiff) this).mbridgeVideoView, this.S, this.s, new o(this, null));
        CampaignEx campaignEx = this.s;
        if (campaignEx != null && campaignEx.getDynamicTempCode() == 5 && (list = this.K) != null) {
            this.z.a(list);
        }
        registerJsFactory(this.z);
        com.mbridge.msdk.foundation.feedback.b.b().a(((AbstractJSContainer) this).d + "_1", new h());
        q();
        if (windVaneWebView == null) {
            defaultLoad(0, "preload template webview is null or load error");
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.r.findViewById(g0.a(getContext(), "mbridge_video_templete_webview_parent", "id"));
        windVaneWebView.setApiManagerJSFactory(this.z);
        if (windVaneWebView.getParent() != null) {
            defaultLoad(0, "preload template webview is null or load error");
            return;
        }
        if (windVaneWebView.getObject() instanceof com.mbridge.msdk.video.signal.impl.k) {
            v();
            getJSContainerModule().readyStatus(((com.mbridge.msdk.video.signal.impl.k) windVaneWebView.getObject()).v());
            z();
            ((com.mbridge.msdk.video.signal.impl.a) ((com.mbridge.msdk.video.signal.impl.k) windVaneWebView.getObject())).m.onInitSuccess();
            if (((AbstractJSContainer) this).p) {
                getJSCommon().setWebViewFront(this.V);
            }
        }
        if (getJSCommon().b() == 1 && (viewGroup = (ViewGroup) this.r.findViewById(g0.a(getContext(), "mbridge_video_templete_webview_parent", "id"))) != null) {
            ((ViewGroup) this.r).removeView(viewGroup);
            ((ViewGroup) this.r).addView(viewGroup, 1);
        }
        viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
    }

    public void receiveSuccess() {
        o0.a(s0, "receiveSuccess ,start hybrid");
        this.T.removeCallbacks(this.a0);
        this.T.postDelayed(this.q0, 250L);
    }

    public void registerErrorListener(k kVar) {
        this.Q = kVar;
    }

    public void setAdEvents(AdEvents adEvents) {
        this.p0 = adEvents;
        com.mbridge.msdk.video.signal.factory.b bVar = this.z;
        if (bVar == null || bVar.getJSCommon() == null) {
            return;
        }
        this.z.getJSCommon().setAdEvents(adEvents);
    }

    public void setAdSession(AdSession adSession) {
        this.n0 = adSession;
        com.mbridge.msdk.video.signal.factory.b bVar = this.z;
        if (bVar != null && bVar.getJSCommon() != null) {
            this.z.getJSCommon().setAdSession(adSession);
        }
        MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setAdSession(adSession);
        }
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.listener.a aVar, int i2) {
        this.w = aVar;
        this.x = i2;
    }

    public void setCampOrderViewData(List<CampaignEx> list, int i2) {
        if (list != null) {
            this.K = list;
        }
        this.L = i2;
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.s = campaignEx;
        if (campaignEx != null) {
            com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(campaignEx.getCurrentLocalRid());
            this.M = cVarA;
            if (cVarA == null) {
                this.M = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.M.h(campaignEx.getCurrentLocalRid());
            this.M.a(campaignEx);
            if (TextUtils.isEmpty(campaignEx.getCampaignUnitId()) && !TextUtils.isEmpty(((AbstractJSContainer) this).d)) {
                campaignEx.setCampaignUnitId(((AbstractJSContainer) this).d);
            }
            AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
            if (appletsModel != null) {
                this.r0 = appletsModel.isSupportWxScheme();
            }
            com.mbridge.msdk.foundation.feedback.b.b().a(campaignEx.getCampaignUnitId() + "_1", campaignEx);
        }
    }

    public void setCampaignDownLoadTask(com.mbridge.msdk.videocommon.download.a aVar) {
        this.t = aVar;
    }

    public void setCampaignExpired(boolean z) {
        try {
            CampaignEx campaignEx = this.s;
            if (campaignEx != null) {
                if (z) {
                    campaignEx.setSpareOfferFlag(1);
                    if (!com.mbridge.msdk.util.b.a()) {
                        com.mbridge.msdk.videocommon.setting.c cVar = ((AbstractJSContainer) this).f;
                        if (cVar != null) {
                            if (cVar.A() == 1) {
                                this.s.setCbt(1);
                            } else {
                                this.s.setCbt(0);
                            }
                        }
                    } else if (((AbstractJSContainer) this).l) {
                        this.s.setCbt(0);
                    } else {
                        com.mbridge.msdk.videocommon.setting.c cVar2 = ((AbstractJSContainer) this).f;
                        if (cVar2 != null) {
                            if (cVar2.A() == 1) {
                                this.s.setCbt(1);
                            } else {
                                this.s.setCbt(0);
                            }
                        }
                    }
                } else {
                    campaignEx.setSpareOfferFlag(0);
                    this.s.setCbt(0);
                }
            }
        } catch (Exception e2) {
            o0.b(s0, e2.getMessage());
        }
    }

    public void setDeveloperExtraData(String str) {
        this.J = str;
    }

    public void setInstanceId(String str) {
        this.y = str;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.z = bVar;
    }

    public void setMBridgeTempCallback(com.mbridge.msdk.video.bt.module.listener.b bVar) {
        this.v = bVar;
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5, int i6) {
        this.D = i2;
        this.E = i3;
        this.F = i4;
        this.G = i5;
        this.H = i6;
        String strA = b0.a(i2, i3, i4, i5, i6);
        this.I = strA;
        o0.b(s0, strA);
        if (getJSCommon() != null && !TextUtils.isEmpty(this.I)) {
            getJSCommon().a(this.I);
            if (this.R != null && !TextUtils.isEmpty(this.I)) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.R, "oncutoutfetched", Base64.encodeToString(this.I.getBytes(), 0));
            }
        }
        MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setNotchPadding(i3, i4, i5, i6);
        }
        MBridgeContainerView mBridgeContainerView = this.S;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.setNotchPadding(i2, i3, i4, i5, i6);
        }
    }

    public void setShowRewardListener(com.mbridge.msdk.video.bt.module.orglistener.h hVar) {
        this.u = hVar;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.o0 = mediaEvents;
        com.mbridge.msdk.video.signal.factory.b bVar = this.z;
        if (bVar != null && bVar.getJSCommon() != null) {
            this.z.getJSCommon().setVideoEvents(mediaEvents);
        }
        MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setVideoEvents(mediaEvents);
        }
    }

    public void setWebViewFront(int i2) {
        this.V = i2;
    }

    public void superDefaultLoad(int i2, String str) {
        this.T.removeCallbacks(this.W);
        this.T.removeCallbacks(this.a0);
        this.Q.a(true);
        WindVaneWebView windVaneWebView = this.R;
        if (windVaneWebView != null) {
            windVaneWebView.setVisibility(8);
        }
    }

    public void x() {
        if (this.N) {
            setMatchParent();
        }
    }

    public void z() {
        int iG;
        int iF;
        try {
            if (this.R != null) {
                int i2 = getResources().getConfiguration().orientation;
                if (getIsShowingTransparent()) {
                    iG = t0.i(getContext());
                    iF = t0.h(getContext());
                    if (com.mbridge.msdk.foundation.tools.e.a(getContext())) {
                        int iC = t0.c(getContext());
                        if (i2 == 2) {
                            iG += iC;
                        } else {
                            iF += iC;
                        }
                    }
                } else {
                    iG = t0.g(getContext());
                    iF = t0.f(getContext());
                }
                int iB = this.s.getRewardTemplateMode().b();
                if (a(this.s) == 1) {
                    iB = i2;
                }
                getJSNotifyProxy().a(i2, iB, iG, iF);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.mbridge.msdk.foundation.same.a.l, t0.d(getContext()));
                try {
                    if (((AbstractJSContainer) this).h != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", ((AbstractJSContainer) this).h.c());
                        jSONObject2.put("amount", ((AbstractJSContainer) this).h.a());
                        jSONObject2.put("id", ((AbstractJSContainer) this).i);
                        jSONObject.put("userId", ((AbstractJSContainer) this).g);
                        jSONObject.put("reward", jSONObject2);
                        jSONObject.put("playVideoMute", ((AbstractJSContainer) this).j);
                        jSONObject.put("extra", this.J);
                    }
                } catch (JSONException e2) {
                    o0.a(s0, e2.getMessage());
                } catch (Exception e3) {
                    o0.a(s0, e3.getMessage());
                }
                String string = jSONObject.toString();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(aq.c, 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000133", this.s, eVar);
                getJSNotifyProxy().a(string);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.R, "oncutoutfetched", Base64.encodeToString(this.I.getBytes(), 0));
                getJSCommon().b(true);
                if (com.mbridge.msdk.util.b.a()) {
                    setChinaCallBackStatus(this.R);
                }
                loadModuleDatas();
                this.T.postDelayed(this.W, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
    }

    private int getBufferTimeout() {
        try {
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC == null) {
                com.mbridge.msdk.videocommon.setting.b.b().a();
            }
            if (aVarC != null) {
                return (int) aVarC.i();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 5;
    }

    public int findID(String str) {
        return g0.a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return g0.a(getContext(), str, "layout");
    }

    public int getH5DialogRole() {
        if (getJSCommon() != null) {
            return getJSCommon().d();
        }
        return 1;
    }

    public void init(Context context) {
        this.O = LayoutInflater.from(context);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onCreate() {
        k();
        try {
            A();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        this.l0 = false;
        try {
            if (((AbstractJSContainer) this).p) {
                CampaignEx campaignEx = this.s;
                if (campaignEx != null && campaignEx.isDynamicView()) {
                    this.u = new com.mbridge.msdk.video.bt.module.orglistener.d(getContext(), ((AbstractJSContainer) this).k, ((AbstractJSContainer) this).f, this.s, this.u, getInnerPlacementId(), ((AbstractJSContainer) this).d);
                } else {
                    this.u = new com.mbridge.msdk.video.bt.module.orglistener.c(this.v, this.y);
                }
            } else {
                this.u = new com.mbridge.msdk.video.bt.module.orglistener.d(getContext(), ((AbstractJSContainer) this).k, ((AbstractJSContainer) this).f, this.s, this.u, getInnerPlacementId(), ((AbstractJSContainer) this).d);
            }
            registerErrorListener(new com.mbridge.msdk.video.bt.module.orglistener.e(this.M, this.u));
            a(((AbstractJSContainer) this).f, this.s);
            setShowingTransparent();
            int layoutID = getLayoutID();
            if (!g0.a(layoutID)) {
                b("layoutID not found");
                return;
            }
            View viewInflate = this.O.inflate(layoutID, (ViewGroup) null);
            this.r = viewInflate;
            addView(viewInflate, getContentLayoutParams());
            x();
            if (!n()) {
                this.Q.onError("not found View IDS");
                Activity activity = ((AbstractJSContainer) this).c;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            this.P = true;
            p();
        } catch (Throwable th) {
            th.printStackTrace();
            b("onCreate error" + th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onPause() {
        super.onPause();
        this.e0 = true;
        try {
            getJSVideoModule().videoOperate(2);
            MBridgeContainerView mBridgeContainerView = this.S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnPause();
            }
            MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityPause();
            }
        } catch (Throwable th) {
            o0.b(s0, th.getMessage(), th);
        }
    }

    public void onResume() {
        Activity activity;
        super.onResume();
        t();
        try {
            if (((MBTempContainerDiff) this).mbridgeVideoView != null && !o() && !((MBTempContainerDiff) this).mbridgeVideoView.isMiniCardShowing() && !com.mbridge.msdk.foundation.feedback.b.f) {
                ((MBTempContainerDiff) this).mbridgeVideoView.setCover(false);
            }
            MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityResume();
            }
            MBridgeContainerView mBridgeContainerView = this.S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnResume();
            }
            if (this.e0 && !o() && !com.mbridge.msdk.foundation.feedback.b.f) {
                getJSVideoModule().videoOperate(1);
            }
            Activity activity2 = ((AbstractJSContainer) this).c;
            if (activity2 != null) {
                t0.a(activity2.getWindow().getDecorView());
            }
            if (this.g0 && this.h0 && (activity = ((AbstractJSContainer) this).c) != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            o0.b(s0, th.getMessage(), th);
        }
    }

    public void onStop() {
        super.onStop();
        MBridgeVideoView mBridgeVideoView = ((MBTempContainerDiff) this).mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(true);
            ((MBTempContainerDiff) this).mbridgeVideoView.onActivityStop();
        }
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setShowingTransparent() {
        Activity activity;
        boolean isShowingTransparent = getIsShowingTransparent();
        this.g0 = isShowingTransparent;
        if (!isShowingTransparent) {
            int iA = g0.a(getContext(), "mbridge_reward_theme", "style");
            if (g0.a(iA) && (activity = ((AbstractJSContainer) this).c) != null) {
                activity.setTheme(iA);
            }
        }
    }

    public void b(String str) {
        com.mbridge.msdk.video.bt.module.orglistener.h hVar = this.u;
        if (hVar != null) {
            hVar.a(this.M, str);
        }
        super.b(str);
    }

    private int a(int i2, int i3) {
        List<CampaignEx> list;
        if (i2 < 0 || (list = this.K) == null || list.size() == 0 || i3 <= 1) {
            return i2;
        }
        int videoLength = 0;
        for (int i4 = 0; i4 < i3 - 1; i4++) {
            if (this.K.get(i4) != null) {
                videoLength += this.K.get(i4).getVideoLength();
            }
        }
        if (i2 > videoLength) {
            return i2 - videoLength;
        }
        return 0;
    }

    private void b(int i2, String str) {
        try {
            com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
            mVar.j("2000037");
            mVar.h("code=" + i2 + ",desc=" + str);
            CampaignEx campaignEx = this.s;
            mVar.t((campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? "" : this.s.getRewardTemplateMode().e());
            mVar.u(((AbstractJSContainer) this).d);
            CampaignEx campaignEx2 = this.s;
            mVar.b(campaignEx2 != null ? campaignEx2.getId() : "");
            CampaignEx campaignEx3 = this.s;
            if (campaignEx3 != null && !TextUtils.isEmpty(campaignEx3.getRequestId())) {
                mVar.n(this.s.getRequestId());
            }
            CampaignEx campaignEx4 = this.s;
            if (campaignEx4 != null && !TextUtils.isEmpty(campaignEx4.getRequestIdNotice())) {
                mVar.o(this.s.getRequestIdNotice());
            }
            int iS = k0.s(getContext());
            mVar.c(iS);
            mVar.l(k0.a(getContext(), iS));
            com.mbridge.msdk.foundation.same.report.o.i(mVar);
        } catch (Throwable th) {
            o0.b(s0, th.getMessage(), th);
        }
    }

    public MBTempContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = 1;
        this.y = "";
        this.A = com.mbridge.msdk.foundation.same.a.F;
        this.C = false;
        this.I = "";
        this.K = new ArrayList();
        this.L = 0;
        this.N = false;
        this.P = false;
        this.Q = new k.a();
        this.T = new Handler();
        this.U = 0;
        this.V = 0;
        this.W = new b();
        this.a0 = new c();
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.g0 = false;
        this.h0 = false;
        this.i0 = false;
        this.j0 = false;
        this.k0 = false;
        this.l0 = false;
        this.n0 = null;
        this.o0 = null;
        this.p0 = null;
        this.q0 = new f();
        this.r0 = false;
        init(context);
    }
}
