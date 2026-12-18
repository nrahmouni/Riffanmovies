package com.mbridge.msdk.advanced.manager;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;

/* JADX INFO: compiled from: NativeAdvancedShowManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends com.mbridge.msdk.advanced.manager.a {

    /* JADX INFO: compiled from: NativeAdvancedShowManager.java */
    public class a implements NativeListener.TrackingExListener {
        public final /* synthetic */ CampaignEx a;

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

        public a(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            s0.a(campaign, c.this.c);
        }

        public void onLeaveApp() {
            c cVar = c.this;
            com.mbridge.msdk.advanced.middle.d dVar = cVar.d;
            if (dVar != null) {
                dVar.d(cVar.l);
            }
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            s0.a(campaign, c.this.c);
        }

        public void onStartRedirection(Campaign campaign, String str) {
            s0.b(this.a, c.this.c);
        }
    }

    @Override // com.mbridge.msdk.advanced.manager.a
    public void a(CampaignEx campaignEx, boolean z, String str) {
        if (this.e == null) {
            this.e = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.j);
        }
        this.e.a(new a(campaignEx));
        if (z && !TextUtils.isEmpty(str)) {
            com.mbridge.msdk.advanced.report.a.a(campaignEx, this.j, str);
        }
        campaignEx.setCampaignUnitId(this.j);
        this.e.a(campaignEx);
        if (!this.b.isReportClick()) {
            this.b.setReportClick(true);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
        }
        com.mbridge.msdk.advanced.middle.d dVar = this.d;
        if (dVar != null) {
            dVar.b(this.l);
        }
    }

    public c(Context context, String str, String str2) {
        super(context, str, str2);
    }
}
