package com.inmobi.media;

import android.content.ContentValues;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f0 extends R1 {
    public c0 b;

    public final Object a(ContentValues contentValues) {
        wh.p.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("image_location");
        String asString2 = contentValues.getAsString("beacon_url");
        String asString3 = contentValues.getAsString("sdk_model_result");
        String asString4 = contentValues.getAsString("extras");
        if ((asString2 != null && asString2.length() != 0) || (asString != null && asString.length() != 0)) {
            wh.p.d(asString);
            wh.p.d(asString2);
            return new AdQualityResult(asString, asString3, asString2, asString4);
        }
        String asString5 = contentValues.getAsString("id");
        wh.p.f(asString5, "getAsString(...)");
        a("id=?", new String[]{asString5});
        return null;
    }

    public f0() {
        super("ad_quality_db", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, image_location TEXT NOT NULL, sdk_model_result TEXT, beacon_url TEXT NOT NULL, extras TEXT)");
    }

    public final ContentValues b(Object obj) {
        AdQualityResult adQualityResult = (AdQualityResult) obj;
        wh.p.g(adQualityResult, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_location", adQualityResult.getImageLocation());
        String sdkModelResult = adQualityResult.getSdkModelResult();
        if (sdkModelResult == null) {
            sdkModelResult = "";
        }
        contentValues.put("sdk_model_result", sdkModelResult);
        contentValues.put("beacon_url", adQualityResult.getBeaconUrl());
        contentValues.put("extras", adQualityResult.getExtras());
        return contentValues;
    }

    public final void a(AdQualityResult adQualityResult) {
        wh.p.g(adQualityResult, "result");
        Log.i("AdQualityDao", "queueing");
        a((Object) adQualityResult);
        c0 c0Var = this.b;
        if (c0Var != null) {
            Log.i("AdQualityDao", "sending callback - queued");
            wh.p.g("AdQualityBeaconExecutor", "tag");
            wh.p.g("item update callback received", "message");
            Log.i("AdQualityBeaconExecutor", "item update callback received");
            if (c0Var.c.get()) {
                wh.p.g("AdQualityBeaconExecutor", "tag");
                wh.p.g("resume executor", "message");
                Log.i("AdQualityBeaconExecutor", "resume executor");
                c0Var.c.set(false);
                a0 a0Var = new a0(c0Var);
                wh.p.g(a0Var, "execute");
                ScheduledExecutorService scheduledExecutorService = e0.a;
                e0.a(new c(a0Var));
            }
        }
    }
}
