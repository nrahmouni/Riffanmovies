package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.Campaign;

/* JADX INFO: compiled from: BaseDefaultJSCommon.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a implements com.mbridge.msdk.video.signal.d {
    public String j;
    public com.mbridge.msdk.videocommon.setting.c k;
    public com.mbridge.msdk.click.a l;
    public boolean a = false;
    public boolean b = false;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 1;
    public int i = -1;
    public com.mbridge.msdk.video.signal.a.a m = new C0028a();
    public int n = 2;
    public int o = 2;
    private AdSession p = null;
    private MediaEvents q = null;
    private AdEvents r = null;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseDefaultJSCommon.java */
    public static class C0028a implements com.mbridge.msdk.video.signal.a.a {
        public void a(boolean z) {
            o0.a("DefaultJSCommon", "onStartInstall");
        }

        public void a(int i, String str) {
            o0.a("DefaultJSCommon", "onH5Error,code:" + i + "，msg:" + str);
        }

        public void onDismissLoading(Campaign campaign) {
            o0.a("DefaultJSCommon", "onDismissLoading,campaign:" + campaign);
        }

        public void onDownloadFinish(Campaign campaign) {
            o0.a("DefaultJSCommon", "onDownloadFinish,campaign:" + campaign);
        }

        public void onDownloadProgress(int i) {
            o0.a("DefaultJSCommon", "onDownloadProgress,progress:" + i);
        }

        public void onDownloadStart(Campaign campaign) {
            o0.a("DefaultJSCommon", "onDownloadStart,campaign:" + campaign);
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            o0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        public void onInitSuccess() {
            o0.a("DefaultJSCommon", "onInitSuccess");
        }

        public boolean onInterceptDefaultLoadingDialog() {
            o0.a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            o0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        public void onShowLoading(Campaign campaign) {
            o0.a("DefaultJSCommon", "onShowLoading,campaign:" + campaign);
        }

        public void onStartRedirection(Campaign campaign, String str) {
            o0.a("DefaultJSCommon", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }

        public void a() {
            o0.a("DefaultJSCommon", "videoLocationReady");
        }
    }

    /* JADX INFO: compiled from: BaseDefaultJSCommon.java */
    public static class b implements com.mbridge.msdk.video.signal.a.a {
        private com.mbridge.msdk.video.signal.d a;
        private com.mbridge.msdk.video.signal.a.a b;

        public void a(boolean z) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.a(z);
            }
        }

        public void onDismissLoading(Campaign campaign) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onDismissLoading(campaign);
            }
        }

        public void onDownloadFinish(Campaign campaign) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onDownloadFinish(campaign);
            }
        }

        public void onDownloadProgress(int i) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onDownloadProgress(i);
            }
        }

        public void onDownloadStart(Campaign campaign) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onDownloadStart(campaign);
            }
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onFinishRedirection(campaign, str);
            }
            com.mbridge.msdk.video.signal.d dVar = this.a;
            if (dVar != null) {
                dVar.f();
            }
        }

        public void onInitSuccess() {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onInitSuccess();
            }
        }

        public boolean onInterceptDefaultLoadingDialog() {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            return aVar != null && aVar.onInterceptDefaultLoadingDialog();
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onRedirectionFailed(campaign, str);
            }
            com.mbridge.msdk.video.signal.d dVar = this.a;
            if (dVar != null) {
                dVar.f();
            }
        }

        public void onShowLoading(Campaign campaign) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onShowLoading(campaign);
            }
        }

        public void onStartRedirection(Campaign campaign, String str) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.onStartRedirection(campaign, str);
            }
        }

        public b(com.mbridge.msdk.video.signal.d dVar, com.mbridge.msdk.video.signal.a.a aVar) {
            this.a = dVar;
            this.b = aVar;
        }

        public void a(int i, String str) {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.a(i, str);
            }
        }

        public void a() {
            com.mbridge.msdk.video.signal.a.a aVar = this.b;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public void a(boolean z) {
        o0.a("DefaultJSCommon", "setIsShowingTransparent:" + z);
        this.b = z;
    }

    public void b(int i) {
        this.c = i;
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(int i) {
        o0.a("DefaultJSCommon", "setAlertDialogRole " + i);
        this.h = i;
    }

    public void e(int i) {
        this.d = i;
    }

    public String f(int i) {
        o0.a("DefaultJSCommon", "getSDKInfo");
        return "{}";
    }

    public String g() {
        return "{}";
    }

    public void h() {
    }

    public int b() {
        return this.g;
    }

    public String c() {
        o0.a("DefaultJSCommon", "init");
        return "{}";
    }

    public void click(int i, String str) {
        o0.a("DefaultJSCommon", "click:type" + i + ",pt:" + str);
    }

    public String e() {
        o0.a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    public void f() {
        o0.a("DefaultJSCommon", "finish");
    }

    public void g(int i) {
        this.n = i;
    }

    public void handlerH5Exception(int i, String str) {
        o0.a("DefaultJSCommon", "handlerH5Exception,code=" + i + ",msg:" + str);
    }

    public int i() {
        return this.i;
    }

    public AdEvents j() {
        return this.r;
    }

    public AdSession k() {
        return this.p;
    }

    public int l() {
        if (this.c == 0 && this.b) {
            this.c = 1;
        }
        return this.c;
    }

    public int m() {
        if (this.d == 0 && this.b) {
            this.d = 1;
        }
        return this.d;
    }

    public int n() {
        if (this.e == 0 && this.b) {
            this.e = 1;
        }
        return this.e;
    }

    public MediaEvents o() {
        return this.q;
    }

    public boolean p() {
        return this.b;
    }

    public void release() {
        o0.a("DefaultJSCommon", "release");
        com.mbridge.msdk.click.a aVar = this.l;
        if (aVar != null) {
            aVar.a(false);
            this.l.a(null);
            this.l.c();
        }
    }

    public void setActivity(Activity activity) {
        o0.a("DefaultJSCommon", "setActivity ");
    }

    public void setAdEvents(AdEvents adEvents) {
        this.r = adEvents;
    }

    public void setAdSession(AdSession adSession) {
        this.p = adSession;
    }

    public void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c cVar) {
        o0.a("DefaultJSCommon", "setSetting:" + cVar);
        this.k = cVar;
    }

    public void setUnitId(String str) {
        o0.a("DefaultJSCommon", "setUnitId:" + str);
        this.j = str;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.q = mediaEvents;
    }

    public void setWebViewFront(int i) {
        this.g = i;
    }

    public boolean a() {
        return this.a;
    }

    public void b(boolean z) {
        this.a = z;
    }

    public int d() {
        o0.a("DefaultJSCommon", "getAlertDialogRole " + this.h);
        return this.h;
    }

    public void a(com.mbridge.msdk.video.signal.a.a aVar) {
        o0.a("DefaultJSCommon", "setTrackingListener:" + aVar);
        this.m = aVar;
    }

    public void a(int i, String str) {
        o0.a("DefaultJSCommon", "statistics,type:" + i + ",json:" + str);
    }

    public void a(int i) {
        this.i = i;
    }

    public void a(String str) {
        o0.a("DefaultJSCommon", "setNotchArea");
    }
}
