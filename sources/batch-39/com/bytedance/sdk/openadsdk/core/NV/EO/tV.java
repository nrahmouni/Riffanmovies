package com.bytedance.sdk.openadsdk.core.NV.EO;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import com.bytedance.sdk.component.DmF.vCE;
import com.bytedance.sdk.component.adexpress.MY.EV;
import com.bytedance.sdk.component.adexpress.MY.bWL;
import com.bytedance.sdk.openadsdk.core.model.ea;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.core.widget.IlO.Cc;
import com.bytedance.sdk.openadsdk.utils.ssS;
import com.bytedance.sdk.openadsdk.utils.xF;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class tV implements EV, EO<vCE> {
    private int Bc;
    private String Cc;
    private vCE EO;
    private Context IlO;
    private oeT MY;
    private vSq tV;
    private IlO vCE;

    public void IlO() {
        this.EO = new vCE(this.IlO);
        Bc();
        lEW();
        ssS.IlO(this.EO, false, this.MY.fHv(), false, new ssS.MY() { // from class: com.bytedance.sdk.openadsdk.core.NV.EO.tV.1
            public void IlO(View view, boolean z) {
            }

            public void IlO(boolean z) {
                tV.this.IlO(z);
            }

            public void IlO() {
                tV.this.IlO(true);
            }

            public void MY() {
                tV.this.IlO(false);
            }
        }, null);
    }

    public void IlO(View view, int i, com.bytedance.sdk.component.adexpress.EO eo) {
    }

    public void IlO(bWL bwl) {
    }

    private void Bc() {
        this.EO.setBackgroundColor(0);
        this.EO.setBackgroundResource(R.color.transparent);
        this.EO.setVisibility(8);
        IlO(this.EO);
        if (this.MY != null) {
            this.EO.setWebViewClient(new Cc(this.IlO, this.tV, this.MY.ED(), null, false));
        }
        com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().IlO(this.EO, this.tV);
        this.EO.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.tV(this.tV));
    }

    private void lEW() {
        vSq vsq = new vSq(this.IlO);
        this.tV = vsq;
        vsq.MY(this.EO).IlO(this.MY).EO(this.MY.ED()).tV(this.MY.KT()).Cc(this.MY.tcT()).IlO(com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(0.0f, 0.0f, false, this.MY, null, null)).IlO(this).IlO(this.EO);
    }

    public vSq Cc() {
        return this.tV;
    }

    public void EO() {
        vSq vsq = this.tV;
        if (vsq != null) {
            vsq.EO();
        }
        this.tV = null;
        try {
            vCE vce = this.EO;
            if (vce != null) {
                ViewGroup viewGroup = (ViewGroup) vce.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.EO);
                }
                this.EO.zPa();
            }
        } catch (Throwable unused) {
        }
    }

    public void MY() {
        if (TextUtils.isEmpty(this.Cc)) {
            this.EO.setVisibility(8);
        } else {
            this.EO.a_(this.Cc);
        }
    }

    /* JADX INFO: renamed from: vCE, reason: merged with bridge method [inline-methods] */
    public vCE tV() {
        return this.EO;
    }

    public tV(Context context, oeT oet) {
        this.Bc = 1;
        this.IlO = context;
        this.MY = oet;
        this.Bc = oet.BES();
        this.Cc = ea.MY(this.MY).IlO(this.Bc == 1);
    }

    public void IlO(IlO ilO) {
        this.vCE = ilO;
    }

    private void IlO(vCE vce) {
        if (vce == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.IlO.EO.IlO(this.IlO).IlO(false).IlO(vce.getWebView());
            vce.setVerticalScrollBarEnabled(false);
            vce.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.IlO.EO.IlO(vce);
            vce.bWL();
            vce.setUserAgentString(xF.IlO(vce.getWebView(), 7206));
            vce.setMixedContentMode(0);
            vce.setJavaScriptEnabled(true);
            vce.setJavaScriptCanOpenWindowsAutomatically(true);
            vce.setDomStorageEnabled(true);
            vce.setDatabaseEnabled(true);
            vce.setAllowFileAccess(false);
            vce.setSupportZoom(true);
            vce.setBuiltInZoomControls(true);
            vce.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            vce.setUseWideViewPort(true);
            vce.setCacheMode(-1);
        } catch (Exception unused) {
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.lEW.bWL bwl) {
        vSq vsq = this.tV;
        if (vsq != null) {
            vsq.IlO(bwl);
        }
    }

    public void IlO(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", z ? 0 : 1);
        } catch (Exception e) {
            e.getMessage();
        }
        this.tV.IlO("visibleStateChange", jSONObject);
    }
}
