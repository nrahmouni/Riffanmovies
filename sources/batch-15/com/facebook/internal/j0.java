package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: Utility.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class j0 {
    public static int b;
    public static final j0 a = new j0();
    public static long c = -1L;
    public static long d = -1L;
    public static long e = -1L;
    public static String f = "";
    public static String g = "";
    public static String h = "NoCarrier";

    /* JADX INFO: compiled from: Utility.kt */
    public interface a {
        void a(JSONObject jSONObject);

        void b(FacebookException facebookException);
    }

    public static final boolean P() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            wh.v vVar = wh.v.a;
            String str = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{o1.t.m()}, 1));
            wh.p.f(str, "java.lang.String.format(format, *args)");
            intent.setData(Uri.parse(str));
            Context contextL = o1.t.l();
            PackageManager packageManager = contextL.getPackageManager();
            String packageName = contextL.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            wh.p.f(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (wh.p.b(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final boolean S(Uri uri) {
        return uri != null && fi.y.B("content", uri.getScheme(), true);
    }

    public static final boolean V(Uri uri) {
        return uri != null && fi.y.B("file", uri.getScheme(), true);
    }

    public static final boolean X(String str) {
        if (str != null) {
            if (!(str.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean Z(Uri uri) {
        return uri != null && (fi.y.B("http", uri.getScheme(), true) || fi.y.B("https", uri.getScheme(), true) || fi.y.B("fbstaging", uri.getScheme(), true));
    }

    public static final String n0(InputStream inputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[2048];
                    while (true) {
                        int i = inputStreamReader.read(cArr);
                        if (i == -1) {
                            String string = sb.toString();
                            wh.p.f(string, "{\n      bufferedInputStream = BufferedInputStream(inputStream)\n      reader = InputStreamReader(bufferedInputStream)\n      val stringBuilder = StringBuilder()\n      val bufferSize = 1024 * 2\n      val buffer = CharArray(bufferSize)\n      var n = 0\n      while (reader.read(buffer).also { n = it } != -1) {\n        stringBuilder.append(buffer, 0, n)\n      }\n      stringBuilder.toString()\n    }");
                            j(bufferedInputStream);
                            j(inputStreamReader);
                            return string;
                        }
                        sb.append(cArr, 0, i);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j(bufferedInputStream);
                    j(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            inputStreamReader = null;
        }
    }

    public final boolean W(Context context) {
        Method methodH = H("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodH == null) {
            return false;
        }
        Object objO = O(null, methodH, context);
        return (objO instanceof Integer) && wh.p.b(objO, 0);
    }

    public static final JSONObject A() {
        if (g2.a.d(j0.class)) {
            return null;
        }
        try {
            String string = o1.t.l().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, j0.class);
            return null;
        }
    }

    public static final String A0(String str) {
        if (str == null) {
            return null;
        }
        return a.M("SHA-256", str);
    }

    public static final void B0(Parcel parcel, Map<String, String> map) {
        wh.p.g(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            parcel.writeString(key);
            parcel.writeString(value);
        }
    }

    public static final void C0(Parcel parcel, Map<String, String> map) {
        wh.p.g(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            parcel.writeString(key);
            parcel.writeString(value);
        }
    }

    public static final void D(String str, a aVar) {
        wh.p.g(str, "accessToken");
        wh.p.g(aVar, "callback");
        JSONObject jSONObjectA = f0.a(str);
        if (jSONObjectA != null) {
            aVar.a(jSONObjectA);
            return;
        }
        h0 h0Var = new h0(aVar, str);
        GraphRequest graphRequestC = a.C(str);
        graphRequestC.C(h0Var);
        graphRequestC.l();
    }

    public static final void E(a aVar, String str, o1.z zVar) {
        wh.p.g(aVar, "$callback");
        wh.p.g(str, "$accessToken");
        wh.p.g(zVar, "response");
        if (zVar.b() != null) {
            aVar.b(zVar.b().e());
            return;
        }
        f0 f0Var = f0.a;
        JSONObject jSONObjectD = zVar.d();
        if (jSONObjectD == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        f0.b(str, jSONObjectD);
        aVar.a(zVar.d());
    }

    public static final String F(Context context) {
        k0.k(context, "context");
        return o1.t.m();
    }

    public static final Method G(Class<?> cls, String str, Class<?>... clsArr) {
        wh.p.g(cls, "clazz");
        wh.p.g(str, "methodName");
        wh.p.g(clsArr, "parameterTypes");
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method H(String str, String str2, Class<?>... clsArr) {
        wh.p.g(str, "className");
        wh.p.g(str2, "methodName");
        wh.p.g(clsArr, "parameterTypes");
        try {
            Class<?> cls = Class.forName(str);
            wh.p.f(cls, "clazz");
            return G(cls, str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Object K(JSONObject jSONObject, String str, String str2) throws JSONException {
        wh.p.g(jSONObject, "jsonObject");
        Object objOpt = jSONObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new FacebookException("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, objOpt);
        return jSONObject2;
    }

    public static final Object O(Object obj, Method method, Object... objArr) {
        wh.p.g(method, "method");
        wh.p.g(objArr, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean Q(Context context) {
        AutofillManager autofillManager;
        wh.p.g(context, "context");
        return Build.VERSION.SDK_INT >= 26 && (autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class)) != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled();
    }

    public static final boolean R(Context context) {
        wh.p.g(context, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String str = Build.DEVICE;
        if (str != null) {
            wh.p.f(str, "DEVICE");
            if (new Regex(".+_cheets|cheets_.+").matches(str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean T(AccessToken accessToken) {
        return accessToken != null && wh.p.b(accessToken, AccessToken.l.e());
    }

    public static final boolean U() {
        if (g2.a.d(j0.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectA = A();
            if (jSONObjectA == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectA.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                if (length > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        String string = jSONArray.getString(i);
                        wh.p.f(string, "options.getString(i)");
                        String lowerCase = string.toLowerCase();
                        wh.p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (wh.p.b(lowerCase, "ldu")) {
                            return true;
                        }
                        if (i2 < length) {
                            i = i2;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        } catch (Throwable th) {
            g2.a.b(th, j0.class);
            return false;
        }
    }

    public static final boolean Y(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static final Set<String> a0(JSONArray jSONArray) throws JSONException {
        wh.p.g(jSONArray, "jsonArray");
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        if (length > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                String string = jSONArray.getString(i);
                wh.p.f(string, "jsonArray.getString(i)");
                hashSet.add(string);
                if (i2 >= length) {
                    break;
                }
                i = i2;
            }
        }
        return hashSet;
    }

    public static final List<String> b0(JSONArray jSONArray) throws JSONException {
        wh.p.g(jSONArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        if (length > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                arrayList.add(jSONArray.getString(i));
                if (i2 >= length) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    public static final Map<String, String> c0(String str) {
        wh.p.g(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                wh.p.f(next, "key");
                String string = jSONObject.getString(next);
                wh.p.f(string, "jsonObject.getString(key)");
                map.put(next, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final <T> boolean e(T t, T t2) {
        if (t == null) {
            return t2 == null;
        }
        return wh.p.b(t, t2);
    }

    public static final JSONObject f(String str) {
        wh.p.g(str, "accessToken");
        JSONObject jSONObjectA = f0.a(str);
        if (jSONObjectA != null) {
            return jSONObjectA;
        }
        o1.z zVarK = a.C(str).k();
        if (zVarK.b() != null) {
            return null;
        }
        return zVarK.d();
    }

    public static final Uri g(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri uriBuild = builder.build();
        wh.p.f(uriBuild, "builder.build()");
        return uriBuild;
    }

    public static final String g0(Map<String, String> map) {
        wh.p.g(map, "map");
        String string = "";
        if (!map.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                string = jSONObject.toString();
            } catch (JSONException unused) {
            }
            wh.p.f(string, "{\n      try {\n        val jsonObject = JSONObject()\n        for ((key, value) in map) {\n          jsonObject.put(key, value)\n        }\n        jsonObject.toString()\n      } catch (_e: JSONException) {\n        \"\"\n      }\n    }");
        }
        return string;
    }

    public static final String h0(String str) {
        wh.p.g(str, "key");
        return a.M("MD5", str);
    }

    public static final void i(Context context) {
        wh.p.g(context, "context");
        try {
            j0 j0Var = a;
            j0Var.h(context, "facebook.com");
            j0Var.h(context, ".facebook.com");
            j0Var.h(context, "https://facebook.com");
            j0Var.h(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final boolean i0(Context context) {
        wh.p.g(context, "context");
        return Q(context);
    }

    public static final void j(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static final Bundle j0(String str) {
        Bundle bundle = new Bundle();
        if (!X(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Object[] array = fi.b0.K0(str, new String[]{"&"}, false, 0, 6, null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str2 = strArr[i];
                i++;
                Object[] array2 = fi.b0.K0(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr2 = (String[]) array2;
                try {
                    if (strArr2.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), URLDecoder.decode(strArr2[1], "UTF-8"));
                    } else if (strArr2.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException e2) {
                    d0("FacebookSDK", e2);
                }
            }
        }
        return bundle;
    }

    public static final boolean k0(Bundle bundle, String str, Object obj) {
        wh.p.g(bundle, "bundle");
        if (obj == null) {
            bundle.remove(str);
            return true;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return true;
        }
        if (obj instanceof boolean[]) {
            bundle.putBooleanArray(str, (boolean[]) obj);
            return true;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Number) obj).doubleValue());
            return true;
        }
        if (obj instanceof double[]) {
            bundle.putDoubleArray(str, (double[]) obj);
            return true;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Number) obj).intValue());
            return true;
        }
        if (obj instanceof int[]) {
            bundle.putIntArray(str, (int[]) obj);
            return true;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Number) obj).longValue());
            return true;
        }
        if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
            return true;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return true;
        }
        if (obj instanceof JSONArray) {
            bundle.putString(str, ((JSONArray) obj).toString());
            return true;
        }
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        bundle.putString(str, ((JSONObject) obj).toString());
        return true;
    }

    public static final void l0(Bundle bundle, String str, String str2) {
        wh.p.g(bundle, "b");
        if (X(str2)) {
            return;
        }
        bundle.putString(str, str2);
    }

    public static final List<String> m(JSONArray jSONArray) {
        wh.p.g(jSONArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int length = jSONArray.length();
            if (length <= 0) {
                return arrayList;
            }
            while (true) {
                int i2 = i + 1;
                String string = jSONArray.getString(i);
                wh.p.f(string, "jsonArray.getString(i)");
                arrayList.add(string);
                if (i2 >= length) {
                    return arrayList;
                }
                i = i2;
            }
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final Map<String, String> m0(Parcel parcel) {
        wh.p.g(parcel, "parcel");
        int i = parcel.readInt();
        if (i < 0) {
            return null;
        }
        HashMap map = new HashMap();
        int i2 = 0;
        if (i > 0) {
            do {
                i2++;
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (string != null && string2 != null) {
                    map.put(string, string2);
                }
            } while (i2 < i);
        }
        return map;
    }

    public static final Map<String, Object> n(JSONObject jSONObject) {
        wh.p.g(jSONObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return map;
        }
        int i = 0;
        int length = jSONArrayNames.length();
        if (length > 0) {
            while (true) {
                int i2 = i + 1;
                try {
                    String string = jSONArrayNames.getString(i);
                    wh.p.f(string, "keys.getString(i)");
                    Object objN = jSONObject.get(string);
                    if (objN instanceof JSONObject) {
                        objN = n((JSONObject) objN);
                    }
                    wh.p.f(objN, "value");
                    map.put(string, objN);
                } catch (JSONException unused) {
                }
                if (i2 >= length) {
                    break;
                }
                i = i2;
            }
        }
        return map;
    }

    public static final Map<String, String> o(JSONObject jSONObject) {
        wh.p.g(jSONObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                wh.p.f(next, "key");
                map.put(next, strOptString);
            }
        }
        return map;
    }

    public static final Map<String, String> o0(Parcel parcel) {
        wh.p.g(parcel, "parcel");
        int i = parcel.readInt();
        if (i < 0) {
            return null;
        }
        HashMap map = new HashMap();
        int i2 = 0;
        if (i > 0) {
            do {
                i2++;
                map.put(parcel.readString(), parcel.readString());
            } while (i2 < i);
        }
        return map;
    }

    public static final int p(InputStream inputStream, OutputStream outputStream) throws Throwable {
        Throwable th;
        wh.p.g(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[8192];
                int i = 0;
                while (true) {
                    int i2 = bufferedInputStream2.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, i2);
                    i += i2;
                }
                bufferedInputStream2.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                return i;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final void q(URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    public static final boolean r0(File file, String str) {
        return Pattern.matches("cpu[0-9]+", str);
    }

    public static final String s(int i) {
        String string = new BigInteger(i * 5, new Random()).toString(32);
        wh.p.f(string, "BigInteger(length * 5, r).toString(32)");
        return string;
    }

    public static final String t(Context context) {
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        String simpleName = context.getClass().getSimpleName();
        wh.p.f(simpleName, "{\n      context.javaClass.simpleName\n    }");
        return simpleName;
    }

    public static final String u(Context context) {
        String string;
        wh.p.g(context, "context");
        try {
            String strN = o1.t.n();
            if (strN != null) {
                return strN;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            if (i == 0) {
                string = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string = context.getString(i);
                wh.p.f(string, "context.getString(stringId)");
            }
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final Date w(Bundle bundle, String str, Date date) {
        long jLongValue;
        wh.p.g(date, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (!(obj instanceof Long)) {
            if (obj instanceof String) {
                try {
                    jLongValue = Long.parseLong((String) obj);
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        jLongValue = ((Number) obj).longValue();
        return jLongValue == 0 ? new Date(Long.MAX_VALUE) : new Date(date.getTime() + (jLongValue * 1000));
    }

    public static final long x(Uri uri) {
        wh.p.g(uri, "contentUri");
        Cursor cursorQuery = null;
        try {
            cursorQuery = o1.t.l().getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return 0L;
            }
            int columnIndex = cursorQuery.getColumnIndex("_size");
            cursorQuery.moveToFirst();
            long j = cursorQuery.getLong(columnIndex);
            cursorQuery.close();
            return j;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public static final void x0(JSONObject jSONObject, b bVar, String str, boolean z, Context context) throws JSONException {
        wh.p.g(jSONObject, "params");
        wh.p.g(context, "context");
        FeatureManager featureManager = FeatureManager.a;
        FeatureManager.Feature feature = FeatureManager.Feature.ServiceUpdateCompliance;
        if (!FeatureManager.g(feature)) {
            jSONObject.put("anon_id", str);
        }
        jSONObject.put("application_tracking_enabled", !z);
        jSONObject.put("advertiser_id_collection_enabled", o1.t.k());
        if (bVar != null) {
            if (FeatureManager.g(feature)) {
                a.c(jSONObject, bVar, str, context);
            }
            if (bVar.j() != null) {
                if (FeatureManager.g(feature)) {
                    a.d(jSONObject, bVar, context);
                } else {
                    jSONObject.put("attribution", bVar.j());
                }
            }
            if (bVar.h() != null) {
                jSONObject.put("advertiser_id", bVar.h());
                jSONObject.put("advertiser_tracking_enabled", !bVar.k());
            }
            if (!bVar.k()) {
                String strB = com.facebook.appevents.a0.b();
                if (!(strB.length() == 0)) {
                    jSONObject.put("ud", strB);
                }
            }
            if (bVar.i() != null) {
                jSONObject.put("installer_package", bVar.i());
            }
        }
    }

    public static final void y0(JSONObject jSONObject, Context context) throws JSONException {
        String str;
        Locale locale;
        int i;
        wh.p.g(jSONObject, "params");
        wh.p.g(context, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        a.t0(context);
        String packageName = context.getPackageName();
        int i2 = 0;
        int i3 = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i3 = packageInfo.versionCode;
            str = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "";
        }
        jSONArray.put(packageName);
        jSONArray.put(i3);
        jSONArray.put(str);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = context.getResources().getConfiguration().locale;
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        jSONArray.put(locale.getLanguage() + '_' + ((Object) locale.getCountry()));
        jSONArray.put(f);
        jSONArray.put(h);
        double d2 = 0.0d;
        try {
            Object systemService = context.getSystemService("display");
            Display display = null;
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            }
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                int i5 = displayMetrics.widthPixels;
                try {
                    i2 = displayMetrics.heightPixels;
                    d2 = displayMetrics.density;
                } catch (Exception unused3) {
                }
                i = i2;
                i2 = i5;
            } else {
                i = 0;
            }
        } catch (Exception unused4) {
        }
        jSONArray.put(i2);
        jSONArray.put(i);
        jSONArray.put(new DecimalFormat("#.##").format(d2));
        jSONArray.put(a.q0());
        jSONArray.put(d);
        jSONArray.put(e);
        jSONArray.put(g);
        jSONObject.put("extinfo", jSONArray.toString());
    }

    public static final String z0(byte[] bArr) {
        wh.p.g(bArr, "bytes");
        return a.N("SHA-1", bArr);
    }

    public final GraphRequest C(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", I(z()));
        bundle.putString("access_token", str);
        GraphRequest graphRequestY = GraphRequest.n.y(null, null);
        graphRequestY.G(bundle);
        graphRequestY.F(HttpMethod.GET);
        return graphRequestY;
    }

    public final String I(String str) {
        return wh.p.b(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name";
    }

    public final String M(String str, String str2) {
        Charset charset = fi.c.b;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str2.getBytes(charset);
        wh.p.f(bytes, "(this as java.lang.String).getBytes(charset)");
        return N(str, bytes);
    }

    public final void c(JSONObject jSONObject, b bVar, String str, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !W(context)) {
            jSONObject.put("anon_id", str);
        } else {
            if (bVar.k()) {
                return;
            }
            jSONObject.put("anon_id", str);
        }
    }

    public final void d(JSONObject jSONObject, b bVar, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !W(context)) {
            jSONObject.put("attribution", bVar.j());
        } else {
            if (bVar.k()) {
                return;
            }
            jSONObject.put("attribution", bVar.j());
        }
    }

    public final long l(double d2) {
        return Math.round(d2 / 1.073741824E9d);
    }

    public final int q0() {
        int i = b;
        if (i > 0) {
            return i;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: com.facebook.internal.i0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return j0.r0(file, str);
                }
            });
            if (fileArrListFiles != null) {
                b = fileArrListFiles.length;
            }
        } catch (Exception unused) {
        }
        if (b <= 0) {
            b = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return b;
    }

    public final void s0(Context context) {
        if (wh.p.b(h, "NoCarrier")) {
            try {
                Object systemService = context.getSystemService("phone");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
                }
                String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                wh.p.f(networkOperatorName, "telephonyManager.networkOperatorName");
                h = networkOperatorName;
            } catch (Exception unused) {
            }
        }
    }

    public final void t0(Context context) {
        if (c == -1 || System.currentTimeMillis() - c >= 1800000) {
            c = System.currentTimeMillis();
            u0();
            s0(context);
            v0();
            p0();
        }
    }

    public final String z() {
        AccessToken accessTokenE = AccessToken.l.e();
        return (accessTokenE == null || accessTokenE.h() == null) ? "facebook" : accessTokenE.h();
    }

    public static final String B(String str) {
        String strU = o1.t.u();
        if (str == null) {
            return strU;
        }
        if (wh.p.b(str, "gaming")) {
            return fi.y.K(strU, "facebook.com", "fb.gg", false, 4, null);
        }
        if (wh.p.b(str, "instagram")) {
            return fi.y.K(strU, "facebook.com", "instagram.com", false, 4, null);
        }
        return strU;
    }

    public static final Locale J() {
        try {
            return o1.t.l().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void d0(String str, Exception exc) {
        if (o1.t.D() && str != null && exc != null) {
            Log.d(str, exc.getClass().getSimpleName() + ": " + ((Object) exc.getMessage()));
        }
    }

    public static final void e0(String str, String str2) {
        if (o1.t.D() && str != null && str2 != null) {
            Log.d(str, str2);
        }
    }

    public static final void f0(String str, String str2, Throwable th) {
        if (o1.t.D() && !X(str)) {
            Log.d(str, str2, th);
        }
    }

    public static final String k(String str, String str2) {
        if (X(str)) {
            return str2;
        }
        return str;
    }

    public static final String v() {
        Context contextL = o1.t.l();
        if (contextL == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = contextL.getPackageManager().getPackageInfo(contextL.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static final void w0(Runnable runnable) {
        try {
            o1.t.t().execute(runnable);
        } catch (Exception unused) {
        }
    }

    public static final Locale y() {
        Locale localeJ = J();
        if (localeJ == null) {
            Locale locale = Locale.getDefault();
            wh.p.f(locale, "getDefault()");
            return locale;
        }
        return localeJ;
    }

    public final String L(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        wh.p.f(bArrDigest, "digest");
        int length = bArrDigest.length;
        int i = 0;
        while (i < length) {
            byte b2 = bArrDigest[i];
            i++;
            sb.append(Integer.toHexString((b2 >> 4) & 15));
            sb.append(Integer.toHexString((b2 >> 0) & 15));
        }
        String string = sb.toString();
        wh.p.f(string, "builder.toString()");
        return string;
    }

    public final String N(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            wh.p.f(messageDigest, "hash");
            return L(messageDigest, bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public final void h(Context context, String str) {
        int i;
        boolean z;
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        Object[] array = fi.b0.K0(cookie, new String[]{";"}, false, 0, 6, null).toArray(new String[0]);
        if (array != null) {
            String[] strArr = (String[]) array;
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                String str2 = strArr[i2];
                i2++;
                Object[] array2 = fi.b0.K0(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
                if (array2 != null) {
                    String[] strArr2 = (String[]) array2;
                    if (strArr2.length > 0) {
                        String str3 = strArr2[0];
                        int length2 = str3.length() - 1;
                        int i3 = 0;
                        boolean z2 = false;
                        while (i3 <= length2) {
                            if (!z2) {
                                i = i3;
                            } else {
                                i = length2;
                            }
                            if (wh.p.i(str3.charAt(i), 32) <= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z2) {
                                if (!z) {
                                    z2 = true;
                                } else {
                                    i3++;
                                }
                            } else if (!z) {
                                break;
                            } else {
                                length2--;
                            }
                        }
                        cookieManager.setCookie(str, wh.p.p(str3.subSequence(i3, length2 + 1).toString(), "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;"));
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            cookieManager.removeExpiredCookie();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void p0() {
        try {
            if (r()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                e = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            e = l(e);
        } catch (Exception unused) {
        }
    }

    public final boolean r() {
        return wh.p.b("mounted", Environment.getExternalStorageState());
    }

    public final void u0() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            wh.p.f(displayName, "tz.getDisplayName(tz.inDaylightTime(Date()), TimeZone.SHORT)");
            f = displayName;
            String id = timeZone.getID();
            wh.p.f(id, "tz.id");
            g = id;
        } catch (AssertionError | Exception unused) {
        }
    }

    public final void v0() {
        try {
            if (r()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                d = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            }
            d = l(d);
        } catch (Exception unused) {
        }
    }
}
