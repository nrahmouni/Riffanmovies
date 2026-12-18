package com.applovin.impl.sdk.ad;

import android.net.Uri;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t3;
import com.applovin.impl.v4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a extends b {
    private final String m;
    private final String n;
    private final String o;
    private final t3 p;

    public static a a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        JSONObject jSONObject2;
        if (jSONObject == null || (jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", null)) == null) {
            return null;
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, "ads", new JSONArray()), 0, null);
        if (jSONObject3 == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject3, "html", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String string2 = JsonUtils.getString(jSONObject3, "video", "");
        JsonUtils.putString(jSONObject3, "html", JsonUtils.getString(jSONObject, "original_html_source", ""));
        JsonUtils.putString(jSONObject3, "video", JsonUtils.getString(jSONObject, "original_video_uri_string", ""));
        a aVar = new a(jSONObject3, jSONObject2, kVar);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray());
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i, null);
            if (objectAtIndex instanceof String) {
                String str = (String) objectAtIndex;
                if (!TextUtils.isEmpty(str)) {
                    aVar.a(Uri.parse(str));
                }
            }
        }
        aVar.d(string);
        if (StringUtils.isValidString(string2)) {
            aVar.d(Uri.parse(string2));
        }
        return aVar;
    }

    public void d(String str) {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("html", str);
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            JsonUtils.putString(((AppLovinAdBase) this).adObject, "html", str);
        }
    }

    public com.applovin.impl.adview.e.a n1() {
        return a(getIntFromAdObject("expandable_style", com.applovin.impl.adview.e.a.d.b()));
    }

    private String r1() {
        return getStringFromAdObject("stream_url", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(v4 v4Var) {
        v4Var.b("html", this.m);
        v4Var.b("stream_url", this.o);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean M0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean Q0() {
        return containsKeyForAdObject("stream_url");
    }

    @Override // com.applovin.impl.sdk.ad.b
    public String S() {
        return this.n;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public void S0() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.a(new Consumer() { // from class: com.applovin.impl.sdk.ad.d
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    this.f183a.t((v4) obj);
                }
            });
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            JsonUtils.putString(((AppLovinAdBase) this).adObject, "html", this.m);
            JsonUtils.putString(((AppLovinAdBase) this).adObject, "stream_url", this.o);
        }
    }

    @Override // com.applovin.impl.sdk.ad.b
    public t3 getAdEventTracker() {
        return this.p;
    }

    public JSONObject getOriginalFullResponse() {
        JSONObject jSONObjectDeepCopy;
        JSONObject jSONObjectA;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedFullResponse;
        if (v4Var != null) {
            jSONObjectA = v4Var.a();
        } else {
            synchronized (((AppLovinAdBase) this).fullResponseLock) {
                jSONObjectDeepCopy = JsonUtils.deepCopy(((AppLovinAdBase) this).fullResponse);
            }
            jSONObjectA = jSONObjectDeepCopy;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObjectA, "ads", new JSONArray());
        if (jSONArray.length() > 0) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, 0, new JSONObject());
            JsonUtils.putString(jSONObject, "html", this.m);
            JsonUtils.putString(jSONObject, "video", this.n);
            JsonUtils.putString(jSONObject, "stream_url", this.o);
        }
        return jSONObjectA;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean isOpenMeasurementEnabled() {
        if (((AppLovinAdBase) this).sdk.d0().e()) {
            return true;
        }
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri m() {
        String stringFromAdObject = getStringFromAdObject("click_url", "");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    public String o1() {
        return getStringFromAdObject("html", "");
    }

    public float p1() {
        return getFloatFromAdObject("mraid_close_delay_graphic", 0.0f);
    }

    public String q1() {
        return this.o;
    }

    public boolean t1() {
        if (((AppLovinAdBase) this).adObject.has("close_button_expandable_hidden")) {
            return getBooleanFromAdObject("close_button_expandable_hidden", Boolean.FALSE);
        }
        return true;
    }

    public void u1() {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.c("stream_url");
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            ((AppLovinAdBase) this).adObject.remove("stream_url");
        }
    }

    public a(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        super(jSONObject, jSONObject2, kVar);
        this.m = o1();
        this.n = s1();
        this.o = r1();
        this.p = new t3(this);
    }

    public boolean hasVideoUrl() {
        if (w0() != null) {
            return true;
        }
        return false;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri n0() {
        String stringFromAdObject = getStringFromAdObject("video_click_url", "");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return m();
    }

    public String s1() {
        return getStringFromAdObject("video", "");
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri w0() {
        String strR1 = r1();
        if (StringUtils.isValidString(strR1)) {
            return Uri.parse(strR1);
        }
        String strS1 = s1();
        if (StringUtils.isValidString(strS1)) {
            return Uri.parse(strS1);
        }
        return null;
    }

    public void d(Uri uri) {
        v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("video", uri.toString());
            return;
        }
        synchronized (((AppLovinAdBase) this).adObjectLock) {
            JsonUtils.putString(((AppLovinAdBase) this).adObject, "video", uri.toString());
        }
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "original_html_source", this.m);
        JsonUtils.putString(jSONObject, "original_video_uri_string", this.n);
        JsonUtils.putString(jSONObject, "original_video_stream_uri_string", this.o);
        ArrayList arrayList = new ArrayList();
        Iterator it = l().iterator();
        while (it.hasNext()) {
            arrayList.add(((Uri) it.next()).toString());
        }
        JsonUtils.putJsonArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray((Collection) arrayList));
        v4 v4Var = ((AppLovinAdBase) this).synchronizedFullResponse;
        if (v4Var != null) {
            JsonUtils.putJSONObject(jSONObject, "full_response", v4Var.a());
        } else {
            synchronized (((AppLovinAdBase) this).fullResponseLock) {
                JsonUtils.putJSONObject(jSONObject, "full_response", ((AppLovinAdBase) this).fullResponse);
            }
        }
        return jSONObject;
    }
}
