package com.safedk.android.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.webkit.WebView;
import com.applovin.mediation.ads.MaxAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.base.StatsEvent;
import io.bidmachine.ads.networks.gam.BuildConfig;
import io.bidmachine.iab.mraid.MraidNativeFeature;
import io.bidmachine.media3.common.MimeTypes;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class k {
    public static final String a = "UNKNOWN_PROCESS";
    public static final String b = "Accept";
    public static final String c = "text:";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f43d = "java.lang.String";
    private static final String f = "Utils";
    private static boolean g = false;
    private static final String i = "com.applovin.sdk.AppLovinSdk";
    private static final String j = "VERSION";
    private static final String k = "video/";
    private static final String p = "https://www.youtube.com/watch?v=";
    private static String s = null;
    private static final String w = "market://details?id=";
    private static final String x = "amzn://apps/android?p=";
    private static final String y = "samsungapps://ProductDetail/";
    private static final String z = "http://play.google.com/store/apps/details?id=";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f45h = false;
    private static final String[] l = {"jpg", "jpeg", "gif", "png", "mp4", "m4v", "js", "css", "html", "mkv", "3gp", "3gpp", "webm", "mp3", "htm", "svg", "3g2", "avi", "mpg", "mpeg", "mov", "qt", "zip", "webp", "raw"};
    private static final HashSet<String> m = new HashSet<>(Arrays.asList(l));
    private static final String[] n = {MimeTypes.BASE_TYPE_IMAGE};
    private static final HashSet<String> o = new HashSet<>(Arrays.asList(n));
    private static final List<String> q = Arrays.asList("gif", "jpg", "jpeg", "png", "bmp");
    private static final List<String> r = Arrays.asList("mp4", "m4v", "webm", "avi", "mpg", "mpeg", "mov", "qt", "3gp", "3gpp");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Map<String, String> f44e = new HashMap<String, String>() { // from class: com.safedk.android.utils.Utils$1
        {
            put(MraidNativeFeature.FEATURE_SMS, "SMS MMS");
            put("calllog", "Call Log");
            put("packagemanager", "User Apps");
            put("advertising_identifier", "Identifier for Advertising");
        }
    };
    private static final String[] t = {"expire", "ei", "sig", "lsig", "mt", "lmt", "cpn"};
    private static final String[] u = {"mp4", "m4v", "mkv", "3gp", "3gpp", "webm", "mov", "webp"};
    private static final String[] v = {"jpg", "jpeg", "gif", "png", "mp4", "m4v", "mkv", "3gp", "3gpp", "webm", "mp3", "htm", "js", "css", "html", "svg", "3g2", "avi", "mpg", "mpeg", "mov", "qt", "zip", "webp"};
    private static final Map<String, String> A = new HashMap();

    static {
        A.put(w, "https://play.google.com/store/apps/details?id=");
        A.put(x, "https://www.amazon.com/gp/mas/dl/android?p=");
        A.put(y, "https://www.samsungapps.com/appquery/appDetail.as?appId=");
        A.put(z, z);
    }

    public static String a() {
        if (s == null) {
            s = a(i, j);
        }
        return s;
    }

    public static Object a(Object obj, String str) {
        Object obj2 = null;
        try {
            Field fieldA = a((Class) obj.getClass(), str);
            fieldA.setAccessible(true);
            obj2 = fieldA.get(obj);
            Logger.d("reflection", str + " = " + obj2);
            return obj2;
        } catch (NoSuchFieldException e2) {
            Logger.w(f, "Failed to get reflection field:" + str);
            return obj2;
        } catch (Exception e4) {
            Logger.e(f, "Failed to get reflection field value", e4);
            return obj2;
        }
    }

    private static Field a(Class cls, String str) throws NoSuchFieldException {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e2) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                throw e2;
            }
            return a(superclass, str);
        }
    }

    public static String a(String str, String str2) {
        try {
            Field declaredField = Class.forName(str).getDeclaredField(str2);
            declaredField.setAccessible(true);
            return declaredField.isAccessible() ? (String) declaredField.get(null) : "";
        } catch (ClassNotFoundException e2) {
            Logger.d(f, "Error retrieving field value. Class name :" + str + ", field name :" + str2, e2);
            return null;
        } catch (IllegalAccessException e4) {
            Logger.e(f, "Error retrieving field value. Class name :" + str + ", field name :" + str2, e4);
            return null;
        } catch (IllegalArgumentException e6) {
            Logger.e(f, "Error retrieving field value. Class name :" + str + ", field name :" + str2, e6);
            return null;
        } catch (NoSuchFieldException e7) {
            Logger.e(f, "Error retrieving field value. Class name :" + str + ", field name :" + str2, e7);
            return null;
        } catch (SecurityException e9) {
            Logger.e(f, "Error retrieving field value. Class name :" + str + ", field name :" + str2, e9);
            return null;
        }
    }

    public static Object b(Object obj, String str) {
        Object objInvoke = null;
        try {
            Method method = obj.getClass().getMethod(str, new Class[0]);
            method.setAccessible(true);
            objInvoke = method.invoke(obj, new Object[0]);
            Logger.d("reflection", str + " " + objInvoke);
            return objInvoke;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return objInvoke;
        } catch (Exception e4) {
            e4.printStackTrace();
            return objInvoke;
        }
    }

    public static long b() {
        return a(System.currentTimeMillis());
    }

    public static long a(long j2) {
        return (j2 / 60000) * 60;
    }

    public static long b(long j2) {
        return j2 / 1000;
    }

    public static boolean a(ArrayList<StatsEvent> arrayList) {
        for (int i2 = 0; i2 < arrayList.size() - 1; i2++) {
            StatsEvent statsEvent = arrayList.get(i2);
            StatsEvent statsEvent2 = arrayList.get(i2 + 1);
            int iC = statsEvent.c(statsEvent2);
            if (iC > 0) {
                Logger.e(f, "failed sort. first: " + statsEvent + " second: " + statsEvent2);
                Logger.e(f, "compare score: " + iC);
                return false;
            }
        }
        return true;
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            char[] cArr = new char[65536];
            while (true) {
                int i2 = inputStreamReader.read(cArr);
                if (i2 == -1) {
                    break;
                }
                sb.append(cArr, 0, i2);
            }
        } catch (ArrayIndexOutOfBoundsException e2) {
            Logger.e(f, "Failed to read configuration from input stream", e2);
        }
        return sb.toString();
    }

    public static long c(long j2) {
        return (j2 / 60) * 60000;
    }

    public static String a(Context context) {
        String str;
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            str = "";
            break;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = "";
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == iMyPid) {
                str = next.processName;
                break;
            }
        }
        if (str.equals("")) {
            return a;
        }
        return str;
    }

    public static String a(String str) {
        String str2 = f44e.get(str);
        return TextUtils.isEmpty(str2) ? J(str) : str2;
    }

    private static String J(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.substring(0, 1).toUpperCase() + str.substring(1, str.length());
        }
        return str;
    }

    public static DisplayMetrics a(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } catch (Throwable th) {
            Logger.e(f, "error during display metrics extraction");
        }
        return displayMetrics;
    }

    public static Map<String, String> b(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, (String) jSONObject.get(next));
                }
            } catch (JSONException e2) {
                Logger.e(f, "exception while parsing json string to map", e2);
                return null;
            }
        }
        return map;
    }

    public static JSONObject a(Map<String, String> map) {
        try {
            return new JSONObject(map.toString());
        } catch (JSONException e2) {
            Logger.e(f, "exception while parsing map to JSON object", e2);
            return null;
        }
    }

    public static void b(String str, String str2) {
        if (Logger.getDebugMode()) {
            int length = str2.length() / 4000;
            for (int i2 = 0; i2 <= length; i2++) {
                int length2 = (i2 + 1) * 4000;
                if (length2 >= str2.length()) {
                    length2 = str2.length();
                }
                Logger.v(str, str2.substring(i2 * 4000, length2));
            }
        }
    }

    public static String c(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                Map<String, String> mapB = b(str, true);
                if (mapB != null && mapB.containsKey(str2)) {
                    Logger.d(f, "param " + str2 + " value is " + mapB.get(str2));
                    return mapB.get(str2);
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            Logger.e(f, "Exception in getting query param decoded : " + th.getMessage(), th);
        }
    }

    public static String d(String str, String str2) {
        Map<String, String> mapB;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (mapB = b(str, true)) == null || !mapB.containsKey(str2)) {
            return null;
        }
        Logger.d(f, "param " + str2 + " value is " + mapB.get(str2));
        return mapB.get(str2);
    }

    public static Map<String, String> a(String str, boolean z2) {
        String strSubstring;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (String str2 : str.split("&")) {
                int iIndexOf = str2.indexOf("=");
                if (iIndexOf != -1) {
                    String strSubstring2 = str2.substring(0, iIndexOf);
                    String strDecode = z2 ? URLDecoder.decode(strSubstring2, "UTF-8") : strSubstring2;
                    if (iIndexOf + 1 < str2.length()) {
                        strSubstring = str2.substring(iIndexOf + 1);
                        if (z2) {
                            strSubstring = URLDecoder.decode(strSubstring, "UTF-8");
                        }
                    } else {
                        strSubstring = null;
                    }
                    linkedHashMap.put(strDecode, strSubstring);
                }
            }
            return linkedHashMap;
        } catch (UnsupportedEncodingException e2) {
            Logger.e(f, "Exception in splitQuery, queryParams = " + str, e2);
            return null;
        } catch (Throwable th) {
            Logger.e(f, "Exception in splitQuery: " + th);
            return null;
        }
    }

    public static Map<String, String> b(String str, boolean z2) {
        try {
            if (str.contains("?")) {
                return a(str.substring(str.indexOf("?") + 1), z2);
            }
            return null;
        } catch (Throwable th) {
            Logger.e(f, "Exception in splitQuery, url = " + str, th);
            return null;
        }
    }

    public static boolean c(String str) {
        String strD = d(str);
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        return m.contains(strD);
    }

    public static String d(String str) {
        int iLastIndexOf;
        if (!TextUtils.isEmpty(str)) {
            int iLastIndexOf2 = str.lastIndexOf(35);
            if (iLastIndexOf2 > 0) {
                str = str.substring(0, iLastIndexOf2);
            }
            int iLastIndexOf3 = str.lastIndexOf(63);
            if (iLastIndexOf3 > 0) {
                str = str.substring(0, iLastIndexOf3);
            }
            int iLastIndexOf4 = str.lastIndexOf(47);
            if (iLastIndexOf4 >= 0) {
                str = str.substring(iLastIndexOf4 + 1);
            }
            if (!str.isEmpty() && (iLastIndexOf = str.lastIndexOf(46)) >= 0) {
                return str.substring(iLastIndexOf + 1);
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0154 */
    public static boolean a(String str, Map<String, String> map) {
        boolean z2;
        boolean z3;
        if (TextUtils.isEmpty(str) || str.startsWith("data:text/html")) {
            return false;
        }
        String strO = o(str);
        String strD = d(strO);
        if (strD != null && strD.length() > 0) {
            if (m.contains(strD)) {
                Logger.d(f, "should include resource url extension match: " + strO);
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            if (strO.toLowerCase().startsWith(p.toLowerCase()) || strO.toLowerCase().startsWith(c.toLowerCase())) {
                Logger.d(f, "should include resource url prefix match :" + strO);
                z2 = true;
            } else {
                z2 = false;
            }
            String[] strArr = (String[]) com.safedk.android.analytics.brandsafety.creatives.e.a().get("general_inclusion_list");
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (strO.contains(str2)) {
                        Logger.d(f, "should include resource url will be included (GENERAL_INCLUSION_LIST) : " + strO);
                        z2 = true;
                    }
                }
            }
            if (map == null || !map.containsKey(b)) {
                z3 = z2;
            } else {
                String str3 = map.get(b);
                Logger.d(f, "should include resource url 'Accept' header value is " + str3);
                if (str3 == null || str3.length() <= 0 || !(str3.contains(k) || L(str3) || M(str3))) {
                    z3 = z2;
                } else {
                    z3 = true;
                }
            }
        }
        if (strO.startsWith("data:") || strO.startsWith("about:")) {
            Logger.d(f, "should include resource url excluded : " + strO);
            z3 = false;
        }
        if (!z3) {
            return z3;
        }
        boolean zK = K(strO);
        Logger.d(f, "should include resource url: " + strO + ", should excluded? " + zK);
        return !zK;
    }

    private static boolean K(String str) {
        String[] strArr = (String[]) com.safedk.android.analytics.brandsafety.creatives.e.a().get("general_exclusion_list");
        if (strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    Logger.d(f, "url will be excluded (GENERAL_EXCLUSION_LIST) : " + str);
                    return true;
                }
            }
        }
        String[] strArr2 = (String[]) com.safedk.android.analytics.brandsafety.creatives.e.a().get("attribution.urls");
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                if (str.contains(str3)) {
                    Logger.d(f, "url will be excluded (ATTRIBUTION_URLS): " + str);
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean L(String str) {
        Logger.d(f, "header contains image mime type, headerValue = " + str + ", list: " + SafeDK.getInstance().u().toString());
        Iterator it = SafeDK.getInstance().u().iterator();
        while (it.hasNext()) {
            if (str.contains("image/" + ((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    private static boolean M(String str) {
        Logger.d(f, "header contains audio mime type, headerValue = " + str + ", list: " + SafeDK.getInstance().v().toString());
        Iterator it = SafeDK.getInstance().v().iterator();
        while (it.hasNext()) {
            if (str.contains("audio/" + ((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    public static String e(String str) {
        return String.format(Locale.ENGLISH, "https://www.youtube.com/watch?v=%s", str);
    }

    public static ArrayList<String> f(String str) {
        new ArrayList();
        StringBuffer stringBuffer = new StringBuffer(str);
        try {
            try {
                b(f, "extract Urls from source with unicode unescape started, source length " + str.length());
                Matcher matcher = f.B().matcher(str);
                while (matcher.find()) {
                    stringBuffer.replace(matcher.start(), matcher.end(), m(str.substring(matcher.start(), matcher.end())));
                }
                b(f, "extract Urls from source with unicode unescape, unescapeUnicode  " + stringBuffer.toString());
                return g(k(stringBuffer.toString()).replaceAll("\\/\\*(.*?)\\*\\/", ""));
            } catch (Throwable th) {
                Logger.d(f, "Exception in extract Urls from source with unicode unescape, : " + th.getMessage(), th);
                return g(k(stringBuffer.toString()).replaceAll("\\/\\*(.*?)\\*\\/", ""));
            }
        } catch (Throwable th2) {
            g(k(stringBuffer.toString()).replaceAll("\\/\\*(.*?)\\*\\/", ""));
            throw th2;
        }
    }

    public static ArrayList<String> g(String str) {
        HashSet hashSet = new HashSet();
        if (TextUtils.isEmpty(str)) {
            return new ArrayList<>();
        }
        try {
            Matcher matcher = f.D().matcher(str);
            while (matcher.find()) {
                String strK = k(matcher.group(1).replace("\\/", "/"));
                if (URLUtil.isValidUrl(strK)) {
                    hashSet.add(strK);
                } else {
                    try {
                        String strDecode = URLDecoder.decode(strK, "UTF-8");
                        if (URLUtil.isValidUrl(strDecode)) {
                            hashSet.add(strDecode);
                        }
                    } catch (IllegalArgumentException e2) {
                        Logger.d(f, "extract urls from html - illegal argument exception occurred while decoding, so adding the original url instead: " + strK);
                        hashSet.add(strK);
                    }
                }
            }
            b(f, "extract urls from html found: " + hashSet);
        } catch (Throwable th) {
            Logger.d(f, "extract urls from html - exception when decoding url: " + th.getMessage());
        }
        return new ArrayList<>(hashSet);
    }

    public static ArrayList<String> h(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null) {
            b(f, "extract urls from source with special chars: , source: " + str);
            Matcher matcher = f.A().matcher(str);
            while (matcher.find()) {
                arrayList.add(matcher.group(1).replace("\\/", "/"));
            }
        }
        return arrayList;
    }

    public static ArrayList<String> i(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null) {
            try {
                Logger.v(f, "extract base64 encoded resource from source. regex pattern: " + f.y());
                Matcher matcher = f.y().matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(2);
                    int iN = N(strGroup);
                    Logger.v(f, "base64 encoded resource from source found. Hash: " + iN + " , resource: " + strGroup);
                    arrayList.add(matcher.group(1) + ":" + iN);
                }
            } catch (Throwable th) {
                Logger.d(f, "Exception in base64 encoded resource extraction " + th.getMessage());
            }
        }
        return arrayList;
    }

    private static int N(String str) {
        int iCharAt = 0;
        if (str.length() == 0) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            int i3 = iCharAt;
            if (i2 >= str.length()) {
                return i3;
            }
            iCharAt = (str.charAt(i2) + ((i3 << 5) - i3)) | 0;
            i2++;
        }
    }

    public static String j(String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            i2++;
            if (cCharAt == '\\' && i2 < str.length()) {
                char cCharAt2 = str.charAt(i2);
                i2++;
                if (cCharAt2 == '\\' || cCharAt2 == '/' || cCharAt2 == '\"' || cCharAt2 == '\'') {
                    sb.append(cCharAt2);
                } else if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 == 'r') {
                    sb.append('\r');
                } else if (cCharAt2 == 't') {
                    sb.append('\t');
                } else if (cCharAt2 == 'b') {
                    sb.append('\b');
                } else if (cCharAt2 == 'f') {
                    sb.append('\f');
                } else if (cCharAt2 == 'u') {
                    StringBuilder sb2 = new StringBuilder();
                    if (i2 + 4 > str.length()) {
                        throw new RuntimeException("Not enough unicode digits! ");
                    }
                    for (char c2 : str.substring(i2, i2 + 4).toCharArray()) {
                        if (!Character.isLetterOrDigit(c2)) {
                            throw new RuntimeException("Bad character in unicode escape.");
                        }
                        sb2.append(Character.toLowerCase(c2));
                    }
                    i2 += 4;
                    sb.append((char) Integer.parseInt(sb2.toString(), 16));
                } else {
                    throw new RuntimeException("Illegal escape sequence: \\" + cCharAt2);
                }
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String k(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                System.currentTimeMillis();
                String strReplace = n(l(str)).replace("&amp;", "&").replace("\\/", "/");
                while (strReplace.contains("&amp;")) {
                    strReplace = strReplace.replace("&amp;", "&");
                }
                while (strReplace.contains("&apos;")) {
                    strReplace = strReplace.replace("&apos;", "'");
                }
                while (strReplace.contains("&#39;")) {
                    strReplace = strReplace.replace("&#39;", "'");
                }
                while (strReplace.contains("&nbsp;")) {
                    strReplace = strReplace.replace("&nbsp;", " ");
                }
                if (strReplace.contains("[CDATA[") && strReplace.contains("&lt;") && strReplace.contains("&gt;") && strReplace.contains("&quot;")) {
                    int iIndexOf = strReplace.indexOf("http");
                    int iLastIndexOf = strReplace.lastIndexOf("&quot;");
                    if (iLastIndexOf != -1 && iLastIndexOf > iIndexOf && !strReplace.substring(iLastIndexOf).contains("[CDATA[")) {
                        strReplace = strReplace.substring(0, iLastIndexOf);
                    }
                }
                return strReplace;
            } catch (Throwable th) {
                Logger.e(f, "exception in selective decode. input param is " + str + "' , error : " + th.getMessage());
                return str;
            }
        }
        return str;
    }

    public static String l(String str) {
        Matcher matcher = f.x().matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, String.valueOf((char) Integer.parseInt(matcher.group(1), 16)));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static String m(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return str.replace("\\\\x21", "!").replace("\\\\x22", "\"").replace("\\\\x23", "#").replace("\\\\x24", "$").replace("\\\\x25", "%").replace("\\\\x26", "&").replace("\\\\x27", "'").replace("\\\\x28", "(").replace("\\\\x29", ")").replace("\\\\x2a", "*").replace("\\\\x2b", "+").replace("\\\\x2c", ",").replace("\\\\x2d", "-").replace("\\\\x2e", ".").replace("\\\\x2f", "/").replace("\\\\x3a", ":").replace("\\\\x3b", ";").replace("\\\\x3c", "<").replace("\\\\x3d", "=").replace("\\\\x3e", ">").replace("\\\\x3f", "?").replace("\\\\x40", "@").replace("\\\\x5b", "[").replace("\\\\x5d", "]").replace("\\x21", "!").replace("\\x22", "\"").replace("\\x23", "#").replace("\\x24", "$").replace("\\x25", "%").replace("\\x26", "&").replace("\\x27", "'").replace("\\x28", "(").replace("\\x29", ")").replace("\\x2a", "*").replace("\\x2b", "+").replace("\\x2c", ",").replace("\\x2f", "/").replace("\\x3a", ":").replace("\\x3b", ";").replace("\\x3c", "<").replace("\\x3d", "=").replace("\\x3e", ">").replace("\\x3f", "?").replace("\\x40", "@").replace("\\x5b", "[").replace("\\x5d", "]").replace("&amp;", "&");
            } catch (Throwable th) {
                Logger.e(f, "exception in unescapeUnicodeHex. input param is " + str + "' , error : " + th.getMessage());
                return str;
            }
        }
        return str;
    }

    public static String n(String str) {
        Matcher matcher = Pattern.compile("\\\\+x([0-9a-f]{2})").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, String.valueOf((char) Integer.parseInt(matcher.group(1), 16)));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static String a(Pattern pattern, String str, int i2) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find() || matcher.groupCount() < i2) {
            return null;
        }
        return matcher.group(i2);
    }

    public static List<String> b(Pattern pattern, String str, int i2) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group(i2));
        }
        return arrayList;
    }

    public static List<String> a(Pattern pattern, String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group());
        }
        return arrayList;
    }

    public static List<Integer> b(Pattern pattern, String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(Integer.valueOf(matcher.start()));
        }
        return arrayList;
    }

    public static List<MatchResult> c(Pattern pattern, String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.toMatchResult());
        }
        return arrayList;
    }

    public static boolean d(Pattern pattern, String str) {
        Logger.d(f, "match exists for pattern: " + pattern.pattern());
        return pattern.matcher(str).find();
    }

    public static String e(Pattern pattern, String str) {
        Logger.d(f, "get match for pattern: " + pattern.pattern());
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find() || matcher.groupCount() <= 0) {
            return null;
        }
        String strGroup = matcher.group(1);
        Logger.d(f, "match for pattern: " + strGroup);
        return strGroup;
    }

    public static String e(String str, String str2) {
        return !str.contains("?") ? str : str.replaceFirst("(?<=[?&])" + str2 + "=.*?(&|$)", "").replaceFirst("[?&]$", "");
    }

    public static String o(String str) {
        if (str != null && str.contains("?")) {
            return str.substring(0, str.indexOf("?"));
        }
        return str;
    }

    public static boolean p(String str) {
        return d(f.z(), str);
    }

    public static String q(String str) {
        if (p(str)) {
            for (String str2 : t) {
                str = e(str, str2);
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View a(String str, String str2, View view) {
        View view2;
        try {
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                Logger.d(str, str2 + " get absolute parent, new view parent : " + parent);
                ViewParent viewParent = parent;
                while (viewParent.getParent() != null) {
                    ViewParent parent2 = viewParent.getParent();
                    Logger.d(str, str2 + " get absolute parent, new parent : " + parent2);
                    viewParent = parent2;
                }
                view2 = (View) viewParent;
            } else {
                return view;
            }
        } catch (Throwable th) {
            Logger.e(str, str2 + " exception in get absolute parent (input param is " + view + "' , error : " + th.getMessage());
            view2 = view;
        }
        Logger.d(str, str2 + " get absolute parent returning " + view2);
        return view2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(View view) {
        try {
            if (view.getParent() == null) {
                return false;
            }
            if (view instanceof MaxAdView) {
                return true;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof MaxAdView) {
                return true;
            }
            while (parent.getParent() != null) {
                parent = parent.getParent();
                if (parent instanceof MaxAdView) {
                    return true;
                }
            }
        } catch (Throwable th) {
            Logger.e(f, "exception in get absolute parent (input param is " + view + "' , error : " + th.getMessage());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MaxAdView b(View view) {
        try {
            if (view.getParent() == null) {
                return null;
            }
            if (view instanceof MaxAdView) {
                return (MaxAdView) view;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof MaxAdView) {
                return (MaxAdView) parent;
            }
            while (parent.getParent() != null) {
                parent = parent.getParent();
                if (parent instanceof MaxAdView) {
                    return (MaxAdView) parent;
                }
            }
            return null;
        } catch (Throwable th) {
            Logger.e(f, "exception in get absolute parent (input param is " + view + "' , error : " + th.getMessage());
        }
    }

    public static void a(SortedMap<Integer, List<String>> sortedMap, int i2, String str) {
        if (!sortedMap.containsKey(Integer.valueOf(i2))) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            sortedMap.put(Integer.valueOf(i2), arrayList);
            return;
        }
        sortedMap.get(Integer.valueOf(i2)).add(str);
    }

    public static boolean r(String str) {
        if (str == null) {
            return false;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e2) {
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof URL) {
            return true;
        }
        try {
            new URL((String) obj);
            return true;
        } catch (MalformedURLException e2) {
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean s(String str) {
        String lowerCase = str.toLowerCase();
        return (lowerCase.contains("<html") && lowerCase.contains("</html>")) || (lowerCase.contains("<div") && lowerCase.contains("</div>")) || (lowerCase.contains("<script") && lowerCase.contains("</script>"));
    }

    public static String a(String str, int i2) {
        int i3 = 0;
        int iIndexOf = str.indexOf("<div", i2);
        int iIndexOf2 = str.indexOf("</div", i2);
        int i4 = i2;
        while (i4 < str.length()) {
            if (iIndexOf < iIndexOf2) {
                i3++;
                i4 = iIndexOf + 1;
                iIndexOf = str.indexOf("<div", i4);
            } else {
                i3--;
                i4 = iIndexOf2 + 1;
                if (i3 == 0) {
                    return str.substring(i2, iIndexOf2);
                }
                iIndexOf2 = str.indexOf("</div", i4);
            }
        }
        return null;
    }

    public static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static JSONObject a(Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                Object obj = bundle.get(str);
                if (obj instanceof Bundle) {
                    jSONObject.put(str, a((Bundle) obj));
                } else {
                    jSONObject.put(str, obj);
                }
            } catch (JSONException e2) {
            }
        }
        return jSONObject;
    }

    public static String a(Intent intent) {
        if (intent == null) {
            return "";
        }
        StringBuilder sbAppend = new StringBuilder("action: ").append(intent.getAction()).append(" data: ").append(intent.getDataString()).append(" extras: ");
        if (intent.getExtras() != null) {
            for (String str : intent.getExtras().keySet()) {
                sbAppend.append(str).append("=").append(intent.getExtras().get(str)).append(" ");
            }
        }
        return sbAppend.toString();
    }

    public static boolean t(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e2) {
            return false;
        }
    }

    public static boolean u(String str) {
        try {
            new JSONArray(str);
            return true;
        } catch (JSONException e2) {
            return false;
        }
    }

    public static boolean v(String str) {
        return t(str) || u(str);
    }

    public static String a(String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                str = e(str, str2);
            }
            Logger.d(f, "remove query param from Url returned '" + str);
        }
        return str;
    }

    public static boolean w(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : A.keySet()) {
            if (str.startsWith(str2) || str.startsWith(A.get(str2))) {
                return true;
            }
        }
        return false;
    }

    public static String x(String str) {
        for (String str2 : A.keySet()) {
            if (str.startsWith(str2)) {
                return str.replace(str2, A.get(str2));
            }
        }
        return str;
    }

    public static String y(String str) {
        int iIndexOf;
        for (String str2 : A.keySet()) {
            if (str.startsWith(str2)) {
                String strReplace = str.replace(str2, "");
                int iIndexOf2 = strReplace.indexOf(63);
                if (iIndexOf2 < 0) {
                    iIndexOf2 = strReplace.indexOf(38);
                }
                if (iIndexOf2 > 0) {
                    return str2 + strReplace.substring(0, iIndexOf2);
                }
                return str;
            }
            if (str.startsWith(A.get(str2)) && (iIndexOf = str.indexOf(38)) > 0) {
                str = str.substring(0, iIndexOf);
            }
        }
        return str;
    }

    public static boolean z(String str) {
        if (str == null) {
            return false;
        }
        boolean z2 = false;
        for (String str2 : u) {
            str = o(str);
            if (str.toLowerCase().endsWith("." + str2)) {
                z2 = true;
            }
        }
        Logger.d(f, "is video media uri returned " + z2 + " for url = " + str);
        return z2;
    }

    public static boolean A(String str) {
        Logger.d(f, "isBinaryUrlExtension started, url = " + str);
        boolean z2 = false;
        for (String str2 : v) {
            if (str.endsWith(str2)) {
                Logger.d(f, "is binary url extension returned true for url = " + str);
                z2 = true;
            }
        }
        return z2;
    }

    public static String d() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
    }

    public static String e() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
    }

    public static String a(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.getDefault()).format(date);
    }

    public static String B(String str) {
        try {
            Date date = new Date(new File(str).lastModified());
            if (date != null) {
                return a(date);
            }
        } catch (Throwable th) {
            Logger.d(f, "Error extracting file last modified date from file " + str + " : " + th.getMessage(), th);
        }
        return "NA";
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append('0');
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    public static boolean a(String str, List<String> list) {
        if (str != null && list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean C(String str) {
        Iterator<String> it = q.iterator();
        while (it.hasNext()) {
            if (str.endsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(String str) {
        String strO = o(str);
        Iterator<String> it = r.iterator();
        while (it.hasNext()) {
            if (strO.endsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(float f2, float f4) {
        boolean z2 = false;
        if (f4 == 0.0f || f2 == 0.0f) {
            Logger.d(f, "Banner ratio height/width cannot be 0");
        } else {
            float f5 = f2 / f4;
            if ((f5 >= 6.0d && f5 <= 8.4d) || (f5 >= 12.0d && f5 <= 15.0d)) {
                z2 = true;
            }
            Logger.d(f, "Banner ratio: " + f5 + " ? " + z2);
        }
        return z2;
    }

    public static boolean b(float f2, float f4) {
        boolean z2 = false;
        if (f4 == 0.0f || f2 == 0.0f) {
            Logger.d(f, "MREC ratio height/width cannot be 0");
        } else {
            float f5 = f2 / f4;
            if (f5 >= 1.1d && f5 <= 1.3d) {
                z2 = true;
            }
            Logger.d(f, "MREC ratio: " + f5 + " ? " + z2);
        }
        return z2;
    }

    public static boolean c(View view) {
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            while (parent != null) {
                Logger.d(f, "is webview inside max ad view, view parent: " + parent);
                if (parent instanceof MaxAdView) {
                    Logger.d(f, "is webview inside max ad view, max ad view found: " + parent);
                    return true;
                }
                if (parent.getParent() != null) {
                    parent = parent.getParent();
                }
            }
        }
        return false;
    }

    public static boolean b(String str, Map<String, String> map) {
        String str2;
        Logger.d(f, "contains accept video header or has video extension, url: " + str + ", headers: " + map);
        if (map != null && map.containsKey(b) && (str2 = map.get(b)) != null && str2.length() > 0 && str2.contains(k)) {
            Logger.d(f, "identified video header, url: " + str + ", headers: " + map);
            return true;
        }
        if (str != null && D(str)) {
            Logger.d(f, "identified video extension, url: " + str);
            return true;
        }
        return false;
    }

    public static String a(String str, Pattern pattern, int i2, String str2) {
        Stack stack = new Stack();
        Stack stack2 = new Stack();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            stack.push(Integer.valueOf(matcher.start(i2)));
            stack2.push(Integer.valueOf(matcher.end(i2)));
        }
        StringBuilder sb = new StringBuilder(str);
        while (!stack.isEmpty()) {
            int iIntValue = ((Integer) stack.pop()).intValue();
            int iIntValue2 = ((Integer) stack2.pop()).intValue();
            if (iIntValue >= 0 && iIntValue2 >= 0) {
                Logger.d(f, "replacing text of matching group. removing :  " + str.substring(iIntValue, iIntValue2));
                sb.replace(iIntValue, iIntValue2, str2);
            }
        }
        return sb.toString();
    }

    public static String E(String str) {
        if (str != null) {
            try {
                String strDecode = URLDecoder.decode(str, "UTF-8");
                if (strDecode.contains("?") && str.contains("%3F") && strDecode.indexOf("?") <= str.indexOf("%3F")) {
                    Logger.d(f, "decodeUrlIfNeeded: " + str);
                    return strDecode;
                }
                return str;
            } catch (Throwable th) {
                Logger.d(f, "Exception decoding url " + str + " : " + th.getMessage());
                return str;
            }
        }
        return str;
    }

    public static String F(String str) {
        if (str != null && str.length() != 0) {
            return str.replace("&nbsp;", " ").replace("&quot;", "\"").replace("&apos;", "'").replace("&#39;", "'").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&").replaceAll("<\\s*?br\\s*?/\\s*?>", "\n").replaceAll("<\\s*?span\\s+?style\\s*?=\\s*?\"white-space:pre\"\\s*?>&#9;<\\s*?/\\s*?span\\s*?>", "\t");
        }
        return str;
    }

    public static String G(String str) {
        if (str != null && str.length() != 0) {
            try {
                return new String(Base64.decode(str, 0));
            } catch (IllegalArgumentException e2) {
                Logger.d(f, "base64Decoder - failed to Base64 decode buffer (decoded): " + e2.getMessage());
                return str;
            }
        }
        return str;
    }

    public static boolean H(String str) {
        if (str.contains("{") && str.contains("}") && str.contains(":") && str.contains("\"")) {
            return v(str);
        }
        return false;
    }

    public static boolean a(Collection<?> collection) {
        return collection == null || collection.size() == 0;
    }

    public static String a(ConcurrentHashMap<?, WeakReference<WebView>> concurrentHashMap, boolean z2) {
        StringBuilder sb = new StringBuilder("{");
        Iterator<Map.Entry<?, WeakReference<WebView>>> it = concurrentHashMap.entrySet().iterator();
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 < concurrentHashMap.size()) {
                Map.Entry<?, WeakReference<WebView>> next = it.next();
                sb.append(next.getKey()).append("=");
                if (next.getValue() != null && next.getValue().get() != null) {
                    if (z2) {
                        sb.append(BrandSafetyUtils.a(next.getValue().get()));
                    } else {
                        sb.append(next.getValue().get().toString());
                    }
                } else {
                    sb.append(BuildConfig.ADAPTER_SDK_VERSION_NAME);
                }
                if (i3 < concurrentHashMap.size() - 1) {
                    sb.append(", ");
                }
                i2 = i3 + 1;
            } else {
                return sb.append("}").toString();
            }
        }
    }

    public static ArrayList<String> a(Collection<String> collection, int i2) {
        return a(collection, 0, i2);
    }

    public static ArrayList<String> a(Collection<String> collection, int i2, int i3) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().substring(i2, i3));
        }
        return arrayList;
    }

    public static boolean f(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        b(f, "stringSimilarity: s1 is: " + str);
        b(f, "stringSimilarity: s2 is: " + str2);
        if (str.length() != str2.length()) {
            Logger.d(f, "stringSimilarity: they don't have the same length s1=" + str.length() + " s2=" + str2.length());
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) != str2.charAt(i2)) {
                Logger.d(f, "stringSimilarity: they are not equal at char number i: s1[i]=" + str.charAt(i2) + " s2[i]=" + str2.charAt(i2));
                return false;
            }
        }
        Logger.d(f, "stringSimilarity: they are equal!");
        return true;
    }

    public static boolean a(Reference<?> reference) {
        return (reference == null || reference.get() == null) ? false : true;
    }

    public static String b(Object obj) {
        return obj == null ? BuildConfig.ADAPTER_SDK_VERSION_NAME : obj.toString();
    }

    public static String I(String str) {
        try {
            return new URI(o(str)).getHost();
        } catch (URISyntaxException e2) {
            Logger.e(f, "getURLDomain - exception occurred: " + e2);
            return null;
        }
    }

    public static boolean a(WebView webView) {
        MaxAdView maxAdViewB = b((View) webView);
        if (maxAdViewB != null) {
            String strA = BrandSafetyUtils.a(maxAdViewB);
            SafeDK.getInstance().z();
            if (BannerFinder.d().containsKey(strA)) {
                SafeDK.getInstance().z();
                if (BannerFinder.d().get(strA) != null) {
                    SafeDK.getInstance().z();
                    if (((BrandSafetyUtils.AdType) BannerFinder.d().get(strA)).equals(BrandSafetyUtils.AdType.b)) {
                        StringBuilder sbAppend = new StringBuilder().append("isMrecWebView returned true for webview = ").append(webView).append(", maxAdViewAddress = ").append(strA).append(", getMaxAdViewAddressToAdType= ");
                        SafeDK.getInstance().z();
                        Logger.d(f, sbAppend.append(BannerFinder.d().toString()).toString());
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
