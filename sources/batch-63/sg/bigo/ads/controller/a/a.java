package sg.bigo.ads.controller.a;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.n;
import sg.bigo.ads.common.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a extends sg.bigo.ads.common.e {
    public boolean a;
    public boolean e;
    public String f;
    public final sg.bigo.ads.controller.a.a.c g;
    public final sg.bigo.ads.controller.a.a.b h;
    public final sg.bigo.ads.controller.a.a.b i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final sg.bigo.ads.controller.a.a.f f68j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final sg.bigo.ads.controller.a.a.e f69k;
    public final sg.bigo.ads.controller.a.a.h l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final sg.bigo.ads.controller.a.a.d f70m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f71n;
    private boolean o;

    public a(@NonNull Context context, sg.bigo.ads.api.a.h hVar) {
        super(context);
        this.g = new sg.bigo.ads.controller.a.a.c(sg.bigo.ads.b.a());
        this.h = new sg.bigo.ads.controller.a.a.b(sg.bigo.ads.b.b(), kf.b.ANONYMOUS_REGION_ID);
        this.i = new sg.bigo.ads.controller.a.a.b(sg.bigo.ads.b.c(), sg.bigo.ads.b.d());
        this.f68j = new sg.bigo.ads.controller.a.a.f();
        this.f69k = new sg.bigo.ads.controller.a.a.e();
        this.l = new sg.bigo.ads.controller.a.a.h();
        this.f70m = new sg.bigo.ads.controller.a.a.d(hVar);
        this.f = "SDK";
        this.o = false;
    }

    private static JSONObject a(JSONObject jSONObject) {
        return jSONObject != null ? jSONObject : new JSONObject();
    }

    public final String a() {
        return "bigoad_antiban_config.dat";
    }

    @NonNull
    public final h a(String str, String str2, Map<String, String> map, String str3, int i) {
        if (TextUtils.isEmpty(str)) {
            return h.a(kf.b.ANONYMOUS_REGION_ID, false, 4003, "config content is empty");
        }
        String strTrim = str.trim();
        boolean zStartsWith = strTrim.startsWith("{");
        final ArrayList arrayList = new ArrayList();
        if (!zStartsWith) {
            String strA = sg.bigo.ads.common.j.a.a(strTrim, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F", new ValueCallback<Exception>() { // from class: sg.bigo.ads.controller.a.a.1
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Exception exc) {
                    Exception exc2 = exc;
                    if (exc2 != null) {
                        arrayList.add(exc2);
                    }
                }
            });
            if (TextUtils.isEmpty(strA)) {
                sg.bigo.ads.common.t.a.a(0, "AntiBanUtils", "decrypt error, decrypted content is empty.");
                strTrim = null;
            } else {
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBanUtils", "decrypt, cryptStr=" + strTrim + ", hexStringSecKey=FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F, decryptStr=" + strA);
                strTrim = strA;
            }
        }
        String str4 = strTrim;
        if (!sg.bigo.ads.common.utils.k.a(arrayList)) {
            this.e = true;
            return h.a(str4, zStartsWith, 4004, Log.getStackTraceString((Throwable) arrayList.get(0)));
        }
        try {
            JSONObject jSONObject = new JSONObject(str4);
            int iOptInt = jSONObject.optInt("version", 0);
            int i2 = this.f71n;
            if (!(iOptInt < i2 ? false : iOptInt == i2 ? this.o : true)) {
                return new h(str4, false, zStartsWith, 0, "local config version is " + this.f71n + ", remote version is " + iOptInt);
            }
            boolean z = iOptInt == i2;
            this.f71n = iOptInt;
            this.a = zStartsWith;
            this.f = str2;
            this.g.a(a(jSONObject.optJSONObject("cfg_svr")), z, str3, i);
            this.h.a(a(jSONObject.optJSONObject("report_svr")), z, str3, i);
            this.i.a(a(jSONObject.optJSONObject("ad_svr")), z, str3, i);
            if (!z) {
                this.f68j.a(a(jSONObject.optJSONObject("third_pay_svr")));
                this.f69k.a(a(jSONObject.optJSONObject("third_free_svr")));
                sg.bigo.ads.controller.a.a.h hVar = this.l;
                JSONObject jSONObjectA = a(jSONObject.optJSONObject("uri_opt_timeout"));
                synchronized (hVar) {
                    hVar.a = jSONObjectA.optLong("getsdkconfig", 0L) * 1000;
                    hVar.b = jSONObjectA.optLong("getuniad", 0L) * 1000;
                    hVar.c = jSONObjectA.optLong("unicallback", 0L) * 1000;
                    hVar.d = jSONObjectA.optLong("getuniconfig", 0L) * 1000;
                    hVar.e = jSONObjectA.optLong("reportunibaina", 0L) * 1000;
                }
                sg.bigo.ads.controller.a.a.d dVar = this.f70m;
                JSONObject jSONObjectA2 = a(jSONObject.optJSONObject("req_pool_size"));
                synchronized (dVar) {
                    dVar.a = jSONObjectA2.optInt("sdk_config", 3);
                    dVar.b = jSONObjectA2.optInt("report", 2);
                    dVar.c = jSONObjectA2.optInt("config_ad", 12);
                    dVar.d = jSONObjectA2.optInt("callback", 3);
                    dVar.e = jSONObjectA2.optInt("vast_wrapper", 3);
                    dVar.f = jSONObjectA2.optInt("tracker", 10);
                    dVar.g = jSONObjectA2.optInt("creative", 5);
                }
                if (!sg.bigo.ads.common.utils.k.a(map)) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        a(entry.getKey(), entry.getValue());
                    }
                }
            }
            this.o = false;
            return new h(str4, zStartsWith);
        } catch (JSONException e) {
            return h.a(str4, zStartsWith, 4005, Log.getStackTraceString(e));
        }
    }

    public final void a(Context context) {
        super.a(context);
        if (((sg.bigo.ads.common.e) this).d) {
            try {
                new File(o.a(context), "bigoad_antiban.dat").deleteOnExit();
                new File(o.a(context), "bigoad_api_antiban.dat").deleteOnExit();
            } catch (Exception unused) {
            }
        }
    }

    public final void a(@NonNull Parcel parcel) {
        parcel.writeInt(4);
        parcel.writeInt(this.f71n);
        n.a(parcel, this.a);
        n.a(parcel, this.e);
        parcel.writeString(this.f);
        n.a(parcel, this.g);
        n.a(parcel, this.h);
        n.a(parcel, this.i);
        n.a(parcel, this.f68j);
        n.a(parcel, this.f69k);
        n.a(parcel, this.l);
        n.a(parcel, this.f70m);
        n.a(parcel, this.o);
    }

    public final boolean a(@NonNull String str, @NonNull String str2) {
        return this.i.a(str, str2) | this.g.a(str, str2) | false | this.h.a(str, str2);
    }

    public final String b() {
        return "AntiBanConfig";
    }

    public final void b(@NonNull Parcel parcel) {
        if (n.a(parcel, 4) < 4) {
            return;
        }
        this.f71n = n.a(parcel, 0);
        this.a = n.b(parcel, false);
        this.e = n.b(parcel, false);
        this.f = n.a(parcel, "SDK");
        n.b(parcel, this.g);
        n.b(parcel, this.h);
        n.b(parcel, this.i);
        n.b(parcel, this.f68j);
        n.b(parcel, this.f69k);
        n.b(parcel, this.l);
        n.b(parcel, this.f70m);
        this.o = n.b(parcel, true);
    }

    @NonNull
    public final String toString() {
        return super.toString();
    }
}
