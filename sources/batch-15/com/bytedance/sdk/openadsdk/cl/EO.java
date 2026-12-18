package com.bytedance.sdk.openadsdk.cl;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.lEW;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EO {
    private static volatile HandlerThread EO = lEW.IlO("pag__bus_monitor", 0);
    private static volatile IlO IlO;
    private static Boolean MY;
    private static volatile Handler tV;

    public static void MY(tV tVVar) {
        IlO().IlO(new Cc(tVVar, 0, 1, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler Cc() {
        if (EO == null || !EO.isAlive()) {
            synchronized (bWL.class) {
                if (EO == null || !EO.isAlive()) {
                    EO = lEW.IlO("csj_init_handle", -1);
                    tV = new Handler(EO.getLooper());
                }
            }
        } else if (tV == null) {
            synchronized (bWL.class) {
                if (tV == null) {
                    tV = new Handler(EO.getLooper());
                }
            }
        }
        return tV;
    }

    public static void EO(tV tVVar) {
        IlO().IlO(new Cc(tVVar, 0, 0, 1));
    }

    public static IlO IlO() {
        if (IlO == null) {
            synchronized (EO.class) {
                if (IlO == null) {
                    IlO = IlO.IlO(new MY() { // from class: com.bytedance.sdk.openadsdk.cl.EO.1
                        public int getOnceLogCount() {
                            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "once_count", 10);
                            if (iIlO > 100 || iIlO < 5) {
                                return 10;
                            }
                            return iIlO;
                        }

                        public int getOnceLogInterval() {
                            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "once_interval", 10000);
                            if (iIlO < 10000) {
                                return 10000;
                            }
                            return iIlO;
                        }

                        public int getUploadIntervalTime() {
                            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "interval", 43200000);
                            if (iIlO < 3600000) {
                                return 86400000;
                            }
                            return iIlO;
                        }

                        public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.cl.MY.IlO> list) {
                            if (list == null || list.isEmpty()) {
                                return;
                            }
                            for (final com.bytedance.sdk.openadsdk.cl.MY.IlO ilO : list) {
                                com.bytedance.sdk.openadsdk.ea.EO.IlO();
                                com.bytedance.sdk.openadsdk.ea.EO.IlO("bus_monitor", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.cl.EO.1.1
                                    public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("sdk_version", ilO.MY());
                                            jSONObject.put("scene", ilO.EO());
                                            jSONObject.put("start_count", ilO.tV());
                                            jSONObject.put("success_count", ilO.Cc());
                                            jSONObject.put("fail_count", ilO.vCE());
                                            jSONObject.put("rit", ilO.Bc());
                                            jSONObject.put("tag", ilO.lEW());
                                            jSONObject.put("label", ilO.DmF());
                                            jSONObject.put("mediation", ilO.EV());
                                            jSONObject.put("is_init", ilO.rp());
                                            jSONObject.put("extra", ilO.hp());
                                            return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("bus_monitor").MY(jSONObject.toString());
                                        } catch (Exception e) {
                                            oeT.IlO("BusMonitorUtils", "onMonitorUpload: ", e);
                                            return null;
                                        }
                                    }
                                });
                            }
                        }

                        public Context getContext() {
                            return cl.IlO();
                        }

                        public Handler getHandler() {
                            return EO.Cc();
                        }

                        public HandlerThread getSafeHandlerThread(String str, int i) {
                            return lEW.IlO(str, i);
                        }

                        public boolean isMonitorOpen() {
                            if (EO.MY != null) {
                                return EO.MY.booleanValue();
                            }
                            boolean z = false;
                            if (com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "enable", 0) == 1) {
                                z = true;
                            }
                            Boolean unused = EO.MY = Boolean.valueOf(z);
                            return EO.MY.booleanValue();
                        }
                    });
                }
            }
        }
        return IlO;
    }

    public static void MY() {
        IlO().IlO(true);
    }

    public static void IlO(tV tVVar) {
        IlO().IlO(new Cc(tVVar, 1, 0, 0));
    }
}
