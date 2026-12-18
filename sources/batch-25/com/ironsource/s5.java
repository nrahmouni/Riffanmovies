package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class s5 extends s7 {
    private static final s5 d = new s5();
    private LevelPlayBannerListener b = null;
    private LevelPlayBannerListener c = null;

    public class a implements Runnable {
        public final /* synthetic */ AdInfo a;

        public a(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.this.b != null) {
                s5.this.b.onAdLeftApplication(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + s5.this.a(this.a));
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ AdInfo a;

        public b(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.this.c != null) {
                s5.this.c.onAdClicked(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + s5.this.a(this.a));
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ AdInfo a;

        public c(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.this.b != null) {
                s5.this.b.onAdClicked(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + s5.this.a(this.a));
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
            if (s5.this.c != null) {
                s5.this.c.onAdLoaded(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + s5.this.a(this.a));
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
            if (s5.this.b != null) {
                s5.this.b.onAdLoaded(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + s5.this.a(this.a));
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ IronSourceError a;

        public f(IronSourceError ironSourceError) {
            this.a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.this.c != null) {
                s5.this.c.onAdLoadFailed(this.a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.a.getErrorMessage());
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ IronSourceError a;

        public g(IronSourceError ironSourceError) {
            this.a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.this.b != null) {
                s5.this.b.onAdLoadFailed(this.a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.a.getErrorMessage());
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ AdInfo a;

        public h(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.this.c != null) {
                s5.this.c.onAdScreenPresented(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + s5.this.a(this.a));
            }
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ AdInfo a;

        public i(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.this.b != null) {
                s5.this.b.onAdScreenPresented(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + s5.this.a(this.a));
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
            if (s5.this.c != null) {
                s5.this.c.onAdScreenDismissed(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + s5.this.a(this.a));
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
            if (s5.this.b != null) {
                s5.this.b.onAdScreenDismissed(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + s5.this.a(this.a));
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
            if (s5.this.c != null) {
                s5.this.c.onAdLeftApplication(s5.this.a(this.a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + s5.this.a(this.a));
            }
        }
    }

    private s5() {
    }

    public static s5 a() {
        return d;
    }

    public void a(IronSourceError ironSourceError) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(ironSourceError));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(ironSourceError));
        }
    }

    public void a(LevelPlayBannerListener levelPlayBannerListener) {
        this.b = levelPlayBannerListener;
    }

    public LevelPlayBannerListener b() {
        return this.b;
    }

    public void b(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    public void b(LevelPlayBannerListener levelPlayBannerListener) {
        this.c = levelPlayBannerListener;
    }

    public void c(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    public void d(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    public void f(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
        } else if (this.b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }
}
