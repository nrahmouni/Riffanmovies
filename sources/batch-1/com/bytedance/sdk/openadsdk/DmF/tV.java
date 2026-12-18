package com.bytedance.sdk.openadsdk.DmF;

import android.content.Context;
import com.bytedance.sdk.component.Cc.AXM;
import com.bytedance.sdk.component.Cc.ea;
import com.bytedance.sdk.component.Cc.oeT;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.bytedance.sdk.component.MY.IlO.vCE;
import com.bytedance.sdk.component.utils.NV;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.cL.Bc;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.zPa;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.YA;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class tV {

    public static final class IlO {
        private static final ea MY = IlO(cl.IlO());
        public static boolean IlO = true;
        private static int EO = 10;
        private static int tV = 15;
        private static int Cc = 30;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.DmF.tV$IlO$IlO, reason: collision with other inner class name */
        public static class C0021IlO implements com.bytedance.sdk.component.Cc.tV {
            private C0021IlO() {
            }

            private Map<String, String> IlO(com.bytedance.sdk.component.Cc.Cc cc, bWL bwl) {
                if (!cc.MY()) {
                    return null;
                }
                vCE vceBc = bwl.Bc();
                HashMap map = new HashMap();
                int iIlO = vceBc.IlO();
                for (int i = 0; i < iIlO; i++) {
                    String strIlO = vceBc.IlO(i);
                    String strMY = vceBc.MY(i);
                    if (strIlO != null) {
                        map.put(strIlO, strMY);
                    }
                }
                return map;
            }

            /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
            public com.bytedance.sdk.component.Cc.MY.EO IlO(com.bytedance.sdk.component.Cc.Cc cc) {
                com.bytedance.sdk.component.Cc.MY.tV tVVar;
                EV evVCE = Bc.IlO().MY().vCE();
                rp rpVarMY = new rp.IlO().MY(cc.IlO()).IlO().MY();
                bWL bwlMY = null;
                if (cc.EO()) {
                    tVVar = new com.bytedance.sdk.component.Cc.MY.tV();
                } else {
                    tVVar = null;
                }
                if (tVVar != null) {
                    tVVar.IlO(System.currentTimeMillis());
                }
                try {
                    bwlMY = evVCE.IlO(rpVarMY).MY();
                    if (tVVar != null) {
                        tVVar.MY(System.currentTimeMillis());
                    }
                    com.bytedance.sdk.component.Cc.MY.EO eo = new com.bytedance.sdk.component.Cc.MY.EO(bwlMY.EO(), bwlMY.vCE().tV(), "", IlO(cc, bwlMY));
                    NV.IlO(bwlMY);
                    return eo;
                } catch (Throwable th) {
                    try {
                        return IlO(tVVar, th);
                    } finally {
                        NV.IlO(bwlMY);
                    }
                }
            }

            private com.bytedance.sdk.component.Cc.MY.EO IlO(com.bytedance.sdk.component.Cc.MY.tV tVVar, Throwable th) {
                th.getMessage();
                if (tVVar != null) {
                    tVVar.EO(System.currentTimeMillis());
                }
                com.bytedance.sdk.component.Cc.MY.EO eo = new com.bytedance.sdk.component.Cc.MY.EO(98765, th, "net failed");
                eo.IlO(tVVar);
                return eo;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.bytedance.sdk.component.Cc.NV MY(String str) {
            return IlO(MY.IlO(str).Cc(BS.Cc(cl.IlO())).tV(BS.EO(cl.IlO())));
        }

        public static void IlO() {
            IlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("image_config", "use_new_img", 1) == 1;
            EO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("image_config", "bitmap_cache_count", 10);
            tV = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("image_config", "data_cache_count", 15);
            Cc = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("image_config", "disk_cache_count", 30);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.bytedance.sdk.component.Cc.NV MY(zPa zpa) {
            return IlO(MY.IlO(zpa.IlO()).IlO(zpa.MY()).MY(zpa.EO()).Cc(BS.Cc(cl.IlO())).tV(BS.EO(cl.IlO())).IlO(zpa.Bc()));
        }

        private static ea IlO(Context context) {
            IlO();
            if (IlO) {
                return com.bytedance.sdk.component.Cc.tV.EO.MY.IlO(context, new com.bytedance.sdk.component.Cc.tV.EO.Cc.IlO().IlO(new com.bytedance.sdk.component.Cc.tV.EO.IlO.MY(0, EO, tV, Cc, new File(CacheDirFactory.getImageCacheDir("image_p")))).IlO(com.bytedance.sdk.openadsdk.multipro.MY.EO()).IlO(new AXM() { // from class: com.bytedance.sdk.openadsdk.DmF.tV.IlO.2
                    public ExecutorService IlO() {
                        return mmj.MY();
                    }

                    public ExecutorService MY() {
                        return mmj.EO();
                    }
                }).IlO(new oeT() { // from class: com.bytedance.sdk.openadsdk.DmF.tV.IlO.1
                    public void IlO(int i, String str) {
                        com.bytedance.sdk.openadsdk.ea.EO.IlO(str, true);
                    }
                }).IlO(new C0021IlO()).IlO());
            }
            return com.bytedance.sdk.component.Cc.EO.MY.IlO(context, new com.bytedance.sdk.component.Cc.EO.Cc.IlO().IlO(new com.bytedance.sdk.component.Cc.EO.IlO.IlO(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir("image")))).IlO(com.bytedance.sdk.openadsdk.multipro.MY.EO()).IlO(new AXM() { // from class: com.bytedance.sdk.openadsdk.DmF.tV.IlO.4
                public ExecutorService MY() {
                    return null;
                }

                public ExecutorService IlO() {
                    return mmj.MY();
                }
            }).IlO(new oeT() { // from class: com.bytedance.sdk.openadsdk.DmF.tV.IlO.3
                public void IlO(int i, String str) {
                    com.bytedance.sdk.openadsdk.ea.EO.IlO(str, false);
                }
            }).IlO(new C0021IlO()).IlO());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InputStream MY(String str, String str2) {
            return MY.IlO(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean MY(String str, String str2, String str3) {
            return MY.IlO(str, str2, str3);
        }

        private static com.bytedance.sdk.component.Cc.NV IlO(com.bytedance.sdk.component.Cc.NV nv) {
            return YA.IlO() ? nv.IlO(new Cc()) : nv;
        }
    }

    public static com.bytedance.sdk.component.Cc.NV IlO(String str) {
        return IlO.MY(str);
    }

    public static com.bytedance.sdk.component.Cc.NV IlO(zPa zpa) {
        return IlO.MY(zpa);
    }

    public static boolean MY() {
        return IlO.IlO;
    }

    public static InputStream IlO(String str, String str2) {
        return IlO.MY(str, str2);
    }

    public static boolean IlO(String str, String str2, String str3) {
        return IlO.MY(str, str2, str3);
    }

    public static ea IlO() {
        return IlO.MY;
    }
}
