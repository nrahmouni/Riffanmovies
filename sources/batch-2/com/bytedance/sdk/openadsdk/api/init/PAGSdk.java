package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.content.pm.m;
import com.bytedance.adsdk.ugeno.Bc.tV;
import com.bytedance.sdk.component.DmF.vCE;
import com.bytedance.sdk.component.lEW.NV;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.cL.Bc;
import com.bytedance.sdk.openadsdk.common.Cc;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.ea;
import com.bytedance.sdk.openadsdk.core.hp;
import com.bytedance.sdk.openadsdk.core.lEW.rp;
import com.bytedance.sdk.openadsdk.core.wPn;
import com.bytedance.sdk.openadsdk.ea.EO;
import com.bytedance.sdk.openadsdk.es.IlO.MY.IlO;
import com.bytedance.sdk.openadsdk.multipro.MY;
import com.bytedance.sdk.openadsdk.utils.AXM;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.es;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static long IlO;

    public interface PAGInitCallback {
        void fail(int i, String str);

        void success();
    }

    private static void EO(Context context, InitConfig initConfig) {
        bWL.IlO = true;
        wPn.IlO().IlO(initConfig.getAppId()).MY(initConfig.getGdpr()).Cc(initConfig.getPA()).tV(initConfig.getAppIconId()).IlO(initConfig.getTitleBarTheme()).EO(initConfig.getAdxId());
        DmF.pP();
        if (initConfig instanceof PAGConfig) {
            wPn.IlO().EO(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (MY(initConfig)) {
                wPn.IlO().IlO();
                es.IlO();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.DmF.IlO();
    }

    public static void getBiddingToken(final Context context, final PAGBiddingRequest pAGBiddingRequest, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (Cc.IlO()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            mmj.Cc(new lEW("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.13
                @Override // java.lang.Runnable
                public void run() {
                    cl.MY(context);
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.MY(pAGBiddingRequest));
                    IlO.IlO().IlO(false);
                }
            });
        }
    }

    private static void tV(Context context, InitConfig initConfig) {
        if (TextUtils.isEmpty(initConfig.getPackageName())) {
            pP.IlO(null);
            tV.IlO(null);
        } else {
            pP.IlO(initConfig.getPackageName());
            tV.IlO(initConfig.getPackageName());
        }
        cl.MY(context);
        if (initConfig.isSupportMultiProcess()) {
            MY.IlO();
        } else {
            MY.MY();
        }
        rp.IlO();
        com.bytedance.sdk.openadsdk.core.NV.MY.IlO(context);
    }

    static {
        try {
            com.bytedance.sdk.component.IlO.IlO(new com.bytedance.sdk.component.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
                public ExecutorService getExecutorService() {
                    return mmj.Cc();
                }

                public HandlerThread getSafeHandlerThread(String str, int i) {
                    return com.bytedance.sdk.component.utils.lEW.IlO(str, i);
                }
            });
            mmj.IlO(new lEW("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    IlO.IlO().IlO(false);
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            bWL.IlO(System.currentTimeMillis());
            bWL.MY();
            vCE.setWebViewProvider(new vCE.EO() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                public WebView createWebView(Context context, AttributeSet attributeSet, int i) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        return i == 0 ? new com.bytedance.sdk.component.DmF.Cc(context, attributeSet) : new com.bytedance.sdk.component.DmF.Cc(context, attributeSet, i);
                    } catch (Exception unused) {
                        return i == 0 ? new com.bytedance.sdk.component.DmF.Cc(context, attributeSet) : new com.bytedance.sdk.component.DmF.Cc(context, attributeSet, i);
                    }
                }
            });
        } catch (Throwable th) {
            Log.i("TTAD.PAGSdk", th.getMessage());
        }
        IlO = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MY(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        IlO = SystemClock.elapsedRealtime();
        cl.MY(context);
        if (pAGInitCallback != null) {
            List list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (bWL.tV() == 3) {
                        return;
                    }
                }
            }
        }
        if (Cc.IlO()) {
            MY(-1, "DisableSDK is called, interrupt initialization");
            return;
        }
        if (isInitSuccess()) {
            tV();
            EO(initConfig);
            return;
        }
        if (initConfig == null) {
            MY(INIT_LOCAL_FAIL_CODE, "PAGConfig is null, please check.");
            return;
        }
        bWL.IlO(3);
        int pa = initConfig.getPA();
        if (pa < -1 || pa > 1) {
            MY(10004, com.bytedance.sdk.openadsdk.core.lEW.IlO(10004));
            return;
        }
        if (context == null) {
            MY(INIT_LOCAL_FAIL_CODE, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        tV(context, initConfig);
        ApmHelper.initApm(context, initConfig);
        try {
            DmF.IlO(new hp() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                public void fail(int i, String str) {
                    PAGSdk.MY(i, str);
                }

                public void success() {
                    PAGSdk.tV();
                }
            });
            try {
                pP.IlO(cl.IlO(), "tt_ad_logo_txt");
                if (pP.tV(context, "tt_ad_logo") == 0) {
                    IlO(initConfig, pAGInitCallback);
                    return;
                }
                if (isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        tV();
                        return;
                    }
                    return;
                }
                final com.bytedance.sdk.openadsdk.Cc.IlO ilO = new com.bytedance.sdk.openadsdk.Cc.IlO();
                SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                    public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                        return ilO;
                    }
                });
                if (!initConfig.isSupportMultiProcess()) {
                    MY(context, initConfig);
                } else {
                    com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().IlO(new com.bytedance.sdk.openadsdk.multipro.aidl.MY() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                        public void onServiceConnected() {
                            bWL.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                    PAGSdk.MY(context, initConfig);
                                }
                            });
                        }
                    });
                    com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().EO();
                }
            } catch (Throwable unused) {
                IlO(initConfig, pAGInitCallback);
            }
        } catch (Throwable unused2) {
            MY(INIT_LOCAL_FAIL_CODE, "Internal Error, setting exception. ");
        }
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && bWL.tV() == 0) {
            PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
        }
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && cl.tV().cl() && isInitSuccess()) {
            EO.IlO().IlO(jSONObject);
        }
    }

    private static void Cc(Context context, InitConfig initConfig) {
        if (!com.bytedance.sdk.openadsdk.core.settings.DmF.IlO()) {
            return;
        }
        com.bytedance.sdk.component.lEW.vCE.EO(-1);
        com.bytedance.sdk.component.lEW.Cc.IlO(new NV() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7
            public com.bytedance.sdk.component.lEW.DmF createThreadFactory(int i, String str) {
                return new com.bytedance.sdk.component.lEW.DmF(i, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                    @Override // java.util.concurrent.ThreadFactory
                    public Thread newThread(Runnable runnable) {
                        if (com.bytedance.sdk.component.lEW.DmF.sCrashHappened) {
                            return null;
                        }
                        int iTx = com.bytedance.sdk.openadsdk.core.settings.hp.aP().Tx();
                        if (iTx < -524288 || iTx >= 0) {
                            return super.newThread(runnable);
                        }
                        Thread thread = new Thread(((com.bytedance.sdk.component.lEW.DmF) this).IlO, runnable, ((com.bytedance.sdk.component.lEW.DmF) this).MY, iTx);
                        if (thread.isDaemon()) {
                            thread.setDaemon(false);
                        }
                        int i2 = ((com.bytedance.sdk.component.lEW.DmF) this).EO;
                        if (i2 > 10 || i2 <= 0) {
                            ((com.bytedance.sdk.component.lEW.DmF) this).EO = 5;
                        }
                        thread.setPriority(((com.bytedance.sdk.component.lEW.DmF) this).EO);
                        return thread;
                    }
                };
            }
        });
        com.bytedance.sdk.openadsdk.multipro.EO.IlO(context);
        com.bytedance.sdk.openadsdk.Bc.MY.EO();
        bWL.MY.set(true);
        try {
            com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().IlO(new com.bytedance.sdk.openadsdk.DmF.IlO());
        } catch (Exception e) {
            oeT.EO("TTAD.PAGSdk", e.getMessage());
        }
        EO(initConfig);
        EO(context, initConfig);
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(context, null);
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(2);
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(initConfig.isSupportMultiProcess());
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(Bc.IlO().MY().vCE());
    }

    public static void closeMultiWebViewFileLock() {
        com.bytedance.sdk.openadsdk.multipro.EO.IlO();
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getSDKVersion() {
        if (wPn.IlO() != null) {
            return wPn.IlO().EO();
        }
        return "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        bWL.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.12
            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.MY(context, pAGConfig, pAGInitCallback);
            }
        });
        bWL.lEW();
    }

    public static boolean isInitSuccess() {
        if (bWL.tV() == 1) {
            return true;
        }
        return false;
    }

    public static boolean onlyVerityPlayable(String str, int i, String str2, String str3, String str4) {
        if (wPn.IlO() != null) {
            return wPn.IlO().IlO(str, i, str2, str3, str4);
        }
        return false;
    }

    public static void setAabPackageName(String str) {
        if (!TextUtils.isEmpty(str)) {
            pP.IlO(str);
            tV.IlO(str);
        }
    }

    private static void setSdkDisable(boolean z) {
        Cc.IlO(z);
    }

    private static void vCE(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        mmj.IlO(new lEW("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
            @Override // java.lang.Runnable
            public void run() {
                bWL.IlO(initConfig.getData());
                com.bytedance.sdk.openadsdk.AXM.IlO.IlO(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.AXM.IlO.IlO();
                com.bytedance.sdk.openadsdk.cl.EO.IlO();
                com.bytedance.sdk.openadsdk.cl.EO.MY();
                new zPa();
                com.bytedance.sdk.component.adexpress.IlO.MY.vCE.IlO(AXM.IlO() * 10);
                com.bytedance.sdk.openadsdk.tV.IlO.tV.IlO(context, initConfig.isSupportMultiProcess());
                ea.IlO().MY();
                com.bytedance.sdk.openadsdk.core.DmF.EO.IlO();
                com.bytedance.sdk.openadsdk.vAh.IlO.IlO(new com.bytedance.sdk.openadsdk.vAh.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.1
                    public void onGdprChanged(int i) {
                        PAGConfig.setGDPRConsent(i);
                    }
                });
                com.bytedance.sdk.openadsdk.core.settings.hp.tV = com.bytedance.sdk.openadsdk.core.settings.hp.EO(context);
                com.bytedance.sdk.openadsdk.kBB.MY.Bc.MY();
                com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO(cl.tV().wD());
                com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO(CacheDirFactory.getICacheDir(0));
                com.bytedance.sdk.openadsdk.core.settings.vCE vceTV = cl.tV();
                if (!vceTV.uvo()) {
                    synchronized (vceTV) {
                        if (!vceTV.uvo()) {
                            vceTV.MY();
                            vceTV.OOq();
                        }
                    }
                }
                DeviceUtils.NV();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.lEW.vCE.IlO(true);
                com.bytedance.sdk.component.lEW.vCE.IlO(new com.bytedance.sdk.openadsdk.ea.MY.IlO());
                DeviceUtils.IlO(context);
                DeviceUtils.rp(context);
                DeviceUtils.hp(context);
                com.bytedance.sdk.openadsdk.ea.IlO.IlO();
                com.bytedance.sdk.openadsdk.core.settings.tV.IlO();
                EO.tV();
                zLG.hp(context);
                com.bytedance.sdk.openadsdk.tV.EO.IlO();
                PAGSdk.EO();
                com.bytedance.sdk.openadsdk.core.DmF.EO.MY();
                com.bytedance.sdk.openadsdk.core.tV.IlO.IlO().MY();
                com.bytedance.sdk.component.lEW.EO.EO.IlO(bWL.MY());
                com.bytedance.sdk.component.utils.MY.IlO(new com.bytedance.sdk.component.utils.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.2
                    public boolean isEnableAsyncStartActivity() {
                        return com.bytedance.sdk.openadsdk.AXM.IlO.IlO("start_activity_async", 0) == 1;
                    }

                    public ExecutorService getAsyncStartActivityThreadPool() {
                        return mmj.DmF();
                    }
                });
            }
        });
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (Cc.IlO()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            mmj.Cc(new lEW("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.14
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                    IlO.IlO().IlO(false);
                }
            });
        }
    }

    private static void IlO(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        bWL.IlO(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                MY(INIT_LOCAL_FAIL_CODE, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                MY(INIT_LOCAL_FAIL_CODE, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (Cc.IlO()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            mmj.Cc(new lEW("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.15
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                    IlO.IlO().IlO(false);
                }
            });
        }
    }

    public static String getBiddingToken(Context context) {
        if (Cc.IlO()) {
            return null;
        }
        cl.MY(context);
        return getBiddingToken();
    }

    private static void IlO(final Context context, final boolean z, final InitConfig initConfig, final long j, final long j2) {
        EO.IlO();
        EO.IlO("pangle_sdk_init", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zEO = DmF.MY().EO();
                    jSONObject.put("duration", j);
                    jSONObject.put("sdk_init_time", j2);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.MY(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zEO);
                    jSONObject.put("minSdkVersion", zLG.EV(context));
                    jSONObject.put("targetSdkVersion", zLG.NV(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z);
                    DmF.MY().MY(false);
                } catch (Exception e) {
                    oeT.IlO("TTAD.PAGSdk", "run: ", e);
                }
                return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("pangle_sdk_init").MY(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tV() {
        bWL.IlO(1);
        try {
            List list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PAGInitCallback pAGInitCallback = (PAGInitCallback) it.next();
                    if (pAGInitCallback != null) {
                        it.remove();
                        pAGInitCallback.success();
                    }
                }
            }
            com.bytedance.sdk.openadsdk.cl.EO.MY(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO.MY("init");
                    return ilO;
                }
            });
        } catch (Throwable th) {
            oeT.EO(th.getMessage(), new Object[0]);
        }
    }

    public static String getBiddingToken(Context context, String str) {
        if (Cc.IlO()) {
            return null;
        }
        cl.MY(context);
        return getBiddingToken(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void EO() {
        ShortcutManager shortcutManager;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context contextIlO = cl.IlO();
                if (contextIlO == null || (shortcutManager = (ShortcutManager) contextIlO.getSystemService(ShortcutManager.class)) == null) {
                    return;
                }
                DmF.MY().IlO(m.a(shortcutManager));
            } catch (Throwable unused) {
            }
        }
    }

    public static String getBiddingToken(String str) {
        if (Cc.IlO()) {
            return null;
        }
        if (cl.IlO() == null || wPn.IlO() == null) {
            return "";
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setSlotId(str);
        return wPn.IlO().IlO(pAGBiddingRequest);
    }

    private static void EO(InitConfig initConfig) {
        if (initConfig == null) {
            return;
        }
        if (!TextUtils.isEmpty(initConfig.getData())) {
            DmF.MY().EO(initConfig.getData());
        }
        DmF.MY().EO(MY(initConfig));
    }

    public static String getBiddingToken() {
        if (Cc.IlO()) {
            return null;
        }
        return (cl.IlO() == null || wPn.IlO() == null) ? "" : wPn.IlO().IlO(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MY(Context context, InitConfig initConfig) {
        long j;
        try {
            if (isInitSuccess()) {
                tV();
                return;
            }
            Cc(context, initConfig);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - IlO;
            tV();
            vCE(context, initConfig);
            j = jElapsedRealtime;
            IlO(context, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - IlO, j);
        } catch (Throwable th) {
            th.getMessage();
            oeT.EO("TTAD.PAGSdk", th.getMessage());
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - IlO;
            MY(INIT_LOCAL_FAIL_CODE, th.getMessage());
            j = jElapsedRealtime2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean MY(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MY(int i, String str) {
        bWL.IlO(2);
        try {
            List list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PAGInitCallback pAGInitCallback = (PAGInitCallback) it.next();
                    if (pAGInitCallback != null) {
                        it.remove();
                        pAGInitCallback.fail(i, str);
                    }
                }
                com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
                    public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                        com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                        ilO.MY("init");
                        return ilO;
                    }
                });
            }
        } catch (Throwable th) {
            oeT.EO(th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String MY(PAGBiddingRequest pAGBiddingRequest) {
        if (Cc.IlO()) {
            return null;
        }
        return (cl.IlO() == null || wPn.IlO() == null) ? "" : wPn.IlO().IlO(pAGBiddingRequest);
    }
}
