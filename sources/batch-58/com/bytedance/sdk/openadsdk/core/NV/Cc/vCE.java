package com.bytedance.sdk.openadsdk.core.NV.Cc;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.DmF;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.bytedance.sdk.openadsdk.core.model.dY;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class vCE extends EO {
    private com.bytedance.sdk.openadsdk.core.widget.Cc OOq;
    private com.bytedance.adsdk.ugeno.MY.EO pP;
    private com.bytedance.adsdk.ugeno.MY.EO tl;
    private boolean wPn;

    public JSONObject IlO() {
        JSONObject jSONObjectEO = ((EO) this).vCE.EO();
        if (jSONObjectEO != null) {
            return jSONObjectEO.optJSONObject("xTemplate");
        }
        return null;
    }

    public JSONObject MY() {
        return ((EO) this).vCE.EO();
    }

    public com.bytedance.adsdk.ugeno.MY.EO lEW() {
        return null;
    }

    public void setSoundMute(boolean z) {
    }

    private void DmF() {
        com.bytedance.adsdk.ugeno.MY.EO eo = this.pP;
        if (eo != null) {
            eo.EO(8);
        }
        com.bytedance.adsdk.ugeno.MY.EO eo2 = this.tl;
        if (eo2 != null) {
            eo2.EO(8);
        }
    }

    private void MY(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.MY.EO eo = this.tl;
        if (eo != null && (eo instanceof com.bytedance.sdk.openadsdk.core.NV.MY.vCE)) {
            int i2 = 0;
            if (!z && !z2) {
                i2 = 8;
            }
            eo.EO(i2);
        }
    }

    private void NV() {
        DmF dmF = new DmF();
        HashMap map = new HashMap();
        map.put("image_info", ((EO) this).vCE.EV());
        map.put("cache_dir", ((EO) this).vCE.bWL());
        dmF.IlO(map);
        dmF.IlO(((EO) this).MY);
        dmF.IlO(((EO) this).tV);
        dmF.MY(((EO) this).kBB);
        ((EO) this).IlO.IlO("ad", dmF);
    }

    public com.bytedance.adsdk.ugeno.MY.EO Bc() {
        com.bytedance.adsdk.ugeno.MY.EO eo = ((EO) this).EO;
        if (eo == null) {
            return null;
        }
        return eo.tV("VideoV3");
    }

    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        if (((EO) this).EO == null) {
            return;
        }
        boolean z2 = i == 1;
        IlO(charSequence, z2, i2, z);
        MY(charSequence, z2, i2, z);
    }

    public vCE(Context context, oeT oet, boolean z, IlO ilO, ViewGroup viewGroup) {
        super(context, oet, z, ilO, viewGroup);
        this.wPn = false;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.widget.Cc cc) {
        this.OOq = cc;
    }

    public int tV() {
        NV();
        ((EO) this).IlO.IlO(this);
        ((EO) this).IlO.IlO(this);
        dY dYVarEa = ((EO) this).Cc.Ea();
        try {
            if (dYVarEa != null) {
                ((EO) this).EO = ((EO) this).IlO.IlO(((EO) this).tV, ((EO) this).kBB, dYVarEa.Cc());
            } else {
                ((EO) this).EO = ((EO) this).IlO.IlO(((EO) this).tV, ((EO) this).kBB, null);
            }
            if (((EO) this).EO != null) {
                if (TextUtils.equals(((EO) this).oeT, "rewarded_video")) {
                    this.pP = ((EO) this).EO.tV("RVCountdown");
                    this.tl = ((EO) this).EO.tV("RVSkipView");
                } else {
                    this.pP = ((EO) this).EO.tV("FVCountdown");
                    this.tl = ((EO) this).EO.tV("FVSkipView");
                }
                DmF();
            }
            ((EO) this).vCE.dY().MY();
            ((EO) this).vCE.dY().EO();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return 139;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.hp
    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, com.bytedance.adsdk.ugeno.tV.vCE.IlO ilO) {
        if (((EO) this).lEW == null || ilO == null) {
            return;
        }
        String strMY = ilO.MY();
        strMY.hashCode();
        int i = 7;
        int i2 = -1;
        boolean z = true;
        switch (strMY) {
            case "sendLogExtra":
                new Bc().IlO("sendLogExtra", ((EO) this).Cc, ((EO) this).oeT, ilO.EO());
                return;
            case "sendAdExtra":
                new Bc().IlO("sendAdExtra", ((EO) this).Cc, ((EO) this).oeT, ilO.EO());
                return;
            case "openPrivacy":
                break;
            case "pauseVideo":
            case "videoControl":
                i = 4;
                break;
            case "skip":
                i = 6;
                break;
            case "convert":
                i = 2;
                break;
            case "muteVideo":
                i = 5;
                break;
            case "openLinks":
                new Cc().IlO(IlO(eo.EV()), ((EO) this).MY instanceof Activity, ((EO) this).Cc, ((EO) this).oeT, ilO.EO(), this.OOq);
                return;
            case "speedVideoOrTimer":
                i = 13;
                com.bytedance.sdk.component.utils.oeT.MY("UGenRender", "onUGenEvent: " + ilO.EO());
                if (ilO.EO() != null && !ilO.EO().isEmpty()) {
                    try {
                        i2 = Integer.parseInt(ilO.EO().get("switch"));
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.oeT.EO("UGenRender", new Object[]{th});
                    }
                    break;
                }
                break;
            case "dislike":
                i = 3;
                break;
            default:
                i = 0;
                break;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference weakReference = ((EO) this).AXM;
        if (weakReference != null) {
            int[] iArrIlO = BS.IlO((View) weakReference.get());
            if (iArrIlO != null) {
                iArr = iArrIlO;
            }
            int[] iArrEO = BS.EO((View) ((EO) this).AXM.get());
            if (iArrEO != null) {
                iArr2 = iArrEO;
            }
        }
        bWL.IlO IlO = new bWL.IlO().tV(((EO) this).hp).EO(((EO) this).bWL).MY(((EO) this).ea).IlO(((EO) this).zPa).MY(((EO) this).cl).IlO(((EO) this).cL).EO(i2).tV(iArr[0]).Cc(iArr[1]).vCE(iArr2[0]).Bc(iArr2[1]).IlO(((EO) this).vAh);
        if (str.equals("tap") && !((EO) this).es) {
            z = false;
        }
        ((EO) this).lEW.IlO(eo.EV(), i, IlO.IlO(z).IlO(eo.lMM()).MY(false).IlO());
    }

    private void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2;
        com.bytedance.adsdk.ugeno.MY.EO eo = this.pP;
        if (eo != null && (eo instanceof com.bytedance.sdk.openadsdk.core.NV.MY.MY)) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.oeT.EO("UGenRender", new Object[]{"parse duration exception", charSequence});
                i2 = 0;
            }
            if (!z2 && i2 > 0 && !this.wPn) {
                this.pP.EO(0);
                if (!z && ((EO) this).vCE.IlO() && com.bytedance.sdk.component.adexpress.tV.vCE.MY(((EO) this).vCE.tV())) {
                    ((com.bytedance.sdk.openadsdk.core.NV.MY.MY) this.pP).Bc(String.valueOf(i));
                    return;
                } else if (!"open_ad".equals(((EO) this).vCE.tV()) && ((EO) this).vCE.IlO()) {
                    this.wPn = true;
                    this.pP.EO(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.NV.MY.MY) this.pP).Bc(String.valueOf(charSequence));
                    return;
                }
            }
            this.pP.EO(8);
        }
    }

    private Context IlO(View view) {
        Activity activityIlO = view != null ? com.bytedance.sdk.component.utils.MY.IlO(view) : null;
        return activityIlO == null ? ((EO) this).MY : activityIlO;
    }
}
