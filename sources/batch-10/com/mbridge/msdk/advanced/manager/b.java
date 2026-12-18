package com.mbridge.msdk.advanced.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrors;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.out.MBridgeIds;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b {
    private static String z = "NativeAdvancedLoadManager";
    private String a;
    private String b;
    private long c;
    private com.mbridge.msdk.advanced.middle.b d;
    private MBNativeAdvancedView f;
    private com.mbridge.msdk.setting.l g;
    private List<CampaignEx> h;
    private CampaignEx i;
    private int j;
    private int k;
    private int l;
    private int m;
    private String n;
    private int o;
    private boolean p;
    private volatile boolean q;
    private com.mbridge.msdk.videocommon.listener.a r;
    private H5DownLoadManager.ZipDownloadListener s;
    private H5DownLoadManager.ZipDownloadListener t;
    private String u;
    private int v;
    private String w = "";
    private Handler x = new e(Looper.getMainLooper());
    private Runnable y = new f();
    private Context e = com.mbridge.msdk.foundation.controller.c.m().d();

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class a implements H5DownLoadManager.ZipDownloadListener {
        public final /* synthetic */ CampaignEx a;
        public final /* synthetic */ int b;

        public a(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.b = i;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            o0.a(b.z, "zip 下载失败： " + str2 + " " + str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 3);
            messageObtain.obj = bundle;
            b.this.x.sendMessage(messageObtain);
            b.this.a(this.a, str2, false, str);
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z) {
            o0.a(b.z, "zip 下载成功： " + str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.a;
            messageObtain.arg1 = this.b;
            b.this.x.sendMessage(messageObtain);
            if (!z) {
                b.this.a(this.a, str, true, "");
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class C0009b extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public final /* synthetic */ CampaignEx a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        public void a(WebView webView, int i) throws Throwable {
            super.a(webView, i);
            o0.b("NativeAdvancedLoadManager", "=========readyState: " + i);
            if (i != 1) {
                b.this.a(this.a, "readyState 2", this.b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "readyState 2", this.c, 3);
                return;
            }
            b.this.f.setH5Ready(true);
            com.mbridge.msdk.advanced.common.c.a(b.this.b + b.this.a + this.a.getRequestId(), true);
            b.this.h(this.a, this.b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "", this.c, 1);
        }

        public C0009b(CampaignEx campaignEx, int i, long j) {
            this.a = campaignEx;
            this.b = i;
            this.c = j;
        }

        public void a(WebView webView, int i, String str, String str2) throws Throwable {
            super.a(webView, i, str, str2);
            o0.b("NativeAdvancedLoadManager", "onReceivedError： " + i + "  " + str + "  " + str2);
            b.this.a(this.a, str, this.b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "error code:" + i + str, this.c, 3);
        }

        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) throws Throwable {
            super.a(webView, sslErrorHandler, sslError);
            o0.b("NativeAdvancedLoadManager", "onReceivedSslError: " + sslError.getPrimaryError());
            b.this.a(this.a, "onReceivedSslError:" + sslError.getUrl(), this.b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "error url:" + sslError.getUrl(), this.c, 3);
        }

        public void a(WebView webView, String str) {
            super.a(webView, str);
            o0.b("NativeAdvancedLoadManager", "onPageFinished");
            if (!this.a.isHasMBTplMark()) {
                b.this.f.setH5Ready(true);
                o0.b("NativeAdvancedLoadManager", "=======onPageFinished OK");
                com.mbridge.msdk.advanced.common.c.a(b.this.b + b.this.a + this.a.getRequestId(), true);
                b.this.h(this.a, this.b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "", this.c, 1);
            }
            com.mbridge.msdk.advanced.signal.a.a(webView);
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class c implements Runnable {
        public final /* synthetic */ MBNativeAdvancedWebview a;
        public final /* synthetic */ String b;

        public c(MBNativeAdvancedWebview mBNativeAdvancedWebview, String str) {
            this.a = mBNativeAdvancedWebview;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            MintegralNetworkBridge.webviewLoadUrl(this.a, this.b);
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class d implements com.mbridge.msdk.videocommon.listener.a {
        public final /* synthetic */ CampaignEx a;

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            o0.a(b.z, "Video 下载成功： " + str);
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.a;
            messageObtain.what = 5;
            b.this.x.sendMessage(messageObtain);
        }

        public d(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            o0.a(b.z, "Video 下载失败： " + str);
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            b.this.x.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) throws Throwable {
            int i;
            Object obj;
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5 && (obj = message.obj) != null && (obj instanceof CampaignEx)) {
                                if (b.this.f != null) {
                                    b.this.f.setVideoReady(true);
                                }
                                b bVar = b.this;
                                bVar.i((CampaignEx) obj, bVar.o);
                                return;
                            }
                            return;
                        }
                        Object obj2 = message.obj;
                        if (obj2 != null && (obj2 instanceof CampaignEx)) {
                            if (b.this.f != null) {
                                b.this.f.setEndCardReady(true);
                            }
                            b bVar2 = b.this;
                            bVar2.i((CampaignEx) obj2, bVar2.o);
                            return;
                        }
                        return;
                    }
                    Object obj3 = message.obj;
                    if (obj3 != null && (obj3 instanceof CampaignEx)) {
                        b bVar3 = b.this;
                        bVar3.i((CampaignEx) obj3, bVar3.o);
                        return;
                    }
                    return;
                }
                Object obj4 = message.obj;
                try {
                    if (obj4 instanceof Bundle) {
                        int i3 = ((Bundle) obj4).getInt("type");
                        if (i3 == 1) {
                            i = 880004;
                        } else if (i3 == 2) {
                            i = 880007;
                        } else if (i3 == 3) {
                            i = 880006;
                        } else {
                            i = 880024;
                        }
                        com.mbridge.msdk.foundation.error.b bVar4 = new com.mbridge.msdk.foundation.error.b(i);
                        String string = ((Bundle) obj4).getString("msg");
                        CampaignEx campaignEx = (CampaignEx) ((Bundle) obj4).getSerializable("campaignex");
                        bVar4.c(string);
                        bVar4.a(campaignEx);
                        b bVar5 = b.this;
                        bVar5.a(bVar4, bVar5.n, b.this.o, campaignEx);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    com.mbridge.msdk.foundation.error.b bVar6 = new com.mbridge.msdk.foundation.error.b(880000);
                    bVar6.a(e);
                    b bVar7 = b.this;
                    bVar7.a(bVar6, bVar7.n, b.this.o, (CampaignEx) null);
                    return;
                }
            }
            Object obj5 = message.obj;
            int i4 = message.arg1;
            if (obj5 != null && (obj5 instanceof CampaignEx)) {
                CampaignEx campaignEx2 = (CampaignEx) obj5;
                b.this.a(H5DownLoadManager.getInstance().getH5ResAddress(campaignEx2.getAdZip()), campaignEx2, i4);
            }
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880010);
            b bVar2 = b.this;
            bVar2.a(bVar, bVar2.n, b.this.o, (CampaignEx) null);
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class g extends com.mbridge.msdk.advanced.request.b {
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;

        /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
        public class a implements Runnable {
            public final /* synthetic */ Exception a;
            public final /* synthetic */ int b;
            public final /* synthetic */ CampaignUnit c;

            public a(Exception exc, int i, CampaignUnit campaignUnit) {
                this.a = exc;
                this.b = i;
                this.c = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
                bVar.a(this.a);
                g gVar = g.this;
                b bVar2 = b.this;
                String str = gVar.e;
                int i = this.b;
                CampaignUnit campaignUnit = this.c;
                bVar2.a(bVar, str, i, (campaignUnit == null || campaignUnit.getAds() == null || this.c.getAds().size() == 0) ? null : this.c.getAds().get(0));
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$g$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
        public class RunnableC0010b implements Runnable {
            public final /* synthetic */ String a;

            public RunnableC0010b(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880002);
                bVar.c(this.a);
                g gVar = g.this;
                b.this.a(bVar, gVar.e, gVar.f, (CampaignEx) null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, String str, int i2) {
            super(i);
            this.e = str;
            this.f = i2;
        }

        public void a(CampaignUnit campaignUnit, int i) throws Throwable {
            try {
                b bVar = b.this;
                bVar.a(campaignUnit, i, bVar.a, this.e);
                b.this.w = campaignUnit.getRequestId();
                b.this.h = campaignUnit.getAds();
            } catch (Exception e) {
                o0.b(b.z, e.getMessage());
                o0.c(b.z, "onLoadCompaginSuccess 数据刚请求失败");
                if (b.this.x != null) {
                    b.this.x.post(new a(e, i, campaignUnit));
                }
                b.this.f();
            }
        }

        public void b(int i, String str) {
            o0.b(b.z, str);
            o0.c(b.z, "onLoadCompaginFailed load failed errorCode:" + i + " msg:" + str);
            if (b.this.x != null) {
                b.this.x.post(new RunnableC0010b(str));
            }
            b.this.f();
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class h extends com.mbridge.msdk.foundation.same.c.a {
        public final /* synthetic */ CampaignEx a;

        public h(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.a = campaignEx;
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.advanced.report.a.a(str, cVar, this.a, b.this.e, null);
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class i implements Runnable {
        public final /* synthetic */ CampaignEx a;

        public i(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(b.this.e)).a();
            w.a(b.this.e, this.a);
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class j implements com.mbridge.msdk.foundation.same.image.c {
        public final /* synthetic */ CampaignEx a;
        public final /* synthetic */ int b;

        /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                b.this.i(jVar.a, jVar.b);
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$j$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
        public class RunnableC0011b implements Runnable {
            public RunnableC0011b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                b.this.i(jVar.a, jVar.b);
            }
        }

        public j(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.b = i;
        }

        public void onFailedLoad(String str, String str2) {
            o0.a(b.z, "gifurl 下载失败： " + str2);
            if (b.this.x != null) {
                b.this.x.post(new RunnableC0011b());
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            o0.a(b.z, "giturl 下载成功： " + str);
            if (b.this.x != null) {
                b.this.x.post(new a());
            }
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class k implements H5DownLoadManager.ZipDownloadListener {
        public final /* synthetic */ CampaignEx a;
        public final /* synthetic */ int b;

        public k(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.b = i;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            o0.a(b.z, "endcard 下载失败： " + str2);
            if (b.this.f != null) {
                b.this.f.setEndCardReady(false);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            b.this.x.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z) {
            o0.a(b.z, "endcard 下载成功： " + str);
            if (b.this.x != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = this.a;
                messageObtain.arg1 = this.b;
                b.this.x.sendMessage(messageObtain);
            }
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class l implements com.mbridge.msdk.foundation.same.image.c {
        public final /* synthetic */ CampaignEx a;
        public final /* synthetic */ int b;

        /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l lVar = l.this;
                b.this.i(lVar.a, lVar.b);
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$l$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
        public class RunnableC0012b implements Runnable {
            public RunnableC0012b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l lVar = l.this;
                b.this.i(lVar.a, lVar.b);
            }
        }

        public l(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.b = i;
        }

        public void onFailedLoad(String str, String str2) {
            o0.a(b.z, "image 下载失败： " + str2);
            if (b.this.x != null) {
                b.this.x.post(new RunnableC0012b());
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            o0.a(b.z, "image 下载成功： " + str);
            if (b.this.x != null) {
                b.this.x.post(new a());
            }
        }
    }

    /* JADX INFO: compiled from: NativeAdvancedLoadManager.java */
    public class m implements Runnable {
        public final /* synthetic */ File a;
        public final /* synthetic */ CampaignEx b;
        public final /* synthetic */ int c;

        public m(File file, CampaignEx campaignEx, int i) {
            this.a = file;
            this.b = campaignEx;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            b.this.a("file:////" + this.a.getAbsolutePath(), this.b, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.v = 0;
    }

    private void g() {
        try {
            int i2 = this.v + 1;
            this.v = i2;
            com.mbridge.msdk.setting.l lVar = this.g;
            if (lVar == null || i2 > lVar.y()) {
                o0.c(z, "onload 重置offset为0");
                this.v = 0;
            }
            o0.c(z, "onload 算出 下次的offset是:" + this.v);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(CampaignEx campaignEx, int i2) {
        if (this.f.isH5Ready()) {
            i(campaignEx, i2);
            com.mbridge.msdk.advanced.report.a.a(1, "", this.a, campaignEx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(CampaignEx campaignEx, int i2) {
        if (!com.mbridge.msdk.advanced.manager.d.a(this.f, campaignEx, this.b, this.a) || this.q) {
            return;
        }
        b();
        com.mbridge.msdk.advanced.manager.d.a(campaignEx, this.a);
        this.q = true;
        com.mbridge.msdk.advanced.middle.b bVar = this.d;
        if (bVar != null) {
            bVar.a(campaignEx, i2);
        }
    }

    private void j(CampaignEx campaignEx, int i2) throws Throwable {
        this.i = campaignEx;
        if (com.mbridge.msdk.advanced.manager.d.a(this.f, campaignEx, this.b, this.a)) {
            i(campaignEx, i2);
        } else {
            e(campaignEx, i2);
        }
    }

    public String c() {
        return com.mbridge.msdk.foundation.same.c.b(this.h);
    }

    public String d() {
        return this.w;
    }

    public void e() {
        if (this.d != null) {
            this.d = null;
        }
        if (this.r != null) {
            this.r = null;
        }
        if (this.s != null) {
            this.s = null;
        }
    }

    public b(String str, String str2, long j2) {
        this.b = str;
        this.a = str2;
    }

    private void c(CampaignEx campaignEx, int i2) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getImageUrl(), new l(campaignEx, i2));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cd */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe */
    /* JADX WARN: Code duplicated, block: B:53:0x0116 */
    /* JADX WARN: Code duplicated, block: B:64:0x0131 */
    /* JADX WARN: Code duplicated, block: B:87:0x0143 */
    /* JADX WARN: Code duplicated, block: B:96:? */
    /* JADX WARN: Code duplicated, block: B:97:? */
    private void d(CampaignEx campaignEx, int i2) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        File file;
        Exception e2;
        Throwable th2;
        Exception e3;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    try {
                        try {
                            com.mbridge.msdk.foundation.same.report.g.a("m_download_start", campaignEx, "", this.a, "8");
                            File file2 = new File(campaignEx.getAdHtml());
                            try {
                                if (file2.exists()) {
                                    file = file2;
                                } else {
                                    String strB = com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.g);
                                    String md5 = SameMD5.getMD5(z0.b(campaignEx.getAdHtml()));
                                    if (TextUtils.isEmpty(md5)) {
                                        md5 = String.valueOf(System.currentTimeMillis());
                                    }
                                    file = new File(strB, md5.concat(".html"));
                                    try {
                                        if (!file.exists()) {
                                            fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file);
                                            try {
                                                String strInjectScriptContentIntoHtml = ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, "<script>" + com.mbridge.msdk.setting.util.a.a().b() + "</script>" + campaignEx.getAdHtml());
                                                if (campaignEx.isActiveOm()) {
                                                    strInjectScriptContentIntoHtml = com.mbridge.msdk.omsdk.b.a(strInjectScriptContentIntoHtml);
                                                }
                                                fileOutputStreamFileOutputStreamCtor.write(strInjectScriptContentIntoHtml.getBytes());
                                                fileOutputStreamFileOutputStreamCtor.flush();
                                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                            } catch (Exception e4) {
                                                e2 = e4;
                                                file2 = file;
                                                FileOutputStream fileOutputStream2 = fileOutputStreamFileOutputStreamCtor;
                                                e3 = e2;
                                                fileOutputStream = fileOutputStream2;
                                                e3.printStackTrace();
                                                campaignEx.setMraid("");
                                                com.mbridge.msdk.foundation.same.report.g.a("m_download_end", campaignEx, e3.getMessage(), this.a, "8");
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                file = file2;
                                                if (!file.exists()) {
                                                    o0.a(z, "渲染 HTML 失败： html file write failed");
                                                    com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880013);
                                                    a(bVar, this.n, i2, campaignEx);
                                                    a(bVar, this.n, i2, campaignEx);
                                                } else {
                                                    o0.a(z, "渲染 HTML 失败： html file write failed");
                                                    com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880013);
                                                    a(bVar2, this.n, i2, campaignEx);
                                                    a(bVar2, this.n, i2, campaignEx);
                                                }
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                try {
                                                    if (fileOutputStreamFileOutputStreamCtor != null) {
                                                        fileOutputStreamFileOutputStreamCtor.close();
                                                    }
                                                    throw th;
                                                } catch (Exception unused) {
                                                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                                    a(new com.mbridge.msdk.foundation.error.b(880013), this.n, i2, campaignEx);
                                                    if (fileOutputStream == null) {
                                                        fileOutputStream.close();
                                                    }
                                                } catch (Throwable th4) {
                                                    th2 = th4;
                                                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                                    if (fileOutputStream != null) {
                                                        try {
                                                            fileOutputStream.close();
                                                        } catch (IOException e5) {
                                                            o0.b(z, e5.getMessage());
                                                        }
                                                    }
                                                    throw th2;
                                                }
                                            }
                                        }
                                    } catch (Exception e6) {
                                        e3 = e6;
                                        file2 = file;
                                        e3.printStackTrace();
                                        campaignEx.setMraid("");
                                        com.mbridge.msdk.foundation.same.report.g.a("m_download_end", campaignEx, e3.getMessage(), this.a, "8");
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        file = file2;
                                    }
                                }
                                try {
                                    com.mbridge.msdk.foundation.same.report.g.a("m_download_end", campaignEx, "", this.a, "8");
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (Exception e7) {
                                    fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                                    e2 = e7;
                                    file2 = file;
                                    FileOutputStream fileOutputStream3 = fileOutputStreamFileOutputStreamCtor;
                                    e3 = e2;
                                    fileOutputStream = fileOutputStream3;
                                    e3.printStackTrace();
                                    campaignEx.setMraid("");
                                    com.mbridge.msdk.foundation.same.report.g.a("m_download_end", campaignEx, e3.getMessage(), this.a, "8");
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    file = file2;
                                }
                            } catch (Exception e8) {
                                e3 = e8;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e9) {
                                    o0.b(z, e9.getMessage());
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception e10) {
                        file = null;
                        e2 = e10;
                        fileOutputStreamFileOutputStreamCtor = null;
                    }
                    if (!file.exists() && file.isFile() && file.canRead()) {
                        campaignEx.setAdHtml(file.getAbsolutePath());
                        o0.a(z, "开始渲染 HTML： ");
                        Handler handler = this.x;
                        if (handler != null) {
                            handler.post(new m(file, campaignEx, i2));
                        }
                    } else {
                        o0.a(z, "渲染 HTML 失败： html file write failed");
                        com.mbridge.msdk.foundation.error.b bVar3 = new com.mbridge.msdk.foundation.error.b(880013);
                        a(bVar3, this.n, i2, campaignEx);
                        a(bVar3, this.n, i2, campaignEx);
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                }
            } catch (Exception unused2) {
                a(new com.mbridge.msdk.foundation.error.b(880013), this.n, i2, campaignEx);
                if (fileOutputStream == null) {
                } else {
                    fileOutputStream.close();
                }
            }
        } catch (IOException e11) {
            o0.b(z, e11.getMessage());
        }
    }

    private void f(CampaignEx campaignEx, int i2) {
        this.r = new d(campaignEx);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.e, this.a, copyOnWriteArrayList, 298, this.r);
        if (!com.mbridge.msdk.videocommon.download.b.getInstance().b(298, this.a, campaignEx.isBidCampaign())) {
            o0.a(z, " load Video");
            com.mbridge.msdk.videocommon.download.b.getInstance().load(this.a);
        } else {
            o0.a(z, " load Video isReady true");
            this.f.setVideoReady(true);
            i(campaignEx, i2);
        }
    }

    public void b(String str, int i2) throws Throwable {
        CampaignEx campaignExA;
        List listC;
        this.q = false;
        this.n = str;
        this.o = i2;
        this.i = null;
        if (this.f == null) {
            a(new com.mbridge.msdk.foundation.error.b(880030), str, i2, (CampaignEx) null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f, this.b, this.a, str, this.j, false, false);
        } else {
            campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f, this.b, this.a, str, this.j, false, true);
        }
        long timestamp = campaignExA != null ? campaignExA.getTimestamp() : 0L;
        com.mbridge.msdk.setting.l lVar = this.g;
        if (lVar != null && lVar.t() == 1 && this.f != null && campaignExA != null) {
            j(campaignExA, i2);
            return;
        }
        this.p = false;
        com.mbridge.msdk.setting.l lVar2 = this.g;
        if (lVar2 != null && (listC = lVar2.c()) != null && listC.size() > 0) {
            this.c = ((Integer) listC.get(0)).intValue() * AdapterErrors.ADAPTER_ERROR_INTERNAL;
        } else {
            this.c = 30000L;
        }
        o0.a(z, "开始从V3请求新的 offer，超时 ：" + this.c);
        if (this.g == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            a(this.c);
            a(this.e, str, i2);
        } else if (System.currentTimeMillis() - timestamp > this.g.v() * AdapterErrors.ADAPTER_ERROR_INTERNAL) {
            a(this.c);
            a(this.e, str, i2);
        } else {
            j(campaignExA, i2);
        }
    }

    private void e(CampaignEx campaignEx, int i2) throws Throwable {
        MBNativeAdvancedView mBNativeAdvancedView = this.f;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            o0.a(z, "开始下载zip： " + campaignEx.getAdZip());
            g(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            o0.a(z, "开始下载HTML： " + campaignEx.getAdHtml());
            d(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            o0.a(z, "开始下载Video： " + campaignEx.getVideoUrlEncode());
            f(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
            o0.a(z, "开始下载image： " + campaignEx.getImageUrl());
            c(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
            o0.a(z, "开始下载EndCard： " + campaignEx.getendcard_url());
            a(campaignEx, i2);
        }
        if (TextUtils.isEmpty(campaignEx.getGifUrl())) {
            return;
        }
        o0.a(z, "开始下载gitUrl： " + campaignEx.getGifUrl());
        b(campaignEx, i2);
    }

    private void g(CampaignEx campaignEx, int i2) {
        String adZip;
        this.s = new a(campaignEx, i2);
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        int i3 = 0;
        if (campaignEx != null) {
            i3 = campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0;
            adZip = campaignEx.getAdZip();
        } else {
            adZip = "";
        }
        cVar.f(i3);
        cVar.e(2);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, adZip, this.s);
    }

    public void a(com.mbridge.msdk.setting.l lVar) {
        this.g = lVar;
    }

    public void a(MBNativeAdvancedView mBNativeAdvancedView) {
        this.f = mBNativeAdvancedView;
    }

    public void a(int i2) {
        this.j = i2;
    }

    public void a(int i2, int i3) {
        this.m = i2;
        this.l = i3;
    }

    private void a(long j2) {
        this.x.postDelayed(this.y, j2);
    }

    private void a(Context context, String str, int i2) throws Throwable {
        try {
            if (context == null) {
                a(new com.mbridge.msdk.foundation.error.b(880025), str, i2, (CampaignEx) null);
                return;
            }
            if (y0.a(this.a)) {
                a(new com.mbridge.msdk.foundation.error.b(880032), str, i2, (CampaignEx) null);
                return;
            }
            try {
                com.mbridge.msdk.advanced.manager.d.b(this.a);
            } catch (Throwable th) {
                o0.b(z, th.getMessage());
            }
            o0.c(z, "load 开始准备请求参数");
            MBridgeIds mBridgeIds = new MBridgeIds(this.b, this.a);
            com.mbridge.msdk.advanced.request.f fVar = new com.mbridge.msdk.advanced.request.f();
            fVar.d(i2);
            fVar.c(this.v);
            fVar.a(this.u);
            fVar.b(this.m);
            fVar.a(this.l);
            com.mbridge.msdk.foundation.same.net.wrapper.e eVarB = com.mbridge.msdk.advanced.request.e.b(context, mBridgeIds, fVar);
            if (eVarB == null) {
                o0.c(z, "load 请求参数为空 load失败");
                a(new com.mbridge.msdk.foundation.error.b(880001), str, i2, (CampaignEx) null);
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                eVarB.a("token", str);
            }
            String strD = t0.d(this.a);
            if (!TextUtils.isEmpty(strD)) {
                eVarB.a("j", strD);
            }
            new com.mbridge.msdk.advanced.request.c(context).choiceV3OrV5BySetting(1, eVarB, a(str, i2), str, com.mbridge.msdk.foundation.same.c.a(this.c, 30000L));
        } catch (Exception e2) {
            o0.b(z, e2.getMessage());
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880020);
            bVar.a(e2);
            a(bVar, str, i2, (CampaignEx) null);
            f();
        }
    }

    private void b() {
        this.x.removeCallbacks(this.y);
    }

    private void b(CampaignEx campaignEx, int i2) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getGifUrl(), new j(campaignEx, i2));
    }

    @NonNull
    private com.mbridge.msdk.advanced.request.b a(String str, int i2) {
        g gVar = new g(i2, str, i2);
        gVar.a(str);
        gVar.setUnitId(this.a);
        gVar.setPlacementId(this.b);
        gVar.setAdType(298);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit, int i2, String str, String str2) throws Throwable {
        List<CampaignEx> listA = a(campaignUnit);
        if (listA != null && listA.size() > 0) {
            g();
            o0.c(z, "onload load成功 size:" + listA.size());
            CampaignEx campaignEx = listA.get(0);
            if (TextUtils.isEmpty(campaignEx.getAdZip()) && (TextUtils.isEmpty(campaignEx.getAdHtml()) || !campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
                campaignEx.setHasMBTplMark(false);
                campaignEx.setIsMraid(true);
            } else {
                campaignEx.setHasMBTplMark(true);
                campaignEx.setIsMraid(false);
            }
            j(campaignEx, i2);
            return;
        }
        o0.c(z, "onload load失败 返回的compaign没有可以用的");
        a(new com.mbridge.msdk.foundation.error.b(880033), str2, i2, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
    }

    private List<CampaignEx> a(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = campaignUnit.getAds().get(0);
        campaignEx.setCampaignUnitId(this.a);
        a(campaignEx);
        this.u = campaignUnit.getSessionId();
        if (campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getAdZip()) || !TextUtils.isEmpty(campaignEx.getAdHtml()))) {
            if (t0.c(campaignEx)) {
                campaignEx.setRtinsType(t0.c(this.e, campaignEx.getPackageName()) ? 1 : 2);
            }
            if (com.mbridge.msdk.foundation.same.c.b(this.e, campaignEx)) {
                arrayList.add(campaignEx);
            } else {
                t0.a(this.a, campaignEx, com.mbridge.msdk.foundation.same.a.x);
            }
            a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.e, cVar, new h(campaignEx, aVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        new Thread(new i(campaignEx)).start();
    }

    public void a(com.mbridge.msdk.advanced.middle.b bVar) {
        this.d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, String str, int i2, CampaignEx campaignEx) throws Throwable {
        if (this.p) {
            this.p = false;
            a(bVar, i2, str);
        } else {
            if (bVar != null) {
                bVar.a(campaignEx);
            }
            a(bVar, i2, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i2, String str) throws Throwable {
        CampaignEx campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f, this.b, this.a, str, this.j, true, true);
        if (campaignExA != null) {
            o0.b(z, "load failed cache ");
            j(campaignExA, i2);
        } else {
            a(bVar, i2, campaignExA);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i2, CampaignEx campaignEx) {
        if (this.q) {
            return;
        }
        b();
        if (bVar != null) {
            o0.b(z, "real failed: " + bVar.g());
        }
        this.q = true;
        com.mbridge.msdk.advanced.middle.b bVar2 = this.d;
        if (bVar2 != null) {
            bVar2.a(bVar, i2);
        }
    }

    private void a(CampaignEx campaignEx, int i2) {
        String str;
        this.t = new k(campaignEx, i2);
        int i3 = 0;
        if (campaignEx != null) {
            i3 = campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0;
            str = campaignEx.getendcard_url();
        } else {
            str = "";
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        cVar.f(i3);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, str, this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, CampaignEx campaignEx, int i2) throws Throwable {
        MBNativeAdvancedView mBNativeAdvancedView = this.f;
        if (mBNativeAdvancedView == null || mBNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        com.mbridge.msdk.advanced.report.a.b(this.a, campaignEx);
        com.mbridge.msdk.advanced.signal.b bVar = new com.mbridge.msdk.advanced.signal.b(this.f.getContext(), this.b, this.a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        bVar.a(arrayList);
        bVar.a(this.j);
        bVar.b(this.k);
        this.f.setAdvancedNativeSignalCommunicationImpl(bVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MBNativeAdvancedWebview advancedNativeWebview = this.f.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            a(campaignEx, "webview is null", i2);
            return;
        }
        if (advancedNativeWebview.isDestoryed()) {
            a(campaignEx, "webview is destroyed", i2);
            return;
        }
        advancedNativeWebview.setWebViewListener(new C0009b(campaignEx, i2, jCurrentTimeMillis));
        if (!advancedNativeWebview.isDestoryed()) {
            o0.b(z, "=======开始渲染: " + str);
            Handler handler = this.x;
            if (handler != null) {
                handler.post(new c(advancedNativeWebview, str));
                return;
            }
            return;
        }
        a(new com.mbridge.msdk.foundation.error.b(880031), this.n, i2, campaignEx);
        com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, this.a, "webview had destory", jCurrentTimeMillis, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, int i2) throws Throwable {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880009);
        bVar.c(str);
        a(bVar, this.n, i2, campaignEx);
        com.mbridge.msdk.advanced.report.a.a(2, str, this.a, campaignEx);
    }

    public String a(String str) {
        int iJ;
        if (this.i == null) {
            return "";
        }
        try {
            com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.a, this.i.getId() + this.i.getVideoUrlEncode() + this.i.getBidToken());
            if (aVarA == null || (iJ = aVarA.j()) != 5) {
                return str;
            }
            String strK = aVarA.k();
            if (!new File(strK).exists()) {
                return str;
            }
            o0.b(z, "本地已下载完 拿本地播放地址：" + strK + " state：" + iJ);
            return strK;
        } catch (Exception e2) {
            o0.b(z, e2.getMessage());
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, boolean z2, String str2) {
        try {
            com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
            mVar.e(2);
            mVar.j("m_download_end");
            if (campaignEx != null) {
                mVar.b(campaignEx.isMraid() ? com.mbridge.msdk.foundation.entity.m.N : com.mbridge.msdk.foundation.entity.m.O);
                mVar.o(campaignEx.getRequestIdNotice());
            }
            mVar.b("url", str);
            mVar.b("scenes", "1");
            if (z2) {
                mVar.d(1);
            } else {
                mVar.d(3);
                mVar.m(str2);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, campaignEx);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b(z, e2.getMessage());
            }
        }
    }
}
