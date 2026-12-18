package io.bidmachine.util;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.hardware.SensorManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.TypedValue;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorRes;
import androidx.annotation.RequiresPermission;
import ei.n;
import fi.c;
import fi.i;
import fi.y;
import ih.s;
import io.bidmachine.util.conversion.BooleanTypeConversion;
import io.bidmachine.util.conversion.DoubleTypeConversion;
import io.bidmachine.util.conversion.FloatTypeConversion;
import io.bidmachine.util.conversion.IntTypeConversion;
import io.bidmachine.util.conversion.LongTypeConversion;
import io.bidmachine.util.conversion.StringTypeConversion;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import th.k;
import vh.a;
import vh.l;
import wh.p;
import yh.b;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class UtilsKt {
    private static final StringTypeConversion STRING_TYPE_CONVERSION = new StringTypeConversion();
    private static final BooleanTypeConversion BOOLEAN_TYPE_CONVERSION = new BooleanTypeConversion();
    private static final IntTypeConversion INT_TYPE_CONVERSION = new IntTypeConversion();
    private static final LongTypeConversion LONG_TYPE_CONVERSION = new LongTypeConversion();
    private static final FloatTypeConversion FLOAT_TYPE_CONVERSION = new FloatTypeConversion();
    private static final DoubleTypeConversion DOUBLE_TYPE_CONVERSION = new DoubleTypeConversion();

    public static final byte[] decodeBase64(String str, int i) {
        p.g(str, "<this>");
        try {
            byte[] bytes = str.getBytes(c.b);
            p.f(bytes, "this as java.lang.String).getBytes(charset)");
            return decodeBase64(bytes, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ byte[] decodeBase64$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return decodeBase64(str, i);
    }

    public static final String decodeBase64ToString(byte[] bArr, int i) {
        p.g(bArr, "<this>");
        byte[] bArrDecodeBase64 = decodeBase64(bArr, i);
        if (bArrDecodeBase64 != null) {
            return new String(bArrDecodeBase64, c.b);
        }
        return null;
    }

    public static /* synthetic */ String decodeBase64ToString$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return decodeBase64ToString(bArr, i);
    }

    public static final <T extends Number> double fromRatio(T t, double d) {
        p.g(t, "<this>");
        return (d * t.doubleValue()) / 1.0d;
    }

    public static final <R> R letSafely(a<? extends R> aVar) {
        p.g(aVar, "block");
        try {
            return (R) aVar.invoke();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> void setSafely(Collection<T> collection, Collection<? extends T> collection2) {
        p.g(collection, "<this>");
        collection.clear();
        addAllSafely(collection, collection2);
    }

    public static final <T extends Number> double toRatio(T t, double d) {
        p.g(t, "<this>");
        return ((double) b.a((t.doubleValue() / d) * ((double) 100))) / 100.0d;
    }

    public static final <T> void addAllSafely(Collection<T> collection, Collection<? extends T> collection2) {
        p.g(collection, "<this>");
        if (collection2 == null) {
            return;
        }
        collection.addAll(collection2);
    }

    public static final byte[] applyMD5(byte[] bArr) {
        p.g(bArr, "<this>");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final void closeSafely(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
                s sVar = s.a;
            } catch (Throwable unused) {
            }
        }
    }

    public static final String createHexHashCode(Object obj) {
        p.g(obj, "<this>");
        String hexString = Integer.toHexString(obj.hashCode());
        p.f(hexString, "toHexString(hashCode())");
        return hexString;
    }

    public static final byte[] decodeBase64(byte[] bArr, int i) {
        p.g(bArr, "<this>");
        try {
            return Base64.decode(bArr, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ byte[] decodeBase64$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return decodeBase64(bArr, i);
    }

    public static final String decodeBase64ToString(String str, int i) {
        p.g(str, "<this>");
        byte[] bytes = str.getBytes(c.b);
        p.f(bytes, "this as java.lang.String).getBytes(charset)");
        return decodeBase64ToString(bytes, i);
    }

    public static /* synthetic */ String decodeBase64ToString$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return decodeBase64ToString(str, i);
    }

    public static final int dpToPx(Context context, float f) {
        p.g(context, "<this>");
        return unitToPx(context, 1, f);
    }

    public static final String encodeToStringBase64(byte[] bArr, int i) {
        p.g(bArr, "<this>");
        try {
            return Base64.encodeToString(bArr, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ String encodeToStringBase64$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return encodeToStringBase64(bArr, i);
    }

    public static final <T extends KeyHolder> T find(T[] tArr, String str) {
        String lowerCase;
        String key;
        p.g(tArr, "<this>");
        if (str == null || str.length() == 0) {
            return null;
        }
        Locale locale = Locale.getDefault();
        p.f(locale, "getDefault()");
        String lowerCase2 = str.toLowerCase(locale);
        p.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        for (T t : tArr) {
            if (t == null || (key = t.getKey()) == null) {
                lowerCase = null;
            } else {
                Locale locale2 = Locale.getDefault();
                p.f(locale2, "getDefault()");
                lowerCase = key.toLowerCase(locale2);
                p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            }
            if (y.C(lowerCase, lowerCase2, false, 2, null)) {
                return t;
            }
        }
        return null;
    }

    public static final void flushSafely(Flushable flushable) {
        if (flushable != null) {
            try {
                flushable.flush();
                s sVar = s.a;
            } catch (Throwable unused) {
            }
        }
    }

    public static final <T extends Number> float fromRatio(T t, float f) {
        p.g(t, "<this>");
        return (f * t.floatValue()) / 1.0f;
    }

    public static final AudioManager getAudioManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("audio");
            if (!(systemService instanceof AudioManager)) {
                systemService = null;
            }
            return (AudioManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final BluetoothManager getBluetoothManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("bluetooth");
            if (!(systemService instanceof BluetoothManager)) {
                systemService = null;
            }
            return (BluetoothManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final ClipboardManager getClipboardManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("clipboard");
            if (!(systemService instanceof ClipboardManager)) {
                systemService = null;
            }
            return (ClipboardManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final int getColorCompat(Context context, @ColorRes int i) {
        p.g(context, "<this>");
        return context.getColor(i);
    }

    public static final ConnectivityManager getConnectivityManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("connectivity");
            if (!(systemService instanceof ConnectivityManager)) {
                systemService = null;
            }
            return (ConnectivityManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final DownloadManager getDownloadManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("download");
            if (!(systemService instanceof DownloadManager)) {
                systemService = null;
            }
            return (DownloadManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final InputMethodManager getInputMethodManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager)) {
                systemService = null;
            }
            return (InputMethodManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_COARSE_LOCATION")
    public static final Location getLocation(Context context) {
        LocationManager locationManager;
        Location lastKnownLocation;
        p.g(context, "<this>");
        try {
            if (!isPermissionGranted(context, "android.permission.ACCESS_COARSE_LOCATION") || (locationManager = getLocationManager(context)) == null) {
                return null;
            }
            String bestProvider = Build.VERSION.SDK_INT >= 34 ? "fused" : locationManager.getBestProvider(new Criteria(), false);
            if (bestProvider == null) {
                return null;
            }
            Location lastKnownLocation2 = locationManager.getLastKnownLocation(bestProvider);
            if (lastKnownLocation2 != null) {
                return lastKnownLocation2;
            }
            List<String> allProviders = locationManager.getAllProviders();
            p.f(allProviders, "locationManager.allProviders");
            if (allProviders.size() <= 1) {
                return null;
            }
            for (String str : allProviders) {
                if (str != null && !p.b(str, bestProvider) && (lastKnownLocation = locationManager.getLastKnownLocation(str)) != null) {
                    return lastKnownLocation;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final LocationManager getLocationManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("location");
            if (!(systemService instanceof LocationManager)) {
                systemService = null;
            }
            return (LocationManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final PowerManager getPowerManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("power");
            if (!(systemService instanceof PowerManager)) {
                systemService = null;
            }
            return (PowerManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final SensorManager getSensorManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("sensor");
            if (!(systemService instanceof SensorManager)) {
                systemService = null;
            }
            return (SensorManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final TelephonyManager getTelephonyManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("phone");
            if (!(systemService instanceof TelephonyManager)) {
                systemService = null;
            }
            return (TelephonyManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final WindowManager getWindowManager(Context context) {
        p.g(context, "<this>");
        try {
            Object systemService = context.getSystemService("window");
            if (!(systemService instanceof WindowManager)) {
                systemService = null;
            }
            return (WindowManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean isPermissionGranted(Context context, String str) {
        Boolean boolValueOf;
        p.g(context, "<this>");
        boolean z = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            if (context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return p.b(boolValueOf, Boolean.TRUE);
    }

    public static final <T, R> R letSafely(T t, l<? super T, ? extends R> lVar) {
        p.g(lVar, "block");
        try {
            return (R) lVar.invoke(t);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String notEmptyOrDefault(String str, String str2) {
        p.g(str2, "defaultValue");
        return str == null || str.length() == 0 ? str2 : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> void putAllSafely(Map<K, V> map, Map<K, ? extends V> map2) {
        p.g(map, "<this>");
        if (map2 == 0) {
            return;
        }
        map.putAll(map2);
    }

    public static final int pxToDp(Context context, float f) {
        p.g(context, "<this>");
        return Utils.pxToDp(DeviceUtilsKt.getScreenDensity(context), f);
    }

    public static final String readAssetFile(AssetManager assetManager, String str) {
        p.g(assetManager, "<this>");
        p.g(str, "fileName");
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            p.f(inputStreamOpen, "open(fileName)");
            return readSafely(inputStreamOpen);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final long readIntoFile(InputStream inputStream, File file) throws Throwable {
        p.g(inputStream, "<this>");
        p.g(file, "file");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                long jB = th.a.b(inputStream, fileOutputStream, 0, 2, null);
                th.b.a(fileOutputStream, null);
                th.b.a(inputStream, null);
                return jB;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    th.b.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                th.b.a(inputStream, th3);
                throw th4;
            }
        }
    }

    public static final String readSafely(InputStream inputStream) {
        p.g(inputStream, "<this>");
        try {
            try {
                Reader inputStreamReader = new InputStreamReader(inputStream, c.b);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    String strE = k.e(bufferedReader);
                    th.b.a(bufferedReader, null);
                    th.b.a(inputStream, null);
                    return strE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable unused) {
                return null;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                th.b.a(inputStream, th3);
                throw th4;
            }
        }
    }

    @SuppressLint({"UnspecifiedRegisterReceiverFlag"})
    public static final Intent registerBroadcastReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        p.g(context, "<this>");
        p.g(broadcastReceiver, "receiver");
        p.g(intentFilter, "intentFilter");
        return Build.VERSION.SDK_INT >= 33 ? com.bytedance.sdk.openadsdk.core.settings.a.a(context, broadcastReceiver, intentFilter, 2) : context.registerReceiver(broadcastReceiver, intentFilter);
    }

    public static final Intent registerSystemReceiver(Context context, IntentFilter intentFilter) {
        p.g(context, "<this>");
        p.g(intentFilter, "intentFilter");
        return Build.VERSION.SDK_INT >= 34 ? com.bytedance.sdk.openadsdk.core.settings.a.a(context, null, intentFilter, 4) : context.registerReceiver(null, intentFilter);
    }

    public static final int spToPx(Context context, float f) {
        p.g(context, "<this>");
        return unitToPx(context, 2, f);
    }

    public static final Boolean toBooleanOrDefault(Object obj, Boolean bool) {
        return (Boolean) BOOLEAN_TYPE_CONVERSION.toOrDefault(obj, bool);
    }

    public static /* synthetic */ Boolean toBooleanOrDefault$default(Object obj, Boolean bool, int i, Object obj2) {
        if ((i & 1) != 0) {
            bool = null;
        }
        return toBooleanOrDefault(obj, bool);
    }

    public static final String toCamelCase(String str) {
        p.g(str, "<this>");
        String strReplace = new Regex("_([a-z])").replace(str, new l<i, CharSequence>() { // from class: io.bidmachine.util.UtilsKt.toCamelCase.1
            public final CharSequence invoke(i iVar) {
                p.g(iVar, "it");
                String upperCase = ((String) iVar.b().get(1)).toUpperCase(Locale.ROOT);
                p.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                return upperCase;
            }
        });
        if (!(strReplace.length() > 0)) {
            return strReplace;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = strReplace.charAt(0);
        Locale locale = Locale.getDefault();
        p.f(locale, "getDefault()");
        sb.append((Object) fi.a.d(cCharAt, locale));
        String strSubstring = strReplace.substring(1);
        p.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        return sb.toString();
    }

    public static final Double toDoubleOrDefault(Object obj, Double d) {
        return (Double) DOUBLE_TYPE_CONVERSION.toOrDefault(obj, d);
    }

    public static /* synthetic */ Double toDoubleOrDefault$default(Object obj, Double d, int i, Object obj2) {
        if ((i & 1) != 0) {
            d = null;
        }
        return toDoubleOrDefault(obj, d);
    }

    public static final Float toFloatOrDefault(Object obj, Float f) {
        return (Float) FLOAT_TYPE_CONVERSION.toOrDefault(obj, f);
    }

    public static /* synthetic */ Float toFloatOrDefault$default(Object obj, Float f, int i, Object obj2) {
        if ((i & 1) != 0) {
            f = null;
        }
        return toFloatOrDefault(obj, f);
    }

    public static final Integer toIntOrDefault(Object obj, Integer num) {
        return (Integer) INT_TYPE_CONVERSION.toOrDefault(obj, num);
    }

    public static /* synthetic */ Integer toIntOrDefault$default(Object obj, Integer num, int i, Object obj2) {
        if ((i & 1) != 0) {
            num = null;
        }
        return toIntOrDefault(obj, num);
    }

    public static final JSONArray toJsonArray(List<?> list) {
        p.g(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object objFromObjectToJsonElementOrNull = Utils.fromObjectToJsonElementOrNull(it.next());
            if (objFromObjectToJsonElementOrNull != null) {
                jSONArray.put(objFromObjectToJsonElementOrNull);
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e */
    public static final JSONObject toJsonObject(Map<?, ?> map) throws JSONException {
        boolean z;
        Object objFromObjectToJsonElementOrNull;
        p.g(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            String string = key != null ? key.toString() : null;
            Object value = entry.getValue();
            if (string != null) {
                z = string.length() > 0;
            }
            if (z && value != null && (objFromObjectToJsonElementOrNull = Utils.fromObjectToJsonElementOrNull(value)) != null) {
                jSONObject.put(string, objFromObjectToJsonElementOrNull);
            }
        }
        return jSONObject;
    }

    public static final List<Object> toList(JSONArray jSONArray) {
        p.g(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objFromJsonElementToObjectOrNull = Utils.fromJsonElementToObjectOrNull(jSONArray.opt(i));
            if (objFromJsonElementToObjectOrNull != null) {
                arrayList.add(objFromJsonElementToObjectOrNull);
            }
        }
        return arrayList;
    }

    public static final Long toLongOrDefault(Object obj, Long l2) {
        return (Long) LONG_TYPE_CONVERSION.toOrDefault(obj, l2);
    }

    public static /* synthetic */ Long toLongOrDefault$default(Object obj, Long l2, int i, Object obj2) {
        if ((i & 1) != 0) {
            l2 = null;
        }
        return toLongOrDefault(obj, l2);
    }

    public static final Map<String, Object> toMap(JSONObject jSONObject) {
        p.g(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        p.f(itKeys, "keys()");
        for (String str : n.e(itKeys)) {
            Object objFromJsonElementToObjectOrNull = Utils.fromJsonElementToObjectOrNull(jSONObject.opt(str));
            if (objFromJsonElementToObjectOrNull != null) {
                p.f(str, "key");
                linkedHashMap.put(str, objFromJsonElementToObjectOrNull);
            }
        }
        return linkedHashMap;
    }

    public static final <T extends Number> float toRatio(T t, float f) {
        p.g(t, "<this>");
        return b.b((t.floatValue() / f) * 100) / 100.0f;
    }

    public static final String toStringOrDefault(Object obj, String str) {
        return (String) STRING_TYPE_CONVERSION.toOrDefault(obj, str);
    }

    public static /* synthetic */ String toStringOrDefault$default(Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = null;
        }
        return toStringOrDefault(obj, str);
    }

    public static final String toUnderScore(String str) {
        p.g(str, "<this>");
        String strReplace = new Regex("(?<=.)[A-Z]").replace(str, "_$0");
        Locale locale = Locale.getDefault();
        p.f(locale, "getDefault()");
        String lowerCase = strReplace.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public static final int unitToPx(Context context, int i, float f) {
        p.g(context, "<this>");
        if (f == 0.0f) {
            return 0;
        }
        return (int) TypedValue.applyDimension(i, f, DeviceUtilsKt.getDisplayMetrics(context));
    }

    public static final void finalize(OutputStream outputStream) {
        flushSafely(outputStream);
        closeSafely(outputStream);
    }

    private static final /* synthetic */ <T> T getTypedSystemService(Context context, String str) {
        try {
            T t = (T) context.getSystemService(str);
            p.m(2, "T");
            return t;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <K, V> void setSafely(Map<K, V> map, Map<K, ? extends V> map2) {
        p.g(map, "<this>");
        map.clear();
        putAllSafely(map, map2);
    }
}
