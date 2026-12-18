package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.MY.hp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Cc {
    private com.bytedance.sdk.component.adexpress.dynamic.tV.lEW EO;
    public com.bytedance.sdk.component.adexpress.dynamic.tV.MY IlO;
    public MY MY;
    private IlO tV;

    public static class IlO {
        public float EO;
        public float IlO;
        public float MY;
    }

    public void IlO(IlO ilO) {
        this.tV = ilO;
    }

    public void IlO() {
        this.MY.IlO();
    }

    public Cc(double d, int i, double d2, String str, hp hpVar) {
        this.MY = new MY(d, i, d2, str, hpVar);
    }

    public void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        if (lew != null) {
            this.EO = lew;
        }
        com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew2 = this.EO;
        float fLEW = lew2.lEW();
        float fDmF = lew2.DmF();
        float f3 = TextUtils.equals(lew2.NV().Cc().OOq(), "fixed") ? fDmF : 65536.0f;
        this.MY.IlO();
        this.MY.EO(lew2, fLEW, f3);
        MY.EO eoIlO = this.MY.IlO(lew2);
        com.bytedance.sdk.component.adexpress.dynamic.tV.MY my = new com.bytedance.sdk.component.adexpress.dynamic.tV.MY();
        my.IlO = f;
        my.MY = f2;
        if (eoIlO != null) {
            fLEW = eoIlO.IlO;
        }
        my.EO = fLEW;
        if (eoIlO != null) {
            fDmF = eoIlO.MY;
        }
        my.tV = fDmF;
        my.Cc = "root";
        my.DmF = 1280.0f;
        my.vCE = lew2;
        lew2.EO(f);
        my.vCE.tV(my.MY);
        my.vCE.Cc(my.EO);
        my.vCE.vCE(my.tV);
        com.bytedance.sdk.component.adexpress.dynamic.tV.MY myIlO = IlO(my, 0.0f);
        this.IlO = myIlO;
        IlO(myIlO);
    }

    public void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.MY my) {
        if (my == null) {
            return;
        }
        my.vCE.NV().MY();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.MY>> list = my.Bc;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.MY> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.MY> it = list2.iterator();
                while (it.hasNext()) {
                    IlO(it.next());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x031c */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:87:0x01ed */
    public com.bytedance.sdk.component.adexpress.dynamic.tV.MY IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.MY my, float f) {
        float fIlO;
        float fIlO2;
        float f2;
        float fIlO3;
        float fIlO4;
        com.bytedance.sdk.component.adexpress.dynamic.tV.MY my2;
        com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmFIlO;
        float f3;
        com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmF;
        MY.EO eoIlO;
        MY.EO eoIlO2;
        com.bytedance.sdk.component.adexpress.dynamic.tV.MY my3 = my;
        com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew = my3.vCE;
        if (lew == null) {
            return my3;
        }
        lew.AXM();
        List listCl = lew.cl();
        if (listCl == null || listCl.size() <= 0) {
            return my3;
        }
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
        float fCl = vceCc.cl();
        float fZPa = vceCc.zPa();
        float fBWL = vceCc.bWL();
        float fEa = vceCc.ea();
        float fRp = vceCc.rp();
        String strSsS = vceCc.ssS();
        String strGQ = vceCc.gQ();
        float f4 = my3.IlO + fEa;
        float f5 = my3.MY + fCl;
        float f6 = fRp * 2.0f;
        float f7 = ((my3.EO - fEa) - fZPa) - f6;
        float f8 = ((my3.tV - fCl) - fBWL) - f6;
        com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmF2 = new com.bytedance.sdk.component.adexpress.dynamic.tV.DmF(f4, f5);
        if (my3.Bc == null) {
            my3.Bc = new ArrayList();
        }
        Iterator it = listCl.iterator();
        float f9 = 0.0f;
        while (it.hasNext()) {
            MY.EO eoIlO3 = this.MY.IlO((List) it.next());
            if (eoIlO3 != null) {
                f9 += eoIlO3.MY;
            }
        }
        String str = "space-between";
        String str2 = "space-around";
        if (f9 >= f8) {
            fIlO = 0.0f;
            fIlO2 = 0.0f;
        } else {
            if (TextUtils.equals(strGQ, "center")) {
                fIlO2 = (f8 - f9) / 2.0f;
            } else if (TextUtils.equals(strGQ, "flex-end")) {
                fIlO2 = f8 - f9;
            } else if (TextUtils.equals(strGQ, "space-around")) {
                fIlO2 = NV.IlO((f8 - f9) / (listCl.size() + 1));
                fIlO = fIlO2;
            } else {
                if (!TextUtils.equals(strGQ, "space-between") || listCl.size() <= 1) {
                    fIlO = 0.0f;
                } else {
                    fIlO = NV.IlO((f8 - f9) / (listCl.size() - 1));
                }
                fIlO2 = 0.0f;
            }
            fIlO = 0.0f;
        }
        dmF2.MY += fIlO2;
        float f10 = f;
        int i = 0;
        while (i < listCl.size()) {
            List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list = (List) listCl.get(i);
            i++;
            if (i >= my3.Bc.size()) {
                int size = (i - my3.Bc.size()) + 1;
                int i2 = 0;
                while (i2 < size) {
                    my3.Bc.add(new ArrayList());
                    i2++;
                    size = size;
                    f10 = f10;
                }
            }
            float f11 = f10;
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it2 = list.iterator();
            float f12 = 0.0f;
            while (true) {
                f2 = fIlO;
                if (!it2.hasNext()) {
                    break;
                }
                com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next = it2.next();
                com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc2 = next.NV().Cc();
                String strWPn = vceCc2.wPn();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it3 = it2;
                int iNm = vceCc2.nm();
                if (!TextUtils.equals(strWPn, "flex") && iNm != 1 && iNm != 2 && (eoIlO2 = this.MY.IlO(next)) != null) {
                    f12 += eoIlO2.IlO;
                }
                fIlO = f2;
                it2 = it3;
            }
            float fMax = Math.max(f7 - f12, 0.0f);
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it4 = list.iterator();
            float f13 = 0.0f;
            while (it4.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next2 = it4.next();
                com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc3 = next2.NV().Cc();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it5 = it4;
                if (vceCc3.nm() != 1 && vceCc3.nm() != 2 && (eoIlO = this.MY.IlO(next2)) != null) {
                    f13 += eoIlO.IlO;
                }
                it4 = it5;
            }
            if (f13 >= f7) {
                fIlO3 = 0.0f;
                fIlO4 = 0.0f;
            } else {
                if (TextUtils.equals(strSsS, "center")) {
                    fIlO3 = (f7 - f13) / 2.0f;
                } else if (TextUtils.equals(strSsS, "flex-end")) {
                    fIlO3 = f7 - f13;
                } else if (TextUtils.equals(strSsS, str2)) {
                    fIlO3 = NV.IlO((f7 - f13) / (list.size() + 1));
                    fIlO4 = fIlO3;
                } else if (!TextUtils.equals(strSsS, str) || list.size() <= 1) {
                    fIlO3 = 0.0f;
                } else {
                    fIlO4 = NV.IlO((f7 - f13) / (list.size() - 1.0f));
                    fIlO3 = 0.0f;
                }
                fIlO4 = 0.0f;
            }
            dmF2.IlO += fIlO3;
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it6 = list.iterator();
            float fMax2 = 0.0f;
            while (it6.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next3 = it6.next();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it7 = it6;
                float f14 = this.MY.IlO(next3) != null ? this.MY.IlO(next3).MY : 0.0f;
                com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc4 = next3.NV().Cc();
                String str3 = str;
                fMax2 = Math.max(fMax2, (vceCc4.nm() == 1 || vceCc4.nm() == 2) ? 0.0f : f14);
                it6 = it7;
                str = str3;
            }
            String str4 = str;
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it8 = list.iterator();
            f10 = f11;
            while (it8.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next4 = it8.next();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it9 = it8;
                MY.EO eoIlO4 = this.MY.IlO(next4);
                String str5 = strSsS;
                com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc5 = next4.NV().Cc();
                float f15 = f10;
                float fQuf = vceCc5.quf();
                float f16 = f7;
                float fEa2 = vceCc5.Ea();
                String str6 = str2;
                float fUvo = vceCc5.uvo();
                float f17 = fIlO4;
                float fKC = vceCc5.KC();
                com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmF3 = dmF2;
                float f18 = eoIlO4 == null ? 0.0f : eoIlO4.IlO;
                float f19 = eoIlO4 == null ? 0.0f : eoIlO4.MY;
                com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew2 = lew;
                float f20 = TextUtils.equals(lew.EO(), "root") ? i : f15;
                int i3 = i;
                if (vceCc5.nm() == 1) {
                    my2 = my;
                    dmFIlO = IlO(my2, vceCc5, (f18 - fEa2) - fKC, (f19 - fQuf) - fUvo);
                } else {
                    my2 = my;
                    dmFIlO = dmF3;
                }
                com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmFIlO2 = vceCc5.nm() == 2 ? IlO(vceCc5, this.MY.IlO(this.EO), new MY.EO((f18 - fEa2) - fKC, (f19 - fQuf) - fUvo)) : dmFIlO;
                String strZTS = vceCc.zTS();
                if (fMax2 <= f19 || TextUtils.equals(strZTS, "flex-start")) {
                    f3 = 0.0f;
                } else {
                    strZTS.hashCode();
                    if (strZTS.equals("center")) {
                        f3 = (fMax2 - f19) / 2.0f;
                    } else if (strZTS.equals("flex-end")) {
                        f3 = fMax2 - f19;
                    } else {
                        f3 = 0.0f;
                    }
                }
                com.bytedance.sdk.component.adexpress.dynamic.tV.MY my4 = new com.bytedance.sdk.component.adexpress.dynamic.tV.MY();
                my4.IlO = dmFIlO2.IlO + fKC;
                my4.MY = dmFIlO2.MY + fQuf + f3;
                my4.EO = (f18 - fEa2) - fKC;
                my4.tV = (f19 - fQuf) - fUvo;
                my4.Cc = my2.Cc + "." + next4.EO();
                my4.lEW = my2;
                my4.vCE = next4;
                fMax = fMax;
                my4.DmF = fMax;
                list = list;
                my4.NV = list;
                next4.EO(my4.IlO);
                my4.vCE.tV(my4.MY);
                my4.vCE.Cc(my4.EO);
                my4.vCE.vCE(my4.tV);
                float f21 = f20;
                com.bytedance.sdk.component.adexpress.dynamic.tV.MY myIlO = IlO(my4, f21);
                i = i3;
                my2.Bc.get(i).add(myIlO);
                if (vceCc5.nm() == 1) {
                    dmF = dmF3;
                } else if (vceCc5.nm() != 2) {
                    dmF = dmF3;
                    dmF.IlO += f18 + f17;
                } else {
                    dmF = dmF3;
                }
                f10 = f21;
                dmF2 = dmF;
                it8 = it9;
                strSsS = str5;
                f7 = f16;
                str2 = str6;
                fIlO4 = f17;
                lew = lew2;
            }
            com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmF4 = dmF2;
            dmF4.IlO = f4;
            dmF4.MY += fMax2 + f2;
            my3 = my;
            listCl = listCl;
            fIlO = f2;
            str = str4;
            lew = lew;
        }
        return my3;
    }

    private com.bytedance.sdk.component.adexpress.dynamic.tV.DmF IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vce, MY.EO eo, MY.EO eo2) {
        float fAa = vce.aa();
        float fPTq = vce.PTq();
        float fED = vce.ED();
        float fVH = vce.VH();
        boolean zHTA = vce.HTA();
        boolean zTx = vce.Tx();
        boolean zPFe = vce.pFe();
        boolean zHg = vce.Hg();
        if (!zHTA) {
            if (zTx) {
                float f = this.tV.IlO;
                fAa = ((f != 0.0f ? Math.min(f, eo.IlO) : eo.IlO) - fED) - eo2.IlO;
            } else {
                fAa = 0.0f;
            }
        }
        if (!zPFe) {
            if (zHg) {
                float f2 = this.tV.MY;
                if (f2 == 0.0f) {
                    f2 = eo.MY;
                }
                fPTq = (f2 - fVH) - eo2.MY;
            } else {
                fPTq = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.tV.DmF(fAa, fPTq);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.tV.DmF IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.MY my, com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vce, float f, float f2) {
        float f3;
        float f4;
        float f5 = my.IlO;
        float f6 = my.MY;
        float fAa = vce.aa();
        float fPTq = vce.PTq();
        float fED = vce.ED();
        float fVH = vce.VH();
        boolean zHTA = vce.HTA();
        boolean zTx = vce.Tx();
        boolean zPFe = vce.pFe();
        boolean zHg = vce.Hg();
        String strIi = vce.ii();
        float f7 = my.EO;
        float f8 = my.tV;
        if (TextUtils.equals(strIi, "0")) {
            if (zHTA) {
                f5 = my.IlO + fAa;
            } else if (zTx) {
                f5 = ((my.IlO + f7) - fED) - f;
            }
            if (zPFe) {
                f4 = my.MY;
                f6 = f4 + fPTq;
            } else if (zHg) {
                f3 = my.MY;
                f6 = ((f3 + f8) - fVH) - f2;
            }
        } else if (TextUtils.equals(strIi, "1")) {
            f5 = my.IlO + ((f7 - f) / 2.0f);
            if (zPFe) {
                f4 = my.MY;
                f6 = f4 + fPTq;
            } else if (zHg) {
                f3 = my.MY;
                f6 = ((f3 + f8) - fVH) - f2;
            }
        } else if (TextUtils.equals(strIi, "2")) {
            f6 = my.MY + ((f8 - f2) / 2.0f);
            if (zHTA) {
                f5 = my.IlO + fAa;
            } else if (zTx) {
                f5 = ((my.IlO + f7) - fED) - f;
            }
        } else if (TextUtils.equals(strIi, "3")) {
            f5 = my.IlO + ((f7 - f) / 2.0f);
            f6 = my.MY + ((f8 - f2) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.tV.DmF(f5, f6);
    }
}
