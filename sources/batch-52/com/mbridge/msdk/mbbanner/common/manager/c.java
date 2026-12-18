package com.mbridge.msdk.mbbanner.common.manager;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.setting.l;

/* JADX INFO: compiled from: BannerShowManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c extends d {

    /* JADX INFO: compiled from: BannerShowManager.java */
    public class a implements NativeListener.TrackingExListener {
        public void onDismissLoading(Campaign campaign) {
        }

        public void onDownloadFinish(Campaign campaign) {
        }

        public void onDownloadProgress(int i) {
        }

        public void onDownloadStart(Campaign campaign) {
        }

        public boolean onInterceptDefaultLoadingDialog() {
            return false;
        }

        public void onShowLoading(Campaign campaign) {
        }

        public a() {
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            s0.a(campaign, ((d) c.this).d);
        }

        public void onLeaveApp() {
            com.mbridge.msdk.mbbanner.common.listener.c cVar = ((d) c.this).a;
            if (cVar != null) {
                cVar.onLeaveApp();
            }
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            s0.a(campaign, ((d) c.this).d);
        }

        public void onStartRedirection(Campaign campaign, String str) {
            s0.b(campaign, ((d) c.this).d);
        }
    }

    public void a(CampaignEx campaignEx, boolean z, String str) {
        if (((d) this).o) {
            if (((d) this).t == null) {
                ((d) this).t = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), ((d) this).p);
            }
            ((d) this).t.a(new a());
            campaignEx.setCampaignUnitId(((d) this).p);
            ((d) this).t.a(campaignEx);
            if (!((d) this).c.isReportClick()) {
                ((d) this).c.setReportClick(true);
                com.mbridge.msdk.mbbanner.common.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
            }
            com.mbridge.msdk.mbbanner.common.listener.c cVar = ((d) this).a;
            if (cVar != null) {
                cVar.c();
            }
            if (!z || TextUtils.isEmpty(str)) {
                return;
            }
            com.mbridge.msdk.mbbanner.common.report.a.a(campaignEx, ((d) this).p, str);
        }
    }

    public c(MBBannerView mBBannerView, com.mbridge.msdk.mbbanner.common.listener.c cVar, String str, String str2, boolean z, l lVar) {
        super(mBBannerView, cVar, str, str2, z, lVar);
    }
}
