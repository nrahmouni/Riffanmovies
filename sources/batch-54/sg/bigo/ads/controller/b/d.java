package sg.bigo.ads.controller.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.core.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d extends e {
    public final r a;
    public final sg.bigo.ads.common.h.a.a e;
    public final sg.bigo.ads.core.d.a.a f;
    public final sg.bigo.ads.core.b.a.a g;

    public d(@NonNull Context context) {
        super(context);
        this.a = new r();
        this.e = new sg.bigo.ads.common.h.a.a();
        this.f = new sg.bigo.ads.core.d.a.a();
        this.g = new sg.bigo.ads.core.b.a.a();
    }

    public final void a(Context context) {
        super.a(context);
        if (!TextUtils.isEmpty(((e) this).w)) {
            try {
                d(new JSONObject(((e) this).w));
            } catch (JSONException unused) {
            }
        }
        if (!TextUtils.isEmpty(((e) this).v)) {
            try {
                a(new JSONObject(((e) this).v));
            } catch (JSONException unused2) {
            }
        }
        if (!TextUtils.isEmpty(((e) this).u)) {
            try {
                b(new JSONObject(((e) this).u));
            } catch (JSONException unused3) {
            }
        }
        if (TextUtils.isEmpty(((e) this).x)) {
            return;
        }
        try {
            c(new JSONObject(((e) this).x));
        } catch (JSONException unused4) {
        }
    }

    public final void a(JSONObject jSONObject) {
        this.a.a(jSONObject);
    }

    public final String b() {
        return "GlobalConfigData";
    }

    public final void b(JSONObject jSONObject) {
        this.e.a(jSONObject);
    }

    public final void c(JSONObject jSONObject) {
        this.f.a(jSONObject);
    }

    public final void d(JSONObject jSONObject) {
        this.g.a(jSONObject);
    }

    @NonNull
    public final r m() {
        return this.a;
    }

    @NonNull
    public final String toString() {
        return "GlobalConfigData{huaweiAdIdInfo=" + ((e) this).h + ", googleAdIdInfo=" + ((e) this).i + ", location=" + ((e) this).j + ", state=" + ((e) this).m + ", configId=" + ((e) this).n + ", interval=" + ((e) this).o + ", token='" + ((e) this).p + "', antiBan='" + ((e) this).q + "', strategy=" + ((e) this).r + ", abflags='" + ((e) this).s + "', country='" + ((e) this).t + "', creatives='" + ((e) this).u + "', trackConfig='" + ((e) this).v + "', callbackConfig='" + ((e) this).w + "', reportConfig='" + ((e) this).x + "', appCheckConfig='" + ((e) this).y + "', uid='" + ((e) this).z + "', maxRequestNum=" + ((e) this).A + ", negFeedbackState=" + ((e) this).B + ", omUrl='" + ((e) this).C + "', globalSwitch=" + ((e) this).E.a + ", bannerJsUrl='" + ((e) this).D + "', reqCountry='" + ((e) this).L + "', appFlag='" + ((e) this).N + "'}";
    }
}
