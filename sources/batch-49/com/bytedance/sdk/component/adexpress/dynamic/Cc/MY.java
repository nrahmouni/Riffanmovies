package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.MY.hp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MY {
    private double Bc;
    private double Cc;
    private hp DmF;
    private String lEW;
    private int vCE;
    public Map<String, EO> IlO = new HashMap();
    public Map<String, EO> MY = new HashMap();
    public Map<String, EO> EO = new HashMap();
    private double tV = Math.random();

    public static class EO {
        public float IlO;
        public float MY;

        public EO() {
        }

        public String toString() {
            return "UnitSize{width=" + this.IlO + ", height=" + this.MY + '}';
        }

        public EO(float f, float f2) {
            this.IlO = f;
            this.MY = f2;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.Cc.MY$MY, reason: collision with other inner class name */
    public static class C0014MY {
        public float Cc;
        public int EO;
        public float IlO;
        public int MY;
        public double tV;

        public static JSONObject IlO(C0014MY c0014my) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", c0014my.IlO);
                jSONObject.put("letterSpacing", c0014my.MY);
                jSONObject.put("lineHeight", c0014my.tV);
                jSONObject.put("maxWidth", c0014my.Cc);
                jSONObject.put("fontWeight", c0014my.EO);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    private EO Cc(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        String str = lew.EO() + "_" + f + "_" + f2;
        if (this.EO.containsKey(str)) {
            return this.EO.get(str);
        }
        EO eoVCE = vCE(lew, f, f2);
        this.EO.put(str, eoVCE);
        return eoVCE;
    }

    public EO EO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        if (lew == null) {
            return null;
        }
        EO eoIlO = IlO(lew);
        if (eoIlO != null && (eoIlO.IlO != 0.0f || eoIlO.MY != 0.0f)) {
            return eoIlO;
        }
        EO eoTV = tV(lew, f, f2);
        IlO(lew, eoTV);
        return eoTV;
    }

    public EO IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(lew.NV().EO()) && lew.NV().Cc().qz() == null) {
            return new EO(0.0f, 0.0f);
        }
        if (TextUtils.equals(lew.NV().MY(), "creative-playable-bait")) {
            return new EO(0.0f, 0.0f);
        }
        float fLEW = lew.lEW();
        float fDmF = lew.DmF();
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
        String strWPn = vceCc.wPn();
        String strOOq = vceCc.OOq();
        float fHp = lew.hp();
        float fBWL = lew.bWL();
        float fEa = lew.ea();
        float fZPa = lew.zPa();
        if (TextUtils.equals(strWPn, "fixed")) {
            f = Math.min(fLEW, f);
            if (TextUtils.equals(strOOq, "auto")) {
                f3 = MY(lew, f - fEa, f2 - fZPa).MY;
                fDmF = f3 + fZPa;
            }
        } else if (TextUtils.equals(strWPn, "auto")) {
            EO eoMY = MY(lew, f - fEa, f2 - fZPa);
            f = eoMY.IlO + fEa;
            if (TextUtils.equals(strOOq, "auto")) {
                f3 = eoMY.MY;
                fDmF = f3 + fZPa;
            }
        } else if (!TextUtils.equals(strWPn, "flex")) {
            f = fLEW;
        } else if (TextUtils.equals(strOOq, "auto")) {
            f3 = MY(lew, f - fEa, f2 - fZPa).MY;
            fDmF = f3 + fZPa;
        }
        if (TextUtils.equals(strOOq, "scale")) {
            float fRound = Math.round((f - fHp) / fDmF) + fBWL;
            if (fRound > f2) {
                f = Math.round((f2 - fBWL) * fDmF) + fHp;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strOOq, "fixed")) {
            f2 = Math.min(fDmF + fBWL, f2);
        } else if (!TextUtils.equals(strOOq, "flex")) {
            f2 = fDmF;
        }
        EO eo = new EO();
        eo.IlO = f;
        eo.MY = f2;
        return eo;
    }

    public EO MY(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        EO eo = new EO();
        if (lew.NV().Cc() == null) {
            return eo;
        }
        EO eoCc = Cc(lew, f, f2);
        float f3 = eoCc.IlO;
        float f4 = eoCc.MY;
        eo.IlO = Math.min(f3, f);
        eo.MY = Math.min(f4, f2);
        return eo;
    }

    public EO tV(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        float fMin;
        EO eo = new EO();
        float f3 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            eo.IlO = 0.0f;
            eo.MY = 0.0f;
            return eo;
        }
        if (lew.cL()) {
            return IlO(lew, f, f2);
        }
        float fLEW = lew.lEW();
        float fDmF = lew.DmF();
        float fEa = lew.ea();
        float fZPa = lew.zPa();
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
        String strWPn = vceCc.wPn();
        String strOOq = vceCc.OOq();
        float fMin2 = ((TextUtils.equals(strWPn, "flex") || TextUtils.equals(strWPn, "auto")) ? f : Math.min(fLEW, f)) - fEa;
        if (TextUtils.equals(strOOq, "scale")) {
            fMin = Math.round(fMin2 / fDmF) + fZPa;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fZPa) * fDmF);
                fMin = f2;
            }
        } else if (TextUtils.equals(strOOq, "auto") || TextUtils.equals(strOOq, "flex")) {
            fMin = f2;
        } else {
            fMin = Math.min(fDmF, f2);
        }
        float f4 = fMin - fZPa;
        List listCl = lew.cl();
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it = listCl.iterator();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        while (it.hasNext()) {
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it2 = it;
            List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> next = it.next();
            EO eo2 = eo;
            EO eoMY = MY(next, fMin2, f4);
            if (MY(next)) {
                f3 += 1.0f;
            } else {
                fMax = Math.max(fMax, eoMY.IlO);
            }
            float f5 = f3;
            fMax2 = lew.NV().MY().equals("carousel") ? Math.max(lew.DmF(), eoMY.MY) : fMax2 + eoMY.MY;
            eo = eo2;
            it = it2;
            f3 = f5;
        }
        EO eo3 = eo;
        if (TextUtils.equals(strWPn, "auto")) {
            if (f3 == listCl.size()) {
                fMin2 = f;
            } else {
                for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list : listCl) {
                    EO(list);
                    MY(list, fMax, f4);
                }
                fMin2 = fMax;
            }
        }
        if (TextUtils.equals(strOOq, "auto")) {
            if (fMax2 <= f2) {
                f4 = fMax2;
            } else {
                IlO((List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>>) listCl, fMin2, f4);
            }
        } else if ((TextUtils.equals(strOOq, "fixed") || TextUtils.equals(strOOq, "flex")) && f4 < fMax2) {
            IlO((List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>>) listCl, fMin2, f4);
        }
        eo3.IlO = Math.min(fMin2 + fEa, f);
        eo3.MY = Math.min(f4 + fZPa, f2);
        return eo3;
    }

    public static class IlO implements Cloneable {
        public float EO;
        public float IlO;
        public boolean MY;

        public Object clone() {
            try {
                return (IlO) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    private EO vCE(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        new EO();
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
        lew.NV().EO();
        vceCc.hL();
        float fCL = vceCc.cL();
        int iFdM = vceCc.fdM();
        double dDxv = vceCc.Dxv();
        int iJz = vceCc.Jz();
        boolean zHSR = vceCc.HSR();
        boolean zWD = vceCc.wD();
        int iAK = vceCc.AK();
        C0014MY c0014my = new C0014MY();
        c0014my.IlO = fCL;
        c0014my.MY = iFdM;
        c0014my.EO = iJz;
        c0014my.tV = dDxv;
        c0014my.Cc = f;
        return IlO(lew.NV().EO(), c0014my, zHSR, zWD, iAK, lew);
    }

    public MY(double d, int i, double d2, String str, hp hpVar) {
        this.Cc = d;
        this.vCE = i;
        this.Bc = d2;
        this.lEW = str;
        this.DmF = hpVar;
    }

    private EO EO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, float f, float f2) {
        float fMax;
        tV(list);
        EO eo = new EO();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : list) {
            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
            if (vceCc.nm() == 1 || vceCc.nm() == 2) {
                arrayList.add(lew);
            }
            if (vceCc.nm() != 1 && vceCc.nm() != 2) {
                arrayList2.add(lew);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EO((com.bytedance.sdk.component.adexpress.dynamic.tV.lEW) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return eo;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(EO(it2.next(), f, f2).IlO));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            fMax = 0.0f;
            if (i >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew2 = arrayList2.get(i);
            String strWPn = lew2.NV().Cc().wPn();
            float fLEW = lew2.lEW();
            boolean zEquals = TextUtils.equals(strWPn, "flex");
            if (TextUtils.equals(strWPn, "auto")) {
                List listCl = lew2.cl();
                if (listCl == null || listCl.size() <= 0) {
                    zEquals = false;
                    break;
                }
                Iterator it3 = listCl.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        zEquals = false;
                        break;
                    }
                    if (MY((List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>) it3.next())) {
                        zEquals = true;
                        break;
                    }
                }
            }
            IlO ilO = new IlO();
            if (!zEquals) {
                fLEW = ((Float) arrayList3.get(i)).floatValue();
            }
            ilO.IlO = fLEW;
            ilO.MY = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i)).floatValue();
            }
            ilO.EO = fMax;
            arrayList4.add(ilO);
            i++;
        }
        IlO(arrayList4, f, arrayList2);
        List listIlO = NV.IlO(f, arrayList4);
        float f3 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f3 += ((IlO) listIlO.get(i2)).IlO;
            if (((Float) arrayList3.get(i2)).floatValue() != ((IlO) listIlO.get(i2)).IlO) {
                tV(arrayList2.get(i2));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (it4.hasNext()) {
            i3++;
            if (!MY(it4.next())) {
                z = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        fMax = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew3 = arrayList2.get(i4);
            EO EO2 = EO(lew3, ((IlO) listIlO.get(i4)).IlO, f2);
            if (!MY(lew3)) {
                fMax = Math.max(fMax, EO2.MY);
            }
            arrayList5.add(EO2);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((EO) it5.next()).MY));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew4 = arrayList2.get(i5);
                if (MY(lew4) && ((Float) arrayList6.get(i5)).floatValue() != fMax) {
                    tV(lew4);
                    EO(lew4, ((IlO) listIlO.get(i5)).IlO, fMax);
                }
            }
        }
        eo.IlO = f3;
        eo.MY = fMax;
        return eo;
    }

    private boolean MY(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        boolean z;
        List listCl;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (TextUtils.equals(it.next().NV().Cc().wPn(), "flex")) {
                z = true;
                break;
            }
        }
        if (z) {
            return true;
        }
        while (true) {
            boolean z2 = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : list) {
                if (TextUtils.equals(lew.NV().Cc().wPn(), "auto") && (listCl = lew.cl()) != null) {
                    Iterator it2 = listCl.iterator();
                    int i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2 = (List) it2.next();
                            i++;
                            if (MY(list2)) {
                                if (i == list2.size()) {
                                    z2 = true;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return z2;
        }
    }

    private String Cc(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        return lew.EO();
    }

    private EO MY(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, float f, float f2) {
        EO eoIlO = IlO(list);
        if (eoIlO != null && (eoIlO.IlO != 0.0f || eoIlO.MY != 0.0f)) {
            return eoIlO;
        }
        EO EO2 = EO(list, f, f2);
        IlO(list, EO2);
        return EO2;
    }

    private boolean MY(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        if (lew == null) {
            return false;
        }
        if (TextUtils.equals(lew.NV().Cc().OOq(), "flex")) {
            return true;
        }
        return EO(lew);
    }

    private EO IlO(String str, C0014MY c0014my, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        return EV.IlO(str, lew.NV().MY(), C0014MY.IlO(c0014my).toString(), z, z2, i, lew, this.Cc, this.vCE, this.Bc, this.lEW, this.DmF);
    }

    private void IlO(List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (IlO(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2 : list) {
            IlO ilO = new IlO();
            boolean zIlO = IlO(list2, !z);
            ilO.IlO = zIlO ? 1.0f : MY(list2, f, f2).MY;
            ilO.MY = !zIlO;
            arrayList.add(ilO);
        }
        List listIlO = NV.IlO(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((IlO) arrayList.get(i)).IlO != ((IlO) listIlO.get(i)).IlO) {
                List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list3 = list.get(i);
                EO(list3);
                MY(list3, f, ((IlO) listIlO.get(i)).IlO);
            }
        }
    }

    private void tV(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        this.IlO.remove(Cc(lew));
        List listCl = lew.cl();
        if (listCl == null || listCl.size() <= 0) {
            return;
        }
        Iterator it = listCl.iterator();
        while (it.hasNext()) {
            EO((List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>) it.next());
        }
    }

    private String tV(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String strEO = list.get(i).EO();
            if (i < list.size() - 1) {
                sb.append(strEO);
                sb.append("-");
            } else {
                sb.append(strEO);
            }
        }
        return sb.toString();
    }

    private boolean IlO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, boolean z) {
        boolean z2;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next = it.next();
            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = next.NV().Cc();
            String strOOq = vceCc.OOq();
            if (TextUtils.equals(strOOq, "flex") || (z && ((TextUtils.equals(vceCc.wPn(), "flex") && TextUtils.equals(vceCc.OOq(), "scale") && ((Integer) com.bytedance.sdk.component.adexpress.dynamic.tV.Cc.IlO.get(next.NV().MY())).intValue() == 7) || TextUtils.equals(strOOq, "flex")))) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return true;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it2 = list.iterator();
        while (it2.hasNext()) {
            if (EO(it2.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean EO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        List listCl;
        if (!lew.cL() && TextUtils.equals(lew.NV().Cc().OOq(), "auto") && (listCl = lew.cl()) != null && listCl.size() > 0) {
            if (listCl.size() == 1) {
                Iterator it = ((List) listCl.get(0)).iterator();
                while (it.hasNext()) {
                    if (!MY((com.bytedance.sdk.component.adexpress.dynamic.tV.lEW) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator it2 = listCl.iterator();
            while (it2.hasNext()) {
                if (IlO((List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>) it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void IlO(List<IlO> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2) {
        float f2 = 0.0f;
        for (IlO ilO : list) {
            if (ilO.MY) {
                f2 += ilO.IlO;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).MY && list2.get(i2).oeT()) {
                    i++;
                }
            }
            if (i > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    IlO ilO2 = list.get(i3);
                    if (ilO2.MY && list2.get(i3).oeT()) {
                        ilO2.IlO -= fCeil;
                    }
                }
            }
        }
    }

    private void EO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.MY.remove(tV(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = list.iterator();
        while (it.hasNext()) {
            tV(it.next());
        }
    }

    public void IlO() {
        this.EO.clear();
        this.IlO.clear();
        this.MY.clear();
    }

    public EO IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        return this.IlO.get(Cc(lew));
    }

    public EO IlO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        return this.MY.get(tV(list));
    }

    private void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, EO eo) {
        this.IlO.put(Cc(lew), eo);
    }

    private void IlO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, EO eo) {
        this.MY.put(tV(list), eo);
    }
}
