package com.bytedance.sdk.openadsdk.core.EO;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.vSq;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Bc extends PAGBannerAd {
    private boolean Bc;
    private boolean Cc;
    private int DmF;
    public AdSlot EO;
    private List<com.bytedance.sdk.openadsdk.core.EO.IlO> EV;
    public Context IlO;
    public vAh MY;
    private final AtomicBoolean NV = new AtomicBoolean(false);
    private int lEW;
    private boolean tV;
    private Cc vCE;

    public interface IlO {
        void IlO();
    }

    private void IlO(vAh vah) {
        com.bytedance.sdk.openadsdk.core.model.IlO ilOIuH;
        if (vah == null || (ilOIuH = vah.iuH()) == null) {
            return;
        }
        this.Bc = ilOIuH.hp() && ilOIuH.tV().size() > 1;
    }

    private void MY(vAh vah) {
        com.bytedance.sdk.openadsdk.core.model.IlO ilOIuH;
        if (vah == null || (ilOIuH = vah.iuH()) == null) {
            return;
        }
        this.EV = new ArrayList();
        int size = ilOIuH.tV().size();
        if (!this.Bc) {
            this.EV.add(new com.bytedance.sdk.openadsdk.core.EO.IlO(this.IlO, vah, this.EO, this, false));
            return;
        }
        this.vCE = new Cc(ilOIuH.NV(), this.IlO, this.lEW, this.DmF);
        for (int i = 0; i < size; i++) {
            this.EO.setExpressViewAccepted(((this.lEW - BS.EO(this.IlO, ilOIuH.NV().Cc())) - BS.EO(this.IlO, ilOIuH.NV().vCE())) - (BS.EO(this.IlO, ilOIuH.NV().Bc()) * 2), this.DmF);
            oeT oet = (oeT) ilOIuH.tV().get(i);
            if (i != 0) {
                IlO(i, oet);
            }
            com.bytedance.sdk.openadsdk.core.EO.IlO ilO = new com.bytedance.sdk.openadsdk.core.EO.IlO(this.IlO, oet, this.EO, this, true);
            ilO.IlO(i);
            this.EV.add(ilO);
        }
        this.vCE.IlO(this.EV);
    }

    public void destroy() {
        try {
            List<com.bytedance.sdk.openadsdk.core.EO.IlO> list = this.EV;
            if (list == null || list.isEmpty()) {
                return;
            }
            if (this.Bc) {
                this.vCE.IlO();
            } else {
                this.EV.get(0).Bc();
            }
        } catch (Throwable unused) {
        }
    }

    public PAGBannerSize getBannerSize() {
        return this.EO != null ? new PAGBannerSize(this.lEW, this.DmF) : new PAGBannerSize(0, 0);
    }

    public View getBannerView() {
        try {
            List<com.bytedance.sdk.openadsdk.core.EO.IlO> list = this.EV;
            if (list != null && !list.isEmpty()) {
                return this.Bc ? this.vCE.MY() : this.EV.get(0).IlO();
            }
        } catch (Throwable unused) {
        }
        return new View(this.IlO);
    }

    public Object getExtraInfo(String str) {
        vAh vah = this.MY;
        if (vah == null || vah.tN() == null) {
            return null;
        }
        try {
            return this.MY.tN().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("PAGBannerAdImpl", th.getMessage());
            return null;
        }
    }

    public Map<String, Object> getMediaExtraInfo() {
        vAh vah = this.MY;
        if (vah != null) {
            return vah.tN();
        }
        return null;
    }

    public void loss(Double d, String str, String str2) {
        if (this.Cc) {
            return;
        }
        vSq.IlO(this.MY, d, str, str2);
        this.Cc = true;
    }

    public void setAdInteractionCallback(final PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        List<com.bytedance.sdk.openadsdk.core.EO.IlO> list = this.EV;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.EV.size(); i++) {
            this.EV.get(i).IlO(new PAGBannerAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.core.EO.Bc.1
                public void onAdClicked() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdClicked();
                    }
                }

                public void onAdDismissed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdDismissed();
                    }
                }

                public void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdShowFailed(pAGErrorModel);
                    }
                }

                public void onAdShowed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2;
                    if (!Bc.this.NV.compareAndSet(false, true) || (pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback) == null) {
                        return;
                    }
                    pAGBannerAdInteractionCallback2.onAdShowed();
                }
            });
        }
    }

    public void setAdInteractionListener(final PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        List<com.bytedance.sdk.openadsdk.core.EO.IlO> list = this.EV;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.EV.size(); i++) {
            this.EV.get(i).IlO(new PAGBannerAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.core.EO.Bc.2
                public void onAdClicked() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdClicked();
                    }
                }

                public void onAdDismissed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdDismissed();
                    }
                }

                public void onAdShowed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2;
                    if (!Bc.this.NV.compareAndSet(false, true) || (pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener) == null) {
                        return;
                    }
                    pAGBannerAdInteractionListener2.onAdShowed();
                }
            });
        }
    }

    public void win(Double d) {
        if (this.tV) {
            return;
        }
        vSq.IlO(this.MY, d);
        this.tV = true;
    }

    public Bc(Context context, vAh vah, AdSlot adSlot) {
        this.lEW = 0;
        this.DmF = 0;
        this.IlO = context;
        this.MY = vah;
        this.EO = adSlot;
        this.lEW = (int) adSlot.getExpressViewAcceptedWidth();
        this.DmF = (int) this.EO.getExpressViewAcceptedHeight();
        IlO(this.MY);
        MY(vah);
    }

    public boolean IlO() {
        return this.Bc;
    }

    private void IlO(int i, oeT oet) {
        if (i != 0) {
            if (!TextUtils.isEmpty(oet.mmj())) {
                oet.DmF("0");
            }
            Map mapTN = oet.tN();
            if (mapTN == null || !mapTN.containsKey("price")) {
                return;
            }
            mapTN.put("price", "0");
        }
    }
}
