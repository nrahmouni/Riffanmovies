package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.core.NV;
import com.bytedance.adsdk.ugeno.tV.DmF;
import com.bytedance.adsdk.ugeno.tV.vCE;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MY extends com.bytedance.adsdk.ugeno.MY.IlO<com.bytedance.adsdk.ugeno.vCE.MY> implements com.bytedance.adsdk.ugeno.vCE.EO {
    private float Aw;
    private boolean BC;
    private boolean BES;
    private boolean BK;
    private JSONArray CQo;
    private int Ct;
    private float Fv;
    private boolean IK;
    private float IRy;
    private float KS;
    private boolean La;
    private int NI;
    private String NST;
    private String Os;
    private int QfH;
    private boolean TU;
    private boolean XfO;
    private float XvI;
    private float aP;
    private float ao;
    private float ct;
    private int dM;
    private String eDn;
    private int eeU;
    private float qyG;
    private float uF;
    private int xJ;

    private void Dxv() {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.size(); i++) {
            com.bytedance.adsdk.ugeno.MY.EO eo = (com.bytedance.adsdk.ugeno.MY.EO) ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.get(i);
            if (eo != null) {
                NV nv = new NV(((com.bytedance.adsdk.ugeno.MY.EO) this).MY);
                IlO(nv);
                nv.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).cJK);
                ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).IlO(nv.IlO(eo.wPn(), ((com.bytedance.adsdk.ugeno.MY.EO) this).tV, (JSONObject) null));
            }
        }
    }

    private void Bc(int i) {
        if (((com.bytedance.adsdk.ugeno.MY.EO) this).vZk == null) {
            return;
        }
        if (this.Ct == 0 && i == fdM() - 1) {
            ((com.bytedance.adsdk.ugeno.MY.EO) this).vZk.IlO("SwiperView://reloop", new Object[]{1});
            Log.d("BaseSwiper", "onPageSelected: reloop monitor FIRST_TO_LAST");
        }
        if (this.Ct == fdM() - 1 && i == 0) {
            ((com.bytedance.adsdk.ugeno.MY.EO) this).vZk.IlO("SwiperView://reloop", new Object[]{0});
            Log.d("BaseSwiper", "onPageSelected: reloop monitor LAST_TO_FIRST");
        }
    }

    private void Ea() {
        List list = ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.MY.EO eo = (com.bytedance.adsdk.ugeno.MY.EO) ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.get(0);
        if (this.CQo == null) {
            return;
        }
        for (int i = 0; i < this.CQo.length(); i++) {
            NV nv = new NV(((com.bytedance.adsdk.ugeno.MY.EO) this).MY);
            IlO(nv);
            nv.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).cJK);
            try {
                JSONObject jSONObjectOptJSONObject = this.CQo.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        ((com.bytedance.adsdk.ugeno.MY.EO) this).tV.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        ((com.bytedance.adsdk.ugeno.MY.EO) this).tV.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).IlO(nv.IlO(eo.wPn(), ((com.bytedance.adsdk.ugeno.MY.EO) this).tV, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private int fdM() {
        if (this.NI == 1) {
            List list = ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.CQo;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private void lEW(int i) {
        DmF dmF = ((com.bytedance.adsdk.ugeno.MY.EO) this).vZk;
        if (dmF == null) {
            return;
        }
        dmF.IlO("SwiperView://slide", new Object[]{Integer.valueOf(this.Ct), Integer.valueOf(i), Integer.valueOf(!this.IK ? 1 : 0)});
    }

    public void EO() {
        ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).hp(((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).getCurrentItem() + 1);
    }

    public View IlO() {
        com.bytedance.adsdk.ugeno.vCE.MY my = new com.bytedance.adsdk.ugeno.vCE.MY(((com.bytedance.adsdk.ugeno.MY.EO) this).MY);
        ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc = my;
        my.IlO(this);
        return ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc;
    }

    public void MY() {
        super.MY();
        ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).EO((int) this.Aw).Cc(this.BK).IlO(this.NST).IlO(this.aP).MY(this.ao).EO(this.XvI).tV(this.IRy).MY(this.Os).IlO(this.eeU).MY().tV(this.BES).IlO(this.La).MY((int) this.Aw).tV((int) this.uF).MY(this.TU).EO(this.BC).vCE(this.xJ).Cc(this.QfH).lEW((int) this.Fv).DmF((int) this.ct).Bc((int) this.qyG).Cc(this.KS).EO(this.eDn).hp(this.dM);
        ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setOnPageChangeListener(this);
        if (this.NI == 1) {
            Dxv();
        } else {
            Ea();
        }
        ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).EO();
    }

    public void tV() {
        ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).hp(((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).getCurrentItem() - 1);
    }

    public MY(Context context) {
        super(context);
        this.eeU = 0;
        this.BES = true;
        this.La = true;
        this.Aw = 500.0f;
        this.uF = 2000.0f;
        this.eDn = "slide";
        this.NST = "dot";
        this.aP = 8.0f;
        this.ao = 8.0f;
        this.XvI = 50.0f;
        this.IRy = 90.0f;
        this.BC = false;
        this.xJ = Color.parseColor("#666666");
        this.QfH = Color.parseColor("#ffffff");
        this.Os = "row";
        this.KS = 1.0f;
        this.qyG = 0.0f;
        this.Fv = 0.0f;
        this.ct = 0.0f;
        this.NI = 0;
        this.dM = 0;
        this.TU = true;
        this.BK = false;
        this.XfO = true;
        float fIlO = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, 8.0f);
        this.aP = fIlO;
        this.ao = fIlO;
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        if (eo == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.add(eo);
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo, ViewGroup.LayoutParams layoutParams) {
        if (eo == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.MY.IlO) this).IlO.add(eo);
    }

    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "startIndex":
                this.dM = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0);
                break;
            case "indicatorColor":
                this.xJ = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2, this.xJ);
                break;
            case "indicatorStyle":
                this.NST = str2;
                break;
            case "indicatorWidth":
                this.aP = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.ao = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 8.0f));
                break;
            case "nextMargin":
                this.ct = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case "driveMode":
                this.NI = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0);
                break;
            case "effect":
                this.eDn = str2;
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.eeU = 1;
                    break;
                } else {
                    this.eeU = 0;
                    break;
                }
                break;
            case "disableOnInteraction":
                this.BK = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, false);
                break;
            case "indicator":
                this.BC = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, false);
                break;
            case "indicatorX":
                this.XvI = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 50.0f);
                break;
            case "indicatorY":
                this.IRy = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 90.0f);
                break;
            case "previousMargin":
                this.Fv = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case "loop":
                this.BES = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case "delay":
                this.uF = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 2000.0f);
                break;
            case "speed":
                this.Aw = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.Os = str2;
                break;
            case "allowTouchMove":
                this.TU = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case "pageCount":
                this.KS = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 1.0f);
                break;
            case "pageMargin":
                this.qyG = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.QfH = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2, this.QfH);
                break;
            case "autoplay":
                this.La = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case "dataList":
                this.CQo = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str2, null);
                break;
        }
    }

    public void IlO(int i) {
        if (((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).getCurrentItem() != i) {
            ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).hp(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.vCE.EO
    public void IlO(boolean z, int i, float f, int i2) {
        Log.d("BaseSwiper", "onPageScrolled: loop=" + z + "; position=" + i + "; positionOffset=" + f + "; positionOffsetPixels=" + i2);
        IlO(z, i, f);
    }

    @Override // com.bytedance.adsdk.ugeno.vCE.EO
    public void IlO(boolean z, int i, int i2, boolean z2, boolean z3) {
        if (this.Ct != i) {
            Bc(i);
            lEW(i);
            this.Ct = i;
        }
        Log.d("BaseSwiper", "onPageSelected: loop=" + z + "; position=" + i + "; loopPosition=" + i2 + "; isFirst=" + z2 + "; isLast=" + z3);
    }

    @Override // com.bytedance.adsdk.ugeno.vCE.EO
    public void IlO(boolean z, int i) {
        if (i == 0) {
            if (!z) {
                this.XfO = true;
            }
            this.IK = false;
        } else if (i == 1) {
            this.IK = true;
        }
        Log.d("BaseSwiper", "onPageScrollStateChanged: loop=" + z + "; state=" + i);
    }

    private void IlO(boolean z, int i, float f) {
        if (((com.bytedance.adsdk.ugeno.MY.EO) this).vZk != null && !z && i == fdM() - 1 && f == 0.0f && this.XfO) {
            ((com.bytedance.adsdk.ugeno.MY.EO) this).vZk.IlO("SwiperView://finish", new Object[0]);
            Log.d("BaseSwiper", "onPageScrolled: finish monitor");
            this.XfO = false;
        }
    }

    private void IlO(NV nv) {
        if (this.BK) {
            nv.IlO(new com.bytedance.adsdk.ugeno.core.Cc() { // from class: com.bytedance.adsdk.ugeno.MY.1
                public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, List<vCE.IlO> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ((com.bytedance.adsdk.ugeno.MY.EO) MY.this).Cc != null) {
                        ((com.bytedance.adsdk.ugeno.vCE.MY) ((com.bytedance.adsdk.ugeno.MY.EO) MY.this).Cc).vCE();
                    }
                }
            });
        }
    }
}
