package io.bidmachine.rendering.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import fi.b0;
import fi.c;
import fi.y;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.util.UtilsKt;
import java.util.ArrayList;
import kf.b;
import kotlin.Result;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class PrivacySheetParamsParser {
    public static final PrivacySheetParamsParser INSTANCE = new PrivacySheetParamsParser();

    private PrivacySheetParamsParser() {
    }

    private final PrivacySheetParams.ActionType a(String str) {
        for (PrivacySheetParams.ActionType actionType : PrivacySheetParams.ActionType.values()) {
            if (y.B(actionType.name(), str, true)) {
                return actionType;
            }
        }
        return null;
    }

    private final Bitmap b(String str) {
        Object objM12constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            byte[] bytes = str.getBytes(c.b);
            p.f(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDecodeBase64$default = UtilsKt.decodeBase64$default(bytes, 0, 1, null);
            objM12constructorimpl = Result.m12constructorimpl(bArrDecodeBase64$default == null ? null : BitmapFactory.decodeByteArray(bArrDecodeBase64$default, 0, bArrDecodeBase64$default.length));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM12constructorimpl = Result.m12constructorimpl(kotlin.c.a(th));
        }
        return (Bitmap) (Result.m17isFailureimpl(objM12constructorimpl) ? null : objM12constructorimpl);
    }

    public static final PrivacySheetParams parseJson(String str) {
        Object objM12constructorimpl;
        p.g(str, "json");
        PrivacySheetParamsParser privacySheetParamsParser = INSTANCE;
        try {
            Result.a aVar = Result.Companion;
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(UnifiedMediationParams.KEY_TITLE);
            String strOptString2 = jSONObject.optString("subtitle");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            } else {
                p.f(jSONArrayOptJSONArray, "rootObject.optJSONArray(\"actions\") ?: JSONArray()");
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                String strOptString3 = jSONObject2.optString("type");
                p.f(strOptString3, "actionObject.optString(\"type\")");
                PrivacySheetParams.ActionType actionTypeA = privacySheetParamsParser.a(strOptString3);
                if (actionTypeA != null) {
                    String strOptString4 = jSONObject2.optString(UnifiedMediationParams.KEY_TITLE);
                    String strOptString5 = jSONObject2.optString(b.TAG_DATA);
                    String strOptString6 = jSONObject2.optString("icon");
                    p.f(strOptString6, "it");
                    if (!(!b0.k0(strOptString6))) {
                        strOptString6 = null;
                    }
                    Bitmap bitmapB = strOptString6 != null ? privacySheetParamsParser.b(strOptString6) : null;
                    p.f(strOptString4, "actionTitle");
                    p.f(strOptString5, b.TAG_DATA);
                    arrayList.add(new PrivacySheetParams.Action(actionTypeA, strOptString4, strOptString5, bitmapB));
                }
            }
            p.f(strOptString, UnifiedMediationParams.KEY_TITLE);
            p.f(strOptString2, "subtitle");
            objM12constructorimpl = Result.m12constructorimpl(new PrivacySheetParams(strOptString, strOptString2, arrayList));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM12constructorimpl = Result.m12constructorimpl(kotlin.c.a(th));
        }
        return (PrivacySheetParams) (Result.m17isFailureimpl(objM12constructorimpl) ? null : objM12constructorimpl);
    }
}
