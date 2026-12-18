package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.listener.b;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.videocommon.download.d;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MBridgeAlertWebview extends MBridgeH5EndCardView {
    private String P;

    public class a extends b {
        public void a(WebView webView, String str) {
            super.a(webView, str);
            o0.b("MBridgeAlertWebview", "finish+" + str);
            f.a().a(webView);
        }

        public a() {
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            o0.b("MBridgeAlertWebview", "onReceivedError");
            if (((MBridgeH5EndCardView) MBridgeAlertWebview.this).u) {
                return;
            }
            o0.a("MBridgeBaseView", "onReceivedError,url:" + str2);
            MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
            j.a(((MBridgeBaseView) mBridgeAlertWebview).a, ((MBridgeBaseView) mBridgeAlertWebview).b, mBridgeAlertWebview.P, ((MBridgeH5EndCardViewDiff) MBridgeAlertWebview.this).unitId, 2, str, 1);
            ((MBridgeH5EndCardView) MBridgeAlertWebview.this).u = true;
        }

        public void a(WebView webView, int i) {
            String str;
            super.a(webView, i);
            o0.b("MBridgeAlertWebview", "readyState  :  " + i);
            MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
            if (((MBridgeH5EndCardView) mBridgeAlertWebview).u) {
                return;
            }
            boolean z = i == 1;
            ((MBridgeH5EndCardView) mBridgeAlertWebview).t = z;
            if (z) {
                str = "readyState state is " + i;
            } else {
                str = "";
            }
            String str2 = str;
            MBridgeAlertWebview mBridgeAlertWebview2 = MBridgeAlertWebview.this;
            j.a(((MBridgeBaseView) mBridgeAlertWebview2).a, ((MBridgeBaseView) mBridgeAlertWebview2).b, mBridgeAlertWebview2.P, ((MBridgeH5EndCardViewDiff) MBridgeAlertWebview.this).unitId, i, str2, 1);
        }
    }

    public MBridgeAlertWebview(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.mintegral.msdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public MBridgeAlertWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    public String getURL() {
        if (TextUtils.isEmpty(((MBridgeH5EndCardViewDiff) this).unitId)) {
            return "";
        }
        String strC = com.mbridge.msdk.videocommon.setting.b.b().a(c.m().b(), ((MBridgeH5EndCardViewDiff) this).unitId, false).c();
        this.P = strC;
        return !TextUtils.isEmpty(strC) ? d.a().a(this.P) : "";
    }

    public void webviewshow() {
        RelativeLayout relativeLayout = ((MBridgeH5EndCardView) this).n;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(0);
        }
        super.webviewshow();
        j.a(((MBridgeBaseView) this).a, ((MBridgeBaseView) this).b, this.P, ((MBridgeH5EndCardViewDiff) this).unitId, 2, 1);
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        String url = getURL();
        if (((MBridgeBaseView) this).e && ((MBridgeBaseView) this).b != null && !TextUtils.isEmpty(url)) {
            com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(((MBridgeBaseView) this).b);
            aVar.a(((MBridgeBaseView) this).b.getAppName());
            ((MBridgeH5EndCardView) this).p.setDownloadListener(aVar);
            ((MBridgeH5EndCardView) this).p.setCampaignId(((MBridgeBaseView) this).b.getId());
            setCloseVisible(8);
            ((MBridgeH5EndCardView) this).p.setApiManagerJSFactory(bVar);
            ((MBridgeH5EndCardView) this).p.setWebViewListener(new a());
            setHtmlSource(com.mbridge.msdk.videocommon.download.f.a().a(url));
            ((MBridgeH5EndCardView) this).t = false;
            if (TextUtils.isEmpty(((MBridgeH5EndCardView) this).s)) {
                o0.a("MBridgeBaseView", "load url:" + url);
                MintegralNetworkBridge.webviewLoadUrl(((MBridgeH5EndCardView) this).p, url);
            } else {
                o0.a("MBridgeBaseView", "load html...");
                MintegralNetworkBridge.webviewLoadDataWithBaseURL(((MBridgeH5EndCardView) this).p, url, ((MBridgeH5EndCardView) this).s, "text/html", C.UTF8_NAME, null);
            }
            ((MBridgeH5EndCardView) this).p.setBackgroundColor(0);
            setBackgroundColor(0);
            return;
        }
        ((MBridgeBaseView) this).notifyListener.a(101, "");
    }
}
