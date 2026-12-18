package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.DM;
import com.fyber.inneractive.sdk.external.InneractiveMediationNameConsts;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class wPn extends oeT {
    private String AK;
    private int AXM;
    private String Aw;
    private int BC;
    private int BES;
    private volatile boolean BK;
    private oeT.IlO BO;
    private EV BS;
    private xF CQo;
    private String Ct;
    private String DYs;
    private boolean EJ;
    private boolean EeJ;
    private int Ei;
    private com.bytedance.sdk.openadsdk.core.EV.IlO Fv;
    private String HSR;
    private boolean HTA;
    private int Hg;
    private int IRy;
    private boolean JAC;
    private int Jz;
    private int KS;
    private AdSlot KT;
    private String Kn;
    private Cc LO;
    private int LT;
    private String La;
    private JSONObject NI;
    private String OOq;
    private String Pbh;
    private hp QLG;
    private cl QtY;
    private int TU;
    private com.bytedance.sdk.openadsdk.core.NV.Bc.IlO Tgn;
    private vCE TkD;
    private boolean Tx;
    private int VC;
    private boolean VFH;
    private int XvI;
    private String YA;
    private String aP;
    private int ao;
    public long bWL;
    private int bYL;
    private String ct;
    private ea dM;
    private String dY;
    private String dm;
    private String ey;
    private int fHv;
    private long fdM;
    private dY fo;
    private String gQ;
    private PAGBannerSize gYU;
    private JSONObject gm;
    private JSONObject hFV;
    private int hHv;
    private int hL;
    private com.bytedance.sdk.openadsdk.core.NV.Bc.IlO hS;
    private int hjY;
    private com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY ii;
    private JSONObject jM;
    private oc jS;
    private String jk;
    private zPa kBB;
    private tl kw;
    private String lMM;
    private boolean lQ;
    private kBB mV;
    private int mmj;
    private com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY nm;
    private String nvX;
    private int oeT;
    private boolean pFe;
    private zPa pP;
    private boolean pS;
    private String pbX;
    private String qIK;
    private int qvT;
    private OOq qyG;
    private boolean qz;
    private int ssS;
    private String tU;
    private String tl;
    private Map<String, Object> ts;
    private rp uF;
    private int uI;
    private int vAh;
    private String vSq;
    private JSONObject vZk;
    private com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY wD;
    private String xqE;
    private tV zLG;
    private final List<zPa> cl = new ArrayList();
    private final List<String> cL = new ArrayList();
    private final List<FilterWord> es = new ArrayList();
    private final DM xF = DM.EO();
    public boolean hp = false;
    private List<String> wPn = new ArrayList();
    private List<String> oc = new ArrayList();
    private String DM = "0";
    private String quf = "";
    private int uvo = 0;
    private int KC = 2;
    private int Ea = -1;
    private int Dxv = 0;
    private int aa = 0;
    private int ED = 1;
    private DmF PTq = new DmF();
    private int VH = -200;
    private int zTS = 0;
    private int cJK = 1;
    private int OW = 0;
    private int tf = 0;
    private int tN = 0;
    private int eeU = 1;
    private int eDn = 1;
    private float NST = 100.0f;
    private int xJ = 2;
    private int QfH = 1;
    private int Os = 0;
    private int XfO = -1;
    private long IK = -1L;
    private int OyN = 0;
    private boolean ZUt = false;
    private int tcT = 0;
    private int SU = 50;
    private int NLy = -1;
    private final MY PR = new MY();
    private boolean QNg = false;
    private com.bytedance.sdk.openadsdk.kBB.IlO.MY eVC = null;
    public int ea = -1;
    public int zPa = -1;

    public static boolean lEW(oeT oet) {
        if (oet == null) {
            return false;
        }
        int iUI = oet.uI();
        return oet.xJ() || iUI == 5 || iUI == 15 || iUI == 50;
    }

    public void AK(int i) {
        this.fHv = i;
    }

    public long AXM() {
        Cc cc = this.LO;
        if (cc == null) {
            return 0L;
        }
        return cc.tV();
    }

    public DmF BS() {
        return this.PTq;
    }

    public void Bc(boolean z) {
        this.VFH = z;
    }

    public void Cc(String str) {
        this.Pbh = str;
    }

    public int DM() {
        return this.tf;
    }

    public int DmF() {
        return ((oeT) this).EV;
    }

    public int Dxv() {
        rp rpVar = this.uF;
        if (rpVar == null) {
            return 0;
        }
        return rpVar.IlO();
    }

    public void EO(int i) {
        ((oeT) this).EV = i;
    }

    public boolean EV() {
        return this.Tx;
    }

    public dY Ea() {
        return this.fo;
    }

    public int Emj() {
        try {
            JSONObject jSONObjectDYs = DYs();
            if (jSONObjectDYs != null) {
                return jSONObjectDYs.optInt("rec_clk", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public String HSR() {
        return this.dm;
    }

    public void IlO(boolean z) {
        this.HTA = z;
    }

    public void KC(int i) {
        this.hjY = i;
    }

    public void MY(boolean z) {
        this.Tx = z;
    }

    public void NI() {
        this.BK = true;
    }

    public boolean NV() {
        return this.HTA;
    }

    public void OOq(String str) {
        this.jk = str;
    }

    public void SZ() {
        this.pS = true;
    }

    public int YA() {
        return this.ED;
    }

    public boolean bWL() {
        return (TextUtils.isEmpty(rp()) || TextUtils.isEmpty(hp())) ? false : true;
    }

    public Cc cL() {
        return this.LO;
    }

    public vCE cl() {
        return this.TkD;
    }

    public boolean dY() {
        return this.OW == 1;
    }

    public xF ea() {
        return this.CQo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            oeT oet = (oeT) obj;
            if (this.DM.equals(oet.ED()) && this.AK.equals(oet.KT())) {
                return true;
            }
        }
        return false;
    }

    public int es() {
        Cc cc = this.LO;
        if (cc == null) {
            return 2;
        }
        return cc.MY();
    }

    public int gQ() {
        return this.VH;
    }

    public String hp() {
        return this.qIK;
    }

    public int kBB() {
        return this.vAh;
    }

    public int lMM() {
        return this.tN;
    }

    public String mmj() {
        return this.La;
    }

    public int nvX() {
        return this.aa;
    }

    public int oc() {
        int i = this.oeT;
        if (i == 5 || i == 6 || i == 33) {
            return 1;
        }
        if (pS()) {
            return 2;
        }
        return this.KC;
    }

    public OOq oeT() {
        return this.qyG;
    }

    public int pP() {
        return this.QfH;
    }

    public void qX() {
        this.JAC = true;
    }

    public void quf(int i) {
        this.tcT = i;
    }

    public String rp() {
        return this.Pbh;
    }

    public AdSlot ssS() {
        return this.KT;
    }

    public void tV(int i) {
        IlO(i, -1);
    }

    public void tl(String str) {
        this.DYs = str;
    }

    public void uvo(int i) {
        this.SU = i;
    }

    public int vAh() {
        return this.oeT;
    }

    public void vCE(String str) {
        this.qIK = str;
    }

    public int vSq() {
        return this.Ea;
    }

    public void wPn(String str) {
        this.ey = str;
    }

    public int xF() {
        if (mV()) {
            return 5;
        }
        if (Os()) {
            return 4;
        }
        Cc cc = this.LO;
        if (cc == null) {
            return 1;
        }
        return cc.EO();
    }

    public int zLG() {
        if (xJ()) {
            return 5;
        }
        if (La() != 100.0f || oc() == 2) {
            return 0;
        }
        return this.zTS;
    }

    public cl zPa() {
        return this.QtY;
    }

    private String lMM(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return com.bytedance.sdk.component.utils.zPa.IlO(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("MaterialMeta", new Object[]{"generate icon key error", th.getMessage()});
            return null;
        }
    }

    public boolean AK() {
        return qqU() == 100 || this.oeT == 20;
    }

    public boolean AXI() {
        return this.pS;
    }

    public void AXM(int i) {
        this.qvT = i;
    }

    public boolean Aw() {
        if (this.cl.isEmpty()) {
            return false;
        }
        if (this.ssS == 4 && this.cl.size() < 3) {
            return false;
        }
        Iterator<zPa> it = this.cl.iterator();
        while (it.hasNext()) {
            if (!it.next().Cc()) {
                return false;
            }
        }
        return true;
    }

    public int BC() {
        return this.BC;
    }

    public int BES() {
        if (this.eDn != 2) {
            this.eDn = 1;
        }
        return this.eDn;
    }

    public int BK() {
        return this.LT;
    }

    public List<String> BO() {
        return this.cL;
    }

    public void BS(int i) {
        this.Os = i;
    }

    public void Bc(String str) {
        this.quf = str;
    }

    public PAGBannerSize Bq() {
        return this.gYU;
    }

    public boolean CL() {
        return ((oeT) this).vCE;
    }

    public int CQo() {
        JSONObject jSONObject = this.NI;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public void Cc(int i) {
        this.oeT = i;
    }

    public com.bytedance.sdk.component.DmF.MY.IlO Ct() {
        com.bytedance.sdk.component.DmF.MY.IlO ilO = new com.bytedance.sdk.component.DmF.MY.IlO();
        ilO.IlO(this.qvT);
        ilO.MY(this.DM);
        ilO.IlO(KT());
        return ilO;
    }

    public boolean CuC() {
        cl clVar;
        AdSlot adSlot = this.KT;
        if (adSlot == null || (clVar = this.QtY) == null) {
            return false;
        }
        return clVar.IlO(!TextUtils.isEmpty(adSlot.getBidAdm()));
    }

    public void DM(int i) {
        this.LT = i;
    }

    public JSONObject DYs() {
        if (this.gm == null) {
            try {
                if (!TextUtils.isEmpty(this.AK)) {
                    this.gm = PangleVideoBridge.jsonObjectInit(this.AK);
                }
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.EO("MaterialMeta", e.getMessage());
            }
        }
        return this.gm;
    }

    public void DmF(boolean z) {
        this.EeJ = z;
    }

    public void Dxv(int i) {
        if (i < 0 || i > 30) {
            i = 6;
        }
        ((oeT) this).Bc = i;
    }

    public String ED() {
        return this.DM;
    }

    public void EO(boolean z) {
        this.pFe = z;
    }

    public void EV(int i) {
        this.aa = i;
    }

    public void Ea(int i) {
        ((oeT) this).DmF = i;
    }

    public boolean EeJ() {
        int i = this.oeT;
        return (i == 2 || i == 1) && 3 == this.AXM;
    }

    public void Ei() {
        this.xF.Cc();
        Bc(false);
    }

    public boolean FNH() {
        if (this.XfO <= 0) {
            this.XfO = OyN();
        }
        int i = this.XfO;
        return (i == 7 || i == 8) && !lEW(this) && kBB() != 21 && this.hjY == 1;
    }

    public ea Fv() {
        return this.dM;
    }

    public void HSR(int i) {
        this.OyN = i;
    }

    public zPa HTA() {
        return this.kBB;
    }

    public List<zPa> Hg() {
        return this.cl;
    }

    public int IK() {
        return this.Hg;
    }

    public int IRy() {
        return this.IRy;
    }

    public tl IWr() {
        return this.kw;
    }

    public void IlO(vCE vce) {
        this.TkD = vce;
    }

    public int Ipx() {
        return this.SU;
    }

    public String JAC() {
        JSONObject jSONObjectDYs;
        String strOptString = this.Ct;
        if (TextUtils.isEmpty(strOptString) && (jSONObjectDYs = DYs()) != null) {
            strOptString = jSONObjectDYs.optString("req_id", "");
            dY(strOptString);
        }
        return strOptString == null ? "" : strOptString;
    }

    public String Jm() {
        JSONObject jSONObjectDYs;
        if (this.pbX == null && (jSONObjectDYs = DYs()) != null) {
            this.pbX = jSONObjectDYs.optString("cid", "");
        }
        return this.pbX;
    }

    public int Jz() {
        return this.AXM;
    }

    public boolean KC() {
        oeT.IlO ilO = this.BO;
        if (ilO != null) {
            return !TextUtils.isEmpty(ilO.hp());
        }
        int i = this.aa;
        return i == 9 || i == 10;
    }

    public String KS() {
        return this.ct;
    }

    public String KT() {
        return this.AK;
    }

    public int Klw() {
        return this.uI;
    }

    public int LO() {
        return this.mmj;
    }

    public int LT() {
        return this.KS;
    }

    public float La() {
        if (this.NST <= 0.0f) {
            this.NST = 100.0f;
        }
        return (this.NST * 1000.0f) / 1000.0f;
    }

    public int LqZ() {
        return this.cJK;
    }

    public int ML() {
        return this.Dxv;
    }

    public void MY(com.bytedance.sdk.openadsdk.core.NV.Bc.IlO ilO) {
        this.Tgn = ilO;
        com.bytedance.sdk.openadsdk.core.NV.IlO.MY.IlO().IlO(ilO, "endcard");
    }

    public boolean NLy() {
        return this.xF.IlO > 0;
    }

    public void NV(int i) {
        this.tN = i;
    }

    public String OOq() {
        return this.quf;
    }

    public long OW() {
        return this.fdM;
    }

    public int OZE() {
        return this.BES;
    }

    public boolean Os() {
        return this.OyN == 2;
    }

    public int OyN() {
        if (this.XfO < 0) {
            JSONObject jSONObjectDYs = DYs();
            if (jSONObjectDYs != null) {
                this.XfO = jSONObjectDYs.optInt("ad_slot_type", 0);
            } else {
                this.XfO = 0;
            }
        }
        return this.XfO;
    }

    public void PR() {
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my = this.wD;
        if (my == null || TextUtils.isEmpty(my.rp())) {
            return;
        }
        try {
            if (!this.wD.rp().contains("style_id")) {
                this.EJ = false;
            } else {
                this.EJ = true;
                this.Kn = Uri.parse(this.wD.rp()).getQueryParameters("style_id").get(0);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO(th.getMessage(), new Object[0]);
        }
    }

    public String PTq() {
        return this.HSR;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY Pbh() {
        return this.nm;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY QLG() {
        return this.ii;
    }

    public boolean QNg() {
        return this.EJ;
    }

    public com.bytedance.sdk.openadsdk.core.EV.IlO QfH() {
        return this.Fv;
    }

    public com.bytedance.sdk.openadsdk.core.NV.Bc.IlO QtY() {
        return this.hS;
    }

    public int TU() {
        return this.hHv;
    }

    public boolean TkD() {
        return this.VFH;
    }

    public zPa Tx() {
        return this.pP;
    }

    public MY Uj() {
        return this.PR;
    }

    public int Un() {
        return this.hL;
    }

    public long VC() {
        return this.bWL;
    }

    public boolean VFH() {
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my = this.wD;
        return my == null || my.es() != 1;
    }

    public tV VH() {
        return this.zLG;
    }

    public String VNi() {
        return this.tU;
    }

    public String VVb() {
        return ((oeT) this).lEW;
    }

    public boolean WIv() {
        return this.EeJ;
    }

    public hp XfO() {
        return this.QLG;
    }

    public int XvI() {
        int i = this.XvI;
        if (i > 0) {
            return i;
        }
        return 20;
    }

    public void YA(int i) {
        this.TU = i;
    }

    public com.bytedance.sdk.openadsdk.kBB.IlO.MY Yq() {
        return this.eVC;
    }

    public int aP() {
        return this.ao;
    }

    public int aQ() {
        if (this.NLy < 0) {
            try {
                JSONObject jSONObjectDYs = DYs();
                if (jSONObjectDYs != null) {
                    this.NLy = jSONObjectDYs.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.NLy = 0;
                }
            } catch (Throwable unused) {
                this.NLy = 0;
            }
        }
        return this.NLy;
    }

    public String aa() {
        if (!TextUtils.isEmpty(this.lMM)) {
            return this.lMM;
        }
        Context contextIlO = com.bytedance.sdk.openadsdk.core.cl.IlO();
        int iJz = Jz();
        if (iJz != 2 && iJz != 3) {
            if (iJz == 4) {
                return contextIlO != null ? com.bytedance.sdk.component.utils.pP.IlO(contextIlO, "tt_video_download_apk") : this.lMM;
            }
            if (iJz != 8) {
                return this.lMM;
            }
        }
        return contextIlO != null ? com.bytedance.sdk.component.utils.pP.IlO(contextIlO, "tt_video_mobile_go_detail") : this.lMM;
    }

    public boolean ao() {
        return this.ZUt;
    }

    public int ar() {
        return this.eeU;
    }

    public String aw() {
        return this.YA;
    }

    public void bWL(int i) {
        this.cJK = i;
    }

    public boolean bYL() {
        return this.hp;
    }

    public List<FilterWord> cJK() {
        return this.es;
    }

    public void cL(int i) {
        this.eeU = i;
    }

    public void cl(int i) {
        this.VH = i;
    }

    public boolean ct() {
        return this.TU == 1;
    }

    public boolean dM() {
        return this.BK;
    }

    public int dX() {
        return this.VC;
    }

    public void dY(int i) {
        this.XvI = i;
    }

    public String dm() {
        return this.vSq;
    }

    public String dvD() {
        return this.aP;
    }

    public JSONObject eDn() {
        Object objTV;
        Object objNV;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("raw_response_info", rv());
            jSONObject.put("interaction_type", Jz());
            jSONObject.put("iv_skip_time", this.ea);
            jSONObject.put("rv_skip_time", this.zPa);
            jSONObject.put(oeT.tV, qq());
            jSONObject.put("interaction_method", kBB());
            jSONObject.put("lp_click_type", su());
            jSONObject.put("lp_click_interval", sr());
            jSONObject.put("proportion_watching", vSq());
            jSONObject.put(oeT.EO, dX());
            jSONObject.put(oeT.Cc, ii());
            jSONObject.put("target_url", pFe());
            jSONObject.put("app_log_url", PTq());
            jSONObject.put("gecko_id", tU());
            jSONObject.put("extension", qyG());
            jSONObject.put("ad_id", ED());
            jSONObject.put("source", hL());
            jSONObject.put("app_name", aw());
            jSONObject.put("screenshot", tf());
            jSONObject.put("dislike_control", ML());
            jSONObject.put("play_bar_show_time", gQ());
            jSONObject.put("play_bar_style", zLG());
            jSONObject.put("if_block_lp", iuH());
            jSONObject.put("cache_sort", ar());
            jSONObject.put("if_sp_cache", OZE());
            jSONObject.put("render_control", oc());
            jSONObject.put("mrc_report", this.TU);
            jSONObject.put("isMrcReportFinish", this.BK);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cta", tl());
            jSONObject2.put(InneractiveMediationNameConsts.OTHER, pP());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("reward_name", OOq());
            jSONObject3.put("reward_amount", wPn());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(rp()) && !TextUtils.isEmpty(hp())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", rp());
                jSONObject4.put("adchoices_url", hp());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            zPa zpaHTA = HTA();
            if (zpaHTA != null && !TextUtils.isEmpty(zpaHTA.IlO())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", zpaHTA.IlO());
                jSONObject5.put("height", zpaHTA.EO());
                jSONObject5.put("width", zpaHTA.MY());
                jSONObject.put("icon", jSONObject5);
            }
            zPa zpaTx = Tx();
            if (zpaTx != null && !TextUtils.isEmpty(zpaTx.IlO())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", zpaTx.IlO());
                jSONObject6.put("height", zpaTx.EO());
                jSONObject6.put("width", zpaTx.MY());
                jSONObject.put("cover_image", jSONObject6);
            }
            Object objVZk = vZk();
            if (objVZk != null) {
                jSONObject.put("session_params", objVZk);
            }
            Object objJM = jM();
            if (objJM != null) {
                jSONObject.put("dynamic_configs", objJM);
            }
            DmF dmFBS = BS();
            if (dmFBS != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", dmFBS.IlO);
                jSONObject7.put("click_upper_non_content_area", dmFBS.MY);
                jSONObject7.put("click_lower_content_area", dmFBS.EO);
                jSONObject7.put("click_lower_non_content_area", dmFBS.tV);
                jSONObject7.put("click_button_area", dmFBS.Cc);
                jSONObject7.put("click_video_area", dmFBS.vCE);
                jSONObject.put("click_area", jSONObject7);
            }
            vCE vceCl = cl();
            if (vceCl != null) {
                jSONObject.put("arbitrage_interceptor_params", vceCl.Bc());
            }
            AdSlot adSlotSsS = ssS();
            if (adSlotSsS != null) {
                jSONObject.put("adslot", adSlotSsS.toJsonObj());
            }
            List<zPa> listHg = Hg();
            if (listHg != null) {
                JSONArray jSONArray = new JSONArray();
                for (zPa zpa : listHg) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("url", zpa.IlO());
                    jSONObject8.put("height", zpa.EO());
                    jSONObject8.put("width", zpa.MY());
                    jSONObject8.put("image_preview", zpa.vCE());
                    jSONObject8.put("image_key", zpa.Bc());
                    jSONArray.put(jSONObject8);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> listQvT = qvT();
            if (listQvT != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = listQvT.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> listTs = ts();
            if (listTs != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = listTs.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray3);
            }
            List<String> listBO = BO();
            if (listBO != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<String> it3 = listBO.iterator();
                while (it3.hasNext()) {
                    jSONArray4.put(it3.next());
                }
                jSONObject.put("play_start", jSONArray4);
            }
            jSONObject.put("phone_num", qz());
            jSONObject.put("title", dm());
            jSONObject.put("description", gm());
            jSONObject.put("ext", KT());
            jSONObject.put("image_mode", uI());
            jSONObject.put("cover_click_area", qqU());
            jSONObject.put("intercept_flag", Klw());
            jSONObject.put("button_text", aa());
            jSONObject.put("ad_logo", LqZ());
            jSONObject.put("video_adaptation", DM());
            jSONObject.put("feed_video_opentype", lMM());
            jSONObject.put("orientation", BES());
            jSONObject.put("aspect_ratio", La());
            tV tVVarVH = VH();
            if (tVVarVH != null) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("app_name", tVVarVH.MY());
                jSONObject9.put("package_name", tVVarVH.EO());
                jSONObject9.put("download_url", tVVarVH.IlO());
                jSONObject9.put("score", tVVarVH.tV());
                jSONObject9.put("comment_num", tVVarVH.Cc());
                jSONObject9.put("app_size", tVVarVH.vCE());
                jSONObject9.put("app_category", tVVarVH.Bc());
                jSONObject.put("app", jSONObject9);
            }
            EV evZTS = zTS();
            if (evZTS != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("deeplink_url", evZTS.IlO());
                jSONObject10.put("fallback_url", evZTS.MY());
                jSONObject10.put("fallback_type", evZTS.EO());
                jSONObject.put("deep_link", jSONObject10);
            }
            jSONObject.put("is_web_jump_ip", ((oeT) this).EV);
            tl tlVarIWr = IWr();
            if (tlVarIWr != null && (objNV = tlVarIWr.NV()) != null) {
                jSONObject.put("oem", objNV);
            }
            kBB kbbIe = ie();
            if (kbbIe != null && (objTV = kbbIe.tV()) != null) {
                jSONObject.put("multi_ad_scene", objTV);
            }
            List<FilterWord> listCJK = cJK();
            if (listCJK != null) {
                JSONArray jSONArray5 = new JSONArray();
                Iterator<FilterWord> it4 = listCJK.iterator();
                while (it4.hasNext()) {
                    JSONObject jSONObjectMY = MY(it4.next());
                    if (jSONObjectMY != null) {
                        jSONArray5.put(jSONObjectMY);
                    }
                }
                jSONObject.put("filter_words", jSONArray5);
            }
            oeT().IlO(jSONObject);
            jSONObject.put("count_down", Un());
            jSONObject.put("expiration_time", OW());
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myQLG = QLG();
            if (myQLG != null) {
                jSONObject.put("video", myQLG.cL());
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myPbh = Pbh();
            if (myPbh != null) {
                jSONObject.put("h265_video", myPbh.cL());
            }
            jSONObject.put("video_encode_type", LT());
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("if_send_click", Dxv());
            jSONObject.put("download_conf", jSONObject11);
            if (tN() != null) {
                JSONObject jSONObject12 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = tN().entrySet();
                if (!setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject12.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject12);
            }
            oeT.IlO ilOUvo = uvo();
            if (ilOUvo != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("id", ilOUvo.vCE());
                jSONObject13.put("md5", ilOUvo.Bc());
                jSONObject13.put("url", ilOUvo.lEW());
                jSONObject13.put("data", ilOUvo.DmF());
                jSONObject13.put("diff_data", ilOUvo.NV());
                jSONObject13.put("version", ilOUvo.Cc());
                jSONObject13.put("dynamic_creative", ilOUvo.EV());
                jSONObject13.put("engine_version", ilOUvo.hp());
                jSONObject13.put("ugen_data", ilOUvo.cl());
                jSONObject13.put("ugen_md5", ilOUvo.zPa());
                jSONObject13.put("ugen_url", ilOUvo.ea());
                jSONObject.put("tpl_info", jSONObject13);
            }
            dY dYVar = this.fo;
            if (dYVar != null) {
                jSONObject.put("tpl_info_v3", dYVar.vCE());
            }
            jSONObject.put("dynamic_creative", jdn());
            jSONObject.put("creative_extra", HSR());
            jSONObject.put("market_url", VNi());
            jSONObject.put("auction_price", mmj());
            jSONObject.put("ad_info", dvD());
            jSONObject.put("is_package_open", aP());
            jSONObject.put("playable_duration_time", XvI());
            jSONObject.put("playable_endcard_close_time", IRy());
            jSONObject.put("endcard_close_time", BC());
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("render_sequence", nvX());
            jSONObject14.put("backup_render_control", YA());
            jSONObject14.put("reserve_time", TU());
            jSONObject14.put("render_thread", BK());
            jSONObject.put("render", jSONObject14);
            if (this.CQo == null) {
                xF xFVar = new xF();
                this.CQo = xFVar;
                xFVar.IlO("");
                this.CQo.IlO(10L);
                this.CQo.MY(20L);
                this.CQo.EO(10L);
                this.CQo.tV(20L);
            }
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("onlylp_loading_maxtime", this.CQo.IlO());
            jSONObject15.put("straight_lp_showtime", this.CQo.MY());
            jSONObject15.put("onlyagg_loading_maxtime", this.CQo.EO());
            jSONObject15.put("straight_agg_showtime", this.CQo.tV());
            jSONObject15.put("loading_text", this.CQo.Cc());
            cl clVar = this.QtY;
            if (clVar != null) {
                jSONObject15 = clVar.IlO(jSONObject15);
            }
            jSONObject.put("interaction_method_params", jSONObject15);
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("splash_clickarea", es());
            jSONObject16.put("splash_layout_id", xF());
            jSONObject16.put("load_wait_time", AXM());
            Cc cc = this.LO;
            jSONObject16.put("skip_time", cc != null ? cc.IlO() : 0);
            jSONObject.put("splash_control", jSONObject16);
            if (Os()) {
                jSONObject.put("dsp_html", this.ct);
            }
            if (xJ()) {
                jSONObject.put("vast_json", this.Fv.NV());
            }
            jSONObject.put("dsp_material_type", lQ());
            jSONObject.put("deep_link_appname", this.nvX);
            jSONObject.put("landing_page_download_clicktype", this.mmj);
            hp hpVar = this.QLG;
            if (hpVar != null) {
                jSONObject.put("dsp_style", hpVar.Cc());
            }
            jSONObject.put("jump_probability", this.fHv);
            jSONObject.put("identificationOverlayContent", this.jk);
            if (this.hS != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("endcard", this.hS.IlO(this.Tgn));
                jSONObject.put("ugen", jSONObject17);
            }
            jSONObject.put("preload_h5_type", eVC());
            jSONObject.put("hasReportShow", this.lQ);
            jSONObject.put("endcard_creative", this.ey);
            jSONObject.put("image_stay", this.hjY);
            jSONObject.put("ad_label", this.PR.vCE());
            JSONObject jSONObject18 = new JSONObject();
            jSONObject18.put("enable", ((oeT) this).vCE);
            jSONObject18.put("wait_time", ((oeT) this).Bc);
            jSONObject18.put("label", ((oeT) this).lEW);
            jSONObject.put("ev", jSONObject18);
            jSONObject.put("ad_label", this.PR.vCE());
            if (this.gYU != null) {
                JSONObject jSONObject19 = new JSONObject();
                jSONObject19.put("width", this.gYU.getWidth());
                jSONObject19.put("height", this.gYU.getHeight());
                jSONObject.put("banner", jSONObject19);
            }
            if (!TextUtils.isEmpty(this.DYs)) {
                jSONObject.put("gdid_encrypted", this.DYs);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int eVC() {
        return this.tcT;
    }

    public void ea(int i) {
        this.zTS = i;
    }

    public oc eeU() {
        return this.jS;
    }

    public void es(int i) {
        this.BES = i;
    }

    public int fHv() {
        return this.XfO;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY fdM() {
        return this.wD;
    }

    public boolean fnd() {
        return this.JAC;
    }

    public void gQ(int i) {
        this.mmj = i;
    }

    public String gYU() {
        return this.DYs;
    }

    public String gm() {
        return this.dY;
    }

    public int hHv() {
        return this.Os;
    }

    public String hL() {
        return this.gQ;
    }

    public DM hjY() {
        return this.xF;
    }

    public void hp(int i) {
        this.tf = i;
    }

    public kBB ie() {
        return this.mV;
    }

    public int ii() {
        return this.bYL;
    }

    public int iuH() {
        return this.OW;
    }

    public JSONObject jM() {
        return this.jM;
    }

    public String jS() {
        return this.Kn;
    }

    public JSONObject jdn() {
        return this.hFV;
    }

    public long jk() {
        if (this.IK < 0) {
            JSONObject jSONObjectDYs = DYs();
            if (jSONObjectDYs != null) {
                this.IK = jSONObjectDYs.optLong("ad_id", 0L);
            } else {
                this.IK = 0L;
            }
        }
        return this.IK;
    }

    public boolean jm() {
        return ((oeT) this).MY;
    }

    public void kBB(int i) {
        this.VC = i;
    }

    public String kw() {
        return this.jk;
    }

    public int lQ() {
        return this.OyN;
    }

    public void mmj(int i) {
        this.hHv = Math.max(0, i);
    }

    public boolean nm() {
        return this.VC == 1;
    }

    public boolean nt() {
        return ((oeT) this).IlO;
    }

    public int nu() {
        return ((oeT) this).Bc;
    }

    public void nvX(int i) {
        this.BC = i;
    }

    public void oeT(int i) {
        this.Ei = i;
    }

    public String pFe() {
        return this.tl;
    }

    public void pP(int i) {
        this.bYL = i;
    }

    public int ps() {
        Map<String, Object> map = this.ts;
        if (map == null) {
            return 0;
        }
        try {
            Object obj = map.get("sdk_bidding_type");
            if (obj != null) {
                return Integer.parseInt(obj.toString());
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public String qIK() {
        return this.nvX;
    }

    public int qq() {
        return this.Ei;
    }

    public int qqU() {
        return this.Jz;
    }

    public int quf() {
        return this.qvT;
    }

    public List<String> qvT() {
        return this.wPn;
    }

    public JSONObject qyG() {
        return this.NI;
    }

    public String qz() {
        return this.OOq;
    }

    public String rHm() {
        return this.ey;
    }

    public void rp(int i) {
        this.ED = i;
    }

    public String rv() {
        return this.xqE;
    }

    public long sr() {
        return ((oeT) this).NV;
    }

    public void ssS(int i) {
        this.KS = i;
    }

    public int su() {
        return ((oeT) this).DmF;
    }

    public Map<String, Object> tN() {
        return this.ts;
    }

    public String tU() {
        return this.Aw;
    }

    public void tV(boolean z) {
        this.qz = z;
    }

    public boolean tf() {
        return this.qz;
    }

    public int tl() {
        return this.xJ;
    }

    public List<String> ts() {
        return this.oc;
    }

    public boolean uAj() {
        return this.QNg;
    }

    public int uI() {
        return this.ssS;
    }

    public oeT.IlO uvo() {
        return this.BO;
    }

    public void vAh(int i) {
        this.AXM = i;
    }

    public void vCE(int i) {
        this.uvo = i;
    }

    public void vSq(int i) {
        this.ao = i;
    }

    public JSONObject vZk() {
        return this.vZk;
    }

    public boolean vh() {
        return this.lQ;
    }

    public boolean wD() {
        return this.Ei == 1;
    }

    public int wPn() {
        return this.uvo;
    }

    public boolean xJ() {
        int i = this.OyN;
        return (i == 1 || i == 3) && QfH() != null;
    }

    public com.bytedance.sdk.openadsdk.core.NV.Bc.IlO xqE() {
        return this.Tgn;
    }

    public void zPa(int i) {
        this.uI = i;
    }

    public EV zTS() {
        return this.BS;
    }

    private com.bytedance.sdk.openadsdk.core.NV.Bc.IlO Hlg() {
        dY dYVarEa = Ea();
        if (dYVarEa == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.NV.Bc.IlO().IlO(dYVarEa.IlO()).MY(dYVarEa.MY()).EO(dYVarEa.EO()).tV(dYVarEa.tV()).Cc(hFV() + "_v3");
    }

    private com.bytedance.sdk.openadsdk.core.NV.Bc.IlO ZAb() {
        oeT.IlO ilOUvo = uvo();
        if (ilOUvo == null) {
            return null;
        }
        return oeT.IlO.MY(ilOUvo, String.valueOf(hFV()));
    }

    private static double lEW(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public void AXM(String str) {
        this.Aw = str;
    }

    public void Bc(int i) {
        this.KC = i;
    }

    public void Cc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.AXM = 4;
        this.DM = jSONObject.optString("id");
        this.gQ = jSONObject.optString("source");
        tV tVVar = new tV();
        this.zLG = tVVar;
        tVVar.EO(jSONObject.optString("pkg_name"));
        this.zLG.MY(jSONObject.optString("name"));
        this.zLG.IlO(jSONObject.optString("download_url"));
    }

    public void DmF(int i) {
        this.OW = i;
    }

    public boolean EJ() {
        if (OyN() == 7) {
            return true;
        }
        return false;
    }

    public void EO(zPa zpa) {
        this.cl.add(zpa);
    }

    public void EV(String str) {
        this.gQ = str;
    }

    public void IlO(xF xFVar) {
        this.CQo = xFVar;
    }

    public boolean Kn() {
        if (OyN() != 3 && OyN() != 4) {
            return false;
        }
        return true;
    }

    public JSONObject NST() {
        JSONObject jSONObjectEDn = eDn();
        JSONObject jSONObjectCl = com.bytedance.sdk.openadsdk.core.settings.hp.aP().cl(String.valueOf(hFV()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObjectEDn);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put("did", 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put("request_id", "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", jSONObjectCl);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.EO("MaterialMeta", new Object[]{"toJsonObjPlus", e.getMessage()});
        }
        return jSONObject;
    }

    public void NV(String str) {
        this.dm = str;
    }

    public void OOq(int i) {
        this.hL = i;
    }

    public boolean SU() {
        hp hpVar;
        if (!xJ() || NLy() || (hpVar = this.QLG) == null || hpVar.IlO() != 1) {
            return false;
        }
        return true;
    }

    public boolean Tgn() {
        if (OyN() == 1) {
            return true;
        }
        return false;
    }

    public double ZUt() {
        return lEW(DYs());
    }

    public void bWL(String str) {
        this.OOq = str;
    }

    public void cL(String str) {
        this.DM = str;
    }

    public void cl(String str) {
        this.lMM = str;
    }

    public void dY(String str) {
        this.Ct = str;
    }

    public int drv() {
        if (ie() != null && ie().EO() >= 0) {
            return ie().EO();
        }
        String strValueOf = null;
        if (ssS() != null) {
            strValueOf = ssS().getCodeId();
        } else {
            int iHFV = hFV();
            if (iHFV != 0) {
                strValueOf = String.valueOf(iHFV);
            }
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.cl.tV().NV(strValueOf);
        }
        return 30;
    }

    public void ea(String str) {
        this.vSq = str;
    }

    public void es(String str) {
        this.HSR = str;
    }

    public boolean ey() {
        if (xJ() && !NLy()) {
            int iNextInt = new Random().nextInt(100);
            hp hpVar = this.QLG;
            if (hpVar != null && iNextInt < hpVar.EO()) {
                return true;
            }
        }
        return false;
    }

    public boolean fo() {
        if (OyN() == 5) {
            return true;
        }
        return false;
    }

    public int hFV() {
        JSONObject jSONObjectDYs = DYs();
        if (jSONObjectDYs == null) {
            return 0;
        }
        return jSONObjectDYs.optInt("rit", 0);
    }

    public boolean hS() {
        if (OyN() == 8) {
            return true;
        }
        return false;
    }

    public void hp(String str) {
        this.tl = str;
    }

    public void kBB(String str) {
        this.nvX = str;
    }

    public boolean mV() {
        List listEO;
        if (uvo() != null && (listEO = uvo().EO()) != null && listEO.contains(57)) {
            return true;
        }
        return false;
    }

    public com.bytedance.sdk.component.adexpress.IlO.EO.tV oAy() {
        oeT.IlO ilOUvo = uvo();
        if (ilOUvo == null) {
            return null;
        }
        return oeT.IlO.IlO(ilOUvo, String.valueOf(hFV()));
    }

    public void oeT(String str) {
        this.tU = str;
    }

    public String pP(String str) {
        JSONObject jSONObjectDYs = DYs();
        return jSONObjectDYs != null ? jSONObjectDYs.optString("rit", str) : str;
    }

    public boolean pS() {
        if (ssS() == null || ssS().getDurationSlotType() != 8 || !Os()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a */
    public boolean pbX() {
        int iMY;
        if (!NLy()) {
            int iNextInt = new Random().nextInt(100);
            if (xJ()) {
                hp hpVar = this.QLG;
                if (hpVar != null) {
                    iMY = hpVar.MY();
                } else {
                    iMY = 0;
                }
            } else if (!OOq.MY(this)) {
                iMY = this.fHv;
            } else {
                iMY = 0;
            }
            if (iNextInt < iMY) {
                return true;
            }
        }
        return false;
    }

    public void rp(String str) {
        this.YA = str;
    }

    public void tV(JSONObject jSONObject) {
        this.vZk = jSONObject;
    }

    @Nullable
    public String tcT() {
        tV tVVarVH = VH();
        if (tVVarVH != null && !TextUtils.isEmpty(tVVarVH.IlO())) {
            return tVVarVH.IlO();
        }
        return null;
    }

    public void tl(int i) {
        this.ssS = i;
    }

    public boolean uF() {
        if (xJ() || ML() != 1) {
            return false;
        }
        return true;
    }

    public void vAh(String str) {
        this.ct = str;
    }

    public void vCE(JSONObject jSONObject) {
        this.NI = jSONObject;
    }

    public void vSq(String str) {
        this.xqE = str;
    }

    public void wPn(int i) {
        this.eDn = i;
    }

    public void zPa(String str) {
        this.dY = str;
    }

    public void Bc(JSONObject jSONObject) {
        this.PR.IlO(jSONObject);
    }

    public void DmF(String str) {
        this.La = str;
    }

    public void EO(JSONObject jSONObject) {
        this.jM = jSONObject;
    }

    public void EV(boolean z) {
        this.QNg = z;
    }

    public void IlO(cl clVar) {
        this.QtY = clVar;
    }

    public void MY(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.xJ = 2;
        } else {
            this.xJ = (int) d;
        }
    }

    public void NV(boolean z) {
        ((oeT) this).MY = z;
    }

    public void lEW(boolean z) {
        this.lQ = z;
    }

    public void oc(int i) {
        this.Dxv = i;
    }

    public void rp(boolean z) {
        ((oeT) this).vCE = z;
    }

    public void tV(long j) {
        ((oeT) this).NV = j;
    }

    public void vCE(boolean z) {
        this.hp = z;
    }

    public void xF(int i) {
        this.Jz = i;
    }

    public void zLG(int i) {
        this.Hg = i;
    }

    public void EO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my) {
        this.nm = my;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.NV.Bc.IlO ilO) {
        this.hS = ilO;
        com.bytedance.sdk.openadsdk.core.NV.IlO.MY.IlO().IlO(ilO, "endcard");
    }

    public void lEW(int i) {
        this.Ea = i;
    }

    public void lMM(int i) {
        this.IRy = i;
    }

    public void oc(String str) {
        if (TextUtils.isEmpty(str)) {
            ((oeT) this).lEW = com.bytedance.sdk.openadsdk.kBB.IlO.EO.EO;
        } else {
            ((oeT) this).lEW = str;
        }
    }

    public void xF(String str) {
        this.AK = str;
    }

    public void EO(long j) {
        this.bWL = j;
    }

    public void MY(JSONObject jSONObject) {
        this.hFV = jSONObject;
    }

    public void lEW(String str) {
        this.aP = str;
    }

    public int EO() {
        return this.zPa;
    }

    public void IlO(Cc cc) {
        this.LO = cc;
    }

    public void MY(zPa zpa) {
        this.pP = zpa;
    }

    public void IlO(OOq oOq) {
        this.qyG = oOq;
    }

    public void MY(long j) {
        this.fdM = j;
    }

    private JSONObject MY(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(MY((FilterWord) it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public void IlO(int i, int i2) {
        this.vAh = i;
        this.oeT = i;
        if (this.KT == null) {
            this.oeT = 0;
            return;
        }
        if (i2 <= 0) {
            i2 = OyN();
        }
        if (this.KT.getNativeAdType() != 3 && this.KT.getDurationSlotType() != 3 && i2 != 3) {
            if (this.KT.getNativeAdType() != 7 && this.KT.getNativeAdType() != 8 && this.KT.getDurationSlotType() != 7 && this.KT.getDurationSlotType() != 8 && i2 != 7 && i2 != 8) {
                if (OOq.MY(this)) {
                    this.oeT = 4;
                    return;
                }
                if (this.vAh == 4 && !OOq.MY(this)) {
                    this.oeT = 0;
                }
                int i3 = this.vAh;
                if (i3 == 41) {
                    this.oeT = 41;
                    return;
                }
                if (i >= 5) {
                    this.oeT = 0;
                    return;
                }
                if (i3 == 2 && Jz() != 3) {
                    this.oeT = 0;
                    return;
                } else {
                    if (i == 0 || (i == 1 && Jz() != 3)) {
                        this.oeT = 0;
                        return;
                    }
                    return;
                }
            }
            if (OOq.EO(this)) {
                this.oeT = 12;
                return;
            }
            if (OOq.MY(this)) {
                this.oeT = 9;
                return;
            }
            if (this.vAh == 5 && !es.tV(this)) {
                this.oeT = 7;
            }
            if (this.vAh == 6 && !es.MY(this)) {
                this.oeT = 7;
            }
            if (this.vAh == 8 && qqU() != 100) {
                this.oeT = 7;
            }
            if (this.vAh == 19 && TextUtils.isEmpty(this.tl)) {
                this.oeT = 7;
            }
            if (this.vAh == 20 && TextUtils.isEmpty(this.tl)) {
                this.oeT = 7;
            }
            if (this.vAh == 38 && !es.EO(this)) {
                this.oeT = 7;
            }
            if (i < 5) {
                this.oeT = 7;
                return;
            }
            return;
        }
        this.oeT = 14;
    }

    public void Cc(boolean z) {
        this.ZUt = z;
    }

    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my) {
        this.ii = my;
    }

    public void MY(int i) {
        this.zPa = i;
    }

    public int MY() {
        int i = this.zPa;
        return i >= 0 ? i : com.bytedance.sdk.openadsdk.core.cl.tV().DmF(String.valueOf(hFV()));
    }

    public void IlO(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.QfH = 1;
        } else {
            this.QfH = (int) d;
        }
    }

    public void IlO(DmF dmF) {
        this.PTq = dmF;
    }

    public void IlO(AdSlot adSlot) {
        this.KT = adSlot;
    }

    public void IlO(oeT.IlO ilO) {
        this.BO = ilO;
        com.bytedance.sdk.component.adexpress.IlO.EO.tV tVVarOAy = oAy();
        if (tVVarOAy != null && !KC()) {
            com.bytedance.sdk.component.adexpress.IlO.MY.MY.IlO(tVVarOAy);
        }
        if (ilO == null || TextUtils.isEmpty(ilO.ea())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.NV.IlO.MY.IlO().IlO(ZAb(), "ad");
    }

    public void IlO(dY dYVar) {
        this.fo = dYVar;
        if (dYVar == null || TextUtils.isEmpty(dYVar.EO())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.NV.IlO.MY.IlO().IlO(Hlg(), "adv3");
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my) {
        this.wD = my;
    }

    public void IlO(rp rpVar) {
        this.uF = rpVar;
    }

    public void IlO(zPa zpa) {
        IlO(zpa, oeT.rp);
        String strLMM = lMM(zpa.IlO());
        if (!TextUtils.isEmpty(strLMM)) {
            zpa.MY(strLMM);
        }
        this.kBB = zpa;
    }

    private void IlO(zPa zpa, int i) {
        if (zpa != null) {
            try {
                if (TextUtils.isEmpty(zpa.IlO())) {
                    return;
                }
                if (zpa.MY() == 0 && zpa.EO() == 0) {
                    zpa.IlO(i);
                    zpa.MY(i);
                    return;
                }
                if (zpa.MY() == 0) {
                    if (zpa.EO() > i) {
                        zpa.MY(i);
                        zpa.IlO(i);
                        return;
                    } else {
                        zpa.IlO(zpa.EO());
                        return;
                    }
                }
                if (zpa.EO() == 0) {
                    if (zpa.MY() > i) {
                        zpa.MY(i);
                        zpa.IlO(i);
                        return;
                    } else {
                        zpa.MY(zpa.MY());
                        return;
                    }
                }
                if (zpa.MY() > zpa.EO()) {
                    if (zpa.MY() > i) {
                        zpa.MY((int) (i / (zpa.MY() / zpa.EO())));
                        zpa.IlO(i);
                        return;
                    }
                    return;
                }
                if (zpa.EO() > i) {
                    zpa.IlO((int) (i * (zpa.MY() / zpa.EO())));
                    zpa.MY(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void IlO(tV tVVar) {
        this.zLG = tVVar;
    }

    public void IlO(EV ev) {
        this.BS = ev;
    }

    public void IlO(FilterWord filterWord) {
        this.es.add(filterWord);
    }

    public void IlO(Map<String, Object> map) {
        this.ts = map;
    }

    public void IlO(float f) {
        this.NST = f;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.EV.IlO ilO) {
        this.Fv = ilO;
    }

    public void IlO(ea eaVar) {
        this.dM = eaVar;
    }

    public void IlO(hp hpVar) {
        this.QLG = hpVar;
    }

    public void IlO(tl tlVar) {
        this.kw = tlVar;
    }

    public void IlO(PAGBannerSize pAGBannerSize) {
        this.gYU = pAGBannerSize;
    }

    public void IlO(kBB kbb) {
        this.mV = kbb;
    }

    public void IlO(com.bytedance.sdk.openadsdk.kBB.IlO.MY my) {
        this.eVC = my;
    }

    public void IlO(int i) {
        this.ea = i;
    }

    public int IlO() {
        int i = this.ea;
        return i >= 0 ? i : com.bytedance.sdk.openadsdk.core.cl.tV().cL(String.valueOf(hFV()));
    }

    public void IlO(oc ocVar) {
        this.jS = ocVar;
    }
}
