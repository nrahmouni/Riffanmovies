package sg.bigo.ads.api.core;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class j implements sg.bigo.ads.api.a.e {
    public sg.bigo.ads.api.a.f[] e;
    public sg.bigo.ads.api.a.f f;
    public long a = 0L;
    public String b = "en";
    public String c = kf.b.ANONYMOUS_REGION_ID;
    public String d = kf.b.ANONYMOUS_REGION_ID;
    public String g = kf.b.ANONYMOUS_REGION_ID;
    public String h = kf.b.ANONYMOUS_REGION_ID;
    public int i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61j = 0;

    @NonNull
    public sg.bigo.ads.api.a.e.b l = new sg.bigo.ads.api.a.e.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public sg.bigo.ads.api.a.e.a f63m = new sg.bigo.ads.api.a.e.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public sg.bigo.ads.api.a.e.c[] f62k = new sg.bigo.ads.api.a.e.c[0];

    private void a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new k(jSONObjectOptJSONObject));
                }
            }
            k[] kVarArr = new k[arrayList.size()];
            this.e = kVarArr;
            this.e = (sg.bigo.ads.api.a.f[]) arrayList.toArray(kVarArr);
        }
    }

    public final String a() {
        return this.c;
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optLong("form_id", 0L);
            this.c = jSONObject.optString(UnifiedMediationParams.KEY_TITLE, kf.b.ANONYMOUS_REGION_ID);
            this.b = jSONObject.optString("ad_lang", "en");
            this.d = jSONObject.optString(UnifiedMediationParams.KEY_DESCRIPTION, kf.b.ANONYMOUS_REGION_ID);
            this.g = jSONObject.optString("purpose", kf.b.ANONYMOUS_REGION_ID);
            this.i = jSONObject.optInt(kf.b.ATTR_TTS_COLOR, 0);
            this.f61j = jSONObject.optInt("form_style_id", 0);
            this.h = jSONObject.optString("extra", kf.b.ANONYMOUS_REGION_ID);
            a(jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icon");
            if (jSONObjectOptJSONObject != null) {
                this.f = new k(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("questions");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null) {
                        arrayList.add(new sg.bigo.ads.api.a.e.c(jSONObjectOptJSONObject2));
                    }
                }
                sg.bigo.ads.api.a.e.c[] cVarArr = new sg.bigo.ads.api.a.e.c[arrayList.size()];
                this.f62k = cVarArr;
                this.f62k = (sg.bigo.ads.api.a.e.c[]) arrayList.toArray(cVarArr);
            }
            sg.bigo.ads.api.a.e.b bVar = this.l;
            String strOptString = jSONObject.optString("privacy", kf.b.ANONYMOUS_REGION_ID);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    bVar.a = jSONObject2.optString("name", kf.b.ANONYMOUS_REGION_ID);
                    bVar.b = jSONObject2.optString("url", kf.b.ANONYMOUS_REGION_ID);
                } catch (JSONException unused) {
                }
            }
            sg.bigo.ads.api.a.e.a aVar = this.f63m;
            String strOptString2 = jSONObject.optString("feedback", kf.b.ANONYMOUS_REGION_ID);
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString2);
            aVar.a = jSONObject3.optString(UnifiedMediationParams.KEY_TITLE, kf.b.ANONYMOUS_REGION_ID);
            aVar.b = jSONObject3.optString(UnifiedMediationParams.KEY_DESCRIPTION, kf.b.ANONYMOUS_REGION_ID);
            aVar.c = jSONObject3.optString(UnifiedMediationParams.KEY_CTA, kf.b.ANONYMOUS_REGION_ID);
            aVar.d = jSONObject3.optString("land_url", kf.b.ANONYMOUS_REGION_ID);
        } catch (JSONException unused2) {
        }
    }

    public final String b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }

    public final int d() {
        return this.i;
    }

    public final String e() {
        return this.b;
    }

    public final int f() {
        return this.f61j;
    }

    public final String g() {
        return this.h;
    }

    public final String h() {
        return this.g;
    }

    public final sg.bigo.ads.api.a.f[] i() {
        return this.e;
    }

    public final sg.bigo.ads.api.a.f j() {
        sg.bigo.ads.api.a.f[] fVarArr = this.e;
        if (fVarArr == null || fVarArr.length <= 0) {
            return null;
        }
        return fVarArr[0];
    }

    public final sg.bigo.ads.api.a.f k() {
        return this.f;
    }

    public final sg.bigo.ads.api.a.e.b l() {
        return this.l;
    }

    public final sg.bigo.ads.api.a.e.c[] m() {
        return this.f62k;
    }

    public final sg.bigo.ads.api.a.e.a n() {
        return this.f63m;
    }
}
