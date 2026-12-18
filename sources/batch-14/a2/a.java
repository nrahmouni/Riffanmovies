package a2;

import android.util.Patterns;
import androidx.exifinterface.media.ExifInterface;
import fi.b0;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: FeatureExtractor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<String, String> f0b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Map<String, String> f1c;
    public static Map<String, String> d;
    public static JSONObject e;
    public static boolean f;

    public static final float[] a(JSONObject jSONObject, String str) {
        if (g2.a.d(a.class)) {
            return null;
        }
        try {
            p.g(jSONObject, "viewHierarchy");
            p.g(str, "appName");
            if (!f) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i = 0; i < 30; i++) {
                fArr[i] = 0.0f;
            }
            try {
                String lowerCase = str.toLowerCase();
                p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
                JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
                String strOptString = jSONObject.optString("screenname");
                JSONArray jSONArray = new JSONArray();
                a aVar = a;
                aVar.j(jSONObject2, jSONArray);
                aVar.m(fArr, aVar.i(jSONObject2));
                JSONObject jSONObjectB = aVar.b(jSONObject2);
                if (jSONObjectB == null) {
                    return null;
                }
                p.f(strOptString, "screenName");
                String string = jSONObject2.toString();
                p.f(string, "viewTree.toString()");
                aVar.m(fArr, aVar.h(jSONObjectB, jSONArray, strOptString, string, lowerCase));
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return null;
        }
    }

    public static final String c(String str, String str2, String str3) {
        if (g2.a.d(a.class)) {
            return null;
        }
        try {
            p.g(str, "buttonText");
            p.g(str2, "activityName");
            p.g(str3, "appName");
            String str4 = str3 + " | " + str2 + ", " + str;
            if (str4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str4.toLowerCase();
            p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return null;
        }
    }

    public static final void d(File file) {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            try {
                e = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                e = new JSONObject(new String(bArr, fi.c.b));
                f0b = kotlin.collections.a.k(new Pair[]{ih.i.a("ENGLISH", "1"), ih.i.a("GERMAN", ExifInterface.GPS_MEASUREMENT_2D), ih.i.a("SPANISH", ExifInterface.GPS_MEASUREMENT_3D), ih.i.a("JAPANESE", "4")});
                f1c = kotlin.collections.a.k(new Pair[]{ih.i.a("VIEW_CONTENT", "0"), ih.i.a("SEARCH", "1"), ih.i.a("ADD_TO_CART", ExifInterface.GPS_MEASUREMENT_2D), ih.i.a("ADD_TO_WISHLIST", ExifInterface.GPS_MEASUREMENT_3D), ih.i.a("INITIATE_CHECKOUT", "4"), ih.i.a("ADD_PAYMENT_INFO", "5"), ih.i.a("PURCHASE", "6"), ih.i.a("LEAD", "7"), ih.i.a("COMPLETE_REGISTRATION", "8")});
                d = kotlin.collections.a.k(new Pair[]{ih.i.a("BUTTON_TEXT", "1"), ih.i.a("PAGE_TITLE", ExifInterface.GPS_MEASUREMENT_2D), ih.i.a("RESOLVED_DOCUMENT_LINK", ExifInterface.GPS_MEASUREMENT_3D), ih.i.a("BUTTON_ID", "4")});
                f = true;
            } catch (Throwable th) {
                g2.a.b(th, a.class);
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean f() {
        if (g2.a.d(a.class)) {
            return false;
        }
        try {
            return f;
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return false;
        }
    }

    public final float[] h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i = 0; i < 30; i++) {
                fArr[i] = 0.0f;
            }
            int length = jSONArray.length();
            fArr[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                if (length2 > 0) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        p.f(jSONObject2, "siblings.getJSONObject(i)");
                        if (e(jSONObject2)) {
                            fArr[9] = fArr[9] + 1.0f;
                        }
                        if (i3 >= length2) {
                            break;
                        }
                        i2 = i3;
                    }
                }
            } catch (JSONException unused) {
            }
            fArr[13] = -1.0f;
            fArr[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            n(jSONObject, sb2, sb);
            String string = sb.toString();
            p.f(string, "hintSB.toString()");
            String string2 = sb2.toString();
            p.f(string2, "textSB.toString()");
            fArr[15] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr[16] = l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr[17] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", string) ? 1.0f : 0.0f;
            fArr[18] = b0.U(str2, "password", false, 2, null) ? 1.0f : 0.0f;
            fArr[19] = k("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
            fArr[20] = k("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
            fArr[21] = k("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
            fArr[22] = l("ENGLISH", "PURCHASE", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr[24] = l("ENGLISH", "PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr[25] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? 1.0f : 0.0f;
            fArr[27] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
            fArr[28] = l("ENGLISH", "LEAD", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr[29] = l("ENGLISH", "LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            return fArr;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final float[] i(JSONObject jSONObject) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            int i = 0;
            for (int i2 = 0; i2 < 30; i2++) {
                fArr[i2] = 0.0f;
            }
            String strOptString = jSONObject.optString("text");
            p.f(strOptString, "node.optString(TEXT_KEY)");
            String lowerCase = strOptString.toLowerCase();
            p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint");
            p.f(strOptString2, "node.optString(HINT_KEY)");
            String lowerCase2 = strOptString2.toLowerCase();
            p.f(lowerCase2, "(this as java.lang.String).toLowerCase()");
            String strOptString3 = jSONObject.optString("classname");
            p.f(strOptString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = strOptString3.toLowerCase();
            p.f(lowerCase3, "(this as java.lang.String).toLowerCase()");
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (g(new String[]{"$", "amount", "price", "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (g(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (g(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (g(new String[]{"search"}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 3 || iOptInt == 2) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (b0.U(lowerCase3, "checkbox", false, 2, null)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (b0.U(lowerCase3, "radio", false, 2, null) && b0.U(lowerCase3, "button", false, 2, null)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    while (true) {
                        int i3 = i + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        p.f(jSONObject2, "childViews.getJSONObject(i)");
                        m(fArr, i(jSONObject2));
                        if (i3 >= length) {
                            break;
                        }
                        i = i3;
                    }
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final boolean j(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z;
        if (g2.a.d(this)) {
            return false;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int length = jSONArrayOptJSONArray.length();
            if (length <= 0) {
                z = false;
                break;
            }
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (jSONArrayOptJSONArray.getJSONObject(i).optBoolean("is_interacted")) {
                    z = true;
                    break;
                }
                if (i2 >= length) {
                    z = false;
                    break;
                }
                i = i2;
            }
            boolean z2 = z;
            JSONArray jSONArray2 = new JSONArray();
            if (z) {
                int length2 = jSONArrayOptJSONArray.length();
                if (length2 > 0) {
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i3));
                        if (i4 >= length2) {
                            break;
                        }
                        i3 = i4;
                    }
                }
            } else {
                int length3 = jSONArrayOptJSONArray.length();
                if (length3 > 0) {
                    int i5 = 0;
                    while (true) {
                        int i6 = i5 + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i5);
                        p.f(jSONObject2, "child");
                        if (j(jSONObject2, jSONArray)) {
                            jSONArray2.put(jSONObject2);
                            z2 = true;
                        }
                        if (i6 >= length3) {
                            break;
                        }
                        i5 = i6;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
            }
            return z2;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final void n(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        int length;
        if (g2.a.d(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("text", "");
            p.f(strOptString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = strOptString.toLowerCase();
            p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint", "");
            p.f(strOptString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = strOptString2.toLowerCase();
            p.f(lowerCase2, "(this as java.lang.String).toLowerCase()");
            boolean z = true;
            int i = 0;
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(" ");
            }
            if (lowerCase2.length() <= 0) {
                z = false;
            }
            if (z) {
                sb2.append(lowerCase2);
                sb2.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                return;
            }
            while (true) {
                int i2 = i + 1;
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    p.f(jSONObject2, "currentChildView");
                    n(jSONObject2, sb, sb2);
                } catch (JSONException unused) {
                }
                if (i2 >= length) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final JSONObject b(JSONObject jSONObject) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i = 0;
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    p.f(jSONObject2, "children.getJSONObject(i)");
                    JSONObject jSONObjectB = b(jSONObject2);
                    if (jSONObjectB != null) {
                        return jSONObjectB;
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
        return null;
    }

    public final boolean e(JSONObject jSONObject) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            if (((jSONObject.optInt("classtypebitmask") & 1) << 5) <= 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean g(String[] strArr, String[] strArr2) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                i++;
                int length2 = strArr2.length;
                int i2 = 0;
                while (i2 < length2) {
                    String str2 = strArr2[i2];
                    i2++;
                    if (b0.U(str2, str, false, 2, null)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean k(String str, String str2) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean l(String str, String str2, String str3, String str4) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (g2.a.d(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = e;
            String strOptString = null;
            if (jSONObject != null) {
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rulesForLanguage");
                if (jSONObjectOptJSONObject5 == null) {
                    jSONObjectOptJSONObject = null;
                } else {
                    Map<String, String> map = f0b;
                    if (map != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject(map.get(str));
                    } else {
                        p.y("languageInfo");
                        throw null;
                    }
                }
                if (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rulesForEvent")) == null) {
                    jSONObjectOptJSONObject3 = null;
                } else {
                    Map<String, String> map2 = f1c;
                    if (map2 != null) {
                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(map2.get(str2));
                    } else {
                        p.y("eventInfo");
                        throw null;
                    }
                }
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("positiveRules")) != null) {
                    Map<String, String> map3 = d;
                    if (map3 != null) {
                        strOptString = jSONObjectOptJSONObject4.optString(map3.get(str3));
                    } else {
                        p.y("textTypeInfo");
                        throw null;
                    }
                }
                if (strOptString == null) {
                    return false;
                }
                return k(strOptString, str4);
            }
            p.y("rules");
            throw null;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final void m(float[] fArr, float[] fArr2) {
        if (g2.a.d(this)) {
            return;
        }
        int i = 0;
        try {
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            while (true) {
                int i2 = i + 1;
                fArr[i] = fArr[i] + fArr2[i];
                if (i2 <= length) {
                    i = i2;
                } else {
                    return;
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
