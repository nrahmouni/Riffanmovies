package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vAh;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.io.File;
import java.io.FileFilter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {
    private static final HashMap<String, IlO> IlO = new HashMap<>();
    private static final HashMap<String, C0018IlO> MY = new HashMap<>();
    private final String Cc;

    @SuppressLint({"StaticFieldLeak"})
    private final Context EO;
    private final C0018IlO tV;
    private final Map<oeT, Long> vCE = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.IlO$IlO, reason: collision with other inner class name */
    public static class C0018IlO {
        public final String IlO;
        private final HashSet<String> lEW = new HashSet<>();
        public String MY = "material_data";
        public String EO = "has_played";
        public String tV = "create_time";
        public String Cc = "in_use_process";
        public String vCE = "req_id";
        public String Bc = "ad_slot";

        public String EO(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY(IlO(str), this.vCE, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String IlO(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.IlO + "_cache_" + str;
        }

        public String MY(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY(IlO(str), this.MY, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String tV(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY(IlO(str), this.Bc, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public boolean vCE(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(IlO(str), this.EO, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public long Cc(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(IlO(str), this.tV, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        public boolean lEW(String str) {
            try {
                String strIlO = IlO(str);
                String strMY = com.bytedance.sdk.openadsdk.multipro.tV.tV.MY(strIlO, this.Cc, "");
                if (TextUtils.isEmpty(strMY)) {
                    return false;
                }
                if (strMY.equals(vAh.MY(com.bytedance.sdk.openadsdk.core.cl.IlO())) && !this.lEW.contains(str)) {
                    com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(strIlO, this.Cc, "");
                    return false;
                }
            } catch (Throwable unused) {
            }
            return true;
        }

        public C0018IlO(String str) {
            this.IlO = TextUtils.isEmpty(str) ? "" : str;
        }

        public void Bc(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(IlO(str), this.Cc, vAh.MY(com.bytedance.sdk.openadsdk.core.cl.IlO()));
                this.lEW.add(str);
            } catch (Throwable unused) {
            }
        }

        public void DmF(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(IlO(str));
                this.lEW.remove(str);
            } catch (Throwable unused) {
            }
        }

        public void IlO(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String strIlO = IlO(codeId);
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(strIlO, this.EO, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(strIlO, this.tV, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(strIlO, this.MY, str);
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(strIlO, this.Cc, "");
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(strIlO, this.vCE, str2);
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO(strIlO, this.Bc, adSlot.toJsonObj().toString());
                this.lEW.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    private String EO() {
        return CacheDirFactory.getICacheDir(0).IlO();
    }

    public void MY() {
        File[] fileArrListFiles;
        try {
            boolean z = com.bytedance.sdk.openadsdk.core.DmF.Bc(this.Cc);
            File file = new File(this.EO.getDataDir(), z ? "files" : "shared_prefs");
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.IlO.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(IlO.this.Cc);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    try {
                        if (z) {
                            com.bytedance.sdk.component.utils.Bc.EO(file2);
                        } else {
                            this.EO.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(EO());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.Bc.EO(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    public static boolean IlO() {
        return com.bytedance.sdk.openadsdk.AXM.IlO.IlO("material_cache_disk_format", 0) == 1;
    }

    public boolean EO(String str) {
        return this.tV.lEW(str);
    }

    private IlO(Context context, String str) {
        this.EO = context;
        C0018IlO c0018IlO = MY.get(str);
        this.tV = c0018IlO == null ? new C0018IlO(str) : c0018IlO;
        this.Cc = str;
    }

    public static IlO IlO(String str) {
        IlO ilO;
        HashMap<String, IlO> map = IlO;
        IlO ilO2 = map.get(str);
        if (ilO2 != null) {
            return ilO2;
        }
        synchronized (IlO.class) {
            ilO = map.get(str);
            if (ilO == null) {
                ilO = new IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), str);
                map.put(str, ilO);
            }
        }
        return ilO;
    }

    public static void IlO(String str, C0018IlO c0018IlO) {
        MY.put(str, c0018IlO);
    }

    public void IlO(String str, oeT oet) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strEO = this.tV.EO(str);
        String strJAC = oet != null ? oet.JAC() : "";
        if (TextUtils.isEmpty(strEO) || TextUtils.isEmpty(strJAC) || strEO.equals(strJAC)) {
            this.tV.DmF(str);
        }
    }

    private boolean MY(oeT oet) {
        if (oet != null) {
            return OOq.cL(oet) || oet.fdM() != null;
        }
        return false;
    }

    public void IlO(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        oeT oetVCE;
        if ((ilO != null && ilO.vCE() != null && ilO.vCE().uAj()) || ilO == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (oetVCE = ilO.vCE()) == null || oetVCE.ps() == 2) {
            return;
        }
        try {
            this.tV.IlO(adSlot, ilO.ea(), ilO.MY());
        } catch (Throwable unused) {
        }
    }

    public void MY(String str) {
        this.tV.Bc(str);
    }

    public String IlO(oeT oet) {
        if (oet == null || oet.fdM() == null || TextUtils.isEmpty(oet.fdM().EV())) {
            return null;
        }
        return IlO(oet.fdM().EV(), oet.fdM().bWL(), oet.hHv());
    }

    public String IlO(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.component.utils.Cc.IlO(str);
        }
        File fileIlO = IlO(str2, i);
        if (fileIlO == null || !fileIlO.exists() || !fileIlO.isFile() || fileIlO.length() <= 0) {
            return null;
        }
        return fileIlO.getAbsolutePath();
    }

    public com.bytedance.sdk.openadsdk.core.model.IlO IlO(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.IlO ilOEO;
        AdSlot adSlotMY;
        oeT oetVCE;
        try {
            String strMY = this.tV.MY(str);
            if (!TextUtils.isEmpty(strMY)) {
                JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strMY);
                if (jSONObjectJsonObjectInit.has("cypher")) {
                    jSONObjectJsonObjectInit = com.bytedance.sdk.openadsdk.core.cl.EO().IlO(jSONObjectJsonObjectInit);
                }
                if (jSONObjectJsonObjectInit.has("creatives")) {
                    ilOEO = com.bytedance.sdk.openadsdk.core.model.IlO.EO(jSONObjectJsonObjectInit);
                } else {
                    oeT oetIlO = com.bytedance.sdk.openadsdk.core.MY.IlO(jSONObjectJsonObjectInit);
                    com.bytedance.sdk.openadsdk.core.model.IlO ilO = new com.bytedance.sdk.openadsdk.core.model.IlO();
                    ilO.IlO(oetIlO);
                    ilOEO = ilO;
                }
                if (ilOEO != null && ilOEO.Cc()) {
                    if (z) {
                        Iterator it = ilOEO.tV().iterator();
                        while (it.hasNext()) {
                            if (!MY((oeT) it.next())) {
                                it.remove();
                            }
                        }
                    }
                    if (ilOEO.Cc()) {
                        String strTV = this.tV.tV(str);
                        if (!TextUtils.isEmpty(strTV) && (adSlotMY = com.bytedance.sdk.openadsdk.core.MY.MY(PangleVideoBridge.jsonObjectInit(strTV))) != null && (oetVCE = ilOEO.vCE()) != null) {
                            oetVCE.IlO(adSlotMY);
                        }
                        return ilOEO;
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.model.IlO IlO(String str, long j) {
        long jCc = this.tV.Cc(str);
        boolean zVCE = this.tV.vCE(str);
        if (!(System.currentTimeMillis() - jCc < j) || zVCE) {
            return null;
        }
        return IlO(str, true);
    }

    private File IlO(String str, int i) {
        return new File(CacheDirFactory.getICacheDir(i).IlO(), str);
    }
}
