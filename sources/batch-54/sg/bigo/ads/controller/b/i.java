package sg.bigo.ads.controller.b;

import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.k;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class i implements l, sg.bigo.ads.common.f {
    private final g a = new g();
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f71j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f72l;
    public String m;
    public boolean n;
    public String o;
    public List<sg.bigo.ads.api.a.a> p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f73q;
    public String r;
    public m s;
    public int t;
    public int u;
    public boolean v;
    public int w;

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.c == 4 && !jSONObject.has("interstitial_video_style")) {
                jSONObject = new JSONObject().put("interstitial_video_style", jSONObject);
            }
            this.s = new j(jSONObject);
        } catch (JSONException unused) {
        }
    }

    public String a() {
        return this.b;
    }

    public void a(@NonNull Parcel parcel) {
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.f71j ? 1 : 0);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(this.f72l);
        parcel.writeString(this.m);
        parcel.writeInt(this.n ? 1 : 0);
        parcel.writeString(this.o);
        n.a(parcel, this.p);
        parcel.writeInt(this.t);
        parcel.writeString(this.r);
        m mVar = this.s;
        parcel.writeString(mVar == null ? null : mVar.toString());
        parcel.writeInt(this.v ? 1 : 0);
        parcel.writeInt(this.u);
        parcel.writeInt(this.w);
        n.a(parcel, this.a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0140 */
    /* JADX WARN: Code duplicated, block: B:76:0x0145 */
    public boolean a(JSONObject jSONObject) {
        boolean z;
        if (jSONObject == null) {
            sg.bigo.ads.common.t.a.a(0, "Slot", "parseData error, jsonObject is null.");
            return false;
        }
        this.d = jSONObject.optInt("countdown", 5);
        this.c = jSONObject.optInt("ad_type", -1);
        this.b = jSONObject.optString("strategy_id", "");
        this.e = jSONObject.optInt("req_once_load_timeout", 15);
        this.f = jSONObject.optInt("media_strategy", 0);
        this.g = jSONObject.optInt("webview_enforce_duration", 0) * 1000;
        this.h = jSONObject.optInt("video_direction", 0);
        this.i = sg.bigo.ads.api.core.b.d(this.c) || jSONObject.optInt("video_replay", 1) == 1;
        this.f71j = sg.bigo.ads.api.core.b.d(this.c) || jSONObject.optInt("video_mute", 0) == 0;
        this.k = jSONObject.optInt("banner_auto_refresh", 0) == 1;
        this.f72l = jSONObject.optInt("banner_refresh_interval", 20);
        this.m = jSONObject.optString("slot", "");
        this.n = jSONObject.optInt("state", 1) == 1;
        this.o = jSONObject.optString("placement_id", "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("express_list");
        this.p = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                a aVar = new a();
                if (jSONObjectOptJSONObject == null) {
                    sg.bigo.ads.common.t.a.a(0, "AdExpress", "parseData error, jsonObject is null.");
                } else {
                    aVar.a = jSONObjectOptJSONObject.optLong("id", 0L);
                    aVar.b = jSONObjectOptJSONObject.optString("name", "");
                    aVar.c = jSONObjectOptJSONObject.optString("url", "");
                    aVar.d = jSONObjectOptJSONObject.optString("md5", "");
                    aVar.e = jSONObjectOptJSONObject.optString("style", "");
                    aVar.f = jSONObjectOptJSONObject.optString("ad_types", "");
                    aVar.g = jSONObjectOptJSONObject.optString("file_id", "");
                    if (aVar.a != 0 && !TextUtils.isEmpty(aVar.b) && !TextUtils.isEmpty(aVar.c) && !TextUtils.isEmpty(aVar.d) && !TextUtils.isEmpty(aVar.f) && !TextUtils.isEmpty(aVar.g)) {
                        z = true;
                    }
                    if (z) {
                        this.p.add(aVar);
                    }
                }
                z = false;
                if (z) {
                    this.p.add(aVar);
                }
            }
        }
        this.f73q = jSONObject.optString("abflags");
        this.t = jSONObject.optInt("playable", 0);
        this.r = jSONObject.optString("style_id");
        a(jSONObject.optString("interstitial_style_config"));
        this.v = jSONObject.optInt("banner_multiple_click", 1) == 1;
        this.u = jSONObject.optInt("companion_render", 0);
        this.w = jSONObject.optInt("auc_mode", 0);
        g gVar = this.a;
        gVar.a = jSONObject.optInt("video_click_mode", 1) == 1;
        gVar.b = jSONObject.optInt("native_ad_view_clickable", 0) == 1;
        gVar.c = jSONObject.optInt("native_ad_click_type", 0);
        if (this.n) {
            return (TextUtils.isEmpty(this.m) || TextUtils.isEmpty(this.o)) ? false : true;
        }
        return true;
    }

    public int b() {
        return this.c;
    }

    public void b(@NonNull Parcel parcel) {
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = parcel.readInt() != 0;
        this.f71j = parcel.readInt() != 0;
        this.k = parcel.readInt() != 0;
        this.f72l = parcel.readInt();
        this.m = parcel.readString();
        this.n = parcel.readInt() != 0;
        this.o = parcel.readString();
        this.p = n.a(parcel, new sg.bigo.ads.common.f.a<sg.bigo.ads.api.a.a>() { // from class: sg.bigo.ads.controller.b.i.1
            public final /* synthetic */ sg.bigo.ads.common.f a() {
                return new a();
            }
        });
        this.t = n.a(parcel, 0);
        this.r = n.a(parcel, "");
        a(n.a(parcel, ""));
        this.v = n.b(parcel, true);
        this.u = n.a(parcel, 0);
        this.w = n.a(parcel, 0);
        n.b(parcel, this.a);
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return this.h;
    }

    public boolean h() {
        return this.i;
    }

    public boolean i() {
        return this.f71j;
    }

    public boolean j() {
        return this.k;
    }

    public int k() {
        return this.f72l;
    }

    public String l() {
        return this.m;
    }

    public boolean m() {
        return this.n;
    }

    public String n() {
        return this.o;
    }

    public String o() {
        return this.f73q;
    }

    public String p() {
        return this.r;
    }

    @NonNull
    public m q() {
        if (this.s == null) {
            this.s = new j(new JSONObject());
        }
        return this.s;
    }

    public int r() {
        return this.t;
    }

    public boolean s() {
        return this.t == 1;
    }

    public boolean t() {
        return this.u == 1;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<sg.bigo.ads.api.a.a> list = this.p;
        if (list != null) {
            for (sg.bigo.ads.api.a.a aVar : list) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(aVar);
            }
        }
        return "{strategyId=" + this.b + ", adType=" + this.c + ", countdown=" + this.d + ", reqTimeout=" + this.e + ", mediaStrategy=" + this.f + ", webViewEnforceDuration=" + this.g + ", videoDirection=" + this.h + ", videoReplay=" + this.i + ", videoMute=" + this.f71j + ", bannerAutoRefresh=" + this.k + ", bannerRefreshInterval=" + this.f72l + ", slotId='" + this.m + "', state=" + this.n + ", placementId='" + this.o + "', express=[" + sb.toString() + "], styleId=" + this.r + ", playable=" + this.t + ", isCompanionRenderSupport=" + this.u + ", aucMode=" + this.w + ", nativeAdClickConfig=" + this.a + '}';
    }

    public boolean u() {
        return this.v;
    }

    public int v() {
        return this.w;
    }

    public boolean w() {
        return this.w == 3;
    }

    @NonNull
    public k x() {
        return this.a;
    }
}
