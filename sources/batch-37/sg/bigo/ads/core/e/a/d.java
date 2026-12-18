package sg.bigo.ads.core.e.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import me.tatarka.bindingcollectionadapter2.recyclerview.R$styleable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.common.k;
import sg.bigo.ads.common.utils.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d {
    public int a;
    public String b;
    public int c;
    public int d;
    public JSONObject e;
    private String f;
    private String g;
    private String[] h;
    private String[] i;
    private String j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, String> f51l;
    private sg.bigo.ads.common.g m;

    public d(JSONObject jSONObject) {
        this(jSONObject, null);
    }

    public d(JSONObject jSONObject, sg.bigo.ads.common.g gVar) {
        this.m = gVar;
        this.e = jSONObject;
        this.f51l = new HashMap();
        this.a = jSONObject.optInt("type", 0);
        this.f = jSONObject.optString("value", "");
        this.b = jSONObject.optString("name", "");
        this.g = jSONObject.optString("uuid", "");
        this.k = jSONObject.optInt("expired");
        this.c = jSONObject.optInt("replace", 0);
        this.d = jSONObject.optInt("norepeat", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reg");
        if (jSONArrayOptJSONArray != null) {
            this.h = new String[jSONArrayOptJSONArray.length()];
            this.i = new String[jSONArrayOptJSONArray.length()];
            a(jSONArrayOptJSONArray);
        }
        this.j = jSONObject.optString("real_url");
    }

    private void a(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            if (jSONArray.optJSONObject(i) != null) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                this.h[i] = jSONObjectOptJSONObject.optString("token", "");
                this.i[i] = jSONObjectOptJSONObject.optString("value", "");
            }
        }
    }

    private boolean f() {
        return this.c == 1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private String g() {
        long jA;
        int iD;
        if (TextUtils.isEmpty(this.f) || TextUtils.isEmpty(this.b)) {
            return "";
        }
        String strTrim = this.f.trim();
        if (this.h != null && this.i != null && this.m != null) {
            for (int i = 0; i < this.h.length; i++) {
                String str = this.i[i];
                byte b = -1;
                switch (str.hashCode()) {
                    case -2138759690:
                        if (str.equals("regist_time")) {
                            b = 47;
                        }
                        break;
                    case -2076227591:
                        if (str.equals("timezone")) {
                            b = 21;
                        }
                        break;
                    case -1795462070:
                        if (str.equals("express_id")) {
                            b = 33;
                        }
                        break;
                    case -1600030548:
                        if (str.equals("resolution")) {
                            b = 17;
                        }
                        break;
                    case -1273393189:
                        if (str.equals("sec_price")) {
                            b = 36;
                        }
                        break;
                    case -1229750878:
                        if (str.equals("sec_bidder")) {
                            b = 37;
                        }
                        break;
                    case -1182905495:
                        if (str.equals("os_lang")) {
                            b = 13;
                        }
                        break;
                    case -1174888717:
                        if (str.equals("gps_adid")) {
                            b = 5;
                        }
                        break;
                    case -1007979832:
                        if (str.equals("os_ver")) {
                            b = 12;
                        }
                        break;
                    case -986522696:
                        if (str.equals("pkg_ch")) {
                            b = 10;
                        }
                        break;
                    case -986522112:
                        if (str.equals("pkg_vc")) {
                            b = 9;
                        }
                        break;
                    case -934795532:
                        if (str.equals("region")) {
                            b = 46;
                        }
                        break;
                    case -906980142:
                        if (str.equals("sdk_vc")) {
                            b = 23;
                        }
                        break;
                    case -820075192:
                        if (str.equals("vendor")) {
                            b = 14;
                        }
                        break;
                    case -793620671:
                        if (str.equals("app_key")) {
                            b = 6;
                        }
                        break;
                    case -777008198:
                        if (str.equals("click_prop")) {
                            b = 32;
                        }
                        break;
                    case -693230854:
                        if (str.equals("first_price")) {
                            b = 38;
                        }
                        break;
                    case -613897138:
                        if (str.equals("support_om")) {
                            b = 30;
                        }
                        break;
                    case -517414224:
                        if (str.equals("pkg_ver")) {
                            b = 8;
                        }
                        break;
                    case -424587677:
                        if (str.equals("first_bidder")) {
                            b = 39;
                        }
                        break;
                    case 3556:
                        if (str.equals("os")) {
                            b = 11;
                        }
                        break;
                    case 99677:
                        if (str.equals("dpi")) {
                            b = 18;
                        }
                        break;
                    case 104582:
                        if (str.equals("isp")) {
                            b = 16;
                        }
                        break;
                    case 106905:
                        if (str.equals("lan")) {
                            b = 19;
                        }
                        break;
                    case 106911:
                        if (str.equals("lat")) {
                            b = 27;
                        }
                        break;
                    case 107301:
                        if (str.equals("lng")) {
                            b = 28;
                        }
                        break;
                    case 107855:
                        if (str.equals("mac")) {
                            b = 44;
                        }
                        break;
                    case 108957:
                        if (str.equals("net")) {
                            b = 20;
                        }
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            b = 49;
                        }
                        break;
                    case 3053931:
                        if (str.equals("city")) {
                            b = 26;
                        }
                        break;
                    case 3165045:
                        if (str.equals("gaid")) {
                            b = 3;
                        }
                        break;
                    case 3184265:
                        if (str.equals("guid")) {
                            b = 2;
                        }
                        break;
                    case 3197719:
                        if (str.equals("hdid")) {
                            b = 45;
                        }
                        break;
                    case 3236040:
                        if (str.equals("imei")) {
                            b = 42;
                        }
                        break;
                    case 3236474:
                        if (str.equals("imsi")) {
                            b = 43;
                        }
                        break;
                    case 25209764:
                        if (str.equals("device_id")) {
                            b = 50;
                        }
                        break;
                    case 55126294:
                        if (str.equals("timestamp")) {
                            b = 0;
                        }
                        break;
                    case 92714869:
                        if (str.equals("af_id")) {
                            b = 29;
                        }
                        break;
                    case 104069929:
                        if (str.equals("model")) {
                            b = 15;
                        }
                        break;
                    case 109757585:
                        if (str.equals("state")) {
                            b = 25;
                        }
                        break;
                    case 440309782:
                        if (str.equals("advertising_id")) {
                            b = 4;
                        }
                        break;
                    case 530453763:
                        if (str.equals("click_module")) {
                            b = 35;
                        }
                        break;
                    case 702731954:
                        if (str.equals("click_source")) {
                            b = 34;
                        }
                        break;
                    case 957831062:
                        if (str.equals("country")) {
                            b = 24;
                        }
                        break;
                    case 1139786014:
                        if (str.equals("pkg_name")) {
                            b = 7;
                        }
                        break;
                    case 1139954915:
                        if (str.equals("pkg_sver")) {
                            b = 41;
                        }
                        break;
                    case 1505024451:
                        if (str.equals("local_timestamp_ms")) {
                            b = 1;
                        }
                        break;
                    case 1583758243:
                        if (str.equals("action_type")) {
                            b = 31;
                        }
                        break;
                    case 1793985248:
                        if (str.equals("loss_reason")) {
                            b = 40;
                        }
                        break;
                    case 1845546289:
                        if (str.equals("new_uid")) {
                            b = 48;
                        }
                        break;
                    case 1948386846:
                        if (str.equals("sdk_ver")) {
                            b = 22;
                        }
                        break;
                }
                String strValueOf = "0";
                switch (b) {
                    case 0:
                        jA = r.a();
                        strValueOf = String.valueOf(jA);
                        break;
                    case 1:
                        jA = System.currentTimeMillis();
                        strValueOf = String.valueOf(jA);
                        break;
                    case 2:
                        strValueOf = this.m.C();
                        break;
                    case 3:
                    case 4:
                    case 5:
                        strValueOf = this.m.A();
                        break;
                    case 6:
                        strValueOf = this.m.a();
                        break;
                    case 7:
                        strValueOf = this.m.b();
                        break;
                    case 8:
                        strValueOf = String.valueOf(this.m.c());
                        break;
                    case 9:
                        iD = this.m.d();
                        strValueOf = String.valueOf(iD);
                        break;
                    case 10:
                        strValueOf = this.m.e();
                        break;
                    case 11:
                        strValueOf = this.m.i();
                        break;
                    case R$styleable.RecyclerView_itemBinding /* 12 */:
                        strValueOf = this.m.j();
                        break;
                    case R$styleable.RecyclerView_layoutManager /* 13 */:
                    case 19:
                        strValueOf = this.m.k();
                        break;
                    case R$styleable.RecyclerView_lineManager /* 14 */:
                        strValueOf = this.m.l();
                        break;
                    case R$styleable.RecyclerView_normalAdapter /* 15 */:
                        strValueOf = this.m.m();
                        break;
                    case R$styleable.RecyclerView_reverseLayout /* 16 */:
                        strValueOf = this.m.n();
                        break;
                    case R$styleable.RecyclerView_spanCount /* 17 */:
                        strValueOf = this.m.o();
                        break;
                    case R$styleable.RecyclerView_stackFromEnd /* 18 */:
                        iD = this.m.p();
                        strValueOf = String.valueOf(iD);
                        break;
                    case 20:
                        strValueOf = this.m.r();
                        break;
                    case 21:
                        strValueOf = this.m.s();
                        break;
                    case 22:
                        strValueOf = this.m.y();
                        break;
                    case 23:
                        strValueOf = "50400";
                        break;
                    case 24:
                        strValueOf = this.m.t();
                        break;
                    case 25:
                        strValueOf = this.m.w();
                        break;
                    case 26:
                        strValueOf = this.m.x();
                        break;
                    case 27:
                    case 28:
                        break;
                    case 29:
                        strValueOf = this.m.B();
                        break;
                    case 30:
                        strValueOf = "1";
                        break;
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        if (this.f51l.containsKey(str)) {
                            strValueOf = this.f51l.get(str);
                            break;
                        }
                    default:
                        strValueOf = "";
                        break;
                }
                String str2 = this.h[i];
                if (strValueOf == null) {
                    strValueOf = "";
                }
                strTrim = strTrim.replace(str2, strValueOf);
            }
        }
        h hVar = i.a;
        if (strTrim == null || hVar == null || !hVar.n().a(8)) {
            return strTrim;
        }
        try {
            return strTrim.replace("{", "%7B").replace("}", "%7D");
        } catch (Exception unused) {
            return strTrim;
        }
    }

    public final void a(@NonNull String str, @NonNull String str2) {
        this.f51l.put(str, str2);
    }

    public final boolean a() {
        return "bigo_tracker".equals(this.g);
    }

    public final boolean b() {
        return this.k != 0 && r.a() / 1000 > ((long) this.k);
    }

    public final boolean c() {
        return this.a == 0;
    }

    @NonNull
    public final sg.bigo.ads.common.u.a d() {
        if (TextUtils.isEmpty(this.j)) {
            e();
            sg.bigo.ads.common.t.a.a(0, 3, "ThirdTrack", "getRealUrl url = " + this.j);
        }
        k.b aVar = null;
        if (c() && f()) {
            k kVar = c.a().d;
            if (kVar != null) {
                aVar = kVar.a(this.j);
                sg.bigo.ads.common.t.a.a(0, 3, "ThirdTrack", "replaceHost new url = " + aVar.a());
            } else {
                sg.bigo.ads.common.t.a.a(0, "ThirdTrack", "replaceHost handle is null, replace failed");
            }
        }
        if (aVar == null) {
            aVar = new k.a(this.j);
        }
        return new sg.bigo.ads.core.e.a(aVar);
    }

    public final void e() {
        this.j = g();
        sg.bigo.ads.common.t.a.a(0, 3, "ThirdTrack", "updateRealUrl url = " + this.j);
        JSONObject jSONObject = this.e;
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("real_url", this.j);
            } catch (JSONException unused) {
            }
        }
    }

    public final String toString() {
        return "type=" + this.a + ",name=" + this.b + ",url=" + this.j;
    }
}
