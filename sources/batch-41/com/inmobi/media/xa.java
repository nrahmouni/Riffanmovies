package com.inmobi.media;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class xa implements o0 {
    public final AdQualityResult a;

    public xa(AdQualityResult adQualityResult) {
        wh.p.g(adQualityResult, "result");
        this.a = adQualityResult;
    }

    @Override // com.inmobi.media.o0
    public final Object a() {
        boolean z;
        try {
            ScheduledExecutorService scheduledExecutorService = e0.a;
            ((f0) Db.a.getValue()).a(this.a);
            z = true;
        } catch (SQLiteException e) {
            wh.p.g("QueueProcess", "tag");
            wh.p.g("failed to queue the result", "message");
            Log.e("QueueProcess", "failed to queue the result", e);
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
