package v1;

import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.p;
import java.util.List;
import java.util.Map;
import jh.b0;
import o1.t;
import org.json.JSONObject;

/* JADX INFO: compiled from: IntegrityManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public static final a a = new a();
    public static boolean b;
    public static boolean c;

    public static final void a() {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            b = true;
            p pVar = p.a;
            c = p.d("FBSDKFeatureIntegritySample", t.m(), false);
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }

    public static final void c(Map<String, String> map) {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            wh.p.g(map, "parameters");
            if (!b || map.isEmpty()) {
                return;
            }
            try {
                List<String> listB0 = b0.B0(map.keySet());
                JSONObject jSONObject = new JSONObject();
                for (String str : listB0) {
                    String str2 = map.get(str);
                    if (str2 == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    String str3 = str2;
                    a aVar = a;
                    if (aVar.d(str) || aVar.d(str3)) {
                        map.remove(str);
                        if (!c) {
                            str3 = "";
                        }
                        jSONObject.put(str, str3);
                    }
                }
                if (jSONObject.length() != 0) {
                    String string = jSONObject.toString();
                    wh.p.f(string, "restrictiveParamJson.toString()");
                    map.put("_onDeviceParams", string);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }

    public final String b(String str) {
        String str2;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i = 0; i < 30; i++) {
                fArr[i] = 0.0f;
            }
            ModelManager modelManager = ModelManager.a;
            String[] strArrQ = ModelManager.q(ModelManager.Task.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
            if (strArrQ == null || (str2 = strArrQ[0]) == null) {
                return "none";
            }
            return str2;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final boolean d(String str) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            return !wh.p.b("none", b(str));
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
