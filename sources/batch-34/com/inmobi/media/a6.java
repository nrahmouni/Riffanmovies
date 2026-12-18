package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a6 extends l9 {
    public final AdQualityResult y;
    public final AdConfig.AdQualityConfig z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(AdQualityResult adQualityResult, Kc kc, AdConfig.AdQualityConfig adQualityConfig) {
        super("POST", adQualityResult.getBeaconUrl(), kc, false, null, com.ironsource.zb.L, 64);
        wh.p.g(adQualityResult, IronSourceConstants.EVENTS_RESULT);
        wh.p.g(kc, "uidMap");
        wh.p.g(adQualityConfig, "config");
        this.y = adQualityResult;
        this.z = adQualityConfig;
    }

    public final void f() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        wh.p.g("JsonBeaconRequest", "tag");
        wh.p.g("preparing beacon request", "message");
        Log.i("JsonBeaconRequest", "preparing beacon request");
        ((l9) this).t = false;
        ((l9) this).u = false;
        ((l9) this).x = false;
        ((l9) this).v = false;
        super.f();
        wh.p.g("JsonBeaconRequest", "tag");
        wh.p.g("getScreenshot", "message");
        Log.i("JsonBeaconRequest", "getScreenshot");
        if (this.y.getImageLocation().length() > 0) {
            wh.p.g("JsonBeaconRequest", "tag");
            wh.p.g("screen shot image found in DB", "message");
            Log.i("JsonBeaconRequest", "screen shot image found in DB");
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.y.getImageLocation());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (bitmapDecodeFile != null) {
                    bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                wh.p.f(byteArray, "toByteArray(...)");
                if (byteArray.length != 0 && (jSONObject2 = ((l9) this).l) != null) {
                    jSONObject2.put("screenshotImageByte", Base64.encodeToString(byteArray, 0));
                }
            } catch (FileNotFoundException e) {
                wh.p.g("JsonBeaconRequest", "tag");
                wh.p.g("image file not found...", "message");
                Log.e("JsonBeaconRequest", "image file not found...", e);
                wh.p.g("JsonBeaconRequest", "tag");
                wh.p.g("result produced no screenshot", "message");
                Log.i("JsonBeaconRequest", "result produced no screenshot");
            }
        } else {
            wh.p.g("JsonBeaconRequest", "tag");
            wh.p.g("result produced no screenshot", "message");
            Log.i("JsonBeaconRequest", "result produced no screenshot");
        }
        wh.p.g("JsonBeaconRequest", "tag");
        wh.p.g("getExtras", "message");
        Log.i("JsonBeaconRequest", "getExtras");
        try {
            if (y2.a(this.y.getExtras())) {
                String extras = this.y.getExtras();
                if (extras != null && (jSONObject = ((l9) this).l) != null) {
                    jSONObject.put("templateInfo", new JSONObject(extras));
                }
            } else {
                wh.p.g("JsonBeaconRequest", "tag");
                wh.p.g("result has no extras", "message");
                Log.i("JsonBeaconRequest", "result has no extras");
            }
        } catch (JSONException e2) {
            wh.p.g("JsonBeaconRequest", "tag");
            wh.p.g("error while adding extras", "message");
            Log.e("JsonBeaconRequest", "error while adding extras", e2);
        }
        wh.p.g("JsonBeaconRequest", "tag");
        wh.p.g("getExtras", "message");
        Log.i("JsonBeaconRequest", "getExtras");
        if (!y2.a(this.y.getSdkModelResult())) {
            wh.p.g("JsonBeaconRequest", "tag");
            wh.p.g("result has no model info", "message");
            Log.i("JsonBeaconRequest", "result has no model info");
        } else {
            JSONObject jSONObject3 = ((l9) this).l;
            if (jSONObject3 != null) {
                jSONObject3.put("sdkModelInfo", this.y.getSdkModelResult());
            }
        }
    }
}
