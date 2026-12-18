package com.bytedance.sdk.openadsdk.IlO.MY;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.zPa;
import com.bytedance.sdk.openadsdk.utils.pP;
import com.bytedance.sdk.openadsdk.utils.vSq;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class lEW extends PAGNativeAd {
    public String Bc;
    public int Cc;
    private boolean DmF;
    public final Context EO;
    public zPa IlO;
    public final oeT MY;
    private boolean lEW;
    public IlO tV;
    public int vCE;

    private String IlO(int i) {
        if (i != 1) {
            return i != 2 ? "embeded_ad" : "interaction";
        }
        return "banner_ad";
    }

    private List<View> IlO(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null || list == null || list.size() <= 0) {
            return;
        }
        IlO(viewGroup, null, list, list2, view, new Bc(pAGNativeAdInteractionListener));
    }

    public void showPrivacyActivity() {
    }

    public boolean Bc() {
        oeT oet = this.MY;
        return (oet == null || oet.Jz() == 5 || cl.tV().EO(this.vCE) != 1) ? false : true;
    }

    public Object getExtraInfo(String str) {
        oeT oet = this.MY;
        if (oet == null || oet.tN() == null) {
            return null;
        }
        try {
            return this.MY.tN().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTNativeAdImpl", th.getMessage());
            return null;
        }
    }

    public Map<String, Object> getMediaExtraInfo() {
        oeT oet = this.MY;
        if (oet != null) {
            return oet.tN();
        }
        return null;
    }

    public PAGNativeAdData getNativeAdData() {
        return new tV(lEW());
    }

    public IlO lEW() {
        return this.tV;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.DmF) {
            return;
        }
        vSq.IlO(this.MY, d, str, str2);
        this.DmF = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.lEW) {
            return;
        }
        vSq.IlO(this.MY, d);
        this.lEW = true;
    }

    public lEW(@NonNull Context context, @NonNull oeT oet, int i, boolean z) {
        this.MY = oet;
        this.EO = context;
        this.Cc = i;
        this.vCE = oet.hFV();
        String strEO = zLG.EO(i);
        this.Bc = strEO;
        if (z) {
            this.tV = new IlO(context, oet, strEO);
            this.IlO = new zPa(context, this, oet, IlO(i), this.tV);
        }
    }

    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    public void IlO(String str) {
        this.Bc = str;
    }

    public void IlO(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final vCE vce) {
        if (viewGroup == null || list2 == null || list2.size() <= 0) {
            return;
        }
        if (Bc()) {
            list3 = IlO(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && vce != null && vce.MY()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.lEW.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/IlO/MY/lEW$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                    safedk_lEW$1_onClick_16c95bb40873f1b93dad6ae3e5034ad2(view2);
                }

                public void safedk_lEW$1_onClick_16c95bb40873f1b93dad6ae3e5034ad2(View p0) {
                    final String strIlO = pP.IlO();
                    TTDelegateActivity.IlO(lEW.this.MY, strIlO, new com.bytedance.sdk.openadsdk.core.EO.Bc.IlO() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.lEW.1.1
                        public void IlO() {
                            vce.IlO();
                            DmF.MY().vCE(strIlO);
                            PAGMediaView pAGMediaViewIlO = lEW.this.lEW().IlO();
                            if (pAGMediaViewIlO != null) {
                                pAGMediaViewIlO.close();
                            }
                        }
                    });
                }
            });
        }
        this.IlO.IlO(viewGroup, list, list2, list4, view, vce);
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO ilO = null;
        oeT oet = this.MY;
        if (oet != null && oet.oc() == 2) {
            ilO = new com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.MY.nvX());
        }
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(viewGroup, this.MY, ilO);
    }
}
