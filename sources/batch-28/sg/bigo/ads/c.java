package sg.bigo.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.controller.e.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: sg.bigo.ads.c$1, reason: invalid class name */
    public static class AnonymousClass1 implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ ConsentOptions b;
        public final /* synthetic */ boolean c;

        public AnonymousClass1(Context context, ConsentOptions consentOptions, boolean z) {
            this.a = context;
            this.b = consentOptions;
            this.c = z;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0050 */
        /* JADX WARN: Code duplicated, block: B:19:0x0052 */
        /* JADX WARN: Code duplicated, block: B:23:0x005a */
        /* JADX WARN: Code duplicated, block: B:26:0x0063 */
        /* JADX WARN: Code duplicated, block: B:27:0x006c */
        /* JADX WARN: Code duplicated, block: B:30:0x0083 */
        /* JADX WARN: Code duplicated, block: B:32:0x00aa */
        @Override // java.lang.Runnable
        public final void run() {
            String strValueOf;
            String str;
            String str2;
            String str3;
            String str4;
            String strValueOf2;
            a aVar;
            Context context = this.a;
            ConsentOptions consentOptions = this.b;
            boolean z = this.c;
            int i = AnonymousClass3.a[consentOptions.ordinal()];
            if (i == 1) {
                strValueOf = String.valueOf(sg.bigo.ads.common.x.a.o());
                str = "lgpd";
            } else if (i == 2) {
                strValueOf = String.valueOf(sg.bigo.ads.common.x.a.n());
                str = "ccpa";
            } else {
                if (i != 3) {
                    if (i != 4) {
                        str2 = "";
                        str3 = str2;
                    } else {
                        strValueOf = String.valueOf(sg.bigo.ads.common.x.a.m());
                        str = "gdpr";
                    }
                    if (z) {
                        str4 = "1";
                    } else {
                        str4 = "2";
                    }
                    String str5 = f.b ? "1" : "0";
                    if (sg.bigo.ads.common.m.b.e(context)) {
                        strValueOf2 = String.valueOf(sg.bigo.ads.common.m.b.c(context));
                    } else {
                        strValueOf2 = "-1";
                    }
                    aVar = new a(str2, str3, str4, str5, strValueOf2, sg.bigo.ads.common.m.b.b(context), sg.bigo.ads.common.m.b.d(context));
                    if (BigoAdSdk.isInitialized()) {
                        a.a(aVar);
                        return;
                    }
                    HashMap map = new HashMap();
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(a.b(aVar));
                    map.put("user_consent_event", jSONArray.toString());
                    map.put("uuid", sg.bigo.ads.common.x.a.r());
                    sg.bigo.ads.core.d.b.c(map);
                }
                strValueOf = String.valueOf(sg.bigo.ads.common.x.a.p());
                str = "coppa";
            }
            str2 = str;
            str3 = strValueOf;
            if (z) {
                str4 = "1";
            } else {
                str4 = "2";
            }
            String str6 = f.b ? "1" : "0";
            if (sg.bigo.ads.common.m.b.e(context)) {
                strValueOf2 = String.valueOf(sg.bigo.ads.common.m.b.c(context));
            } else {
                strValueOf2 = "-1";
            }
            aVar = new a(str2, str3, str4, str6, strValueOf2, sg.bigo.ads.common.m.b.b(context), sg.bigo.ads.common.m.b.d(context));
            if (BigoAdSdk.isInitialized()) {
                a.a(aVar);
                return;
            }
            HashMap map2 = new HashMap();
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(a.b(aVar));
            map2.put("user_consent_event", jSONArray2.toString());
            map2.put("uuid", sg.bigo.ads.common.x.a.r());
            sg.bigo.ads.core.d.b.c(map2);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.c$2, reason: invalid class name */
    public static class AnonymousClass2 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.core.d.b.c(a.c());
            a.b();
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.c$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConsentOptions.values().length];
            a = iArr;
            try {
                iArr[ConsentOptions.LGPD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConsentOptions.CCPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConsentOptions.COPPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConsentOptions.GDPR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class a {
        private static final List<a> h = new ArrayList();
        private final String a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;
        private final String f;
        private final String g;

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
        }

        public static List<a> a() {
            return h;
        }

        public static void a(a aVar) {
            h.add(aVar);
        }

        public static JSONObject b(a aVar) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("consent_type", aVar.a);
                jSONObject.put("last_status", aVar.b);
                jSONObject.put("cur_status", aVar.c);
                jSONObject.put("get_token", aVar.d);
                jSONObject.put("tcf_applias", aVar.e);
                jSONObject.put("tcf_purpose", aVar.f);
                jSONObject.put("tcf_interests", aVar.g);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public static void b() {
            h.clear();
        }

        public static Map<String, String> c() {
            HashMap map = new HashMap();
            JSONArray jSONArray = new JSONArray();
            Iterator<a> it = h.iterator();
            while (it.hasNext()) {
                jSONArray.put(b(it.next()));
            }
            map.put("user_consent_event", jSONArray.toString());
            map.put("uuid", sg.bigo.ads.common.x.a.r());
            return map;
        }
    }
}
