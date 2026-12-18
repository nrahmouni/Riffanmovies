package com.bytedance.sdk.openadsdk.core.MY;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.lMM;
import com.bytedance.sdk.openadsdk.core.model.NV;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO extends MY {
    private int DM;
    private boolean EO;
    private boolean IlO;
    private boolean MY;
    private WeakReference<InterfaceC0019IlO> YA;
    private boolean mmj;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.MY.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0019IlO {
        long getVideoProgress();
    }

    private boolean tV(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE) || view.getId() == zPa.aP || view.getId() == zPa.ssS || view.getId() == zPa.gQ || view.getId() == zPa.HSR || view.getId() == zPa.AK || view.getId() == 520093726 || view.getId() == zPa.xJ) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (tV(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    public boolean EO() {
        return false;
    }

    public void IlO(boolean z) {
        this.IlO = z;
    }

    public void MY(boolean z) {
        this.MY = z;
    }

    public boolean MY() {
        return false;
    }

    private boolean DmF() {
        return this instanceof lEW;
    }

    private String MY(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    private boolean NV() {
        if (((MY) this).vCE == null || DmF()) {
            return false;
        }
        if (((MY) this).vCE.uI() != 5 && ((MY) this).vCE.uI() != 15) {
            return false;
        }
        if (this.DM == 0) {
            this.DM = ((MY) this).vCE.OyN();
        }
        MY();
        IlO();
        EO();
        if (this.DM == 5 && lEW() && IlO() && !MY() && !EO()) {
            return false;
        }
        int i = this.DM;
        return i == 1 || i == 2 || i == 5;
    }

    private boolean lEW() {
        return oeT.Cc(((MY) this).vCE) && ((MY) this).vCE.lMM() == 1;
    }

    public void EO(boolean z) {
        this.EO = z;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0254 */
    /* JADX WARN: Code duplicated, block: B:156:0x0334 */
    /* JADX WARN: Code duplicated, block: B:169:0x0379 */
    /* JADX WARN: Code duplicated, block: B:171:0x037d */
    /* JADX WARN: Code duplicated, block: B:173:0x0381 */
    /* JADX WARN: Code duplicated, block: B:175:0x038c */
    /* JADX WARN: Code duplicated, block: B:176:0x038f */
    /* JADX WARN: Code duplicated, block: B:179:0x0397 */
    /* JADX WARN: Code duplicated, block: B:183:0x03a4 */
    /* JADX WARN: Code duplicated, block: B:187:0x03b8 */
    /* JADX WARN: Code duplicated, block: B:189:0x03be */
    /* JADX WARN: Code duplicated, block: B:190:0x03c2 */
    /* JADX WARN: Code duplicated, block: B:193:0x03cc */
    /* JADX WARN: Code duplicated, block: B:196:0x03d2 */
    /* JADX WARN: Code duplicated, block: B:199:0x03ee */
    /* JADX WARN: Code duplicated, block: B:201:0x03f8 */
    /* JADX WARN: Code duplicated, block: B:202:0x03fb */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9 */
    public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        JSONObject jSONObject;
        boolean z2;
        int i;
        JSONObject jSONObject2;
        View view2;
        int i2;
        Activity activityIlO;
        Context context;
        boolean z3;
        int i3;
        String strPFe;
        String str;
        if (IlO(view, 2, f, f2, f3, f4, sparseArray, z)) {
            return;
        }
        ((MY) this).vCE.Cc(true);
        ((MY) this).vCE.Ei();
        if (!((MY) this).vCE.EV()) {
            ((MY) this).vCE.IlO(true);
        }
        if (oeT.Cc(((MY) this).vCE)) {
            oeT oet = ((MY) this).vCE;
            com.bytedance.sdk.openadsdk.tV.EO.MY(oet, ((MY) this).Bc, oet.VC());
        }
        if (((MY) this).bWL != null) {
            if (((MY) this).cl == null) {
                ((MY) this).cl = new HashMap();
            }
            ((MY) this).cl.put("duration", Long.valueOf(((MY) this).bWL.Cc()));
        }
        int iIK = ((MY) this).vCE.IK();
        ((MY) this).vCE.zLG(0);
        com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce = ((MY) this).zPa;
        if (vce != null) {
            vce.IlO(iIK > 0 ? iIK : 0);
        }
        Map map = ((MY) this).cl;
        if (map != null) {
            map.remove("dsp_click_type");
            ((MY) this).cl.remove("click_probability_jump");
            ((MY) this).cl.remove("auto_click");
        }
        if (iIK > 0) {
            if (((MY) this).cl == null) {
                ((MY) this).cl = new HashMap();
            }
            if (((MY) this).vCE.xJ() && iIK < 11) {
                ((MY) this).cl.put("dsp_click_type", Integer.valueOf(iIK));
            }
            if (iIK >= 11 && ((MY) this).vCE.lQ() == 0) {
                ((MY) this).cl.put("click_probability_jump", Integer.valueOf(com.bytedance.sdk.openadsdk.core.model.Bc.IlO(iIK)));
            }
        }
        if (((MY) this).vCE.xJ()) {
            if (view != null) {
                Object tag = view.getTag(570425345);
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = "VAST_ACTION_BUTTON";
                }
            } else {
                str = "VAST_ACTION_BUTTON";
            }
            ((MY) this).vCE.QfH().Cc(str);
            if (!TextUtils.isEmpty(str)) {
                IlO(str);
            }
            long videoProgress = 0;
            WeakReference<InterfaceC0019IlO> weakReference = this.YA;
            if (weakReference != null && weakReference.get() != null) {
                videoProgress = this.YA.get().getVideoProgress();
            }
            if ("VAST_ICON".equals(str)) {
                if (((MY) this).vCE.QfH().MY() != null) {
                    ((MY) this).vCE.QfH().MY().IlO(videoProgress);
                }
            } else if (!"VAST_END_CARD".equals(str)) {
                ((MY) this).vCE.QfH().IlO().Bc(videoProgress);
            } else if (((MY) this).vCE.QfH().EO() != null) {
                ((MY) this).vCE.QfH().EO().IlO(videoProgress);
            }
        }
        if (NV() && tV(view) && !this.EO) {
            super.IlO(view, f, f2, f3, f4, sparseArray, z);
            return;
        }
        if (((MY) this).tV == null) {
            ((MY) this).tV = cl.IlO();
        }
        if (((MY) this).tV != null && IlO(view, z)) {
            JSONObject jSONObjectIlO = xF.IlO(view);
            bWL bwl = ((MY) this).Cc;
            if (bwl != null) {
                int i4 = bwl.rp;
                JSONObject jSONObject3 = bwl.hp;
                JSONObject jSONObject4 = bwl.cl;
                i = i4;
                z2 = bwl.cL;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                jSONObject = jSONObjectIlO;
                z2 = false;
                i = -1;
                jSONObject2 = null;
            }
            long j = ((EO) this).pP;
            long j2 = ((EO) this).tl;
            WeakReference weakReference2 = ((MY) this).DmF;
            View viewTV = weakReference2 == null ? tV() : (View) weakReference2.get();
            WeakReference weakReference3 = ((MY) this).NV;
            NV nvIlO = IlO(f, f2, f3, f4, sparseArray, j, j2, viewTV, weakReference3 == null ? Cc() : (View) weakReference3.get(), vCE(), BS.Bc(((MY) this).tV), BS.DmF(((MY) this).tV), BS.lEW(((MY) this).tV), i, jSONObject, jSONObject2);
            ((MY) this).EV = nvIlO;
            if (z2) {
                com.bytedance.sdk.openadsdk.tV.EO.IlO("click", ((MY) this).vCE, nvIlO, ((MY) this).Bc, true, ((MY) this).cl, z ? 1 : 2);
                return;
            }
            int iJz = ((MY) this).vCE.Jz();
            if (iJz == 2 || iJz == 3) {
                view2 = view;
                if (iJz == 3) {
                    strPFe = ((MY) this).vCE.pFe();
                    if (TextUtils.isEmpty(strPFe) && strPFe.contains("play.google.com/store")) {
                        if (!com.bytedance.sdk.openadsdk.es.IlO.IlO.tV.IlO(((MY) this).tV, strPFe, strPFe.substring(strPFe.indexOf("?id=") + 4), ((MY) this).Bc, ((MY) this).vCE)) {
                            if (((MY) this).hp == null) {
                                oeT oet2 = ((MY) this).vCE;
                                NV nv = ((MY) this).EV;
                                String str2 = ((MY) this).Bc;
                                Map map2 = ((MY) this).cl;
                                if (z) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet2, nv, str2, true, map2, i2);
                            } else {
                                oeT oet3 = ((MY) this).vCE;
                                NV nv2 = ((MY) this).EV;
                                String str3 = ((MY) this).Bc;
                                Map map3 = ((MY) this).cl;
                                if (z) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet3, nv2, str3, true, map3, i2);
                            }
                            try {
                                if (view2 == null) {
                                    lMM.IlO(true);
                                } else {
                                    lMM.IlO(true);
                                }
                            } catch (Exception unused) {
                            }
                            if (view2 != null) {
                            }
                            if (activityIlO == null) {
                                context = ((MY) this).tV;
                            } else {
                                context = activityIlO;
                            }
                            if (es.EO(((MY) this).vCE)) {
                                boolean zIlO = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                                lMM.IlO(false);
                                z3 = zIlO;
                            } else {
                                boolean zIlO2 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                                lMM.IlO(false);
                                z3 = zIlO2;
                            }
                            if (this.IlO) {
                                oeT oet4 = ((MY) this).vCE;
                                NV nv3 = ((MY) this).EV;
                                String str4 = ((MY) this).Bc;
                                Map map4 = ((MY) this).cl;
                                if (z) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click", oet4, nv3, str4, z3, map4, i3);
                            }
                        } else if (this.IlO) {
                            com.bytedance.sdk.openadsdk.tV.EO.IlO("click", ((MY) this).vCE, ((MY) this).EV, ((MY) this).Bc, true, ((MY) this).cl, z ? 1 : 2);
                        }
                    } else {
                        if (((MY) this).hp == null || this.MY) {
                            oeT oet5 = ((MY) this).vCE;
                            NV nv4 = ((MY) this).EV;
                            String str5 = ((MY) this).Bc;
                            Map map5 = ((MY) this).cl;
                            if (z) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet5, nv4, str5, true, map5, i2);
                        }
                        try {
                            if ((view2 == null && (view.getId() == 520093726 || (view2 instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE))) || ((Boolean) view2.getTag(520093762)).booleanValue()) {
                                lMM.IlO(true);
                            }
                        } catch (Exception unused2) {
                        }
                        activityIlO = view2 != null ? com.bytedance.sdk.component.utils.MY.IlO(view) : null;
                        if (activityIlO == null) {
                            context = ((MY) this).tV;
                        } else {
                            context = activityIlO;
                        }
                        if (es.EO(((MY) this).vCE) || !this.mmj) {
                            boolean zIlO3 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                            lMM.IlO(false);
                            z3 = zIlO3;
                        } else {
                            z3 = false;
                        }
                        if (this.IlO) {
                            oeT oet6 = ((MY) this).vCE;
                            NV nv5 = ((MY) this).EV;
                            String str6 = ((MY) this).Bc;
                            Map map6 = ((MY) this).cl;
                            if (z) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.IlO("click", oet6, nv5, str6, z3, map6, i3);
                        }
                    }
                } else {
                    if (((MY) this).hp == null) {
                        oeT oet7 = ((MY) this).vCE;
                        NV nv6 = ((MY) this).EV;
                        String str7 = ((MY) this).Bc;
                        Map map7 = ((MY) this).cl;
                        if (z) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet7, nv6, str7, true, map7, i2);
                    } else {
                        oeT oet8 = ((MY) this).vCE;
                        NV nv7 = ((MY) this).EV;
                        String str8 = ((MY) this).Bc;
                        Map map8 = ((MY) this).cl;
                        if (z) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet8, nv7, str8, true, map8, i2);
                    }
                    try {
                        if (view2 == null) {
                            lMM.IlO(true);
                        } else {
                            lMM.IlO(true);
                        }
                    } catch (Exception unused3) {
                    }
                    if (view2 != null) {
                    }
                    if (activityIlO == null) {
                        context = ((MY) this).tV;
                    } else {
                        context = activityIlO;
                    }
                    if (es.EO(((MY) this).vCE)) {
                        boolean zIlO4 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                        lMM.IlO(false);
                        z3 = zIlO4;
                    } else {
                        boolean zIlO5 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                        lMM.IlO(false);
                        z3 = zIlO5;
                    }
                    if (this.IlO) {
                        oeT oet9 = ((MY) this).vCE;
                        NV nv8 = ((MY) this).EV;
                        String str9 = ((MY) this).Bc;
                        Map map9 = ((MY) this).cl;
                        if (z) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click", oet9, nv8, str9, z3, map9, i3);
                    }
                }
            } else if (iJz != 4) {
                if (iJz == 5) {
                    String strMY = MY(((MY) this).Bc);
                    if (!TextUtils.isEmpty(strMY)) {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click_call", ((MY) this).vCE, ((MY) this).EV, strMY, true, ((MY) this).cl, z ? 1 : 2);
                    }
                    com.bytedance.sdk.openadsdk.tV.EO.IlO("click", ((MY) this).vCE, ((MY) this).EV, ((MY) this).Bc, zLG.MY(view.getContext(), ((MY) this).vCE.qz()), ((MY) this).cl, z ? 1 : 2);
                    view2 = view;
                } else if (iJz != 8) {
                    view2 = view;
                    iJz = -1;
                } else {
                    view2 = view;
                    if (iJz == 3) {
                        strPFe = ((MY) this).vCE.pFe();
                        if (TextUtils.isEmpty(strPFe)) {
                            if (((MY) this).hp == null) {
                                oeT oet10 = ((MY) this).vCE;
                                NV nv9 = ((MY) this).EV;
                                String str10 = ((MY) this).Bc;
                                Map map10 = ((MY) this).cl;
                                if (z) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet10, nv9, str10, true, map10, i2);
                            } else {
                                oeT oet11 = ((MY) this).vCE;
                                NV nv10 = ((MY) this).EV;
                                String str11 = ((MY) this).Bc;
                                Map map11 = ((MY) this).cl;
                                if (z) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet11, nv10, str11, true, map11, i2);
                            }
                            try {
                                if (view2 == null) {
                                    lMM.IlO(true);
                                } else {
                                    lMM.IlO(true);
                                }
                            } catch (Exception unused4) {
                            }
                            if (view2 != null) {
                            }
                            if (activityIlO == null) {
                                context = ((MY) this).tV;
                            } else {
                                context = activityIlO;
                            }
                            if (es.EO(((MY) this).vCE)) {
                                boolean zIlO6 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                                lMM.IlO(false);
                                z3 = zIlO6;
                            } else {
                                boolean zIlO7 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                                lMM.IlO(false);
                                z3 = zIlO7;
                            }
                            if (this.IlO) {
                                oeT oet12 = ((MY) this).vCE;
                                NV nv11 = ((MY) this).EV;
                                String str12 = ((MY) this).Bc;
                                Map map12 = ((MY) this).cl;
                                if (z) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click", oet12, nv11, str12, z3, map12, i3);
                            }
                        } else {
                            if (((MY) this).hp == null) {
                                oeT oet13 = ((MY) this).vCE;
                                NV nv12 = ((MY) this).EV;
                                String str13 = ((MY) this).Bc;
                                Map map13 = ((MY) this).cl;
                                if (z) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet13, nv12, str13, true, map13, i2);
                            } else {
                                oeT oet14 = ((MY) this).vCE;
                                NV nv13 = ((MY) this).EV;
                                String str14 = ((MY) this).Bc;
                                Map map14 = ((MY) this).cl;
                                if (z) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet14, nv13, str14, true, map14, i2);
                            }
                            try {
                                if (view2 == null) {
                                    lMM.IlO(true);
                                } else {
                                    lMM.IlO(true);
                                }
                            } catch (Exception unused5) {
                            }
                            if (view2 != null) {
                            }
                            if (activityIlO == null) {
                                context = ((MY) this).tV;
                            } else {
                                context = activityIlO;
                            }
                            if (es.EO(((MY) this).vCE)) {
                                boolean zIlO8 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                                lMM.IlO(false);
                                z3 = zIlO8;
                            } else {
                                boolean zIlO9 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                                lMM.IlO(false);
                                z3 = zIlO9;
                            }
                            if (this.IlO) {
                                oeT oet15 = ((MY) this).vCE;
                                NV nv14 = ((MY) this).EV;
                                String str15 = ((MY) this).Bc;
                                Map map15 = ((MY) this).cl;
                                if (z) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click", oet15, nv14, str15, z3, map15, i3);
                            }
                        }
                    } else {
                        if (((MY) this).hp == null) {
                            oeT oet16 = ((MY) this).vCE;
                            NV nv15 = ((MY) this).EV;
                            String str16 = ((MY) this).Bc;
                            Map map16 = ((MY) this).cl;
                            if (z) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet16, nv15, str16, true, map16, i2);
                        } else {
                            oeT oet17 = ((MY) this).vCE;
                            NV nv16 = ((MY) this).EV;
                            String str17 = ((MY) this).Bc;
                            Map map17 = ((MY) this).cl;
                            if (z) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", oet17, nv16, str17, true, map17, i2);
                        }
                        try {
                            if (view2 == null) {
                                lMM.IlO(true);
                            } else {
                                lMM.IlO(true);
                            }
                        } catch (Exception unused6) {
                        }
                        if (view2 != null) {
                        }
                        if (activityIlO == null) {
                            context = ((MY) this).tV;
                        } else {
                            context = activityIlO;
                        }
                        if (es.EO(((MY) this).vCE)) {
                            boolean zIlO10 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                            lMM.IlO(false);
                            z3 = zIlO10;
                        } else {
                            boolean zIlO11 = lMM.IlO(context, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                            lMM.IlO(false);
                            z3 = zIlO11;
                        }
                        if (this.IlO) {
                            oeT oet18 = ((MY) this).vCE;
                            NV nv17 = ((MY) this).EV;
                            String str18 = ((MY) this).Bc;
                            Map map18 = ((MY) this).cl;
                            if (z) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.IlO("click", oet18, nv17, str18, z3, map18, i3);
                        }
                    }
                }
            } else if (!OOq.MY(((MY) this).vCE) || (((MY) this).hp == null && ((MY) this).cL == null)) {
                view2 = view;
                com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce2 = ((MY) this).zPa;
                if (vce2 != null) {
                    vce2.tV();
                    Map map19 = ((MY) this).cl;
                    if (((MY) this).vCE.EV() && !((MY) this).vCE.NV()) {
                        map19.put("auto_click", Boolean.TRUE);
                        ((MY) this).vCE.MY(false);
                    }
                    if (this.IlO) {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click", ((MY) this).vCE, ((MY) this).EV, ((MY) this).Bc, true, map19, z ? 1 : 2);
                    }
                }
            } else {
                view2 = view;
                activityIlO = view2 != null ? com.bytedance.sdk.component.utils.MY.IlO(view) : null;
                boolean zIlO12 = lMM.IlO(activityIlO == null ? ((MY) this).tV : activityIlO, ((MY) this).vCE, ((MY) this).lEW, ((MY) this).hp, ((MY) this).cL, ((MY) this).Bc, ((MY) this).zPa, true, iIK);
                if (this.IlO) {
                    com.bytedance.sdk.openadsdk.tV.EO.IlO("click", ((MY) this).vCE, ((MY) this).EV, ((MY) this).Bc, zIlO12, ((MY) this).cl, z ? 1 : 2);
                }
            }
            MY.IlO ilO = ((MY) this).rp;
            if (ilO != null) {
                ilO.IlO(view2, iJz);
            }
        }
    }

    public IlO(@NonNull Context context, @NonNull oeT oet, @NonNull String str, int i) {
        super(context, oet, str, i);
        this.IlO = true;
        this.MY = false;
        this.EO = false;
        this.mmj = false;
    }

    public void tV(boolean z) {
        this.mmj = z;
    }

    public boolean IlO() {
        oeT oet = ((MY) this).vCE;
        if (oet == null) {
            return true;
        }
        int iMY = cl.tV().MY(oet.hFV());
        int iEO = com.bytedance.sdk.component.utils.xF.EO(cl.IlO());
        if (iMY == 1) {
            return zLG.tV(iEO);
        }
        if (iMY == 2) {
            return zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO);
        }
        if (iMY != 3) {
            return iMY != 5 || zLG.tV(iEO) || zLG.vCE(iEO);
        }
        return false;
    }

    public void IlO(InterfaceC0019IlO interfaceC0019IlO) {
        this.YA = new WeakReference<>(interfaceC0019IlO);
    }
}
