package com.mbridge.msdk.reward.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.aq;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.video.bt.module.MBridgeBTLayout;
import com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.FyberDiscovery;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    private static ConcurrentHashMap<String, f> g;
    private final m a;
    private boolean b;
    private final String c;
    private final String d;
    private final String e;
    private volatile List<WindVaneWebView> f;

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public class a implements Runnable {
        public final /* synthetic */ CopyOnWriteArrayList a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;
        public final /* synthetic */ int d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ n h;

        public a(CopyOnWriteArrayList copyOnWriteArrayList, Context context, String str, int i, String str2, String str3, String str4, n nVar) {
            this.a = copyOnWriteArrayList;
            this.b = context;
            this.c = str;
            this.d = i;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.h = nVar;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02d2 */
        /* JADX WARN: Code duplicated, block: B:129:0x0371 */
        /* JADX WARN: Code duplicated, block: B:137:0x0389 */
        /* JADX WARN: Code duplicated, block: B:157:0x0272 */
        /* JADX WARN: Code duplicated, block: B:161:0x0219 */
        /* JADX WARN: Code duplicated, block: B:185:0x02a6 */
        /* JADX WARN: Code duplicated, block: B:51:0x0177 */
        /* JADX WARN: Code duplicated, block: B:65:0x01ce */
        /* JADX WARN: Code duplicated, block: B:68:0x01e9 */
        @Override // java.lang.Runnable
        public void run() {
            String str;
            Iterator it;
            String str2;
            String str3;
            CharSequence charSequence;
            String str4;
            boolean zIsDynamicView;
            String iconUrl;
            String imageUrl;
            String strC;
            CampaignEx campaignEx;
            List<CampaignEx.c.a> listA;
            List list;
            Exception e;
            int i;
            Exception e2;
            String str5;
            Exception e3;
            String str6 = "_";
            CopyOnWriteArrayList copyOnWriteArrayList = this.a;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return;
            }
            try {
                ResDownloadCheckManager.getInstance().setCampaignList(this.a);
                com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.b, this.c, this.a, this.d, new k(b.this.a, this.e, this.c, this.f, this.g));
                com.mbridge.msdk.videocommon.download.b.getInstance().load(this.c);
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardCampaignsResourceManager", e4.getLocalizedMessage());
                }
            }
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                CampaignEx campaignEx2 = (CampaignEx) it2.next();
                if (campaignEx2 != null) {
                    try {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 106;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", this.c);
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, this.e);
                        bundle.putString("request_id", this.f);
                        bundle.putString("key", this.c + str6 + this.f + str6 + campaignEx2.getSecondRequestIndex());
                        messageObtain.setData(bundle);
                        b.this.a.sendMessage(messageObtain);
                    } catch (Exception unused) {
                    }
                    CampaignEx.c rewardTemplateMode = campaignEx2.getRewardTemplateMode();
                    if (rewardTemplateMode != null) {
                        String strE = rewardTemplateMode.e();
                        int iF = rewardTemplateMode.f();
                        if (campaignEx2.isDynamicView() && t0.a("dyview", strE)) {
                            b.this.a(1, campaignEx2, iF + "", strE);
                            str = str6;
                            it = it2;
                            str2 = "dyview";
                            str3 = "";
                            charSequence = ".zip";
                        } else if (TextUtils.isEmpty(strE) || strE.contains("cmpt=1")) {
                            str = str6;
                            it = it2;
                            str2 = "dyview";
                            str3 = "";
                            charSequence = ".zip";
                        } else {
                            com.mbridge.msdk.foundation.same.report.metrics.c cVarA = b.this.a(campaignEx2, 2);
                            if (strE.contains(".zip")) {
                                try {
                                    str = str6;
                                    try {
                                        try {
                                            it = it2;
                                            str5 = "";
                                            str2 = "dyview";
                                            charSequence = ".zip";
                                            try {
                                                H5DownLoadManager.getInstance().downloadH5Res(cVarA, strE, new l(this.b, this.e, this.c, this.f, campaignEx2, 859, b.this.a, this.h, this.a));
                                            } catch (Exception e5) {
                                                e2 = e5;
                                                if (MBridgeConstans.DEBUG) {
                                                    o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e2 = e6;
                                            it = it2;
                                            str2 = "dyview";
                                            charSequence = ".zip";
                                            str5 = "";
                                        }
                                    } catch (Exception e7) {
                                        e2 = e7;
                                        it = it2;
                                        str2 = "dyview";
                                        str5 = "";
                                        charSequence = ".zip";
                                        if (MBridgeConstans.DEBUG) {
                                            o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                                        }
                                        str3 = str5;
                                        str4 = campaignEx2.getendcard_url();
                                        zIsDynamicView = campaignEx2.isDynamicView();
                                        boolean zL = t0.l(str4);
                                        if (!TextUtils.isEmpty(str4)) {
                                            if (zIsDynamicView) {
                                                b.this.a(this.b, this.e, this.c, this.f, campaignEx2, str4, this.h, (CopyOnWriteArrayList<CampaignEx>) this.a);
                                            } else if (t0.a(str2, str4)) {
                                                try {
                                                    i = Integer.parseInt(z0.a(str4, "ecid"));
                                                } catch (Throwable th) {
                                                    o0.b("RewardCampaignsResourceManager", th.getMessage());
                                                    i = 404;
                                                }
                                                b.this.a(2, campaignEx2, i + str3, str4);
                                            }
                                        }
                                        if (!TextUtils.isEmpty(campaignEx2.getEndScreenUrl())) {
                                            H5DownLoadManager.getInstance().download(b.this.a(campaignEx2, 6), campaignEx2.getEndScreenUrl());
                                        }
                                        iconUrl = campaignEx2.getIconUrl();
                                        if (!TextUtils.isEmpty(iconUrl)) {
                                            try {
                                                com.mbridge.msdk.foundation.same.image.b.a(this.b).a(iconUrl, new j(b.this.a, 0, this.e, this.c, this.f, campaignEx2));
                                            } catch (Exception e8) {
                                                if (MBridgeConstans.DEBUG) {
                                                    o0.b("RewardCampaignsResourceManager", e8.getLocalizedMessage());
                                                }
                                            }
                                        }
                                        imageUrl = campaignEx2.getImageUrl();
                                        if (!TextUtils.isEmpty(imageUrl)) {
                                            try {
                                                com.mbridge.msdk.foundation.same.image.b.a(this.b).a(imageUrl, new j(b.this.a, 0, this.e, this.c, this.f, campaignEx2));
                                            } catch (Exception e9) {
                                                if (MBridgeConstans.DEBUG) {
                                                    o0.b("RewardCampaignsResourceManager", e9.getLocalizedMessage());
                                                }
                                            }
                                        }
                                        if (rewardTemplateMode != null) {
                                            strC = rewardTemplateMode.c();
                                            if (TextUtils.isEmpty(strC)) {
                                                campaignEx = campaignEx2;
                                            } else {
                                                campaignEx = campaignEx2;
                                            }
                                            listA = rewardTemplateMode.a();
                                            if (listA != null) {
                                                for (CampaignEx.c.a aVar : listA) {
                                                    if (aVar == null) {
                                                    }
                                                }
                                            }
                                        }
                                        str6 = str;
                                        it2 = it;
                                    }
                                } catch (Exception e10) {
                                    e2 = e10;
                                    str = str6;
                                }
                                str3 = str5;
                            } else {
                                str = str6;
                                it = it2;
                                str2 = "dyview";
                                charSequence = ".zip";
                                o0.a("RewardCampaignsResourceManager", "开始下载 html 类型的 template");
                                try {
                                    str3 = "";
                                    try {
                                        H5DownLoadManager.getInstance().downloadH5Res(cVarA, strE, new i(859, this.e, this.c, this.f, campaignEx2, this.h, b.this.a, this.a));
                                    } catch (Exception e11) {
                                        e3 = e11;
                                        if (MBridgeConstans.DEBUG) {
                                            o0.b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                                        }
                                    }
                                } catch (Exception e12) {
                                    e3 = e12;
                                    str3 = "";
                                }
                            }
                        }
                    } else {
                        str = str6;
                        it = it2;
                        str2 = "dyview";
                        str3 = "";
                        charSequence = ".zip";
                    }
                    str4 = campaignEx2.getendcard_url();
                    zIsDynamicView = campaignEx2.isDynamicView();
                    boolean zL2 = t0.l(str4);
                    if (!TextUtils.isEmpty(str4)) {
                        if (zIsDynamicView || zL2) {
                            b.this.a(this.b, this.e, this.c, this.f, campaignEx2, str4, this.h, (CopyOnWriteArrayList<CampaignEx>) this.a);
                        } else if (t0.a(str2, str4)) {
                            try {
                                i = Integer.parseInt(z0.a(str4, "ecid"));
                            } catch (Throwable th2) {
                                o0.b("RewardCampaignsResourceManager", th2.getMessage());
                                i = 404;
                            }
                            b.this.a(2, campaignEx2, i + str3, str4);
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx2.getEndScreenUrl()) && !campaignEx2.isDynamicView()) {
                        H5DownLoadManager.getInstance().download(b.this.a(campaignEx2, 6), campaignEx2.getEndScreenUrl());
                    }
                    iconUrl = campaignEx2.getIconUrl();
                    if (!TextUtils.isEmpty(iconUrl)) {
                        try {
                            com.mbridge.msdk.foundation.same.image.b.a(this.b).a(iconUrl, new j(b.this.a, 0, this.e, this.c, this.f, campaignEx2));
                        } catch (Exception e13) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b("RewardCampaignsResourceManager", e13.getLocalizedMessage());
                            }
                        }
                    }
                    imageUrl = campaignEx2.getImageUrl();
                    if (!TextUtils.isEmpty(imageUrl)) {
                        try {
                            com.mbridge.msdk.foundation.same.image.b.a(this.b).a(imageUrl, new j(b.this.a, 0, this.e, this.c, this.f, campaignEx2));
                        } catch (Exception e14) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b("RewardCampaignsResourceManager", e14.getLocalizedMessage());
                            }
                        }
                    }
                    if (rewardTemplateMode != null) {
                        strC = rewardTemplateMode.c();
                        if (TextUtils.isEmpty(strC) || campaignEx2.isDynamicView()) {
                            campaignEx = campaignEx2;
                        } else {
                            int i2 = campaignEx2.getAabEntity() != null ? campaignEx2.getAabEntity().h3c : 0;
                            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c(true);
                            cVar.f(i2);
                            if (strC.contains(charSequence)) {
                                o0.a("RewardCampaignsResourceManager", "开始下载 zip 类型的 pause");
                                try {
                                    campaignEx = campaignEx2;
                                    try {
                                        H5DownLoadManager.getInstance().downloadH5Res(cVar, strC, new l(this.b, this.e, this.c, this.f, campaignEx2, 313, b.this.a, this.h, this.a));
                                    } catch (Exception e15) {
                                        e = e15;
                                        if (MBridgeConstans.DEBUG) {
                                            o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                                        }
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    campaignEx = campaignEx2;
                                }
                            } else {
                                campaignEx = campaignEx2;
                                try {
                                    H5DownLoadManager.getInstance().downloadH5Res(cVar, strC, new i(313, this.e, this.c, this.f, campaignEx, this.h, b.this.a, this.a));
                                } catch (Exception e17) {
                                    if (MBridgeConstans.DEBUG) {
                                        o0.b("RewardCampaignsResourceManager", e17.getLocalizedMessage());
                                    }
                                }
                            }
                        }
                        listA = rewardTemplateMode.a();
                        if (listA != null && listA.size() > 0) {
                            while (r2.hasNext()) {
                                if (aVar == null && (list = aVar.a) != null && list.size() > 0) {
                                    for (String str7 : aVar.a) {
                                        if (!TextUtils.isEmpty(str7)) {
                                            try {
                                                com.mbridge.msdk.foundation.same.image.b.a(this.b).a(str7, new j(b.this.a, 1, this.e, this.c, this.f, campaignEx));
                                            } catch (Exception e18) {
                                                if (MBridgeConstans.DEBUG) {
                                                    o0.b("RewardCampaignsResourceManager", e18.getLocalizedMessage());
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    str6 = str;
                    it2 = it;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public class C0011b implements x.c {
        public final /* synthetic */ int a;
        public final /* synthetic */ CampaignEx b;

        public void a(String str, String str2, String str3, String str4, boolean z) {
            if (z) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                int i = this.a;
                if (i == 0) {
                    mVar.e(1);
                    mVar.d(1);
                    mVar.j("m_download_end");
                } else if (i == 1) {
                    mVar.e(2);
                    mVar.d(1);
                    mVar.j("m_download_end");
                } else if (i == 2) {
                    mVar.e(3);
                    mVar.d(1);
                    mVar.j("m_download_end");
                    mVar.b(this.b.isMraid() ? com.mbridge.msdk.foundation.entity.m.N : com.mbridge.msdk.foundation.entity.m.O);
                    mVar.f("1");
                }
                mVar.o(this.b.getRequestIdNotice());
                mVar.b(FyberDiscovery.d, str);
                mVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, this.b);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardCampaignsResourceManager", e.getMessage());
                }
            }
        }

        public C0011b(int i, CampaignEx campaignEx) {
            this.a = i;
            this.b = campaignEx;
        }

        public void a(String str, DownloadError downloadError) {
            String message = "";
            try {
                if (downloadError != null && downloadError.getException() != null) {
                    message = downloadError.getException().getMessage();
                }
                com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                int i = this.a;
                if (i == 0) {
                    mVar.e(1);
                    mVar.d(3);
                    mVar.j("m_download_end");
                } else if (i == 1) {
                    mVar.e(2);
                    mVar.d(3);
                    mVar.j("m_download_end");
                } else if (i == 2) {
                    mVar.e(3);
                    mVar.d(3);
                    mVar.j("m_download_end");
                    mVar.b(this.b.isMraid() ? com.mbridge.msdk.foundation.entity.m.N : com.mbridge.msdk.foundation.entity.m.O);
                    mVar.f("1");
                }
                b.b(mVar, this.b);
                mVar.o(this.b.getRequestIdNotice());
                mVar.m(message);
                mVar.b("scenes", "1");
                mVar.b(FyberDiscovery.d, str);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, this.b);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public class c implements H5DownLoadManager.ZipDownloadListener {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ CampaignEx d;
        public final /* synthetic */ n e;
        public final /* synthetic */ Context f;

        public c(String str, String str2, String str3, CampaignEx campaignEx, n nVar, Context context) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = campaignEx;
            this.e = nVar;
            this.f = context;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x013a */
        public void onFailed(String str, String str2) {
            Exception e;
            Exception exc;
            String str3;
            Exception e2;
            String str4 = "";
            String str5 = "unit_id";
            String str6 = "RewardCampaignsResourceManager";
            String str7 = "_";
            try {
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 205;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.a);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                bundle.putString("request_id", this.c);
                bundle.putString(FyberDiscovery.d, str2);
                bundle.putString("key", this.a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
                bundle.putString("message", str);
                messageObtain.setData(bundle);
                b.this.a.sendMessage(messageObtain);
                if (this.e != null) {
                    try {
                        try {
                            this.e.a(str2, this.c, b.b(880005, new MBridgeIds(this.b, this.a, this.c), "", null, null));
                        } catch (Exception e3) {
                            e2 = e3;
                            try {
                                o0.b("RewardCampaignsResourceManager", e2.getMessage());
                            } catch (Exception e4) {
                                exc = e4;
                                str7 = "_";
                                str6 = "RewardCampaignsResourceManager";
                                str4 = "";
                                str5 = "unit_id";
                                ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = 105;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(str5, this.a);
                                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                                bundle2.putString("request_id", this.c);
                                StringBuilder sb = new StringBuilder();
                                sb.append(this.a);
                                String str8 = str7;
                                sb.append(str8);
                                sb.append(this.c);
                                sb.append(str8);
                                sb.append(this.d.getSecondRequestIndex());
                                bundle2.putString("key", sb.toString());
                                bundle2.putString(FyberDiscovery.d, str2);
                                bundle2.putString("message", exc.getMessage());
                                messageObtain2.setData(bundle2);
                                b.this.a.sendMessage(messageObtain2);
                                if (this.e != null) {
                                    try {
                                        this.e.a(str2, this.c, b.b(880005, new MBridgeIds(this.b, this.a, this.c), str4, exc, null));
                                    } catch (Exception e5) {
                                        str3 = str6;
                                        o0.b(str3, e5.getMessage());
                                        o0.b(str3, exc.getLocalizedMessage());
                                    }
                                }
                                str3 = str6;
                                o0.b(str3, exc.getLocalizedMessage());
                            }
                        }
                    } catch (Exception e6) {
                        e2 = e6;
                    }
                }
                try {
                    b.this.a(this.f, 3, this.d, str2, str, this.a, "");
                } catch (Exception e7) {
                    e = e7;
                    exc = e;
                    ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
                    Message messageObtain3 = Message.obtain();
                    messageObtain3.what = 105;
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(str5, this.a);
                    bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                    bundle3.putString("request_id", this.c);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.a);
                    String str9 = str7;
                    sb2.append(str9);
                    sb2.append(this.c);
                    sb2.append(str9);
                    sb2.append(this.d.getSecondRequestIndex());
                    bundle3.putString("key", sb2.toString());
                    bundle3.putString(FyberDiscovery.d, str2);
                    bundle3.putString("message", exc.getMessage());
                    messageObtain3.setData(bundle3);
                    b.this.a.sendMessage(messageObtain3);
                    if (this.e != null) {
                        try {
                            this.e.a(str2, this.c, b.b(880005, new MBridgeIds(this.b, this.a, this.c), str4, exc, null));
                        } catch (Exception e8) {
                            str3 = str6;
                            o0.b(str3, e8.getMessage());
                            o0.b(str3, exc.getLocalizedMessage());
                        }
                    }
                    str3 = str6;
                    o0.b(str3, exc.getLocalizedMessage());
                }
            } catch (Exception e9) {
                e = e9;
            }
        }

        public void onSuccess(String str, String str2, boolean z) {
            Exception e;
            String str3;
            try {
                o0.a("RewardCampaignsResourceManager", "zip btl template download success");
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.a);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                bundle.putString("request_id", this.c);
                bundle.putString("key", this.a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
                bundle.putString(FyberDiscovery.d, str);
                messageObtain.setData(bundle);
                b.this.a.sendMessage(messageObtain);
                n nVar = this.e;
                if (nVar != null) {
                    nVar.a(this.b, this.a, this.c, str);
                }
                if (z) {
                    return;
                }
                try {
                    b.this.a(this.f, 1, this.d, str, "", this.a, str2);
                    return;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
            }
            Exception exc = e;
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 205;
            Bundle bundle2 = new Bundle();
            bundle2.putString("unit_id", this.a);
            bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.b);
            bundle2.putString("request_id", this.c);
            bundle2.putString("key", this.a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
            bundle2.putString(FyberDiscovery.d, str);
            messageObtain2.setData(bundle2);
            b.this.a.sendMessage(messageObtain2);
            if (this.e != null) {
                try {
                    this.e.a(str, this.c, b.b(880005, new MBridgeIds(this.b, this.a, this.c), "", exc, null));
                } catch (Exception e4) {
                    str3 = "RewardCampaignsResourceManager";
                    o0.b(str3, e4.getMessage());
                }
            }
            str3 = "RewardCampaignsResourceManager";
            b.this.a(this.f, 3, this.d, str, exc.getLocalizedMessage(), this.a, str2);
            if (MBridgeConstans.DEBUG) {
                o0.b(str3, exc.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public class d implements Runnable {
        public final /* synthetic */ CampaignEx a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;

        public d(CampaignEx campaignEx, Context context, int i, String str, String str2, String str3, String str4) {
            this.a = campaignEx;
            this.b = context;
            this.c = i;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null || this.b == null) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                mVar.j("m_download_end");
                Context context = this.b;
                if (context != null) {
                    mVar.c(k0.s(context.getApplicationContext()));
                }
                mVar.d(this.c);
                CampaignEx campaignEx = this.a;
                if (campaignEx != null) {
                    mVar.b(campaignEx.getId());
                    mVar.n(this.a.getRequestId());
                    mVar.k(this.a.getCurrentLocalRid());
                    mVar.o(this.a.getRequestIdNotice());
                }
                mVar.b(FyberDiscovery.d, this.d);
                mVar.t(this.d);
                mVar.m(this.e);
                mVar.u(this.f);
                if (!TextUtils.isEmpty(this.g)) {
                    mVar.q(this.g);
                }
                mVar.e(1);
                mVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, this.a);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public class e implements Runnable {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ WindVaneWebView b;
        public final /* synthetic */ CampaignEx c;
        public final /* synthetic */ CopyOnWriteArrayList d;
        public final /* synthetic */ String e;
        public final /* synthetic */ com.mbridge.msdk.videocommon.setting.c f;
        public final /* synthetic */ String g;

        public e(boolean z, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, com.mbridge.msdk.videocommon.setting.c cVar, String str2) {
            this.a = z;
            this.b = windVaneWebView;
            this.c = campaignEx;
            this.d = copyOnWriteArrayList;
            this.e = str;
            this.f = cVar;
            this.g = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.a, this.b, this.c.getRewardTemplateMode().e(), 0, this.c, (CopyOnWriteArrayList<CampaignEx>) this.d, H5DownLoadManager.getInstance().getH5ResAddress(this.c.getRewardTemplateMode().e()), this.e, this.f, this.g, b.this.b);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public interface h {
        void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar);
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static final class i implements H5DownLoadManager.IH5SourceDownloadListener {
        private int b;
        private final String c;
        private final String d;
        private final String e;
        private CampaignEx f;
        private n g;
        private Handler h;
        private CopyOnWriteArrayList<CampaignEx> i;
        private boolean a = false;
        private final long j = System.currentTimeMillis();

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ long b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;

            public a(int i, long j, String str, String str2, String str3) {
                this.a = i;
                this.b = j;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.this.f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("m_download_end", this.a, this.b + "", this.c, i.this.f.getId(), i.this.d, this.d, "2");
                    mVar.n(i.this.f.getRequestId());
                    mVar.k(i.this.f.getCurrentLocalRid());
                    mVar.o(i.this.f.getRequestIdNotice());
                    mVar.b(i.this.f.getId());
                    mVar.a(i.this.f.getAdSpaceT());
                    mVar.b("scenes", "1");
                    mVar.b(FyberDiscovery.d, this.c);
                    if (i.this.f.getAdType() == 287) {
                        mVar.a("3");
                    } else if (i.this.f.getAdType() == 94) {
                        mVar.a("1");
                    }
                    if (!TextUtils.isEmpty(this.e)) {
                        mVar.q(this.e);
                    }
                    b.b(mVar, i.this.f);
                    com.mbridge.msdk.foundation.same.report.g.a(mVar, i.this.d, i.this.f);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                }
            }
        }

        public void a(boolean z) {
            this.a = z;
        }

        public i(int i, String str, String str2, String str3, CampaignEx campaignEx, n nVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.b = i;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = nVar;
            this.h = handler;
            this.i = copyOnWriteArrayList;
        }

        private void a(int i, long j, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i, j, str, str2, str3));
        }

        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            int i = this.b;
            if (i != 313) {
                if (i != 497) {
                    if (i == 859) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 205;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", this.d);
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                        bundle.putString("request_id", this.e);
                        bundle.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                        bundle.putString("message", str2);
                        messageObtain.setData(bundle);
                        this.h.sendMessage(messageObtain);
                        if (this.g != null) {
                            try {
                                this.g.a(str, this.e, b.b(880006, new MBridgeIds(this.c, this.d, this.e), str2, null, null));
                                return;
                            } catch (Exception e) {
                                o0.b("RewardCampaignsResourceManager", e.getMessage());
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle2.putString("request_id", this.e);
                bundle2.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString(FyberDiscovery.d, str);
                bundle2.putString("message", str2);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.a) {
                    a(3, System.currentTimeMillis() - this.j, str, "url download failed", "");
                    return;
                }
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 201;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle3.putString("request_id", this.e);
            bundle3.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            bundle3.putString(FyberDiscovery.d, str);
            bundle3.putString("message", str2);
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
        }

        public void onSuccess(String str, String str2, boolean z) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            int i = this.b;
            if (i != 313) {
                if (i != 497) {
                    if (i == 859) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 105;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", this.d);
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                        bundle.putString("request_id", this.e);
                        bundle.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                        messageObtain.setData(bundle);
                        this.h.sendMessage(messageObtain);
                        n nVar = this.g;
                        if (nVar != null) {
                            nVar.a(this.c, this.d, this.e, str);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle2.putString("request_id", this.e);
                bundle2.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString(FyberDiscovery.d, str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.a) {
                    a(1, System.currentTimeMillis() - this.j, str, "", str2);
                    return;
                }
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 101;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle3.putString("request_id", this.e);
            bundle3.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            bundle3.putString(FyberDiscovery.d, str);
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static final class j implements com.mbridge.msdk.foundation.same.image.c {
        private Handler a;
        private int b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        public class a implements Runnable {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.this.f != null) {
                    try {
                        com.mbridge.msdk.foundation.db.n nVarA = com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                        o0.a("RewardCampaignsResourceManager", "campaign is null");
                        com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                        mVar.j("2000044");
                        mVar.c(k0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
                        mVar.b(j.this.f.getId());
                        mVar.i(j.this.f.getImageUrl());
                        mVar.n(j.this.f.getRequestId());
                        mVar.k(j.this.f.getCurrentLocalRid());
                        mVar.o(j.this.f.getRequestIdNotice());
                        mVar.u(j.this.c);
                        mVar.m(this.a);
                        mVar.b("scenes", "1");
                        nVarA.a(mVar);
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        public j(Handler handler, int i, String str, String str2, String str3, CampaignEx campaignEx) {
            this.a = handler;
            this.b = i;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            int i;
            Message messageObtain = Message.obtain();
            if (this.b == 0) {
                i = 202;
            } else {
                i = 204;
            }
            messageObtain.what = i;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString("request_id", this.e);
            bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
            a aVar = new a(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
            } else {
                aVar.run();
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            int i;
            ResDownloadCheckManager.getInstance().setImageDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            if (this.b == 0) {
                i = 102;
            } else {
                i = 104;
            }
            messageObtain.what = i;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString("request_id", this.e);
            bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static final class l implements H5DownLoadManager.ZipDownloadListener {
        private Context b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;
        private int g;
        private Handler h;
        private n i;
        private CopyOnWriteArrayList<CampaignEx> j;
        private boolean a = false;
        private long k = System.currentTimeMillis();

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;

            public a(int i, String str, String str2, String str3) {
                this.a = i;
                this.b = str;
                this.c = str2;
                this.d = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f == null || l.this.b == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                    mVar.j("m_download_end");
                    if (l.this.b != null) {
                        mVar.c(k0.s(l.this.b.getApplicationContext()));
                    }
                    mVar.d(this.a);
                    if (l.this.f != null) {
                        mVar.b(l.this.f.getId());
                        mVar.n(l.this.f.getRequestId());
                        mVar.k(l.this.f.getCurrentLocalRid());
                        mVar.o(l.this.f.getRequestIdNotice());
                    }
                    mVar.t(this.b);
                    mVar.m(this.c);
                    mVar.u(l.this.c);
                    if (!TextUtils.isEmpty(this.d)) {
                        mVar.q(this.d);
                    }
                    mVar.e(2);
                    mVar.b("scenes", "1");
                    mVar.b(FyberDiscovery.d, this.b);
                    b.b(mVar, l.this.f);
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, l.this.f);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$l$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        public class RunnableC0012b implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ long b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;

            public RunnableC0012b(int i, long j, String str, String str2, String str3) {
                this.a = i;
                this.b = j;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("m_download_end", this.a, this.b + "", this.c, l.this.f.getId(), l.this.c, this.d, "1");
                    mVar.n(l.this.f.getRequestId());
                    mVar.k(l.this.f.getCurrentLocalRid());
                    mVar.o(l.this.f.getRequestIdNotice());
                    mVar.b(l.this.f.getId());
                    mVar.a(l.this.f.getAdSpaceT());
                    mVar.q(this.e);
                    mVar.b("scenes", "1");
                    if (l.this.f.getAdType() == 287) {
                        mVar.a("3");
                    } else if (l.this.f.getAdType() == 94) {
                        mVar.a("1");
                    }
                    mVar.b(FyberDiscovery.d, this.c);
                    mVar.e(3);
                    b.b(mVar, l.this.f);
                    com.mbridge.msdk.foundation.same.report.g.a(mVar, l.this.c, l.this.f);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                }
            }
        }

        public void onSuccess(String str, String str2, boolean z) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            int i = this.g;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle.putString("request_id", this.e);
                bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString(FyberDiscovery.d, str);
                messageObtain.setData(bundle);
                this.h.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle2.putString("request_id", this.e);
                bundle2.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString(FyberDiscovery.d, str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.a) {
                    a(1, jCurrentTimeMillis, str, "", str2);
                    return;
                }
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 103;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle3.putString("request_id", this.e);
            bundle3.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
            n nVar = this.i;
            if (nVar != null) {
                nVar.a(this.d, this.c, this.e, str);
            }
            if (z) {
                return;
            }
            a(1, str, "", str2);
        }

        public void a(boolean z) {
            this.a = z;
        }

        public l(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i, Handler handler, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.b = context;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = i;
            this.h = handler;
            this.i = nVar;
            this.j = copyOnWriteArrayList;
        }

        private void a(int i, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i, str, str2, str3));
        }

        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            int i = this.g;
            if (i != 313) {
                if (i != 497) {
                    if (i == 859) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 203;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", this.c);
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                        bundle.putString("request_id", this.e);
                        bundle.putString(FyberDiscovery.d, str2);
                        bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                        bundle.putString("message", str);
                        messageObtain.setData(bundle);
                        this.h.sendMessage(messageObtain);
                        if (this.i != null) {
                            try {
                                this.i.a(str2, this.e, b.b(880006, new MBridgeIds(this.d, this.c, this.e), "", null, null));
                            } catch (Exception e) {
                                o0.b("RewardCampaignsResourceManager", e.getMessage());
                            }
                        }
                        a(3, str2, str, "");
                        return;
                    }
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle2.putString("request_id", this.e);
                bundle2.putString(FyberDiscovery.d, str2);
                bundle2.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("message", str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.a) {
                    a(3, jCurrentTimeMillis, str2, "zip download failed", "");
                    return;
                }
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 101;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle3.putString("request_id", this.e);
            bundle3.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            bundle3.putString(FyberDiscovery.d, str2);
            bundle3.putString("message", str);
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
        }

        private void a(int i, long j, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new RunnableC0012b(i, j, str, str2, str3));
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static final class m extends Handler {
        private Context a;
        private ConcurrentHashMap<String, h> b;
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> c;

        public void a(String str, h hVar) {
            this.b.put(str, hVar);
        }

        /* JADX WARN: Code duplicated, block: B:185:0x03b7 */
        /* JADX WARN: Code duplicated, block: B:190:0x03f7 */
        /* JADX WARN: Code duplicated, block: B:191:0x0400 */
        /* JADX WARN: Code duplicated, block: B:198:0x0416 */
        /* JADX WARN: Code duplicated, block: B:200:0x041a */
        /* JADX WARN: Code duplicated, block: B:202:0x041e */
        /* JADX WARN: Code duplicated, block: B:208:0x0432 */
        /* JADX WARN: Code duplicated, block: B:211:0x0441 */
        /* JADX WARN: Code duplicated, block: B:214:0x0450 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v27 */
        /* JADX WARN: Type inference failed for: r10v31, types: [boolean] */
        /* JADX WARN: Type inference failed for: r10v32 */
        /* JADX WARN: Type inference failed for: r10v33 */
        /* JADX WARN: Type inference failed for: r10v37 */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v6, types: [com.mbridge.msdk.foundation.entity.CampaignEx] */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r14v13 */
        /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r14v6 */
        /* JADX WARN: Type inference failed for: r14v8 */
        /* JADX WARN: Type inference failed for: r14v9 */
        /* JADX WARN: Type inference failed for: r15v10 */
        /* JADX WARN: Type inference failed for: r15v12 */
        /* JADX WARN: Type inference failed for: r15v13 */
        /* JADX WARN: Type inference failed for: r15v2, types: [int] */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Type inference failed for: r15v9 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v9 */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v23 */
        /* JADX WARN: Type inference failed for: r9v24 */
        /* JADX WARN: Type inference failed for: r9v25 */
        /* JADX WARN: Type inference failed for: r9v44 */
        /* JADX WARN: Type inference failed for: r9v45 */
        /* JADX WARN: Type inference failed for: r9v46 */
        /* JADX WARN: Type inference failed for: r9v47, types: [int] */
        /* JADX WARN: Type inference failed for: r9v49 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v50 */
        /* JADX WARN: Type inference failed for: r9v51 */
        /* JADX WARN: Type inference failed for: r9v52 */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Type inference failed for: r9v8, types: [int] */
        /* JADX WARN: Type inference failed for: r9v9 */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Exception e;
            boolean zA;
            Exception e2;
            ?? A;
            ?? r15;
            com.mbridge.msdk.videocommon.download.b bVar;
            String str;
            boolean z;
            int i;
            boolean z2;
            int i2;
            Bundle data = message.getData();
            String string = data.getString(MBridgeConstans.PLACEMENT_ID);
            String string2 = data.getString("unit_id");
            String string3 = data.getString("request_id");
            String string4 = data.getString("key");
            f fVar = (f) b.g.get(string4);
            h hVar = this.b.get(string4);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.c.get(string4);
            int i3 = message.what;
            switch (i3) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                    break;
                default:
                    switch (i3) {
                        case 200:
                        case 201:
                        case 203:
                        case 205:
                            ?? C = "RewardCampaignsResourceManager";
                            if (fVar != null && hVar != null) {
                                String string5 = data.getString("message");
                                if (string5 == null) {
                                    string5 = "";
                                }
                                C = b.c(message.what);
                                ?? r14 = "resource download failed " + b.d(message.what) + " " + string5;
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = fVar.h;
                                CampaignEx campaignEx = (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) ? null : fVar.h.get(0);
                                try {
                                    try {
                                        if (fVar.a) {
                                            try {
                                                if (fVar.i != null) {
                                                    if (fVar.c != 1) {
                                                        try {
                                                            String string6 = data.getString(FyberDiscovery.d);
                                                            int i4 = message.what;
                                                            try {
                                                                if (i4 == 200) {
                                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                                        o0.c(C, "Is TPL but  video download fail but hit ignoreCheckRule");
                                                                    } else {
                                                                        for (int i5 = 0; i5 < fVar.i.size(); i5++) {
                                                                            if (fVar.i.get(i5).getVideoUrlEncode().equals(string6)) {
                                                                                fVar.i.remove(i5);
                                                                            }
                                                                        }
                                                                        b.g.remove(string4);
                                                                        b.g.put(string4, fVar);
                                                                    }
                                                                } else if (i4 == 201) {
                                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                        o0.c(C, "Is TPL but download endcard fail but hit ignoreCheckRule");
                                                                    } else {
                                                                        for (int i6 = 0; i6 < fVar.i.size(); i6++) {
                                                                            CampaignEx campaignEx2 = fVar.i.get(i6);
                                                                            if (campaignEx2.getRewardTemplateMode() != null && campaignEx2.getRewardTemplateMode().c().equals(string6)) {
                                                                                fVar.i.remove(i6);
                                                                            }
                                                                            if (!TextUtils.isEmpty(campaignEx2.getendcard_url()) && campaignEx2.getendcard_url().equals(string6)) {
                                                                                fVar.i.remove(i6);
                                                                            }
                                                                        }
                                                                        b.g.remove(string4);
                                                                        b.g.put(string4, fVar);
                                                                    }
                                                                } else if (i4 == 203) {
                                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                        o0.c(C, "Is TPL but download template fail but hit ignoreCheckRule");
                                                                    } else {
                                                                        for (int i7 = 0; i7 < fVar.i.size(); i7++) {
                                                                            CampaignEx campaignEx3 = fVar.i.get(i7);
                                                                            if (campaignEx3.getRewardTemplateMode() != null && campaignEx3.getRewardTemplateMode().e().equals(string6)) {
                                                                                fVar.i.remove(i7);
                                                                            }
                                                                        }
                                                                        b.g.remove(string4);
                                                                        b.g.put(string4, fVar);
                                                                    }
                                                                } else if (i4 == 205) {
                                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                        o0.c(C, "Is TPL but download BTL Template fail but hit ignoreCheckRule");
                                                                    } else {
                                                                        fVar.i.clear();
                                                                        b.g.remove(string4);
                                                                        b.g.put(string4, fVar);
                                                                    }
                                                                }
                                                                try {
                                                                    if (com.mbridge.msdk.videocommon.download.b.getInstance().a(94, fVar.e, fVar.b, fVar.d, fVar.a, fVar.c, copyOnWriteArrayList)) {
                                                                        try {
                                                                            hVar.a(string, string2, string3, fVar.h);
                                                                            this.b.remove(string4);
                                                                            b.g.remove(string4);
                                                                            this.c.remove(string4);
                                                                        } catch (Exception e3) {
                                                                            e2 = e3;
                                                                            r14 = r14;
                                                                            C = C;
                                                                        }
                                                                    } else if (fVar.i.size() == 0) {
                                                                        ?? r16 = r14;
                                                                        ?? r9 = C;
                                                                        r14 = 0;
                                                                        hVar.a(fVar.h, b.b(r9 == true ? 1 : 0, new MBridgeIds(string, string2, string3), r16, null, null));
                                                                        this.b.remove(string4);
                                                                        b.g.remove(string4);
                                                                        this.c.remove(string4);
                                                                        C = r9;
                                                                        C = r16;
                                                                    }
                                                                } catch (Exception e4) {
                                                                    e2 = e4;
                                                                    C = C;
                                                                    r14 = r14;
                                                                }
                                                            } catch (Exception e5) {
                                                                e2 = e5;
                                                                A = 0;
                                                                hVar.a(fVar.h, b.b(C, new MBridgeIds(string, string2, string3), r14, e2, A));
                                                                return;
                                                            }
                                                        } catch (Exception e6) {
                                                            e2 = e6;
                                                        }
                                                        A = 0;
                                                        break;
                                                    } else {
                                                        if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                            int i8 = message.what;
                                                            if (i8 != 200) {
                                                                if (i8 != 201) {
                                                                    if (i8 != 203) {
                                                                        if (i8 == 205) {
                                                                            if (!campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3 = fVar.h;
                                                                                if (copyOnWriteArrayList3 != null && copyOnWriteArrayList3.size() > 0) {
                                                                                    CampaignEx campaignEx4 = fVar.h.get(0);
                                                                                    if (campaignEx4.getCMPTEntryUrl().equals(campaignEx4.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                    }
                                                                } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                }
                                                            } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                            }
                                                        }
                                                        try {
                                                            hVar.a(fVar.h, b.b(C, new MBridgeIds(string, string2, string3), r14, null, null));
                                                            this.b.remove(string4);
                                                            b.g.remove(string4);
                                                            this.c.remove(string4);
                                                        } catch (Exception e7) {
                                                            e2 = e7;
                                                            A = 0;
                                                            r14 = r14;
                                                            C = C;
                                                        }
                                                    }
                                                } else {
                                                    C = C;
                                                    r15 = r14;
                                                    bVar = com.mbridge.msdk.videocommon.download.b.getInstance();
                                                    str = fVar.e;
                                                    try {
                                                        z = fVar.b;
                                                        r14 = 200;
                                                        i = fVar.d;
                                                        z2 = fVar.a;
                                                        try {
                                                            A = bVar.a(94, str, z, i, z2, fVar.c, copyOnWriteArrayList);
                                                            try {
                                                                if (A != 0) {
                                                                    hVar.a(string, string2, string3, fVar.h);
                                                                    r14 = r15;
                                                                    A = 0;
                                                                } else {
                                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                                        i2 = message.what;
                                                                        if (i2 != 200) {
                                                                            if (i2 != 201) {
                                                                                if (i2 != 203) {
                                                                                    if (i2 != 205 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                                    }
                                                                                } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                                }
                                                                            } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                            }
                                                                        } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                                        }
                                                                    }
                                                                    ?? r6 = r15;
                                                                    A = 0;
                                                                    hVar.a(fVar.h, b.b(C, new MBridgeIds(string, string2, string3), r6, null, null));
                                                                    r14 = r6;
                                                                }
                                                                this.b.remove(string4);
                                                                b.g.remove(string4);
                                                                this.c.remove(string4);
                                                                C = C;
                                                                r14 = i;
                                                                C = z2;
                                                            } catch (Exception e8) {
                                                                e2 = e8;
                                                            }
                                                        } catch (Exception e9) {
                                                            e2 = e9;
                                                            r14 = r15;
                                                            C = C;
                                                            A = 0;
                                                        }
                                                    } catch (Exception e10) {
                                                        e2 = e10;
                                                        r14 = r15;
                                                        C = C;
                                                    }
                                                }
                                            } catch (Exception e11) {
                                                e2 = e11;
                                                C = C;
                                                r15 = r14;
                                                r14 = r15;
                                                C = C;
                                                A = 0;
                                                hVar.a(fVar.h, b.b(C, new MBridgeIds(string, string2, string3), r14, e2, A));
                                                return;
                                            }
                                        } else {
                                            C = C;
                                            r15 = r14;
                                            bVar = com.mbridge.msdk.videocommon.download.b.getInstance();
                                            str = fVar.e;
                                            try {
                                                z = fVar.b;
                                                r14 = 200;
                                                i = fVar.d;
                                                z2 = fVar.a;
                                                try {
                                                    A = bVar.a(94, str, z, i, z2, fVar.c, copyOnWriteArrayList);
                                                    try {
                                                        if (A != 0) {
                                                            hVar.a(string, string2, string3, fVar.h);
                                                            r14 = r15;
                                                            A = 0;
                                                        } else {
                                                            if (campaignEx != null) {
                                                                i2 = message.what;
                                                                if (i2 != 200) {
                                                                    if (i2 != 201) {
                                                                        if (i2 != 203) {
                                                                            if (i2 != 205) {
                                                                            }
                                                                        } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                        }
                                                                    } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                    }
                                                                } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                                }
                                                            }
                                                            ?? r7 = r15;
                                                            A = 0;
                                                            hVar.a(fVar.h, b.b(C, new MBridgeIds(string, string2, string3), r7, null, null));
                                                            r14 = r7;
                                                        }
                                                        this.b.remove(string4);
                                                        b.g.remove(string4);
                                                        this.c.remove(string4);
                                                        C = C;
                                                        r14 = i;
                                                        C = z2;
                                                    } catch (Exception e12) {
                                                        e2 = e12;
                                                    }
                                                } catch (Exception e13) {
                                                    e2 = e13;
                                                    r14 = r15;
                                                    C = C;
                                                    A = 0;
                                                }
                                            } catch (Exception e14) {
                                                e2 = e14;
                                                r14 = r15;
                                                C = C;
                                            }
                                        }
                                    } catch (Exception e15) {
                                        e2 = e15;
                                        A = r14;
                                        r14 = C;
                                    }
                                } catch (Exception e16) {
                                    e2 = e16;
                                    r14 = r14;
                                    C = C;
                                }
                                hVar.a(fVar.h, b.b(C, new MBridgeIds(string, string2, string3), r14, e2, A));
                                break;
                            }
                            break;
                    }
                    return;
            }
            if (fVar == null || hVar == null) {
                return;
            }
            try {
                try {
                    zA = com.mbridge.msdk.videocommon.download.b.getInstance().a(94, fVar.e, fVar.b, fVar.d, fVar.a, fVar.c, copyOnWriteArrayList);
                } catch (Exception e17) {
                    e = e17;
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                    zA = false;
                }
            } catch (Exception e18) {
                e = e18;
            }
            if (zA) {
                hVar.a(string, string2, string3, fVar.h);
                this.b.remove(string4);
                b.g.remove(string4);
                this.c.remove(string4);
            }
        }

        public void a(Context context) {
            this.a = context;
        }

        public m(Looper looper) {
            super(looper);
            this.b = new ConcurrentHashMap<>();
            this.c = new ConcurrentHashMap<>();
        }

        public void a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.c.put(str, copyOnWriteArrayList);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public interface n {
        void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4);
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public interface o {
        void a(String str, String str2, String str3, com.mbridge.msdk.videocommon.a.a aVar, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4, String str5, com.mbridge.msdk.videocommon.a.a aVar);
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static final class r {
        private static final b a = new b(null);
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i2) {
        if (i2 == 200) {
            return 880004;
        }
        if (i2 == 201) {
            return 880007;
        }
        if (i2 != 203) {
            return i2 != 205 ? 880024 : 880005;
        }
        return 880006;
    }

    public void c() {
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static class f {
        public boolean a;
        public boolean b;
        public int c;
        public int d;
        public String e;
        public String f;
        public int g;
        public CopyOnWriteArrayList<CampaignEx> h;
        public CopyOnWriteArrayList<CampaignEx> i;

        public f(boolean z, boolean z2, int i, int i2, String str, String str2, int i3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.a = z;
            this.b = z2;
            this.c = i;
            this.d = i2;
            this.e = str;
            this.f = str2;
            this.g = i3;
            this.h = copyOnWriteArrayList;
            this.i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static final class k implements com.mbridge.msdk.videocommon.listener.a {
        private Handler a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;

        public void a(String str) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString("key", this.e);
            bundle.putString(FyberDiscovery.d, str);
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
        }

        public k(Handler handler, String str, String str2, String str3, String str4) {
            this.a = handler;
            this.c = str;
            this.b = str2;
            this.d = str3;
            this.e = str4;
        }

        public void a(String str, String str2) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str2, false);
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString(FyberDiscovery.d, str2);
            bundle.putString("key", this.e);
            bundle.putString("message", str);
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static class q extends com.mbridge.msdk.mbsignalcommon.listener.b {
        private String a;
        private final boolean b;
        private final WindVaneWebView c;
        private final String d;
        private final String e;
        private final com.mbridge.msdk.videocommon.a.a f;
        private final CampaignEx g;
        private boolean h;
        private String i;
        private boolean j;
        private boolean k;

        public void a(WebView webView, int i) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(aq.c, 2);
                eVar.a("result", Integer.valueOf(i));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.g, eVar);
            } catch (Throwable th) {
                o0.b("WindVaneWebView", th.getMessage());
            }
            if (this.k) {
                return;
            }
            if (this.c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("WindVaneWebView", e.getLocalizedMessage());
                    }
                }
            }
            String str = this.e + "_" + this.g.getId() + "_" + this.g.getRequestId() + "_" + this.d;
            if (i == 1) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, true);
                com.mbridge.msdk.videocommon.a.a aVar = this.f;
                if (aVar != null) {
                    aVar.a(true);
                }
                if (this.b) {
                    if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                    }
                } else if (this.g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, false);
                com.mbridge.msdk.videocommon.a.a aVar2 = this.f;
                if (aVar2 != null) {
                    aVar2.a(false);
                }
            }
            this.k = true;
        }

        public q(String str, boolean z, WindVaneWebView windVaneWebView, String str2, String str3, com.mbridge.msdk.videocommon.a.a aVar, CampaignEx campaignEx, boolean z2, String str4) {
            this.b = z;
            this.c = windVaneWebView;
            this.d = str2;
            this.e = str3;
            this.f = aVar;
            this.g = campaignEx;
            this.a = str;
            this.h = z2;
            this.i = str4;
        }

        public void a(WebView webView, int i, String str, String str2) {
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, false);
            com.mbridge.msdk.videocommon.a.a aVar = this.f;
            if (aVar != null) {
                aVar.a(false);
            }
            if (this.c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("WindVaneWebView", e.getLocalizedMessage());
                    }
                }
            }
        }

        public void a(WebView webView, String str) {
            if (this.j) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("WindVaneWebView", e.getLocalizedMessage());
                        }
                    }
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, true);
                com.mbridge.msdk.videocommon.a.a aVar = this.f;
                if (aVar != null) {
                    aVar.a(true);
                }
                String str2 = this.e + "_" + this.g.getId() + "_" + this.g.getRequestId() + "_" + this.d;
                if (this.b) {
                    if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(287, this.g.getRequestIdNotice(), this.f);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str2, this.f, false, this.h);
                    }
                } else if (this.g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.g.getRequestIdNotice(), this.f);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str2, this.f, false, this.h);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.j = true;
        }
    }

    private b() {
        this.c = "local_rid";
        this.d = "down_type";
        this.e = "h3c";
        this.f = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        g = new ConcurrentHashMap<>();
        handlerThread.start();
        this.a = new m(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized String d(int i2) {
        if (i2 == 200) {
            return "video";
        }
        if (i2 == 201) {
            return "zip/html";
        }
        if (i2 != 203) {
            return i2 != 205 ? "unknown" : "tpl";
        }
        return "temp";
    }

    public static b b() {
        return r.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.mbridge.msdk.foundation.entity.m mVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), campaignEx.getCampaignUnitId());
            if (cVarC != null) {
                mVar.s(cVarC.x());
            }
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC != null) {
                mVar.r(aVarC.f());
            }
        } catch (Exception e2) {
            o0.b("RewardCampaignsResourceManager", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.mbridge.msdk.foundation.error.b b(int i2, MBridgeIds mBridgeIds, String str, Throwable th, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i2);
        bVar.a(mBridgeIds);
        bVar.a(th);
        bVar.c(str);
        bVar.a(campaignEx);
        return bVar;
    }

    public synchronized void a(Context context, boolean z, int i2, boolean z2, int i3, String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, h hVar, n nVar) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        String str4 = str2 + "_" + str3 + "_" + copyOnWriteArrayList2.get(0).getSecondRequestIndex();
        g.put(str4, new f(z, z2, i2, copyOnWriteArrayList2.size(), str2, str3, i3, copyOnWriteArrayList2));
        this.a.a(str4, hVar);
        this.a.a(context);
        this.a.a(str4, copyOnWriteArrayList2);
        this.a.post(new a(copyOnWriteArrayList2, context, str2, i3, str, str3, str4, nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, CampaignEx campaignEx, String str, String str2) {
        x.a(i2, str, str2, new C0011b(i2, campaignEx), campaignEx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || campaignEx.isMraid()) {
            return;
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = a(campaignEx, 3);
        if (str4.contains(".zip") && str4.contains("md5filename")) {
            boolean zIsEmpty = TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str4));
            try {
                l lVar = new l(context, str, str2, str3, campaignEx, 497, this.a, nVar, copyOnWriteArrayList);
                lVar.a(zIsEmpty);
                H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, lVar);
                return;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str4));
        try {
            i iVar = new i(497, str, str2, str3, campaignEx, nVar, this.a, copyOnWriteArrayList);
            iVar.a(zIsEmpty2);
            H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, iVar);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static class g extends com.mbridge.msdk.mbsignalcommon.listener.a {
        private final Handler a;
        private final Runnable b;
        private final boolean c;
        private final boolean d;
        private int e;
        private String f;
        private String g;
        private String h;
        private String i;
        private com.mbridge.msdk.videocommon.a.a j;
        private CampaignEx k;
        private CopyOnWriteArrayList<CampaignEx> l;
        private com.mbridge.msdk.videocommon.setting.c m;
        private final o n;
        private boolean o;
        private boolean p;
        private boolean q;
        private int r = 0;
        private boolean s;
        private long t;

        public g(boolean z, Handler handler, Runnable runnable, boolean z2, boolean z3, int i, String str, String str2, String str3, String str4, com.mbridge.msdk.videocommon.a.a aVar, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, o oVar, boolean z4, long j) {
            this.a = handler;
            this.b = runnable;
            this.c = z2;
            this.d = z3;
            this.e = i;
            this.f = str;
            this.h = str2;
            this.g = str3;
            this.i = str4;
            this.j = aVar;
            this.k = campaignEx;
            this.l = copyOnWriteArrayList;
            this.m = cVar;
            this.n = oVar;
            this.o = z4;
            this.s = z;
            this.t = j;
        }

        public void a(WebView webView, int i) {
            Runnable runnable;
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(aq.c, 1);
                eVar.a("result", Integer.valueOf(i));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.k, eVar);
            } catch (Throwable th) {
                o0.b("RVWindVaneWebView", th.getMessage());
            }
            if (this.q) {
                return;
            }
            String str = this.g + "_" + this.f;
            if (i == 1) {
                if (this.o) {
                    com.mbridge.msdk.videocommon.a.d(this.g + "_" + this.i);
                } else {
                    com.mbridge.msdk.videocommon.a.c(this.g + "_" + this.i);
                }
                com.mbridge.msdk.videocommon.a.a(this.g + "_" + this.i + "_" + this.f, this.j, true, this.o);
                Handler handler = this.a;
                if (handler != null && (runnable = this.b) != null) {
                    handler.removeCallbacks(runnable);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, true);
                com.mbridge.msdk.videocommon.a.a aVar = this.j;
                if (aVar != null) {
                    aVar.a(true);
                }
                o oVar = this.n;
                if (oVar != null) {
                    oVar.a(str, this.h, this.g, this.i, this.f, this.j);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, false);
                com.mbridge.msdk.videocommon.a.a aVar2 = this.j;
                if (aVar2 != null) {
                    aVar2.a(false);
                }
                if (this.n != null) {
                    this.n.a(str, this.i, this.f, this.j, b.b(880008, new MBridgeIds(this.h, this.g, this.i), "readyState:" + i, null, this.k));
                }
            }
            this.q = true;
        }

        public void a(WebView webView, String str, String str2, int i, int i2) {
            boolean z = true;
            if (i == 1) {
                try {
                    com.mbridge.msdk.reward.controller.a aVar = new com.mbridge.msdk.reward.controller.a();
                    aVar.e(false);
                    if (i2 != 2) {
                        z = false;
                    }
                    aVar.d(z);
                    aVar.c(str, str2);
                    aVar.a(new com.mbridge.msdk.video.bt.module.orglistener.a(null));
                    aVar.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, i2, str2, true, 1));
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RVWindVaneWebView", e.getMessage());
                    }
                }
            }
        }

        public void a(Object obj, String str) {
            if (obj != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    String strOptString = new JSONObject(str).optString("id");
                    com.mbridge.msdk.video.bt.component.d.c().b(obj, strOptString);
                    String strF = com.mbridge.msdk.video.bt.component.d.c().f(strOptString);
                    CampaignEx campaignExC = com.mbridge.msdk.video.bt.component.d.c().c(strOptString);
                    com.mbridge.msdk.videocommon.setting.c cVarD = com.mbridge.msdk.video.bt.component.d.c().d(strOptString);
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(campaignExC);
                    WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).b;
                    if (windVaneWebView != null) {
                        b.b().a(this.s, windVaneWebView, campaignExC, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, cVarD, strF, strOptString, this.r == 0 ? 3 : 6);
                        this.r++;
                    }
                } catch (Throwable th) {
                    o0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }

        public void a(WebView webView, String str) {
            Runnable runnable;
            super.a(webView, str);
            if (this.p) {
                return;
            }
            String str2 = this.g + "_" + this.f;
            if (!str.contains("wfr=1")) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, true);
                Handler handler = this.a;
                if (handler != null && (runnable = this.b) != null) {
                    handler.removeCallbacks(runnable);
                }
                com.mbridge.msdk.videocommon.a.a aVar = this.j;
                if (aVar != null) {
                    aVar.a(true);
                }
                o oVar = this.n;
                if (oVar != null) {
                    oVar.a(str2, this.h, this.g, this.i, this.f, this.j);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.p = true;
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, false);
            if (this.n != null) {
                String str3 = this.g + "_" + this.f;
                com.mbridge.msdk.videocommon.a.a aVar = this.j;
                if (aVar != null) {
                    aVar.a(false);
                }
                this.n.a(str3, this.i, this.f, this.j, b.b(880008, new MBridgeIds(this.h, this.g, this.i), "onReceivedError： " + i + "  " + str, null, this.k));
            }
        }

        public void a(WebView webView) {
            if (webView != null) {
                try {
                    com.mbridge.msdk.video.bt.component.d.c().c(this.g, this.i);
                } catch (Throwable th) {
                    o0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public static class p extends com.mbridge.msdk.mbsignalcommon.listener.b {
        private Handler a;
        private Runnable b;
        private final boolean c;
        private final boolean d;
        private String e;
        private final o f;
        private final WindVaneWebView g;
        private final String h;
        private final String i;
        private final String j;
        private final com.mbridge.msdk.videocommon.a.a k;
        private final CampaignEx l;
        private CopyOnWriteArrayList<CampaignEx> m;
        private long n;
        private boolean o;
        private boolean p;
        private final Runnable q;
        private final Runnable r;

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        public class a implements Runnable {
            public final /* synthetic */ o a;
            public final /* synthetic */ com.mbridge.msdk.videocommon.a.a b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;
            public final /* synthetic */ String f;

            public a(o oVar, com.mbridge.msdk.videocommon.a.a aVar, String str, String str2, String str3, String str4) {
                this.a = oVar;
                this.b = aVar;
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                com.mbridge.msdk.videocommon.a.a aVar;
                if (this.a != null && (aVar = this.b) != null) {
                    aVar.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.c + "_" + this.d + "_" + this.e, true);
                    o oVar = this.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.c);
                    sb.append("_");
                    sb.append(this.e);
                    oVar.a(sb.toString(), this.f, this.c, this.d, this.e, this.b);
                }
                com.mbridge.msdk.videocommon.a.a aVar2 = this.b;
                if (aVar2 == null || (windVaneWebViewB = aVar2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("WindVaneWebView", e.getMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$p$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        public class RunnableC0013b implements Runnable {
            public final /* synthetic */ o a;
            public final /* synthetic */ com.mbridge.msdk.videocommon.a.a b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;
            public final /* synthetic */ String f;

            public RunnableC0013b(o oVar, com.mbridge.msdk.videocommon.a.a aVar, String str, String str2, String str3, String str4) {
                this.a = oVar;
                this.b = aVar;
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                com.mbridge.msdk.videocommon.a.a aVar;
                if (this.a != null && (aVar = this.b) != null) {
                    aVar.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.c + "_" + this.d + "_" + this.e, true);
                    o oVar = this.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.c);
                    sb.append("_");
                    sb.append(this.e);
                    oVar.a(sb.toString(), this.f, this.c, this.d, this.e, this.b);
                }
                com.mbridge.msdk.videocommon.a.a aVar2 = this.b;
                if (aVar2 == null || (windVaneWebViewB = aVar2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("WindVaneWebView", e.getMessage());
                    }
                }
            }
        }

        public p(Handler handler, Runnable runnable, boolean z, boolean z2, String str, o oVar, WindVaneWebView windVaneWebView, String str2, String str3, String str4, com.mbridge.msdk.videocommon.a.a aVar, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, long j) {
            this.a = handler;
            this.b = runnable;
            this.c = z;
            this.d = z2;
            this.e = str;
            this.f = oVar;
            this.g = windVaneWebView;
            this.h = str2;
            this.i = str4;
            this.j = str3;
            this.k = aVar;
            this.l = campaignEx;
            this.m = copyOnWriteArrayList;
            this.n = j;
            a aVar2 = new a(oVar, aVar, str4, str, str2, str3);
            this.r = aVar2;
            this.q = new RunnableC0013b(oVar, aVar, str4, str, str2, str3);
            if (handler != null) {
                handler.postDelayed(aVar2, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
            }
        }

        public void a(WebView webView, int i) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.a(webView, i);
            Handler handler2 = this.a;
            if (handler2 != null && (runnable2 = this.q) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.a;
            if (handler3 != null && (runnable = this.r) != null) {
                handler3.removeCallbacks(runnable);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(aq.c, 2);
                eVar.a("result", Integer.valueOf(i));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.l, eVar);
            } catch (Throwable th) {
                o0.b("WindVaneWebView", th.getMessage());
            }
            if (this.p) {
                return;
            }
            String str = this.i + "_" + this.h;
            if (i == 1) {
                Runnable runnable3 = this.b;
                if (runnable3 != null && (handler = this.a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, true);
                com.mbridge.msdk.videocommon.a.a aVar = this.k;
                if (aVar != null) {
                    aVar.a(true);
                }
                if (this.c) {
                    if (this.d) {
                        com.mbridge.msdk.videocommon.a.a(287, this.l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(287, this.l.getRequestIdNotice(), this.k);
                    }
                } else if (this.d) {
                    com.mbridge.msdk.videocommon.a.a(94, this.l.getRequestIdNotice(), this.k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.l.getRequestIdNotice(), this.k);
                }
                o oVar = this.f;
                if (oVar != null) {
                    oVar.a(str, this.j, this.i, this.e, this.h, this.k);
                }
            } else if (this.f != null) {
                this.f.a(str, this.e, this.h, this.k, b.b(880009, new MBridgeIds(this.j, this.i, this.e), "readyState:" + i, null, this.l));
            }
            this.p = true;
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, false);
            Handler handler = this.a;
            if (handler != null) {
                if (this.q != null) {
                    handler.removeCallbacks(this.r);
                }
                Runnable runnable = this.q;
                if (runnable != null) {
                    this.a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.i + "_" + this.h;
                com.mbridge.msdk.videocommon.a.a aVar = this.k;
                if (aVar != null) {
                    aVar.a(false);
                }
                if (this.f != null) {
                    this.f.a(str3, this.e, str2, this.k, b.b(880009, new MBridgeIds(this.j, this.i, this.e), i + "#" + str, null, this.l));
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("WindVaneWebView", e.getLocalizedMessage());
                }
            }
        }

        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, false);
            Handler handler = this.a;
            if (handler != null) {
                if (this.q != null) {
                    handler.removeCallbacks(this.r);
                }
                Runnable runnable = this.q;
                if (runnable != null) {
                    this.a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.i + "_" + this.h;
                com.mbridge.msdk.videocommon.a.a aVar = this.k;
                if (aVar != null) {
                    aVar.a(false);
                }
                if (this.f != null) {
                    MBridgeIds mBridgeIds = new MBridgeIds(this.j, this.i, this.e);
                    StringBuilder sb = new StringBuilder();
                    sb.append("onReceivedSslError:");
                    sb.append(sslError == null ? "" : Integer.valueOf(sslError.getPrimaryError()));
                    this.f.a(str, this.e, this.h, this.k, b.b(880009, mBridgeIds, sb.toString(), null, this.l));
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("WindVaneWebView", e.getLocalizedMessage());
                }
            }
        }

        public void a(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.a(webView, str);
            Handler handler2 = this.a;
            if (handler2 != null && (runnable2 = this.r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.o) {
                return;
            }
            if (!str.contains("wfr=1")) {
                String str2 = this.i + "_" + this.h;
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, true);
                Runnable runnable3 = this.b;
                if (runnable3 != null && (handler = this.a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                com.mbridge.msdk.videocommon.a.a aVar = this.k;
                if (aVar != null) {
                    aVar.a(true);
                }
                if (this.c) {
                    if (this.l.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(287, this.l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(287, this.l.getRequestIdNotice(), this.k);
                    }
                } else if (this.l.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.l.getRequestIdNotice(), this.k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.l.getRequestIdNotice(), this.k);
                }
                o oVar = this.f;
                if (oVar != null) {
                    oVar.a(str2, this.j, this.i, this.e, this.h, this.k);
                }
            } else {
                Handler handler3 = this.a;
                if (handler3 != null && (runnable = this.q) != null) {
                    handler3.postDelayed(runnable, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.o = true;
        }
    }

    public synchronized void a(Context context, CampaignEx campaignEx, String str, String str2, String str3, n nVar) {
        try {
            this.a.a(context);
            if (campaignEx != null) {
                String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
                if (campaignEx.isDynamicView()) {
                    if (t0.a("dyview", cMPTEntryUrl)) {
                        a(0, campaignEx, campaignEx.getMof_tplid() + "", cMPTEntryUrl);
                    }
                    ResDownloadCheckManager.getInstance().setZipDownloadDone(cMPTEntryUrl, true);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 105;
                    Bundle bundle = new Bundle();
                    bundle.putString("unit_id", str2);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                    bundle.putString("request_id", str3);
                    bundle.putString("key", str2 + "_" + str3 + "_" + campaignEx.getSecondRequestIndex());
                    bundle.putString(FyberDiscovery.d, cMPTEntryUrl);
                    messageObtain.setData(bundle);
                    this.a.sendMessage(messageObtain);
                    if (nVar != null) {
                        nVar.a(str, str2, str3, cMPTEntryUrl);
                    }
                    return;
                }
            }
            if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(campaignEx.getCurrentLocalRid());
                    if (cVarA == null) {
                        cVarA = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    com.mbridge.msdk.foundation.same.report.metrics.c cVar = cVarA;
                    cVar.a(campaignEx);
                    cVar.e(1);
                    cVar.f(a(campaignEx));
                    H5DownLoadManager.getInstance().downloadH5Res(cVar, campaignEx.getCMPTEntryUrl(), new c(str2, str, str3, campaignEx, nVar, context));
                } catch (Exception e2) {
                    o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i2, CampaignEx campaignEx, String str, String str2, String str3, String str4) {
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(campaignEx, context, i2, str, str2, str3, str4));
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01ab */
    /* JADX WARN: Code duplicated, block: B:64:0x01b6 */
    public synchronized void a(boolean z, Handler handler, boolean z2, boolean z3, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, String str4, String str5, String str6, com.mbridge.msdk.videocommon.setting.c cVar, o oVar) {
        Exception e2;
        String str7;
        com.mbridge.msdk.video.signal.impl.k kVar;
        String str8 = str4 + "_" + str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (t0.i(str)) {
                if (oVar != null) {
                    oVar.a(str8, str3, str4, str5, str, null);
                }
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a(aq.c, 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
            com.mbridge.msdk.videocommon.a.a aVar = new com.mbridge.msdk.videocommon.a.a();
            try {
                try {
                    try {
                        try {
                            try {
                                WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.m().d());
                                if (campaignEx != null) {
                                    windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
                                }
                                windVaneWebView2.setTempTypeForMetrics(2);
                                try {
                                    aVar.a(windVaneWebView2);
                                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                                        kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
                                    } else {
                                        kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
                                    }
                                    com.mbridge.msdk.video.signal.impl.k kVar2 = kVar;
                                    kVar2.g(i2);
                                    kVar2.setUnitId(str4);
                                    kVar2.setRewardUnitSetting(cVar);
                                    kVar2.d(z);
                                    try {
                                        windVaneWebView2.setWebViewListener(new p(handler, null, z2, z3, str5, oVar, windVaneWebView, str, str3, str4, aVar, campaignEx, copyOnWriteArrayList, jCurrentTimeMillis));
                                        windVaneWebView2.setObject(kVar2);
                                        MintegralNetworkBridge.webviewLoadUrl(windVaneWebView2, str2);
                                        windVaneWebView2.setRid(str5);
                                    } catch (Exception e3) {
                                        e2 = e3;
                                        str7 = str4;
                                        if (MBridgeConstans.DEBUG) {
                                            o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                                        }
                                        if (oVar != null) {
                                            oVar.a(str8, str5, str, null, b(880009, new MBridgeIds(str3, str7, str5), "", e2, campaignEx));
                                        }
                                    }
                                } catch (Exception e4) {
                                    e2 = e4;
                                }
                            } catch (Exception unused) {
                                if (oVar != null) {
                                    aVar.a(true);
                                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str4 + "_" + str5 + "_" + str, true);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str4);
                                    sb.append("_");
                                    sb.append(str);
                                    oVar.a(sb.toString(), str3, str4, str5, str, aVar);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    } catch (Exception e5) {
                        e2 = e5;
                    }
                } catch (Throwable unused3) {
                    str5 = str5;
                    if (oVar != null) {
                        aVar.a(true);
                        ResDownloadCheckManager resDownloadCheckManager = ResDownloadCheckManager.getInstance();
                        StringBuilder sb2 = new StringBuilder();
                        str7 = str4;
                        try {
                            sb2.append(str7);
                            sb2.append("_");
                            sb2.append(str5);
                            sb2.append("_");
                            sb2.append(str);
                            resDownloadCheckManager.setTemplatePreLoadDone(sb2.toString(), true);
                            oVar.a(str7 + "_" + str, str3, str4, str5, str, aVar);
                        } catch (Exception e6) {
                            e2 = e6;
                            if (MBridgeConstans.DEBUG) {
                                o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            }
                            if (oVar != null) {
                                oVar.a(str8, str5, str, null, b(880009, new MBridgeIds(str3, str7, str5), "", e2, campaignEx));
                            }
                        }
                    }
                }
            } catch (Exception e7) {
                e2 = e7;
            }
        } catch (Exception e8) {
            e2 = e8;
            str5 = str5;
            str7 = str4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:57:0x01f9 */
    public synchronized void a(boolean z, Handler handler, boolean z2, boolean z3, String str, String str2, String str3, String str4, String str5, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str6, String str7, com.mbridge.msdk.videocommon.setting.c cVar, o oVar, boolean z4) {
        Exception e2;
        String str8;
        String str9;
        com.mbridge.msdk.video.signal.impl.k kVar;
        this.b = z4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str10 = str4 + "_" + str5;
        this.b = z4;
        if (t0.i(str5)) {
            if (oVar != null) {
                oVar.a(str10, str3, str4, str, str5, null);
            }
            return;
        }
        try {
            o0.a("RewardCampaignsResourceManager", "开始预加载大模板资源");
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a(aq.c, 1);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
            com.mbridge.msdk.videocommon.a.a aVar = new com.mbridge.msdk.videocommon.a.a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.m().d());
            if (campaignEx != null) {
                windVaneWebView.setLocalRequestId(campaignEx.getCurrentLocalRid());
            }
            windVaneWebView.setTempTypeForMetrics(1);
            aVar.a(windVaneWebView);
            String strB = com.mbridge.msdk.video.bt.component.d.c().b();
            String strB2 = com.mbridge.msdk.video.bt.component.d.c().b();
            aVar.a(strB2);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(str4);
                if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                    for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                        CampaignEx campaignEx2 = copyOnWriteArrayList.get(i3);
                        for (CampaignEx campaignEx3 : copyOnWriteArrayListB) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i3, campaignEx2);
                            }
                        }
                    }
                }
                kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
            } else {
                kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
            }
            com.mbridge.msdk.video.signal.impl.k kVar2 = kVar;
            kVar2.g(i2);
            kVar2.setUnitId(str7);
            kVar2.c(strB2);
            kVar2.d(strB);
            kVar2.c(true);
            kVar2.setRewardUnitSetting(cVar);
            kVar2.d(z);
            try {
                windVaneWebView.setWebViewListener(new g(z, handler, null, z2, z3, i2, str5, str3, str4, str, aVar, campaignEx, copyOnWriteArrayList, cVar, oVar, z4, jCurrentTimeMillis));
                windVaneWebView.setObject(kVar2);
                MintegralNetworkBridge.webviewLoadUrl(windVaneWebView, str6);
                str9 = str;
                try {
                    windVaneWebView.setRid(str9);
                    MBridgeBTRootLayout mBridgeBTRootLayout = new MBridgeBTRootLayout(com.mbridge.msdk.foundation.controller.c.m().d());
                    mBridgeBTRootLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    mBridgeBTRootLayout.setInstanceId(strB);
                    str8 = str4;
                    try {
                        mBridgeBTRootLayout.setUnitId(str8);
                        MBridgeBTLayout mBridgeBTLayout = new MBridgeBTLayout(com.mbridge.msdk.foundation.controller.c.m().d());
                        mBridgeBTLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        mBridgeBTLayout.setInstanceId(strB2);
                        mBridgeBTLayout.setUnitId(str8);
                        mBridgeBTLayout.setWebView(windVaneWebView);
                        LinkedHashMap linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(str8, str9);
                        linkedHashMapB.put(strB2, mBridgeBTLayout);
                        linkedHashMapB.put(strB, mBridgeBTRootLayout);
                        mBridgeBTRootLayout.addView(mBridgeBTLayout, new FrameLayout.LayoutParams(-1, -1));
                    } catch (Exception e3) {
                        e2 = e3;
                        if (oVar != null) {
                            oVar.a(str10, str, str5, null, b(880008, new MBridgeIds(str3, str8, str9), "", e2, campaignEx));
                        }
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                } catch (Exception e4) {
                    e2 = e4;
                    str8 = str4;
                    if (oVar != null) {
                        oVar.a(str10, str, str5, null, b(880008, new MBridgeIds(str3, str8, str9), "", e2, campaignEx));
                    }
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            } catch (Exception e5) {
                e2 = e5;
                str9 = str;
            }
        } catch (Exception e6) {
            e2 = e6;
            str8 = str4;
            str9 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, String str, String str2, int i2) {
        if (windVaneWebView != null) {
            if (campaignEx != null && cVar != null && campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "data is null");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        return;
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            return;
                        }
                        return;
                    }
                }
                if (!TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e()) && campaignEx.getRewardTemplateMode().e().contains("cmpt=1")) {
                    o0.a("RewardCampaignsResourceManager", "getTeamplateUrl contains cmpt=1");
                    return;
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new e(z, windVaneWebView, campaignEx, copyOnWriteArrayList, str, cVar, str2), i2 * 1000);
                    return;
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 2);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, com.mbridge.msdk.videocommon.setting.c cVar, String str4, boolean z2) {
        com.mbridge.msdk.video.signal.impl.k kVar;
        String requestId;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a(aq.c, 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
            com.mbridge.msdk.videocommon.a.a aVar = new com.mbridge.msdk.videocommon.a.a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.m().d());
            if (campaignEx != null) {
                windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            aVar.a(windVaneWebView2);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(str3);
                if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                    for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                        CampaignEx campaignEx2 = copyOnWriteArrayList.get(i3);
                        for (CampaignEx campaignEx3 : copyOnWriteArrayListB) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i3, campaignEx2);
                            }
                        }
                    }
                }
                com.mbridge.msdk.video.signal.impl.k kVar2 = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
                requestId = copyOnWriteArrayList.get(0).getRequestId();
                kVar = kVar2;
            } else {
                kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
                requestId = campaignEx != null ? campaignEx.getRequestId() : "";
            }
            kVar.g(i2);
            kVar.setUnitId(str3);
            kVar.c(str4);
            kVar.setRewardUnitSetting(cVar);
            kVar.d(z);
            windVaneWebView2.setWebViewListener(new q(str4, false, windVaneWebView, str, str3, aVar, campaignEx, z2, requestId));
            windVaneWebView2.setObject(kVar);
            MintegralNetworkBridge.webviewLoadUrl(windVaneWebView2, str2);
            windVaneWebView2.setRid(requestId);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
            }
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAabEntity() != null) {
                    return campaignEx.getAabEntity().h3c;
                }
            } catch (Throwable th) {
                o0.b("RewardCampaignsResourceManager", th.getMessage());
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(CampaignEx campaignEx, int i2) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = campaignEx != null ? com.mbridge.msdk.foundation.same.report.metrics.d.b().a(campaignEx.getCurrentLocalRid()) : null;
        if (cVarA == null) {
            cVarA = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        cVarA.a(campaignEx);
        cVarA.f(a(campaignEx));
        cVarA.e(i2);
        return cVarA;
    }
}
