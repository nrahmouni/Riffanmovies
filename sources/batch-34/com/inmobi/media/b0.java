package com.inmobi.media;

import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b0 extends Lambda implements vh.l {
    public final /* synthetic */ c0 a;
    public final /* synthetic */ AdQualityResult b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, AdQualityResult adQualityResult) {
        super(1);
        this.a = c0Var;
        this.b = adQualityResult;
    }

    public final Object invoke(Object obj) {
        La la;
        La la2;
        i9 i9Var = (i9) obj;
        if (c4.d.equals(i9Var)) {
            wh.p.g("AdQualityBeaconExecutor", "tag");
            wh.p.g("no network... skipping cleanup", "message");
            Log.i("AdQualityBeaconExecutor", "no network... skipping cleanup");
        } else {
            wh.p.g("AdQualityBeaconExecutor", "tag");
            wh.p.g("beacon hit completed... cleaning up", "message");
            Log.i("AdQualityBeaconExecutor", "beacon hit completed... cleaning up");
            if (i9Var == null) {
                WeakReference weakReference = (WeakReference) this.a.d.get(this.b.getBeaconUrl());
                if (weakReference != null && (la2 = (La) weakReference.get()) != null) {
                    la2.a.b("window.mraidview.broadcastEvent('AdReportSuccess')");
                }
            } else {
                WeakReference weakReference2 = (WeakReference) this.a.d.get(this.b.getBeaconUrl());
                if (weakReference2 != null && (la = (La) weakReference2.get()) != null) {
                    la.a.b("window.mraidview.broadcastEvent('AdReportFailed')");
                }
            }
            c0 c0Var = this.a;
            AdQualityResult adQualityResult = this.b;
            c0Var.getClass();
            wh.p.g(adQualityResult, IronSourceConstants.EVENTS_RESULT);
            try {
                ScheduledExecutorService scheduledExecutorService = e0.a;
                f0 f0Var = (f0) Db.a.getValue();
                f0Var.getClass();
                wh.p.g(adQualityResult, IronSourceConstants.EVENTS_RESULT);
                Log.i("AdQualityDao", "de-queueing");
                f0Var.a("image_location=?", new String[]{adQualityResult.getImageLocation()});
                if (f0Var.b != null) {
                    Log.i("AdQualityDao", "sending callback - dequeue");
                }
                if (adQualityResult.getImageLocation().length() == 0) {
                    wh.p.g("AdQualityBeaconExecutor", "tag");
                    wh.p.g("no image to clear. clean up done.", "message");
                    Log.i("AdQualityBeaconExecutor", "no image to clear. clean up done.");
                } else {
                    File file = new File(adQualityResult.getImageLocation());
                    wh.p.g("AdQualityBeaconExecutor", "tag");
                    wh.p.g("deleting file", "message");
                    Log.i("AdQualityBeaconExecutor", "deleting file");
                    String str = "delete file result - " + file.delete();
                    wh.p.g("AdQualityBeaconExecutor", "tag");
                    wh.p.g(str, "message");
                    Log.i("AdQualityBeaconExecutor", str);
                }
            } catch (Exception e) {
                wh.p.g("AdQualityBeaconExecutor", "tag");
                wh.p.g("exception while cleanup", "message");
                Log.e("AdQualityBeaconExecutor", "exception while cleanup", e);
            }
        }
        return ih.s.a;
    }
}
