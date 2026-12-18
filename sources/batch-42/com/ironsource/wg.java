package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class wg extends s7 {
    private static final wg d = new wg();
    private LevelPlayInterstitialListener b = null;
    private LevelPlayInterstitialListener c = null;

    public class a implements Runnable {
        public final /* synthetic */ AdInfo a;

        public a(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.b != null) {
                wg.this.b.onAdShowSucceeded(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ IronSourceError a;
        public final /* synthetic */ AdInfo b;

        public b(IronSourceError ironSourceError, AdInfo adInfo) {
            this.a = ironSourceError;
            this.b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.c != null) {
                wg.this.c.onAdShowFailed(this.a, wg.this.a(this.b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + wg.this.a(this.b) + ", error = " + this.a.getErrorMessage());
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ IronSourceError a;
        public final /* synthetic */ AdInfo b;

        public c(IronSourceError ironSourceError, AdInfo adInfo) {
            this.a = ironSourceError;
            this.b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.b != null) {
                wg.this.b.onAdShowFailed(this.a, wg.this.a(this.b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + wg.this.a(this.b) + ", error = " + this.a.getErrorMessage());
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ AdInfo a;

        public d(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.c != null) {
                wg.this.c.onAdClicked(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ AdInfo a;

        public e(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.b != null) {
                wg.this.b.onAdClicked(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ AdInfo a;

        public f(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.c != null) {
                wg.this.c.onAdReady(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ AdInfo a;

        public g(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.b != null) {
                wg.this.b.onAdReady(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ IronSourceError a;

        public h(IronSourceError ironSourceError) {
            this.a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.c != null) {
                wg.this.c.onAdLoadFailed(this.a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.a.getErrorMessage());
            }
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ IronSourceError a;

        public i(IronSourceError ironSourceError) {
            this.a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.b != null) {
                wg.this.b.onAdLoadFailed(this.a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.a.getErrorMessage());
            }
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ AdInfo a;

        public j(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.c != null) {
                wg.this.c.onAdOpened(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class k implements Runnable {
        public final /* synthetic */ AdInfo a;

        public k(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.b != null) {
                wg.this.b.onAdOpened(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class l implements Runnable {
        public final /* synthetic */ AdInfo a;

        public l(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.c != null) {
                wg.this.c.onAdClosed(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class m implements Runnable {
        public final /* synthetic */ AdInfo a;

        public m(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.b != null) {
                wg.this.b.onAdClosed(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    public class n implements Runnable {
        public final /* synthetic */ AdInfo a;

        public n(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (wg.this.c != null) {
                wg.this.c.onAdShowSucceeded(wg.this.a(this.a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + wg.this.a(this.a));
            }
        }
    }

    private wg() {
    }

    public static synchronized wg a() {
        return d;
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    public void a(IronSourceError ironSourceError) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(ironSourceError));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(ironSourceError));
        }
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(ironSourceError, adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(ironSourceError, adInfo));
        }
    }

    public synchronized void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.b = levelPlayInterstitialListener;
    }

    public void b(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    public synchronized void b(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.c = levelPlayInterstitialListener;
    }

    public void c(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    public void d(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(adInfo));
        }
    }

    public void f(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }
}
