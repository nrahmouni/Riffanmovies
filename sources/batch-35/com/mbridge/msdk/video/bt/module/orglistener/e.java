package com.mbridge.msdk.video.bt.module.orglistener;

import com.mbridge.msdk.video.bt.module.MBTempContainer;

/* JADX INFO: compiled from: ReportBTContainerErrorListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends MBTempContainer.k.a {
    private h b;
    private com.mbridge.msdk.foundation.same.report.metrics.c c;

    public e(com.mbridge.msdk.foundation.same.report.metrics.c cVar, h hVar) {
        this.b = hVar;
        this.c = cVar;
    }

    public void onError(String str) {
        super.onError(str);
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(this.c, str);
        }
    }
}
