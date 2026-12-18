package com.bytedance.sdk.openadsdk.core.MY;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lMM;
import com.bytedance.sdk.openadsdk.core.model.NV;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY extends EO {
    private static int YA = Integer.MIN_VALUE;
    public final String Bc;
    public bWL Cc;
    public WeakReference<View> DmF;
    private boolean EO;
    public NV EV;
    private String IlO;
    private WeakReference<Activity> MY;
    public WeakReference<View> NV;
    public com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO bWL;
    public com.bytedance.sdk.openadsdk.core.EO.IlO cL;
    public Map<String, Object> cl;
    public boolean ea;
    public com.bytedance.sdk.openadsdk.core.lEW.MY es;
    public PAGNativeAd hp;
    public final int lEW;
    public IlO rp;
    public Context tV;
    public final oeT vCE;
    public int xF;
    public com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE zPa;

    public interface IlO {
        void IlO(View view, int i);
    }

    public MY(@NonNull Context context, @NonNull oeT oet, @NonNull String str, int i) {
        this.ea = false;
        this.xF = 0;
        this.EO = false;
        this.tV = context;
        this.vCE = oet;
        this.Bc = str;
        this.lEW = i;
    }

    public void Cc(boolean z) {
        this.ea = z;
    }

    public void EO(int i) {
        ((EO) this).OOq = i;
    }

    public void IlO(com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce) {
        this.zPa = vce;
    }

    public boolean IlO(NV nv, Map<String, Object> map) {
        return false;
    }

    public void MY(View view) {
        if (view == null) {
            return;
        }
        this.NV = new WeakReference<>(view);
    }

    public View tV() {
        WeakReference<Activity> weakReference = this.MY;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.MY.get().findViewById(R.id.content);
    }

    public static boolean EO(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || IlO(view.getContext()) == view.getId() || zPa.tf == view.getId() || zPa.DYs == view.getId();
    }

    public View Cc() {
        WeakReference<Activity> weakReference = this.MY;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View viewFindViewById = this.MY.get().findViewById(520093713);
        return viewFindViewById == null ? this.MY.get().findViewById(520093713) : viewFindViewById;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.lEW.MY my) {
        this.es = my;
    }

    public void MY(int i) {
        ((EO) this).wPn = i;
    }

    public String vCE() {
        return this.IlO;
    }

    public void IlO(PAGNativeAd pAGNativeAd) {
        this.hp = pAGNativeAd;
    }

    public void tV(int i) {
        this.xF = i;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.EO.IlO ilO) {
        this.cL = ilO;
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo) {
        this.bWL = eo;
    }

    public void IlO(IlO ilO) {
        this.rp = ilO;
    }

    public void IlO(Activity activity) {
        if (activity == null) {
            return;
        }
        this.MY = new WeakReference<>(activity);
    }

    public void IlO(View view) {
        if (view == null) {
            return;
        }
        this.DmF = new WeakReference<>(view);
    }

    public MY(@NonNull Context context, @NonNull oeT oet, @NonNull String str, int i, boolean z) {
        this(context, oet, str, i);
        this.EO = z;
    }

    public void IlO(Map<String, Object> map) {
        Map<String, Object> map2 = this.cl;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.cl);
        }
        this.cl = map;
    }

    public void IlO(int i) {
        ((EO) this).oc = i;
    }

    public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        int i;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        oeT oet;
        if (this.tV == null) {
            this.tV = cl.IlO();
        }
        if ((this.EO || !IlO(view, 1, f, f2, f3, f4, sparseArray, z)) && this.tV != null) {
            bWL bwl = this.Cc;
            if (bwl != null) {
                int i2 = bwl.rp;
                JSONObject jSONObject3 = bwl.hp;
                JSONObject jSONObject4 = bwl.cl;
                z2 = bwl.cL;
                i = i2;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                i = -1;
                z2 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j2 = ((EO) this).pP;
            long j3 = ((EO) this).tl;
            WeakReference<View> weakReference = this.DmF;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.NV;
            NV nvIlO = IlO(f, f2, f3, f4, sparseArray, j2, j3, view2, weakReference2 == null ? null : weakReference2.get(), vCE(), BS.Bc(this.tV), BS.DmF(this.tV), BS.lEW(this.tV), i, jSONObject, jSONObject2);
            this.EV = nvIlO;
            if (IlO(nvIlO, this.cl)) {
                return;
            }
            if (this.bWL != null) {
                if (this.cl == null) {
                    this.cl = new HashMap();
                }
                this.cl.put("duration", Long.valueOf(this.bWL.Cc()));
            }
            if (!this.EO && !z2) {
                IlO ilO = this.rp;
                if (ilO != null) {
                    ilO.IlO(view, -1);
                }
                if (IlO(view, z)) {
                    boolean zMY = OOq.MY(this.vCE);
                    String strIlO = zMY ? this.Bc : zLG.IlO(this.lEW);
                    if (view != null) {
                        try {
                            if (((Boolean) view.getTag(520093762)).booleanValue()) {
                                lMM.IlO(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Activity activityIlO = view != null ? com.bytedance.sdk.component.utils.MY.IlO(view) : null;
                    boolean zIlO = lMM.IlO(activityIlO == null ? this.tV : activityIlO, this.vCE, this.lEW, this.hp, this.cL, strIlO, this.zPa, zMY, 0);
                    lMM.IlO(false);
                    if (zIlO || (oet = this.vCE) == null || oet.zTS() == null || this.vCE.zTS().EO() != 2) {
                        oeT oet2 = this.vCE;
                        if (oet2 != null && !zIlO && TextUtils.isEmpty(oet2.pFe()) && com.bytedance.sdk.openadsdk.tV.MY.IlO(this.Bc)) {
                            com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc.IlO(this.tV, this.vCE, this.Bc).tV();
                        }
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click", this.vCE, this.EV, this.Bc, zIlO, this.cl, z ? 1 : 2);
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.tV.EO.IlO("click", this.vCE, this.EV, this.Bc, true, this.cl, z ? 1 : 2);
        }
    }

    public boolean IlO(View view, boolean z) {
        return IlO(view, this.vCE, z);
    }

    public static boolean IlO(View view, oeT oet, boolean z) {
        if (view != null && oet != null) {
            try {
                int i = com.bytedance.sdk.component.adexpress.dynamic.IlO.xF;
                String strValueOf = String.valueOf(view.getTag(i));
                if (view.getTag(i) != null && !TextUtils.isEmpty(strValueOf)) {
                    if ("click".equals(strValueOf)) {
                        return z;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (EO(view)) {
                return oet.tl() != 1 || z;
            }
            if (oet.pP() == 1 && !z) {
                return false;
            }
        }
        return true;
    }

    public NV IlO(float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, long j2, long j3, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        return new NV.IlO().vCE(f).Cc(f2).tV(f3).EO(f4).MY(j2).IlO(j3).MY(BS.IlO(view)).IlO(BS.IlO(view2)).EO(BS.EO(view)).tV(BS.EO(view2)).tV(((EO) this).OOq).Cc(((EO) this).wPn).vCE(((EO) this).oc).IlO(sparseArray).MY(DmF.MY().IlO() ? 1 : 2).IlO(str).IlO(f5).EO(i).MY(f6).IlO(i2).IlO(jSONObject).MY(jSONObject2).IlO();
    }

    public boolean IlO(View view, int i, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        if (this.es == null) {
            return false;
        }
        int[] iArrIlO = new int[2];
        int[] iArrEO = new int[2];
        WeakReference<View> weakReference = this.NV;
        if (weakReference != null) {
            iArrIlO = BS.IlO(weakReference.get());
            iArrEO = BS.EO(this.NV.get());
        }
        this.es.IlO(view, i, new bWL.IlO().tV(f).EO(f2).MY(f3).IlO(f4).MY(((EO) this).pP).IlO(((EO) this).tl).tV(iArrIlO[0]).Cc(iArrIlO[1]).vCE(iArrEO[0]).Bc(iArrEO[1]).IlO(sparseArray).IlO(z).IlO());
        return true;
    }

    private static int IlO(Context context) {
        if (YA == Integer.MIN_VALUE) {
            YA = pP.Cc(context, "btn_native_creative");
        }
        return YA;
    }

    public void IlO(String str) {
        this.IlO = str;
    }
}
